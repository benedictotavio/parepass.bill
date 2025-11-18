package br.com.parepass.bill.utils.request;

import java.io.Serializable;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.vertx.core.http.HttpMethod;

public class HttpRequestUtil {

    private HttpRequestUtil() {
    }

    public static String send(String url, Serializable body, HttpMethod method, String[] headers) {
        HttpClient client = HttpClient.newHttpClient();
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI(url))
                    .method(method.toString(), HttpRequest.BodyPublishers.ofString(
                            new ObjectMapper().writeValueAsString(body)))
                    .version(HttpClient.Version.HTTP_1_1)
                    .timeout(Duration.ofSeconds(10))
                    .headers(headers)
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new RequestException(response.body());
            }

            return response.body();
        } catch (Exception e) {
            throw new RequestException(e.getMessage());
        } finally {
            client.close();
        }
    }

    public static String send(String url, HttpMethod method, String[] headers) {
        HttpClient client = HttpClient.newHttpClient();
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI(url))
                    .method(method.toString(), HttpRequest.BodyPublishers.noBody())
                    .timeout(
                            Duration.ofSeconds(
                                    10))
                    .headers(headers)
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new RequestException(response.body());
            }

            return response.body();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            throw new RequestException(e.getMessage());
        } finally {
            client.close();
        }
    }

    public static String send(String url, String[] headers) {
        HttpClient client = HttpClient.newHttpClient();
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI(url))
                    .timeout(
                            Duration.ofSeconds(
                                    10))
                    .headers(headers)
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new RequestException(response.body());
            }

            return response.body();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            throw new RequestException(e.getMessage());
        } finally {
            client.close();
        }
    }

    public static <T> T parseResponse(String response, Class<T> clazz) {
        try {
            return new ObjectMapper().readValue(response, clazz);
        } catch (Exception e) {
            throw new RequestException(e.getMessage());
        }
    }

    public String convertClassToJsonString(Object object) {
        try {
            return new ObjectMapper().writeValueAsString(object);
        } catch (Exception e) {
            throw new RequestException(e.getMessage());
        }
    }
}
