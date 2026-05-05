package co;

import co.b;

/* JADX INFO: compiled from: NoTransition.java */
/* JADX INFO: loaded from: classes3.dex */
public class a<R> implements b<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final a<?> f13132a = new a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c<?> f13133b = new C0208a();

    /* JADX INFO: renamed from: co.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NoTransition.java */
    public static class C0208a<R> implements c<R> {
        @Override // co.c
        public b<R> a(jn.a aVar, boolean z11) {
            return a.f13132a;
        }
    }

    public static <R> c<R> b() {
        return (c<R>) f13133b;
    }

    @Override // co.b
    public boolean a(Object obj, b.a aVar) {
        return false;
    }
}
