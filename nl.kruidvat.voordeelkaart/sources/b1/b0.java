package b1;

import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.camera.core.impl.MetadataHolderService;
import androidx.concurrent.futures.c;
import b1.c0;
import b1.i1;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraX.java */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Object f9349s = new Object();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final SparseArray<Integer> f9350t = new SparseArray<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i1.q0 f9351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f9352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c0 f9353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f9354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f9355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HandlerThread f9356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private i1.c0 f9357g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private i1.b0 f9358h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private androidx.camera.core.impl.e0 f9359i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private m1.k f9360j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private u f9361k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final i1 f9362l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.common.util.concurrent.f<Void> f9363m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final i1.n0 f9364n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f9365o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.google.common.util.concurrent.f<Void> f9366p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Integer f9367q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f9368r;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CameraX.java */
    enum a {
        UNINITIALIZED,
        INITIALIZING,
        INITIALIZING_ERROR,
        INITIALIZED,
        SHUTDOWN
    }

    public b0(Context context, c0.b bVar) {
        this(context, bVar, new i1.c2());
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x016f A[Catch: all -> 0x01cb, TryCatch #3 {all -> 0x01cb, blocks: (B:3:0x0017, B:5:0x001f, B:7:0x003b, B:9:0x005a, B:11:0x0075, B:18:0x0087, B:19:0x00b0, B:21:0x00b6, B:22:0x00c6, B:24:0x00e9, B:25:0x00ec, B:28:0x00f6, B:29:0x0102, B:30:0x0103, B:31:0x010f, B:32:0x0110, B:33:0x011c, B:34:0x011d, B:38:0x013b, B:39:0x016f, B:40:0x0171, B:43:0x0177, B:45:0x017d, B:46:0x0184, B:48:0x0188, B:49:0x01b4, B:51:0x01b8, B:52:0x01bc, B:57:0x01ca, B:41:0x0172, B:42:0x0176), top: B:63:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0172 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void a(final b1.b0 r16, android.content.Context r17, final java.util.concurrent.Executor r18, final int r19, final androidx.concurrent.futures.c.a r20, final long r21) {
        /*
            Method dump skipped, instruction units count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.b0.a(b1.b0, android.content.Context, java.util.concurrent.Executor, int, androidx.concurrent.futures.c$a, long):void");
    }

    public static /* synthetic */ void b(b0 b0Var, c.a aVar) {
        b0Var.f9357g.shutdown();
        if (b0Var.f9356f != null) {
            Executor executor = b0Var.f9354d;
            if (executor instanceof m) {
                ((m) executor).c();
            }
            b0Var.f9356f.quit();
        }
        aVar.c(null);
    }

    public static /* synthetic */ Object c(b0 b0Var, Context context, c.a aVar) {
        b0Var.n(b0Var.f9354d, SystemClock.elapsedRealtime(), 1, context, aVar);
        return "CameraX initInternal";
    }

    public static /* synthetic */ Object d(final b0 b0Var, final c.a aVar) {
        b0Var.f9364n.z();
        b0Var.f9351a.k().h(new Runnable() { // from class: b1.z
            @Override // java.lang.Runnable
            public final void run() {
                b0.b(this.f9547a, aVar);
            }
        }, b0Var.f9354d);
        return "CameraX shutdownInternal";
    }

    private static void f(Integer num) {
        synchronized (f9349s) {
            try {
                if (num == null) {
                    return;
                }
                SparseArray<Integer> sparseArray = f9350t;
                int iIntValue = sparseArray.get(num.intValue()).intValue() - 1;
                if (iIntValue == 0) {
                    sparseArray.remove(num.intValue());
                } else {
                    sparseArray.put(num.intValue(), Integer.valueOf(iIntValue));
                }
                t();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static c0.b k(Context context) {
        ComponentCallbacks2 componentCallbacks2B = j1.e.b(context);
        if (componentCallbacks2B instanceof c0.b) {
            return (c0.b) componentCallbacks2B;
        }
        try {
            Context contextA = j1.e.a(context);
            Bundle bundle = contextA.getPackageManager().getServiceInfo(new ComponentName(contextA, (Class<?>) MetadataHolderService.class), 640).metaData;
            String string = bundle != null ? bundle.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER") : null;
            if (string != null) {
                return (c0.b) Class.forName(string).getDeclaredConstructor(null).newInstance(null);
            }
            y0.c("CameraX", "No default CameraXConfig.Provider specified in meta-data. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            return null;
        } catch (PackageManager.NameNotFoundException e11) {
            e = e11;
            y0.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (ClassNotFoundException e12) {
            e = e12;
            y0.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (IllegalAccessException e13) {
            e = e13;
            y0.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (InstantiationException e14) {
            e = e14;
            y0.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (NoSuchMethodException e15) {
            e = e15;
            y0.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (NullPointerException e16) {
            e = e16;
            y0.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (InvocationTargetException e17) {
            e = e17;
            y0.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        }
    }

    private static void m(Integer num) {
        synchronized (f9349s) {
            try {
                if (num == null) {
                    return;
                }
                n7.g.c(num.intValue(), 3, 6, "minLogLevel");
                SparseArray<Integer> sparseArray = f9350t;
                sparseArray.put(num.intValue(), Integer.valueOf(sparseArray.get(num.intValue()) != null ? 1 + sparseArray.get(num.intValue()).intValue() : 1));
                t();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(final Executor executor, final long j11, final int i11, final Context context, final c.a<Void> aVar) {
        executor.execute(new Runnable() { // from class: b1.x
            @Override // java.lang.Runnable
            public final void run() {
                b0.a(this.f9534a, context, executor, i11, aVar, j11);
            }
        });
    }

    private com.google.common.util.concurrent.f<Void> o(final Context context) {
        com.google.common.util.concurrent.f<Void> fVarA;
        synchronized (this.f9352b) {
            n7.g.j(this.f9365o == a.UNINITIALIZED, "CameraX.initInternal() should only be called once per instance");
            this.f9365o = a.INITIALIZING;
            fVarA = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: b1.w
                @Override // androidx.concurrent.futures.c.InterfaceC0062c
                public final Object a(c.a aVar) {
                    return b0.c(this.f9530a, context, aVar);
                }
            });
        }
        return fVarA;
    }

    private void p() {
        synchronized (this.f9352b) {
            this.f9365o = a.INITIALIZED;
        }
    }

    private com.google.common.util.concurrent.f<Void> r() {
        synchronized (this.f9352b) {
            try {
                this.f9355e.removeCallbacksAndMessages("retry_token");
                int iOrdinal = this.f9365o.ordinal();
                if (iOrdinal == 0) {
                    this.f9365o = a.SHUTDOWN;
                    return l1.n.p(null);
                }
                if (iOrdinal == 1) {
                    throw new IllegalStateException("CameraX could not be shutdown when it is initializing.");
                }
                if (iOrdinal == 2 || iOrdinal == 3) {
                    this.f9365o = a.SHUTDOWN;
                    f(this.f9367q);
                    this.f9366p = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: b1.y
                        @Override // androidx.concurrent.futures.c.InterfaceC0062c
                        public final Object a(c.a aVar) {
                            return b0.d(this.f9543a, aVar);
                        }
                    });
                }
                return this.f9366p;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void s(i1.b bVar) {
        if (ka.a.h()) {
            ka.a.j("CX:CameraProvider-RetryStatus", bVar != null ? bVar.a() : -1);
        }
    }

    private static void t() {
        SparseArray<Integer> sparseArray = f9350t;
        if (sparseArray.size() == 0) {
            y0.i();
            return;
        }
        if (sparseArray.get(3) != null) {
            y0.j(3);
            return;
        }
        if (sparseArray.get(4) != null) {
            y0.j(4);
        } else if (sparseArray.get(5) != null) {
            y0.j(5);
        } else if (sparseArray.get(6) != null) {
            y0.j(6);
        }
    }

    private static void u(Context context, i1.a2 a2Var, p0.a<Context, i1.a2> aVar) {
        if (a2Var != null) {
            y0.a("CameraX", "QuirkSettings from CameraXConfig: " + a2Var);
        } else {
            a2Var = aVar.apply(context);
            y0.a("CameraX", "QuirkSettings from app metadata: " + a2Var);
        }
        if (a2Var == null) {
            a2Var = i1.b2.f35846b;
            y0.a("CameraX", "QuirkSettings by default: " + a2Var);
        }
        i1.b2.b().d(a2Var);
    }

    public i1.c0 g() {
        i1.c0 c0Var = this.f9357g;
        if (c0Var != null) {
            return c0Var;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public i1.q0 h() {
        return this.f9351a;
    }

    public u i() {
        u uVar = this.f9361k;
        if (uVar != null) {
            return uVar;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public int j() {
        return this.f9368r;
    }

    public com.google.common.util.concurrent.f<Void> l() {
        return this.f9363m;
    }

    public com.google.common.util.concurrent.f<Void> q() {
        return r();
    }

    b0(Context context, c0.b bVar, p0.a<Context, i1.a2> aVar) {
        this.f9351a = new i1.q0();
        this.f9352b = new Object();
        this.f9365o = a.UNINITIALIZED;
        this.f9366p = l1.n.p(null);
        if (bVar != null) {
            this.f9353c = bVar.getCameraXConfig();
        } else {
            c0.b bVarK = k(context);
            if (bVarK == null) {
                throw new IllegalStateException("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            }
            this.f9353c = bVarK.getCameraXConfig();
        }
        u(context, this.f9353c.o0(), aVar);
        this.f9368r = this.f9353c.m0();
        Executor executorI0 = this.f9353c.i0(null);
        Handler handlerP0 = this.f9353c.p0(null);
        executorI0 = executorI0 == null ? new m() : executorI0;
        this.f9354d = executorI0;
        if (handlerP0 == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            this.f9356f = handlerThread;
            handlerThread.start();
            this.f9355e = j7.h.a(handlerThread.getLooper());
        } else {
            this.f9356f = null;
            this.f9355e = handlerP0;
        }
        Integer num = (Integer) this.f9353c.g(c0.V, null);
        this.f9367q = num;
        m(num);
        this.f9362l = new i1.a(this.f9353c.l0()).a();
        this.f9364n = new i1.n0(executorI0);
        this.f9363m = o(context);
    }
}
