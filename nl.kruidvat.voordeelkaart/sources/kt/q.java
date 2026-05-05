package kt;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: AesGcmParameters.java */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends kt.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f45580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f45581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f45582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f45583d;

    /* JADX INFO: compiled from: AesGcmParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f45584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f45585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f45586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f45587d;

        public q a() throws GeneralSecurityException {
            Integer num = this.f45584a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f45587d == null) {
                throw new GeneralSecurityException("Variant is not set");
            }
            if (this.f45585b == null) {
                throw new GeneralSecurityException("IV size is not set");
            }
            if (this.f45586c != null) {
                return new q(num.intValue(), this.f45585b.intValue(), this.f45586c.intValue(), this.f45587d);
            }
            throw new GeneralSecurityException("Tag size is not set");
        }

        public b b(int i11) throws GeneralSecurityException {
            if (i11 <= 0) {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be positive", Integer.valueOf(i11)));
            }
            this.f45585b = Integer.valueOf(i11);
            return this;
        }

        public b c(int i11) throws GeneralSecurityException {
            if (i11 != 16 && i11 != 24 && i11 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i11)));
            }
            this.f45584a = Integer.valueOf(i11);
            return this;
        }

        public b d(int i11) throws GeneralSecurityException {
            if (i11 != 12 && i11 != 13 && i11 != 14 && i11 != 15 && i11 != 16) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; value must be one of the following: 12, 13, 14, 15 or 16 bytes", Integer.valueOf(i11)));
            }
            this.f45586c = Integer.valueOf(i11);
            return this;
        }

        public b e(c cVar) {
            this.f45587d = cVar;
            return this;
        }

        private b() {
            this.f45584a = null;
            this.f45585b = null;
            this.f45586c = null;
            this.f45587d = c.f45590d;
        }
    }

    /* JADX INFO: compiled from: AesGcmParameters.java */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f45588b = new c("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f45589c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f45590d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f45591a;

        private c(String str) {
            this.f45591a = str;
        }

        public String toString() {
            return this.f45591a;
        }
    }

    public static b a() {
        return new b();
    }

    public int b() {
        return this.f45581b;
    }

    public int c() {
        return this.f45580a;
    }

    public int d() {
        return this.f45582c;
    }

    public c e() {
        return this.f45583d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return qVar.c() == c() && qVar.b() == b() && qVar.d() == d() && qVar.e() == e();
    }

    public boolean f() {
        return this.f45583d != c.f45590d;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f45580a), Integer.valueOf(this.f45581b), Integer.valueOf(this.f45582c), this.f45583d);
    }

    public String toString() {
        return "AesGcm Parameters (variant: " + this.f45583d + ", " + this.f45581b + "-byte IV, " + this.f45582c + "-byte tag, and " + this.f45580a + "-byte key)";
    }

    private q(int i11, int i12, int i13, c cVar) {
        this.f45580a = i11;
        this.f45581b = i12;
        this.f45582c = i13;
        this.f45583d = cVar;
    }
}
