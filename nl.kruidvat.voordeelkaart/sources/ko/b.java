package ko;

import java.math.BigInteger;
import lo.s;

/* JADX INFO: compiled from: BigIntegerParser.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static BigInteger a(String str) {
        try {
            return s.a(str);
        } catch (NumberFormatException e11) {
            if (str.length() > 1000) {
                str = str.substring(0, 1000) + " [truncated]";
            }
            throw new NumberFormatException("Value \"" + str + "\" can not be represented as `java.math.BigInteger`, reason: " + e11.getMessage());
        }
    }
}
