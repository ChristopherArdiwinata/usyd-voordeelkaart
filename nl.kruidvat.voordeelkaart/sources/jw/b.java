package jw;

/* JADX INFO: compiled from: FirebasePerformanceModule_ProvidesConfigResolverFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements b30.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f42775a;

    public b(a aVar) {
        this.f42775a = aVar;
    }

    public static b a(a aVar) {
        return new b(aVar);
    }

    public static com.google.firebase.perf.config.a c(a aVar) {
        return (com.google.firebase.perf.config.a) b30.b.c(aVar.a());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.google.firebase.perf.config.a get() {
        return c(this.f42775a);
    }
}
