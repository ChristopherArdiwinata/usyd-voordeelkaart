package hg0;

import java.math.BigInteger;
import ti0.b;

/* JADX INFO: loaded from: classes6.dex */
public class i extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final b.a f35221d = new b.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final BigInteger f35222e = new BigInteger("8138e8a0fcf3a4e84a771d40fd305d7f4aa59306d7251de54d98af8fe95729a1f73d893fa424cd2edc8636a6c3285e022b0e3866a565ae8108eed8591cd4fe8d2ce86165a978d719ebf647f362d33fca29cd179fb42401cbaf3df0c614056f9c8f3cfd51e474afb6bc6974f78db8aba8e9e517fded658591ab7502bd41849462f", 16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BigInteger f35223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BigInteger f35224c;

    public i(boolean z11, BigInteger bigInteger, BigInteger bigInteger2) {
        this(z11, bigInteger, bigInteger2, false);
    }

    private static int c(int i11) {
        if (i11 >= 1536) {
            return 3;
        }
        if (i11 >= 1024) {
            return 4;
        }
        return i11 >= 512 ? 7 : 50;
    }

    private static boolean e(BigInteger bigInteger) {
        BigInteger bigInteger2 = f35222e;
        if (bigInteger.bitLength() < bigInteger2.bitLength()) {
            bigInteger2 = bigInteger;
            bigInteger = bigInteger2;
        }
        return !ti0.b.e(bigInteger, bigInteger2);
    }

    private static BigInteger f(BigInteger bigInteger, boolean z11) {
        if (!z11) {
            if ((bigInteger.intValue() & 1) == 0) {
                throw new IllegalArgumentException("RSA modulus is even");
            }
            if (ti0.h.c("org.bouncycastle.rsa.allow_unsafe_mod")) {
                return bigInteger;
            }
            if (ti0.h.a("org.bouncycastle.rsa.max_size", 16384) < bigInteger.bitLength()) {
                throw new IllegalArgumentException("RSA modulus out of range");
            }
            if (e(bigInteger)) {
                throw new IllegalArgumentException("RSA modulus has a small prime factor");
            }
            int iA = ti0.h.a("org.bouncycastle.rsa.max_mr_tests", c(bigInteger.bitLength() / 2));
            if (iA > 0 && !xg0.a.b(bigInteger, cg0.h.d(), iA).d()) {
                throw new IllegalArgumentException("RSA modulus is not composite");
            }
        }
        f35221d.a(bigInteger);
        return bigInteger;
    }

    public BigInteger b() {
        return this.f35224c;
    }

    public BigInteger d() {
        return this.f35223b;
    }

    public i(boolean z11, BigInteger bigInteger, BigInteger bigInteger2, boolean z12) {
        super(z11);
        if (!z11 && (bigInteger2.intValue() & 1) == 0) {
            throw new IllegalArgumentException("RSA publicExponent is even");
        }
        this.f35223b = f35221d.b(bigInteger) ? bigInteger : f(bigInteger, z12);
        this.f35224c = bigInteger2;
    }
}
