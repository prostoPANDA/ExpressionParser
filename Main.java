package expression;

import expression.generic.*;
import expression.generic.types.*;

public class Main {
    public static void main(String[] args) {
        int x1 = 2147483637, x2 = 2147483646;
        int y1 = 2147483639, y2 = 2147483646;
        int z1 = 2147483644, z2 = 2147483646;
        Object[][][] field = new Object[x2 - x1 + 1][y2 - y1 + 1][z2 - z1 + 1];
        GenericType<Byte> type = new GenericByte();
        GenericPrioritized<Byte> result = (new GenericParser<Byte>()).parse("0", type);
        for (int i = x1; i <= x2; i++) {
            for (int j = y1; j <= y2; j++) {
                for (int k = z1; k <= z2; k++) {
                    try {
                        field[i - x1][j - y1][k - z1] = result.evaluate(type.getConst(i), type.getConst(j), type.getConst(k));
                    } catch (RuntimeException e) {
                        System.err.println(e.getMessage());
                        field[i - x1][j - y1][k - z1] = null;
                    }
                }
            }
        }

        for (int i = 0; i <x2 - x1 + 1; i++) {
            for (int j = 0; j < y2 - y1 + 1; j++) {
                for (int k = 0; k < z2 - z1 + 1; k++) {
                    System.out.println(field[i][j][k]);
                }
            }
        }
    }
}
