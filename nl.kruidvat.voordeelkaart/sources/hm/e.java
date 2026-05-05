package hm;

import android.content.Context;
import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: compiled from: L.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f35406a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f35407b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f35408c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f35409d = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static sm.f f35411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static sm.e f35412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile sm.h f35413h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile sm.g f35414i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static ThreadLocal<vm.g> f35415j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static a f35410e = a.AUTOMATIC;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static mm.b f35416k = new mm.c();

    public static /* synthetic */ File a(Context context) {
        return new File(context.getCacheDir(), "lottie_network_cache");
    }

    public static void b(String str) {
        if (f35407b) {
            g().a(str);
        }
    }

    public static float c(String str) {
        if (f35407b) {
            return g().b(str);
        }
        return 0.0f;
    }

    public static a d() {
        return f35410e;
    }

    public static boolean e() {
        return f35409d;
    }

    public static mm.b f() {
        return f35416k;
    }

    private static vm.g g() {
        vm.g gVar = f35415j.get();
        if (gVar != null) {
            return gVar;
        }
        vm.g gVar2 = new vm.g();
        f35415j.set(gVar2);
        return gVar2;
    }

    public static boolean h() {
        return f35407b;
    }

    public static sm.g i(@NonNull Context context) {
        sm.g gVar;
        if (!f35408c) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        sm.g gVar2 = f35414i;
        if (gVar2 != null) {
            return gVar2;
        }
        synchronized (sm.g.class) {
            try {
                gVar = f35414i;
                if (gVar == null) {
                    sm.e eVar = f35412g;
                    if (eVar == null) {
                        eVar = new sm.e() { // from class: hm.d
                            @Override // sm.e
                            public final File a() {
                                return e.a(applicationContext);
                            }
                        };
                    }
                    gVar = new sm.g(eVar);
                    f35414i = gVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return gVar;
    }

    @NonNull
    public static sm.h j(@NonNull Context context) {
        sm.h hVar;
        sm.h hVar2 = f35413h;
        if (hVar2 != null) {
            return hVar2;
        }
        synchronized (sm.h.class) {
            try {
                hVar = f35413h;
                if (hVar == null) {
                    sm.g gVarI = i(context);
                    sm.f bVar = f35411f;
                    if (bVar == null) {
                        bVar = new sm.b();
                    }
                    hVar = new sm.h(gVarI, bVar);
                    f35413h = hVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hVar;
    }
}
