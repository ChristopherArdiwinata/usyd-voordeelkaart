package xg0;

import java.math.BigInteger;
import java.security.SecureRandom;
import ti0.b;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final BigInteger f87415a = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final BigInteger f87416b = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BigInteger f87417c = BigInteger.valueOf(3);

    /* JADX INFO: renamed from: xg0.a$a, reason: collision with other inner class name */
    public static class C1291a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f87418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private BigInteger f87419b;

        private C1291a(boolean z11, BigInteger bigInteger) {
            this.f87418a = z11;
            this.f87419b = bigInteger;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static C1291a e() {
            return new C1291a(false, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static C1291a f() {
            return new C1291a(true, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static C1291a g(BigInteger bigInteger) {
            return new C1291a(true, bigInteger);
        }

        public boolean d() {
            return this.f87418a;
        }
    }

    private static void a(BigInteger bigInteger, String str) {
        if (bigInteger == null || bigInteger.signum() < 1 || bigInteger.bitLength() < 2) {
            throw new IllegalArgumentException("'" + str + "' must be non-null and >= 2");
        }
    }

    public static C1291a b(BigInteger bigInteger, SecureRandom secureRandom, int i11) {
        boolean z11;
        BigInteger bigIntegerModPow;
        a(bigInteger, "candidate");
        if (secureRandom == null) {
            throw new IllegalArgumentException("'random' cannot be null");
        }
        if (i11 < 1) {
            throw new IllegalArgumentException("'iterations' must be > 0");
        }
        if (bigInteger.bitLength() == 2) {
            return C1291a.e();
        }
        if (!bigInteger.testBit(0)) {
            return C1291a.g(f87416b);
        }
        BigInteger bigIntegerSubtract = bigInteger.subtract(f87415a);
        BigInteger bigIntegerSubtract2 = bigInteger.subtract(f87416b);
        int lowestSetBit = bigIntegerSubtract.getLowestSetBit();
        BigInteger bigIntegerShiftRight = bigIntegerSubtract.shiftRight(lowestSetBit);
        for (int i12 = 0; i12 < i11; i12++) {
            BigInteger bigIntegerC = b.c(f87416b, bigIntegerSubtract2, secureRandom);
            BigInteger bigIntegerGcd = bigIntegerC.gcd(bigInteger);
            BigInteger bigInteger2 = f87415a;
            if (bigIntegerGcd.compareTo(bigInteger2) > 0) {
                return C1291a.g(bigIntegerGcd);
            }
            BigInteger bigIntegerModPow2 = bigIntegerC.modPow(bigIntegerShiftRight, bigInteger);
            if (!bigIntegerModPow2.equals(bigInteger2) && !bigIntegerModPow2.equals(bigIntegerSubtract)) {
                int i13 = 1;
                while (true) {
                    if (i13 >= lowestSetBit) {
                        z11 = false;
                        bigIntegerModPow = bigIntegerModPow2;
                        break;
                    }
                    bigIntegerModPow = bigIntegerModPow2.modPow(f87416b, bigInteger);
                    if (bigIntegerModPow.equals(bigIntegerSubtract)) {
                        z11 = true;
                        break;
                    }
                    if (bigIntegerModPow.equals(f87415a)) {
                        z11 = false;
                        break;
                    }
                    i13++;
                    bigIntegerModPow2 = bigIntegerModPow;
                }
                if (!z11) {
                    BigInteger bigInteger3 = f87415a;
                    if (!bigIntegerModPow.equals(bigInteger3)) {
                        bigIntegerModPow2 = bigIntegerModPow.modPow(f87416b, bigInteger);
                        if (bigIntegerModPow2.equals(bigInteger3)) {
                            bigIntegerModPow2 = bigIntegerModPow;
                        }
                    }
                    BigInteger bigIntegerGcd2 = bigIntegerModPow2.subtract(bigInteger3).gcd(bigInteger);
                    return bigIntegerGcd2.compareTo(bigInteger3) > 0 ? C1291a.g(bigIntegerGcd2) : C1291a.f();
                }
            }
        }
        return C1291a.e();
    }
}
