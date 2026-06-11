package expression.generic;

import java.util.Map;

import expression.generic.types.*;

public class GenericTabulator implements Tabulator {

    private final Map<String, GenericType<?>> generics = Map.of(
            "i", new GenericInteger(true),
            "u", new GenericInteger(false),
            "d", new GenericDouble(),
            "bi", new GenericBigInt(),
            "b", new GenericByte(),
            "bool", new GenericBoolean()
    );

    public Object[][][] tabulate(String mode, String expression, int x1, int x2, int y1, int y2, int z1, int z2) {
        return table(generics.get(mode), expression, x1, x2, y1, y2, z1, z2);
    };

    private <V> Object[][][] table(GenericType<V> type, String expression, int x1, int x2, int y1, int y2, int z1, int z2) {
        Object[][][] field = new Object[x2 - x1 + 1][y2 - y1 + 1][z2 - z1 + 1];
        GenericPrioritized<V> result = (new GenericParser<V>()).parse(expression, type);
        for (int i = x1; i <= x2; i++) {
            for (int j = y1; j <= y2; j++) {
                for (int k = z1; k <= z2; k++) {
                    try {
                        field[i - x1][j - y1][k - z1] = result.evaluate(type.getConst(i), type.getConst(j), type.getConst(k));
                    } catch (RuntimeException e) {
                        field[i - x1][j - y1][k - z1] = null;
                    }
                }
            }
        }
        return field;
    }

    public static void main(String[] args) {
        Object[][][] table = (new GenericTabulator()).tabulate(args[0].replace("-", ""), args[1], -2, 2, -2, 2, -2, 2);
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                for (int k = 0; k < 4; k++) {
                    if (k != 0) {
                        System.out.print(" ");
                    }
                    System.out.print(table[i][j][k]);
                }
                System.out.println();
            }
            System.out.println();
        }
    }
}
