package st;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: HmacParameters.java */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f69414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f69415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f69416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f69417d;

    /* JADX INFO: compiled from: HmacParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f69418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f69419b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f69420c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d f69421d;

        private static void f(int i11, c cVar) throws GeneralSecurityException {
            if (i11 < 10) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i11)));
            }
            if (cVar == c.f69422b) {
                if (i11 > 20) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", Integer.valueOf(i11)));
                }
                return;
            }
            if (cVar == c.f69423c) {
                if (i11 > 28) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", Integer.valueOf(i11)));
                }
                return;
            }
            if (cVar == c.f69424d) {
                if (i11 > 32) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", Integer.valueOf(i11)));
                }
            } else if (cVar == c.f69425e) {
                if (i11 > 48) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", Integer.valueOf(i11)));
                }
            } else {
                if (cVar != c.f69426f) {
                    throw new GeneralSecurityException("unknown hash type; must be SHA256, SHA384 or SHA512");
                }
                if (i11 > 64) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", Integer.valueOf(i11)));
                }
            }
        }

        public l a() throws GeneralSecurityException {
            Integer num = this.f69418a;
            if (num == null) {
                throw new GeneralSecurityException("key size is not set");
            }
            if (this.f69419b == null) {
                throw new GeneralSecurityException("tag size is not set");
            }
            if (this.f69420c == null) {
                throw new GeneralSecurityException("hash type is not set");
            }
            if (this.f69421d == null) {
                throw new GeneralSecurityException("variant is not set");
            }
            if (num.intValue() < 16) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", this.f69418a));
            }
            f(this.f69419b.intValue(), this.f69420c);
            return new l(this.f69418a.intValue(), this.f69419b.intValue(), this.f69421d, this.f69420c);
        }

        public b b(c cVar) {
            this.f69420c = cVar;
            return this;
        }

        public b c(int i11) throws GeneralSecurityException {
            this.f69418a = Integer.valueOf(i11);
            return this;
        }

        public b d(int i11) throws GeneralSecurityException {
            this.f69419b = Integer.valueOf(i11);
            return this;
        }

        public b e(d dVar) {
            this.f69421d = dVar;
            return this;
        }

        private b() {
            this.f69418a = null;
            this.f69419b = null;
            this.f69420c = null;
            this.f69421d = d.f69431e;
        }
    }

    /* JADX INFO: compiled from: HmacParameters.java */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f69422b = new c("SHA1");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f69423c = new c("SHA224");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f69424d = new c("SHA256");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f69425e = new c("SHA384");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f69426f = new c("SHA512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f69427a;

        private c(String str) {
            this.f69427a = str;
        }

        public String toString() {
            return this.f69427a;
        }
    }

    /* JADX INFO: compiled from: HmacParameters.java */
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f69428b = new d("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f69429c = new d("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f69430d = new d("LEGACY");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final d f69431e = new d("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f69432a;

        private d(String str) {
            this.f69432a = str;
        }

        public String toString() {
            return this.f69432a;
        }
    }

    public static b a() {
        return new b();
    }

    public int b() {
        return this.f69415b;
    }

    public c c() {
        return this.f69417d;
    }

    public int d() {
        return this.f69414a;
    }

    public int e() {
        d dVar = this.f69416c;
        if (dVar == d.f69431e) {
            return b();
        }
        if (dVar != d.f69428b && dVar != d.f69429c && dVar != d.f69430d) {
            throw new IllegalStateException("Unknown variant");
        }
        int iB = b();
        return iB + 5;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return lVar.d() == d() && lVar.e() == e() && lVar.f() == f() && lVar.c() == c();
    }

    public d f() {
        return this.f69416c;
    }

    public boolean g() {
        return this.f69416c != d.f69431e;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f69414a), Integer.valueOf(this.f69415b), this.f69416c, this.f69417d);
    }

    public String toString() {
        return "HMAC Parameters (variant: " + this.f69416c + ", hashType: " + this.f69417d + ", " + this.f69415b + "-byte tags, and " + this.f69414a + "-byte key)";
    }

    private l(int i11, int i12, d dVar, c cVar) {
        this.f69414a = i11;
        this.f69415b = i12;
        this.f69416c = dVar;
        this.f69417d = cVar;
    }
}
