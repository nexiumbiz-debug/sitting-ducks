package ducks.cpu;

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

@Path("/sort")
public class SortResource {
    private static final int MAX_SORT_ITEMS = 10_000;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String getSorted(@QueryParam("x") @DefaultValue("1") int x){        
        x = InputBounds.positiveInt("x", x, MAX_SORT_ITEMS);
        var ys = new ArrayList<Integer>(x);
        for (var i = 0; i < x; i++) {
            var y = ThreadLocalRandom.current().nextInt();
            ys.add(y);
        }
        var result = ys.stream()
            .sorted()
            .map(Object::toString)
            .collect(Collectors.joining(", "));
        return result;
    }
}
