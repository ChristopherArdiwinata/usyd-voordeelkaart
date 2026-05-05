package jw;

import androidx.annotation.NonNull;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import np.j;

/* JADX INFO: compiled from: FirebasePerformanceModule.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.f f42771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zv.e f42772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final yv.b<com.google.firebase.remoteconfig.c> f42773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final yv.b<j> f42774d;

    public a(@NonNull com.google.firebase.f fVar, @NonNull zv.e eVar, @NonNull yv.b<com.google.firebase.remoteconfig.c> bVar, @NonNull yv.b<j> bVar2) {
        this.f42771a = fVar;
        this.f42772b = eVar;
        this.f42773c = bVar;
        this.f42774d = bVar2;
    }

    com.google.firebase.perf.config.a a() {
        return com.google.firebase.perf.config.a.g();
    }

    com.google.firebase.f b() {
        return this.f42771a;
    }

    zv.e c() {
        return this.f42772b;
    }

    yv.b<com.google.firebase.remoteconfig.c> d() {
        return this.f42773c;
    }

    RemoteConfigManager e() {
        return RemoteConfigManager.getInstance();
    }

    SessionManager f() {
        return SessionManager.getInstance();
    }

    yv.b<j> g() {
        return this.f42774d;
    }
}
