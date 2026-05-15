package ducks.io;

import java.io.File;
import java.io.FileInputStream;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

import ducks.InputBounds;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("/file")
public class FileResource {
    private static final int MAX_READ_BYTES = 8192;
    private static final int MAX_WRITE_LINES = 8192;

    @Path("/read")
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String getRead(@QueryParam("x") @DefaultValue("1") int x) {
        x = InputBounds.positiveInt("x", x, MAX_READ_BYTES);
        var file = new File("/dev/urandom");
        var ys = new byte[x];
        if (file.exists()) {
            try (var is = new FileInputStream(file)) {
                is.read(ys);
            } catch (Exception e) {
                System.err.println("Error reading from file: " + e.getMessage());
            }
        } else {
            ThreadLocalRandom.current().nextBytes(ys);
        }
        var result = Arrays.toString(ys);
        return result;
    }

    @Path("/write")
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String getWrite(@QueryParam("x") @DefaultValue("1") int x) {
        x = InputBounds.positiveInt("x", x, MAX_WRITE_LINES);
        var ys = new ArrayList<Integer>(x);
        var tempFile = (java.nio.file.Path) null;
        try {
            tempFile = Files.createTempFile("duck", "txt");
            try (var writer = new PrintWriter(Files.newBufferedWriter(tempFile))) {
                for (var i = 0; i < x; i++) {
                    writer.println(i);
                    ys.add(i);
                }
            }
        } catch (Exception e) {
            System.err.println("Error writing to file: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (tempFile != null) {
                try {
                    Files.deleteIfExists(tempFile);
                } catch (Exception e) {
                    System.err.println("Error deleting temp file: " + e.getMessage());
                }
            }
        }
        var result = ys.stream()
                .sorted()
                .map(Object::toString)
                .collect(Collectors.joining(", "));
        return result;
    }

}
