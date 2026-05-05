package jw;

/* JADX INFO: compiled from: FirebasePerformanceModule_ProvidesRemoteConfigComponentFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements b30.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f42778a;

    public e(a aVar) {
        this.f42778a = aVar;
    }

    public static e a(a aVar) {
        return new e(aVar);
    }

    public static yv.b<com.google.firebase.remoteconfig.c> c(a aVar) {
        return (yv.b) b30.b.c(aVar.d());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public yv.b<com.google.firebase.remoteconfig.c> get() {
        return c(this.f42778a);
    }
}
