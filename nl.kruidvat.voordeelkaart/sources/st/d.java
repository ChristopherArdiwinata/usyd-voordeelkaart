package st;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: AesCmacParameters.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f69385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f69386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f69387c;

    /* JADX INFO: compiled from: AesCmacParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f69388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f69389b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f69390c;

        public d a() throws GeneralSecurityException {
            Integer num = this.f69388a;
            if (num == null) {
                throw new GeneralSecurityException("key size not set");
            }
            if (this.f69389b == null) {
                throw new GeneralSecurityException("tag size not set");
            }
            if (this.f69390c != null) {
                return new d(num.intValue(), this.f69389b.intValue(), this.f69390c);
            }
            throw new GeneralSecurityException("variant not set");
        }

        public b b(int i11) throws GeneralSecurityException {
            if (i11 != 16 && i11 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i11 * 8)));
            }
            this.f69388a = Integer.valueOf(i11);
            return this;
        }

        public b c(int i11) throws GeneralSecurityException {
            if (i11 >= 10 && 16 >= i11) {
                this.f69389b = Integer.valueOf(i11);
                return this;
            }
            throw new GeneralSecurityException("Invalid tag size for AesCmacParameters: " + i11);
        }

        public b d(c cVar) {
            this.f69390c = cVar;
            return this;
        }

        private b() {
            this.f69388a = null;
            this.f69389b = null;
            this.f69390c = c.f69394e;
        }
    }

    /* JADX INFO: compiled from: AesCmacParameters.java */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f69391b = new c("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f69392c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f69393d = new c("LEGACY");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f69394e = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f69395a;

        private c(String str) {
            this.f69395a = str;
        }

        public String toString() {
            return this.f69395a;
        }
    }

    public static b a() {
        return new b();
    }

    public int b() {
        return this.f69386b;
    }

    public int c() {
        return this.f69385a;
    }

    public int d() {
        c cVar = this.f69387c;
        if (cVar == c.f69394e) {
            return b();
        }
        if (cVar != c.f69391b && cVar != c.f69392c && cVar != c.f69393d) {
            throw new IllegalStateException("Unknown variant");
        }
        int iB = b();
        return iB + 5;
    }

    public c e() {
        return this.f69387c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return dVar.c() == c() && dVar.d() == d() && dVar.e() == e();
    }

    public boolean f() {
        return this.f69387c != c.f69394e;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f69385a), Integer.valueOf(this.f69386b), this.f69387c);
    }

    public String toString() {
        return "AES-CMAC Parameters (variant: " + this.f69387c + ", " + this.f69386b + "-byte tags, and " + this.f69385a + "-byte key)";
    }

    private d(int i11, int i12, c cVar) {
        this.f69385a = i11;
        this.f69386b = i12;
        this.f69387c = cVar;
    }
}
