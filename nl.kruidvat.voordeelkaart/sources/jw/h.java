package jw;

import np.j;

/* JADX INFO: compiled from: FirebasePerformanceModule_ProvidesTransportFactoryProviderFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements b30.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f42781a;

    public h(a aVar) {
        this.f42781a = aVar;
    }

    public static h a(a aVar) {
        return new h(aVar);
    }

    public static yv.b<j> c(a aVar) {
        return (yv.b) b30.b.c(aVar.g());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public yv.b<j> get() {
        return c(this.f42781a);
    }
}
