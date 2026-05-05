package pp;

import android.util.Base64;
import pp.d;

/* JADX INFO: compiled from: TransportContext.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p {

    /* JADX INFO: compiled from: TransportContext.java */
    public static abstract class a {
        public abstract p a();

        public abstract a b(String str);

        public abstract a c(byte[] bArr);

        public abstract a d(np.f fVar);
    }

    public static a a() {
        return new d.b().d(np.f.DEFAULT);
    }

    public abstract String b();

    public abstract byte[] c();

    public abstract np.f d();

    public boolean e() {
        return c() != null;
    }

    public p f(np.f fVar) {
        return a().b(b()).d(fVar).c(c()).a();
    }

    public final String toString() {
        return String.format("TransportContext(%s, %s, %s)", b(), d(), c() == null ? "" : Base64.encodeToString(c(), 2));
    }
}
