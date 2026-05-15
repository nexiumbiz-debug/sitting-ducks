package ducks.cpu;

import java.math.BigInteger;

import ducks.InputBounds;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("/fibo")
public class FibonacciResource {
    private static final int MAX_RECURSIVE_FIBONACCI = 40;
    private static final int MAX_ITERATIVE_FIBONACCI = 1000;

    @GET
    @Path("recursive")
    @Produces(MediaType.TEXT_PLAIN)
    public BigInteger getFiboRecursive(@QueryParam("x") @DefaultValue("1") int x) {
        InputBounds.positiveInt("x", x, MAX_RECURSIVE_FIBONACCI);
        return fiboRecursive(BigInteger.valueOf(x));
    }

    private BigInteger fiboRecursive(BigInteger x) {
        var result = BigInteger.ONE;
        if (x.compareTo(BigInteger.ONE) > 0) {
            var x2 = fiboRecursive(x.subtract(BigInteger.TWO));
            var x1 = fiboRecursive(x.subtract(BigInteger.ONE));
            result = x1.add(x2);
        }
        return result;
    }

    @GET
    @Path("iterative")
    @Produces(MediaType.TEXT_PLAIN)
    public BigInteger getFiboIterative(@QueryParam("x") @DefaultValue("1") int x) {
        InputBounds.positiveInt("x", x, MAX_ITERATIVE_FIBONACCI);
        var result = BigInteger.ONE;
        var x1 = BigInteger.ONE;
        var x2 = BigInteger.ONE;
        for (var i = 2; i <= x; i++) {
            result = x1.add(x2);
            x2 = x1;
            x1 = result;
        }        
        return result;
    }
}
