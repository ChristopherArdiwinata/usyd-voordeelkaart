package su;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: CrashlyticsCore.java */
/* JADX INFO: loaded from: classes4.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f69588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.f f69589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f69590c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private y f69593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private y f69594g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f69595h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p f69596i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final i0 f69597j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final yu.g f69598k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ru.b f69599l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final qu.a f69600m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final m f69601n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final pu.a f69602o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final pu.k f69603p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final tu.i f69604q;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f69592e = System.currentTimeMillis();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n0 f69591d = new n0();

    public x(com.google.firebase.f fVar, i0 i0Var, pu.a aVar, d0 d0Var, ru.b bVar, qu.a aVar2, yu.g gVar, m mVar, pu.k kVar, tu.i iVar) {
        this.f69589b = fVar;
        this.f69590c = d0Var;
        this.f69588a = fVar.k();
        this.f69597j = i0Var;
        this.f69602o = aVar;
        this.f69599l = bVar;
        this.f69600m = aVar2;
        this.f69598k = gVar;
        this.f69601n = mVar;
        this.f69603p = kVar;
        this.f69604q = iVar;
    }

    private void g() {
        try {
            this.f69595h = Boolean.TRUE.equals((Boolean) this.f69604q.common.c().submit(new Callable() { // from class: su.s
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(this.f69576a.f69596i.r());
                }
            }).get(3L, TimeUnit.SECONDS));
        } catch (Exception unused) {
            this.f69595h = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(av.j jVar) {
        tu.i.c();
        q();
        try {
            try {
                this.f69599l.a(new ru.a() { // from class: su.v
                    @Override // ru.a
                    public final void a(String str) {
                        this.f69584a.n(str);
                    }
                });
                this.f69596i.Q();
                if (!jVar.b().f9269b.f9276a) {
                    pu.g.f().b("Collection of crash reports disabled in Crashlytics settings.");
                    throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
                }
                if (!this.f69596i.y(jVar)) {
                    pu.g.f().k("Previous sessions could not be finalized.");
                }
                this.f69596i.S(jVar.a());
                p();
            } catch (Exception e11) {
                pu.g.f().e("Crashlytics encountered a problem during asynchronous initialization.", e11);
                p();
            }
        } catch (Throwable th2) {
            p();
            throw th2;
        }
    }

    private void k(final av.j jVar) {
        Future<?> futureSubmit = this.f69604q.common.c().submit(new Runnable() { // from class: su.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f69581a.i(jVar);
            }
        });
        pu.g.f().b("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            futureSubmit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e11) {
            pu.g.f().e("Crashlytics was interrupted during initialization.", e11);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e12) {
            pu.g.f().e("Crashlytics encountered a problem during initialization.", e12);
        } catch (TimeoutException e13) {
            pu.g.f().e("Crashlytics timed out during initialization.", e13);
        }
    }

    public static String l() {
        return "20.0.4";
    }

    static boolean m(String str, boolean z11) {
        if (!z11) {
            pu.g.f().i("Configured not to require a build ID.");
            return true;
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".     |  | ");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".   \\ |  | /");
        Log.e("FirebaseCrashlytics", ".    \\    /");
        Log.e("FirebaseCrashlytics", ".     \\  /");
        Log.e("FirebaseCrashlytics", ".      \\/");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".      /\\");
        Log.e("FirebaseCrashlytics", ".     /  \\");
        Log.e("FirebaseCrashlytics", ".    /    \\");
        Log.e("FirebaseCrashlytics", ".   / |  | \\");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".");
        return false;
    }

    boolean h() {
        return this.f69593f.c();
    }

    public sr.j<Void> j(final av.j jVar) {
        return this.f69604q.common.d(new Runnable() { // from class: su.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f69564a.i(jVar);
            }
        });
    }

    public void n(final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis() - this.f69592e;
        this.f69604q.common.d(new Runnable() { // from class: su.t
            @Override // java.lang.Runnable
            public final void run() {
                x xVar = this.f69577a;
                xVar.f69604q.diskWrite.d(new Runnable() { // from class: su.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        xVar.f69596i.W(j, str);
                    }
                });
            }
        });
    }

    public void o(@NonNull final Throwable th2, @NonNull final Map<String, String> map) {
        this.f69604q.common.d(new Runnable() { // from class: su.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f69566a.f69596i.V(Thread.currentThread(), th2, map);
            }
        });
    }

    void p() {
        tu.i.c();
        try {
            if (this.f69593f.d()) {
                return;
            }
            pu.g.f().k("Initialization marker file was not properly removed.");
        } catch (Exception e11) {
            pu.g.f().e("Problem encountered deleting Crashlytics initialization marker.", e11);
        }
    }

    void q() {
        tu.i.c();
        this.f69593f.a();
        pu.g.f().i("Initialization marker file was created.");
    }

    public boolean r(a aVar, av.j jVar) {
        if (!m(aVar.f69451b, i.i(this.f69588a, "com.crashlytics.RequireBuildId", true))) {
            throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
        }
        String strC = new h().c();
        try {
            this.f69594g = new y("crash_marker", this.f69598k);
            this.f69593f = new y("initialization_marker", this.f69598k);
            uu.o oVar = new uu.o(strC, this.f69598k, this.f69604q);
            uu.f fVar = new uu.f(this.f69598k);
            bv.a aVar2 = new bv.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT, new bv.c(10));
            this.f69603p.b(oVar);
            this.f69596i = new p(this.f69588a, this.f69597j, this.f69590c, this.f69598k, this.f69594g, aVar, oVar, fVar, r0.j(this.f69588a, this.f69597j, this.f69598k, aVar, fVar, oVar, aVar2, jVar, this.f69591d, this.f69601n, this.f69604q), this.f69602o, this.f69600m, this.f69601n, this.f69604q);
            boolean zH = h();
            g();
            this.f69596i.w(strC, Thread.getDefaultUncaughtExceptionHandler(), jVar);
            if (!zH || !i.d(this.f69588a)) {
                pu.g.f().b("Successfully configured exception handler.");
                return true;
            }
            pu.g.f().b("Crashlytics did not finish previous background initialization. Initializing synchronously.");
            k(jVar);
            return false;
        } catch (Exception e11) {
            pu.g.f().e("Crashlytics was not started due to an exception during initialization", e11);
            this.f69596i = null;
            return false;
        }
    }

    public void s(Boolean bool) {
        this.f69590c.h(bool);
    }
}
