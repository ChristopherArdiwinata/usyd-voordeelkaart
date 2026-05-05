package kt;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: AesGcmSivParameters.java */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends kt.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f45606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f45607b;

    /* JADX INFO: compiled from: AesGcmSivParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f45608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c f45609b;

        public v a() throws GeneralSecurityException {
            Integer num = this.f45608a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f45609b != null) {
                return new v(num.intValue(), this.f45609b);
            }
            throw new GeneralSecurityException("Variant is not set");
        }

        public b b(int i11) throws GeneralSecurityException {
            if (i11 != 16 && i11 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(i11)));
            }
            this.f45608a = Integer.valueOf(i11);
            return this;
        }

        public b c(c cVar) {
            this.f45609b = cVar;
            return this;
        }

        private b() {
            this.f45608a = null;
            this.f45609b = c.f45612d;
        }
    }

    /* JADX INFO: compiled from: AesGcmSivParameters.java */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f45610b = new c("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f45611c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f45612d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f45613a;

        private c(String str) {
            this.f45613a = str;
        }

        public String toString() {
            return this.f45613a;
        }
    }

    public static b a() {
        return new b();
    }

    public int b() {
        return this.f45606a;
    }

    public c c() {
        return this.f45607b;
    }

    public boolean d() {
        return this.f45607b != c.f45612d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return vVar.b() == b() && vVar.c() == c();
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f45606a), this.f45607b);
    }

    public String toString() {
        return "AesGcmSiv Parameters (variant: " + this.f45607b + ", " + this.f45606a + "-byte key)";
    }

    private v(int i11, c cVar) {
        this.f45606a = i11;
        this.f45607b = cVar;
    }
}
