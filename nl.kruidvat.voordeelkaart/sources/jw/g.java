package jw;

import com.google.firebase.perf.session.SessionManager;

/* JADX INFO: compiled from: FirebasePerformanceModule_ProvidesSessionManagerFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements b30.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f42780a;

    public g(a aVar) {
        this.f42780a = aVar;
    }

    public static g a(a aVar) {
        return new g(aVar);
    }

    public static SessionManager c(a aVar) {
        return (SessionManager) b30.b.c(aVar.f());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SessionManager get() {
        return c(this.f42780a);
    }
}
