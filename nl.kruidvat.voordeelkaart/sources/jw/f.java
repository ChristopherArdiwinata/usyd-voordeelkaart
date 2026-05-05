package jw;

import com.google.firebase.perf.config.RemoteConfigManager;

/* JADX INFO: compiled from: FirebasePerformanceModule_ProvidesRemoteConfigManagerFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements b30.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f42779a;

    public f(a aVar) {
        this.f42779a = aVar;
    }

    public static f a(a aVar) {
        return new f(aVar);
    }

    public static RemoteConfigManager c(a aVar) {
        return (RemoteConfigManager) b30.b.c(aVar.e());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RemoteConfigManager get() {
        return c(this.f42779a);
    }
}
