package kt;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: AesEaxParameters.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends kt.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f45543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f45544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f45545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f45546d;

    /* JADX INFO: compiled from: AesEaxParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f45547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f45548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f45549c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f45550d;

        public i a() throws GeneralSecurityException {
            Integer num = this.f45547a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f45548b == null) {
                throw new GeneralSecurityException("IV size is not set");
            }
            if (this.f45550d == null) {
                throw new GeneralSecurityException("Variant is not set");
            }
            if (this.f45549c != null) {
                return new i(num.intValue(), this.f45548b.intValue(), this.f45549c.intValue(), this.f45550d);
            }
            throw new GeneralSecurityException("Tag size is not set");
        }

        public b b(int i11) throws GeneralSecurityException {
            if (i11 != 12 && i11 != 16) {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(i11)));
            }
            this.f45548b = Integer.valueOf(i11);
            return this;
        }

        public b c(int i11) throws GeneralSecurityException {
            if (i11 != 16 && i11 != 24 && i11 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i11)));
            }
            this.f45547a = Integer.valueOf(i11);
            return this;
        }

        public b d(int i11) throws GeneralSecurityException {
            if (i11 < 0 || i11 > 16) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; value must be at most 16 bytes", Integer.valueOf(i11)));
            }
            this.f45549c = Integer.valueOf(i11);
            return this;
        }

        public b e(c cVar) {
            this.f45550d = cVar;
            return this;
        }

        private b() {
            this.f45547a = null;
            this.f45548b = null;
            this.f45549c = null;
            this.f45550d = c.f45553d;
        }
    }

    /* JADX INFO: compiled from: AesEaxParameters.java */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f45551b = new c("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f45552c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f45553d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f45554a;

        private c(String str) {
            this.f45554a = str;
        }

        public String toString() {
            return this.f45554a;
        }
    }

    public static b a() {
        return new b();
    }

    public int b() {
        return this.f45544b;
    }

    public int c() {
        return this.f45543a;
    }

    public int d() {
        return this.f45545c;
    }

    public c e() {
        return this.f45546d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return iVar.c() == c() && iVar.b() == b() && iVar.d() == d() && iVar.e() == e();
    }

    public boolean f() {
        return this.f45546d != c.f45553d;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f45543a), Integer.valueOf(this.f45544b), Integer.valueOf(this.f45545c), this.f45546d);
    }

    public String toString() {
        return "AesEax Parameters (variant: " + this.f45546d + ", " + this.f45544b + "-byte IV, " + this.f45545c + "-byte tag, and " + this.f45543a + "-byte key)";
    }

    private i(int i11, int i12, int i13, c cVar) {
        this.f45543a = i11;
        this.f45544b = i12;
        this.f45545c = i13;
        this.f45546d = cVar;
    }
}
