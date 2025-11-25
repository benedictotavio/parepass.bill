package br.com.parepass.bill.controllers;

import br.com.parepass.bill.dto.creditcard.TokenizeCreditCardDTO;
import br.com.parepass.bill.services.creditcard.ICreditCardService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/creditcard")
public class CreditCardController {

    @Inject
    private ICreditCardService creditCardService;

    @Path("/tokenize")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response tokenizeCard(
        @Valid TokenizeCreditCardDTO tokenizeCreditCardDTO
    ) {
        this.creditCardService.tokenizeCreditCard(tokenizeCreditCardDTO);
        return Response.ok().build();
    }
}
