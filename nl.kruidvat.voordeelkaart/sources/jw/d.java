package jw;

/* JADX INFO: compiled from: FirebasePerformanceModule_ProvidesFirebaseInstallationsFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements b30.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f42777a;

    public d(a aVar) {
        this.f42777a = aVar;
    }

    public static d a(a aVar) {
        return new d(aVar);
    }

    public static zv.e c(a aVar) {
        return (zv.e) b30.b.c(aVar.c());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public zv.e get() {
        return c(this.f42777a);
    }
}
