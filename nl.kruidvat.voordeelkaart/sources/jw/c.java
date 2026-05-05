package jw;

/* JADX INFO: compiled from: FirebasePerformanceModule_ProvidesFirebaseAppFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements b30.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f42776a;

    public c(a aVar) {
        this.f42776a = aVar;
    }

    public static c a(a aVar) {
        return new c(aVar);
    }

    public static com.google.firebase.f c(a aVar) {
        return (com.google.firebase.f) b30.b.c(aVar.b());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.google.firebase.f get() {
        return c(this.f42776a);
    }
}
