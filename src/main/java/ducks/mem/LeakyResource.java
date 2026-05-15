package ducks.mem;

import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

import ducks.InputBounds;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("leak")
public class LeakyResource {
    private static final int MAX_ITEMS = 10_000;
    
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String getSorted(@QueryParam("x") @DefaultValue("1") int x){        
        x = InputBounds.positiveInt("x", x, MAX_ITEMS);
        var values = new ArrayList<Integer>(x);
        for (var i = 0; i < x; i++) {
            var y = ThreadLocalRandom.current().nextInt();
            values.add(y);
        }
        var result = values.stream()
            .sorted()
            .map(Object::toString)
            .collect(Collectors.joining(", "));
        return result;
    }
}
