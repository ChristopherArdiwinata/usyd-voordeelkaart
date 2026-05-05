package cx;

import c30.h0;
import i30.b;

/* JADX INFO: compiled from: FirestoreGrpc.java */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile h0<z, a0> f22855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile h0<o, p> f22856b;

    /* JADX INFO: compiled from: FirestoreGrpc.java */
    class a implements b.a<b> {
        a() {
        }

        @Override // i30.b.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(c30.b bVar, io.grpc.b bVar2) {
            return new b(bVar, bVar2, null);
        }
    }

    /* JADX INFO: compiled from: FirestoreGrpc.java */
    public static final class b extends i30.a<b> {
        /* synthetic */ b(c30.b bVar, io.grpc.b bVar2, a aVar) {
            this(bVar, bVar2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // i30.b
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public b a(c30.b bVar, io.grpc.b bVar2) {
            return new b(bVar, bVar2);
        }

        private b(c30.b bVar, io.grpc.b bVar2) {
            super(bVar, bVar2);
        }
    }

    private m() {
    }

    public static h0<o, p> a() {
        h0<o, p> h0VarA;
        h0<o, p> h0Var = f22856b;
        if (h0Var != null) {
            return h0Var;
        }
        synchronized (m.class) {
            try {
                h0VarA = f22856b;
                if (h0VarA == null) {
                    h0VarA = h0.g().f(h0.d.BIDI_STREAMING).b(h0.b("google.firestore.v1.Firestore", "Listen")).e(true).c(h30.b.b(o.e0())).d(h30.b.b(p.Y())).a();
                    f22856b = h0VarA;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return h0VarA;
    }

    public static h0<z, a0> b() {
        h0<z, a0> h0VarA;
        h0<z, a0> h0Var = f22855a;
        if (h0Var != null) {
            return h0Var;
        }
        synchronized (m.class) {
            try {
                h0VarA = f22855a;
                if (h0VarA == null) {
                    h0VarA = h0.g().f(h0.d.BIDI_STREAMING).b(h0.b("google.firestore.v1.Firestore", "Write")).e(true).c(h30.b.b(z.f0())).d(h30.b.b(a0.Z())).a();
                    f22855a = h0VarA;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return h0VarA;
    }

    public static b c(c30.b bVar) {
        return (b) i30.a.e(new a(), bVar);
    }
}
