package ti0;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BigInteger f73827a = BigInteger.valueOf(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BigInteger f73828b = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BigInteger f73829c = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final BigInteger f73830d = BigInteger.valueOf(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final BigInteger f73831e = new BigInteger("8138e8a0fcf3a4e84a771d40fd305d7f4aa59306d7251de54d98af8fe95729a1f73d893fa424cd2edc8636a6c3285e022b0e3866a565ae8108eed8591cd4fe8d2ce86165a978d719ebf647f362d33fca29cd179fb42401cbaf3df0c614056f9c8f3cfd51e474afb6bc6974f78db8aba8e9e517fded658591ab7502bd41849462f", 16);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f73832f = BigInteger.valueOf(743).bitLength();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<BigInteger, Boolean> f73833a = new WeakHashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final BigInteger[] f73834b = new BigInteger[8];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f73835c = 0;

        public synchronized void a(BigInteger bigInteger) {
            this.f73833a.put(bigInteger, Boolean.TRUE);
            BigInteger[] bigIntegerArr = this.f73834b;
            int i11 = this.f73835c;
            bigIntegerArr[i11] = bigInteger;
            this.f73835c = (i11 + 1) % bigIntegerArr.length;
        }

        public synchronized boolean b(BigInteger bigInteger) {
            return this.f73833a.containsKey(bigInteger);
        }
    }

    private static byte[] a(int i11, SecureRandom secureRandom) throws IllegalArgumentException {
        if (i11 < 1) {
            throw new IllegalArgumentException("bitLength must be at least 1");
        }
        int i12 = (i11 + 7) / 8;
        byte[] bArr = new byte[i12];
        secureRandom.nextBytes(bArr);
        bArr[0] = (byte) (bArr[0] & ((byte) (255 >>> ((i12 * 8) - i11))));
        return bArr;
    }

    public static BigInteger b(int i11, SecureRandom secureRandom) {
        return new BigInteger(1, a(i11, secureRandom));
    }

    public static BigInteger c(BigInteger bigInteger, BigInteger bigInteger2, SecureRandom secureRandom) {
        BigInteger bigIntegerB;
        int iCompareTo = bigInteger.compareTo(bigInteger2);
        if (iCompareTo >= 0) {
            if (iCompareTo <= 0) {
                return bigInteger;
            }
            throw new IllegalArgumentException("'min' may not be greater than 'max'");
        }
        if (bigInteger.bitLength() > bigInteger2.bitLength() / 2) {
            bigIntegerB = c(f73827a, bigInteger2.subtract(bigInteger), secureRandom);
        } else {
            for (int i11 = 0; i11 < 1000; i11++) {
                BigInteger bigIntegerB2 = b(bigInteger2.bitLength(), secureRandom);
                if (bigIntegerB2.compareTo(bigInteger) >= 0 && bigIntegerB2.compareTo(bigInteger2) <= 0) {
                    return bigIntegerB2;
                }
            }
            bigIntegerB = b(bigInteger2.subtract(bigInteger).bitLength() - 1, secureRandom);
        }
        return bigIntegerB.add(bigInteger);
    }

    public static BigInteger d(BigInteger bigInteger, BigInteger bigInteger2) {
        if (!bigInteger.testBit(0)) {
            throw new IllegalArgumentException("'M' must be odd");
        }
        if (bigInteger.signum() != 1) {
            throw new ArithmeticException("BigInteger: modulus not positive");
        }
        if (bigInteger2.signum() < 0 || bigInteger2.bitLength() > bigInteger.bitLength()) {
            bigInteger2 = bigInteger2.mod(bigInteger);
        }
        int iBitLength = bigInteger.bitLength();
        int[] iArrB = yg0.c.b(iBitLength, bigInteger);
        int[] iArrB2 = yg0.c.b(iBitLength, bigInteger2);
        int length = iArrB.length;
        int[] iArrA = yg0.c.a(length);
        if (yg0.b.l(iArrB, iArrB2, iArrA) != 0) {
            return yg0.c.d(length, iArrA);
        }
        throw new ArithmeticException("BigInteger not invertible.");
    }

    public static boolean e(BigInteger bigInteger, BigInteger bigInteger2) {
        if (!bigInteger.testBit(0)) {
            throw new IllegalArgumentException("'M' must be odd");
        }
        if (bigInteger.signum() != 1) {
            throw new ArithmeticException("BigInteger: modulus not positive");
        }
        if (bigInteger2.signum() < 0 || bigInteger2.bitLength() > bigInteger.bitLength()) {
            bigInteger2 = bigInteger2.mod(bigInteger);
        }
        if (bigInteger2.equals(f73828b)) {
            return true;
        }
        int iBitLength = bigInteger.bitLength();
        return yg0.b.m(yg0.c.b(iBitLength, bigInteger), yg0.c.b(iBitLength, bigInteger2));
    }
}
