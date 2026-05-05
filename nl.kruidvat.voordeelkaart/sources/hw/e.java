package hw;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.session.SessionManager;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Inject;
import javax.inject.Singleton;
import np.j;
import pw.k;

/* JADX INFO: compiled from: FirebasePerformance.java */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
public class e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final kw.a f35705i = kw.a.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, String> f35706a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.perf.config.a f35707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.perf.util.f f35708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f35709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.firebase.f f35710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final yv.b<com.google.firebase.remoteconfig.c> f35711f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final zv.e f35712g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final yv.b<j> f35713h;

    @Inject
    e(com.google.firebase.f fVar, yv.b<com.google.firebase.remoteconfig.c> bVar, zv.e eVar, yv.b<j> bVar2, RemoteConfigManager remoteConfigManager, com.google.firebase.perf.config.a aVar, SessionManager sessionManager) {
        this.f35709d = null;
        this.f35710e = fVar;
        this.f35711f = bVar;
        this.f35712g = eVar;
        this.f35713h = bVar2;
        if (fVar == null) {
            this.f35709d = Boolean.FALSE;
            this.f35707b = aVar;
            this.f35708c = new com.google.firebase.perf.util.f(new Bundle());
            return;
        }
        k.k().r(fVar, eVar, bVar2);
        Context contextK = fVar.k();
        com.google.firebase.perf.util.f fVarA = a(contextK);
        this.f35708c = fVarA;
        remoteConfigManager.setFirebaseRemoteConfigProvider(bVar);
        this.f35707b = aVar;
        aVar.Q(fVarA);
        aVar.O(contextK);
        sessionManager.setApplicationContext(contextK);
        this.f35709d = aVar.j();
        kw.a aVar2 = f35705i;
        if (aVar2.h() && d()) {
            aVar2.f(String.format("Firebase Performance Monitoring is successfully initialized! In a minute, visit the Firebase console to view your data: %s", kw.b.b(fVar.n().e(), contextK.getPackageName())));
        }
    }

    private static com.google.firebase.perf.util.f a(Context context) {
        Bundle bundle;
        try {
            bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException | NullPointerException e11) {
            Log.d("isEnabled", "No perf enable meta data found " + e11.getMessage());
            bundle = null;
        }
        return bundle != null ? new com.google.firebase.perf.util.f(bundle) : new com.google.firebase.perf.util.f();
    }

    @NonNull
    public static e c() {
        return (e) com.google.firebase.f.l().j(e.class);
    }

    @NonNull
    public static Trace g(@NonNull String str) {
        Trace traceF = Trace.f(str);
        traceF.start();
        return traceF;
    }

    @NonNull
    public Map<String, String> b() {
        return new HashMap(this.f35706a);
    }

    public boolean d() {
        Boolean bool = this.f35709d;
        return bool != null ? bool.booleanValue() : com.google.firebase.f.l().t();
    }

    public synchronized void e(Boolean bool) {
        try {
            com.google.firebase.f.l();
            if (this.f35707b.i().booleanValue()) {
                f35705i.f("Firebase Performance is permanently disabled");
                return;
            }
            this.f35707b.P(bool);
            if (bool != null) {
                this.f35709d = bool;
            } else {
                this.f35709d = this.f35707b.j();
            }
            if (Boolean.TRUE.equals(this.f35709d)) {
                f35705i.f("Firebase Performance is Enabled");
            } else if (Boolean.FALSE.equals(this.f35709d)) {
                f35705i.f("Firebase Performance is Disabled");
            }
        } catch (IllegalStateException unused) {
        }
    }

    public void f(boolean z11) {
        e(Boolean.valueOf(z11));
    }
}
