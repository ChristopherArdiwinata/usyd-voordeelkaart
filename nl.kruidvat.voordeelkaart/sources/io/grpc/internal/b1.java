package io.grpc.internal;

import java.text.ParseException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: JsonUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f38773a = TimeUnit.SECONDS.toNanos(1);

    /* JADX WARN: Multi-variable type inference failed */
    public static List<Map<String, ?>> a(List<?> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (!(list.get(i11) instanceof Map)) {
                throw new ClassCastException(String.format(Locale.US, "value %s for idx %d in %s is not object", list.get(i11), Integer.valueOf(i11), list));
            }
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List<String> b(List<?> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (!(list.get(i11) instanceof String)) {
                throw new ClassCastException(String.format(Locale.US, "value '%s' for idx %d in '%s' is not string", list.get(i11), Integer.valueOf(i11), list));
            }
        }
        return list;
    }

    private static boolean c(long j11, int i11) {
        if (j11 >= -315576000000L && j11 <= 315576000000L) {
            long j12 = i11;
            if (j12 >= -999999999 && j12 < f38773a) {
                if (j11 >= 0 && i11 >= 0) {
                    return true;
                }
                if (j11 <= 0 && i11 <= 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static Boolean d(Map<String, ?> map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not Boolean", obj, str, map));
    }

    public static List<?> e(Map<String, ?> map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof List) {
            return (List) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not List", obj, str, map));
    }

    public static List<Map<String, ?>> f(Map<String, ?> map, String str) {
        List<?> listE = e(map, str);
        if (listE == null) {
            return null;
        }
        return a(listE);
    }

    public static List<String> g(Map<String, ?> map, String str) {
        List<?> listE = e(map, str);
        if (listE == null) {
            return null;
        }
        return b(listE);
    }

    public static Double h(Map<String, ?> map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (!(obj instanceof String)) {
            throw new IllegalArgumentException(String.format("value '%s' for key '%s' in '%s' is not a number", obj, str, map));
        }
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not a double", obj, str));
        }
    }

    public static Integer i(Map<String, ?> map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (!(obj instanceof Double)) {
            if (!(obj instanceof String)) {
                throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", obj, str));
            }
            try {
                return Integer.valueOf(Integer.parseInt((String) obj));
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", obj, str));
            }
        }
        Double d11 = (Double) obj;
        int iIntValue = d11.intValue();
        if (iIntValue == d11.doubleValue()) {
            return Integer.valueOf(iIntValue);
        }
        throw new ClassCastException("Number expected to be integer: " + d11);
    }

    public static Map<String, ?> j(Map<String, ?> map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Map) {
            return (Map) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not object", obj, str, map));
    }

    public static String k(Map<String, ?> map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not String", obj, str, map));
    }

    public static Long l(Map<String, ?> map, String str) {
        String strK = k(map, str);
        if (strK == null) {
            return null;
        }
        try {
            return Long.valueOf(n(strK));
        } catch (ParseException e11) {
            throw new RuntimeException(e11);
        }
    }

    private static long m(long j11, int i11) {
        long j12 = i11;
        long j13 = f38773a;
        if (j12 <= (-j13) || j12 >= j13) {
            j11 = ft.d.a(j11, j12 / j13);
            i11 = (int) (j12 % j13);
        }
        if (j11 > 0 && i11 < 0) {
            i11 = (int) (((long) i11) + j13);
            j11--;
        }
        if (j11 < 0 && i11 > 0) {
            i11 = (int) (((long) i11) - j13);
            j11++;
        }
        if (c(j11, i11)) {
            return p(TimeUnit.SECONDS.toNanos(j11), i11);
        }
        throw new IllegalArgumentException(String.format("Duration is not valid. See proto definition for valid values. Seconds (%s) must be in range [-315,576,000,000, +315,576,000,000]. Nanos (%s) must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds", Long.valueOf(j11), Integer.valueOf(i11)));
    }

    private static long n(String str) throws ParseException {
        boolean z11;
        String strSubstring;
        if (str.isEmpty() || str.charAt(str.length() - 1) != 's') {
            throw new ParseException("Invalid duration string: " + str, 0);
        }
        if (str.charAt(0) == '-') {
            str = str.substring(1);
            z11 = true;
        } else {
            z11 = false;
        }
        String strSubstring2 = str.substring(0, str.length() - 1);
        int iIndexOf = strSubstring2.indexOf(46);
        if (iIndexOf != -1) {
            strSubstring = strSubstring2.substring(iIndexOf + 1);
            strSubstring2 = strSubstring2.substring(0, iIndexOf);
        } else {
            strSubstring = "";
        }
        long j11 = Long.parseLong(strSubstring2);
        int iO = strSubstring.isEmpty() ? 0 : o(strSubstring);
        if (j11 < 0) {
            throw new ParseException("Invalid duration string: " + str, 0);
        }
        if (z11) {
            j11 = -j11;
            iO = -iO;
        }
        try {
            return m(j11, iO);
        } catch (IllegalArgumentException unused) {
            throw new ParseException("Duration value is out of range.", 0);
        }
    }

    private static int o(String str) throws ParseException {
        int iCharAt = 0;
        for (int i11 = 0; i11 < 9; i11++) {
            iCharAt *= 10;
            if (i11 < str.length()) {
                if (str.charAt(i11) < '0' || str.charAt(i11) > '9') {
                    throw new ParseException("Invalid nanoseconds.", 0);
                }
                iCharAt += str.charAt(i11) - '0';
            }
        }
        return iCharAt;
    }

    private static long p(long j11, long j12) {
        long j13 = j11 + j12;
        return (((j12 ^ j11) > 0L ? 1 : ((j12 ^ j11) == 0L ? 0 : -1)) < 0) | ((j11 ^ j13) >= 0) ? j13 : ((j13 >>> 63) ^ 1) + Long.MAX_VALUE;
    }
}
