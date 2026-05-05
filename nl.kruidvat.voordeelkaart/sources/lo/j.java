package lo;

import java.math.BigInteger;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: FastIntegerMath.java */
/* JADX INFO: loaded from: classes.dex */
class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BigInteger f48722a = BigInteger.valueOf(5);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final BigInteger f48723b = BigInteger.valueOf(10000000000000000L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final BigInteger f48724c = BigInteger.valueOf(152587890625L);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final BigInteger[] f48725d = {BigInteger.ONE, BigInteger.TEN, BigInteger.valueOf(100), BigInteger.valueOf(1000), BigInteger.valueOf(10000), BigInteger.valueOf(100000), BigInteger.valueOf(1000000), BigInteger.valueOf(10000000), BigInteger.valueOf(100000000), BigInteger.valueOf(1000000000), BigInteger.valueOf(10000000000L), BigInteger.valueOf(100000000000L), BigInteger.valueOf(1000000000000L), BigInteger.valueOf(10000000000000L), BigInteger.valueOf(100000000000000L), BigInteger.valueOf(1000000000000000L)};

    /* JADX INFO: compiled from: FastIntegerMath.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f48726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f48727b;

        private b(long j11, long j12) {
            this.f48726a = j11;
            this.f48727b = j12;
        }
    }

    static BigInteger a(NavigableMap<Integer, BigInteger> navigableMap, int i11) {
        BigInteger[] bigIntegerArr = f48725d;
        if (i11 < bigIntegerArr.length) {
            return bigIntegerArr[i11];
        }
        if (navigableMap == null) {
            return f48722a.pow(i11).shiftLeft(i11);
        }
        Map.Entry<Integer, BigInteger> entryFloorEntry = navigableMap.floorEntry(Integer.valueOf(i11));
        Integer key = entryFloorEntry.getKey();
        return key.intValue() == i11 ? entryFloorEntry.getValue() : k.k(entryFloorEntry.getValue(), a(navigableMap, i11 - key.intValue()));
    }

    static BigInteger b(NavigableMap<Integer, BigInteger> navigableMap, int i11) {
        int i12 = i11 & (-16);
        Map.Entry<Integer, BigInteger> entryFloorEntry = navigableMap.floorEntry(Integer.valueOf(i12));
        int iIntValue = entryFloorEntry.getKey().intValue();
        BigInteger value = entryFloorEntry.getValue();
        if (iIntValue == i12) {
            return value;
        }
        int i13 = i12 - iIntValue;
        BigInteger bigIntegerB = navigableMap.get(Integer.valueOf(i13));
        if (bigIntegerB == null) {
            bigIntegerB = b(navigableMap, i13);
            navigableMap.put(Integer.valueOf(i13), bigIntegerB);
        }
        return k.k(value, bigIntegerB);
    }

    static NavigableMap<Integer, BigInteger> c() {
        TreeMap treeMap = new TreeMap();
        treeMap.put(0, BigInteger.ONE);
        treeMap.put(16, f48723b);
        return treeMap;
    }

    public static long d(long j11) {
        return ((j11 * 3402) >>> 10) + 1;
    }

    static NavigableMap<Integer, BigInteger> e(int i11, int i12) {
        TreeMap treeMap = new TreeMap();
        treeMap.put(0, BigInteger.valueOf(5L));
        treeMap.put(16, f48724c);
        f(treeMap, i11, i12);
        for (Map.Entry entry : treeMap.entrySet()) {
            entry.setValue(((BigInteger) entry.getValue()).shiftLeft(((Integer) entry.getKey()).intValue()));
        }
        return treeMap;
    }

    static void f(NavigableMap<Integer, BigInteger> navigableMap, int i11, int i12) {
        if (i12 - i11 <= 18) {
            return;
        }
        int iH = h(i11, i12);
        int i13 = i12 - iH;
        if (navigableMap.containsKey(Integer.valueOf(i13))) {
            return;
        }
        f(navigableMap, i11, iH);
        f(navigableMap, iH, i12);
        navigableMap.put(Integer.valueOf(i13), b(navigableMap, i13));
    }

    static b g(long j11, long j12) {
        long j13 = j11 & 4294967295L;
        long j14 = j11 >>> 32;
        long j15 = j12 & 4294967295L;
        long j16 = j12 >>> 32;
        long j17 = j14 * j16;
        long j18 = j16 * j13;
        long j19 = j13 * j15;
        long j21 = (j14 * j15) + (j19 >>> 32) + (j18 & 4294967295L);
        return new b(j17 + (j21 >>> 32) + (j18 >>> 32), (j21 << 32) | (4294967295L & j19));
    }

    static int h(int i11, int i12) {
        return i12 - ((((i12 - ((i11 + i12) >>> 1)) + 15) >> 4) << 4);
    }
}
