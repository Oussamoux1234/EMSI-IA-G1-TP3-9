package ma.emsi.essalmani.tp3_essalmani.resources;


import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import ma.emsi.essalmani.tp3_essalmani.llm.LlmClient;


@Path("/guide")
@Produces(MediaType.APPLICATION_JSON)
public class GuideTouristiqueResource {

    @Inject
    private LlmClient llmClient;

    /**
     * Endpoint principal.
     * Exemple : GET /api/guide/lieu/Paris  ou /api/guide/lieu/Paris?nb=3
     */


    @GET
    @Path("lieu/{ville}")
    public Response villeOuPays(
            @PathParam("ville") String ville,
            @QueryParam("nb") @DefaultValue("2") int nb
    ) {
            String jsonResponse = llmClient.assistant().guide(ville, nb);

            return Response.ok(jsonResponse, MediaType.APPLICATION_JSON).build();
    }


}
