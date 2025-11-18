package br.com.parepass.bill.config;

import org.eclipse.microprofile.config.ConfigProvider;

import com.asaas.apisdk.AsaasSdk;
import com.asaas.apisdk.config.ApiKeyAuthConfig;
import com.asaas.apisdk.config.AsaasSdkConfig;
import com.asaas.apisdk.http.Environment;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AsaasConfig {

    private String keyAssas;

    public AsaasConfig() {
        this.keyAssas = ConfigProvider.getConfig()
                .getValue("assas.key", String.class);
    }

    public AsaasSdk configure() {
        ApiKeyAuthConfig apiKeyAuthConfig = ApiKeyAuthConfig.builder()
                .apiKey(keyAssas)
                .apiKeyHeader("access-token")
                .build();

        AsaasSdkConfig config = AsaasSdkConfig.builder().apiKeyAuthConfig(apiKeyAuthConfig).build();

        AsaasSdk asaasSdk = new AsaasSdk(config);
        asaasSdk.setEnvironment(Environment.SANDBOX);
        return asaasSdk;
    }

}
