package solid;

import java.util.List;

import static java.lang.Long.sum;

public class ShapesPrinter {
    public String json(int sum) {
        return "{shapesSum: %s}".formatted(sum);
    }

    public String csv(int sum) {
        return "shapes_sum,%s".formatted(sum);
    }
}
