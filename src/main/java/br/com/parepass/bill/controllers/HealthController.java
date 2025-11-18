package br.com.parepass.bill.controllers;

import java.util.Map;
import java.util.concurrent.Future.State;

import io.vertx.core.json.JsonObject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/health")
public class HealthController {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response health() {
        var ok = new JsonObject(
            Map.of(
                "status", State.RUNNING
            )
        );
        return Response.ok(ok).build();
    }
}
