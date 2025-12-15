import java.io.FileReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.util.*;
import org.json.simple.*;
import org.json.simple.parser.JSONParser;

public class PolynomialConstant {

    static BigInteger decode(String value, int base) {
        return new BigInteger(value, base);
    }

    static BigInteger findConstant(List<BigInteger> x, List<BigInteger> y, int k) {

        MathContext mc = new MathContext(100);
        BigDecimal result = BigDecimal.ZERO;

        for (int i = 0; i < k; i++) {
            BigDecimal term = new BigDecimal(y.get(i));

            for (int j = 0; j < k; j++) {
                if (i != j) {
                    BigDecimal numerator = new BigDecimal(x.get(j).negate());
                    BigDecimal denominator = new BigDecimal(x.get(i).subtract(x.get(j)));
                    term = term.multiply(numerator.divide(denominator, mc), mc);
                }
            }
            result = result.add(term, mc);
        }

        return result.toBigInteger();
    }

    public static void main(String[] args) throws Exception {

        JSONParser parser = new JSONParser();
        JSONObject json = (JSONObject) parser.parse(new FileReader("input.json"));

        JSONObject keys = (JSONObject) json.get("keys");
        int k = Integer.parseInt(keys.get("k").toString());

        List<BigInteger> x = new ArrayList<>();
        List<BigInteger> y = new ArrayList<>();

        for (int i = 1; i <= k; i++) {
            JSONObject root = (JSONObject) json.get(String.valueOf(i));
            int base = Integer.parseInt(root.get("base").toString());
            String value = root.get("value").toString();

            x.add(BigInteger.valueOf(i));
            y.add(decode(value, base));
        }

        BigInteger c = findConstant(x, y, k);
        System.out.println("Constant c = " + c);
    }
}
