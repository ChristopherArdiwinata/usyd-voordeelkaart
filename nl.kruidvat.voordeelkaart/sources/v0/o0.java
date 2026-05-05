package v0;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Handler;
import android.util.ArrayMap;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraManagerCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f77051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, b0> f77052b = new ArrayMap(4);

    /* JADX INFO: compiled from: CameraManagerCompat.java */
    static final class a extends CameraManager.AvailabilityCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f77053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final CameraManager.AvailabilityCallback f77054b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f77055c = new Object();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f77056d = false;

        a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
            this.f77053a = executor;
            this.f77054b = availabilityCallback;
        }

        void d() {
            synchronized (this.f77055c) {
                this.f77056d = true;
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAccessPrioritiesChanged() {
            synchronized (this.f77055c) {
                try {
                    if (!this.f77056d) {
                        this.f77053a.execute(new Runnable() { // from class: v0.m0
                            @Override // java.lang.Runnable
                            public final void run() {
                                e.a(this.f77044a.f77054b);
                            }
                        });
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(final String str) {
            synchronized (this.f77055c) {
                try {
                    if (!this.f77056d) {
                        this.f77053a.execute(new Runnable() { // from class: v0.l0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f77039a.f77054b.onCameraAvailable(str);
                            }
                        });
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(final String str) {
            synchronized (this.f77055c) {
                try {
                    if (!this.f77056d) {
                        this.f77053a.execute(new Runnable() { // from class: v0.n0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f77047a.f77054b.onCameraUnavailable(str);
                            }
                        });
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: CameraManagerCompat.java */
    public interface b {
        static b h(Context context, Handler handler) {
            int i11 = Build.VERSION.SDK_INT;
            return i11 >= 30 ? new r0(context) : i11 >= 29 ? new q0(context) : i11 >= 28 ? p0.j(context) : s0.i(context, handler);
        }

        CameraManager a();

        void b(Executor executor, CameraManager.AvailabilityCallback availabilityCallback);

        CameraCharacteristics c(String str) throws CameraAccessExceptionCompat;

        Set<Set<String>> d() throws CameraAccessExceptionCompat;

        void e(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat;

        String[] f() throws CameraAccessExceptionCompat;

        void g(CameraManager.AvailabilityCallback availabilityCallback);
    }

    private o0(b bVar) {
        this.f77051a = bVar;
    }

    public static o0 a(Context context) {
        return b(context, j1.l.a());
    }

    public static o0 b(Context context, Handler handler) {
        return new o0(b.h(context, handler));
    }

    public b0 c(String str) throws CameraAccessExceptionCompat {
        b0 b0VarK;
        synchronized (this.f77052b) {
            b0VarK = this.f77052b.get(str);
            if (b0VarK == null) {
                try {
                    b0VarK = b0.k(this.f77051a.c(str), str);
                    this.f77052b.put(str, b0VarK);
                } catch (AssertionError e11) {
                    throw new CameraAccessExceptionCompat(10002, e11.getMessage(), e11);
                }
            }
        }
        return b0VarK;
    }

    public String[] d() throws CameraAccessExceptionCompat {
        return this.f77051a.f();
    }

    public Set<Set<String>> e() throws CameraAccessExceptionCompat {
        return this.f77051a.d();
    }

    public void f(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat {
        this.f77051a.e(str, executor, stateCallback);
    }

    public void g(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.f77051a.b(executor, availabilityCallback);
    }

    public void h(CameraManager.AvailabilityCallback availabilityCallback) {
        this.f77051a.g(availabilityCallback);
    }

    public CameraManager i() {
        return this.f77051a.a();
    }
}
