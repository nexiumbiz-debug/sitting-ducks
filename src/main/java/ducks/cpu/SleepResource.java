package ducks.cpu;

import ducks.InputBounds;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("/sleep")
public class SleepResource {
    private static final long MAX_SLEEP_SECONDS = 5;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String getSleep(@QueryParam("x") @DefaultValue("1") Long x){        
        x = InputBounds.positiveLong("x", x, MAX_SLEEP_SECONDS);
        try {
            Thread.sleep(x * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        var result = "Sleeping for " + x + " seconds";
        return result;
    }
}
