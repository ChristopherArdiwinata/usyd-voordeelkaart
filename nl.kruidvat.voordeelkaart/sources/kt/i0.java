package kt;

import java.util.Objects;

/* JADX INFO: compiled from: XChaCha20Poly1305Parameters.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f45555a;

    /* JADX INFO: compiled from: XChaCha20Poly1305Parameters.java */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f45556b = new a("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f45557c = new a("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f45558d = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f45559a;

        private a(String str) {
            this.f45559a = str;
        }

        public String toString() {
            return this.f45559a;
        }
    }

    private i0(a aVar) {
        this.f45555a = aVar;
    }

    public static i0 a(a aVar) {
        return new i0(aVar);
    }

    public a b() {
        return this.f45555a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof i0) && ((i0) obj).b() == b();
    }

    public int hashCode() {
        return Objects.hashCode(this.f45555a);
    }

    public String toString() {
        return "XChaCha20Poly1305 Parameters (variant: " + this.f45555a + ")";
    }
}
