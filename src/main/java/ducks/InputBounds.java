package ducks;

import jakarta.ws.rs.BadRequestException;

public final class InputBounds {
    private InputBounds() {
    }

    public static int positiveInt(String name, int value, int max) {
        if (value < 1 || value > max) {
            throw new BadRequestException(name + " must be between 1 and " + max);
        }
        return value;
    }

    public static long positiveLong(String name, long value, long max) {
        if (value < 1 || value > max) {
            throw new BadRequestException(name + " must be between 1 and " + max);
        }
        return value;
    }
}
