package pp;

import pp.c;

/* JADX INFO: compiled from: SendRequest.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class o {

    /* JADX INFO: compiled from: SendRequest.java */
    public static abstract class a {
        public abstract o a();

        abstract a b(np.c cVar);

        abstract a c(np.d<?> dVar);

        abstract a d(np.h<?, byte[]> hVar);

        public abstract a e(p pVar);

        public abstract a f(String str);
    }

    o() {
    }

    public static a a() {
        return new c.b();
    }

    public abstract np.c b();

    abstract np.d<?> c();

    public byte[] d() {
        return e().apply(c().c());
    }

    abstract np.h<?, byte[]> e();

    public abstract p f();

    public abstract String g();
}
