package u0;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.concurrent.futures.c;
import androidx.view.AbstractC1396f0;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import u0.x;

/* JADX INFO: compiled from: LowLightBoostControl.java */
/* JADX INFO: loaded from: classes.dex */
final class i4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f74449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.view.k0<Integer> f74450b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f74452d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Executor f74455g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f74456h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    c.a<Void> f74457i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f74458j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final x.c f74459k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f74451c = new AtomicInteger(-1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f74453e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f74454f = false;

    i4(x xVar, v0.b0 b0Var, Executor executor) {
        this.f74449a = xVar;
        this.f74455g = executor;
        boolean zB = b(b0Var);
        this.f74452d = zB;
        this.f74450b = new androidx.view.k0<>(-1);
        x.c cVar = new x.c() { // from class: u0.h4
            @Override // u0.x.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                return i4.a(this.f74439a, totalCaptureResult);
            }
        };
        this.f74459k = cVar;
        if (zB) {
            xVar.t(cVar);
        }
    }

    public static /* synthetic */ boolean a(i4 i4Var, TotalCaptureResult totalCaptureResult) {
        Integer num;
        if (i4Var.f74457i != null) {
            Integer num2 = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.CONTROL_AE_MODE);
            if (num2 != null) {
                if ((num2.intValue() == 6) == i4Var.f74458j) {
                    i4Var.f74457i.c(null);
                    i4Var.f74457i = null;
                    if (Build.VERSION.SDK_INT >= 35) {
                        i4Var.e(i4Var.f74450b, num.intValue());
                    }
                }
            }
        } else if (Build.VERSION.SDK_INT >= 35 && i4Var.f74458j && (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_LOW_LIGHT_BOOST_STATE)) != null) {
            i4Var.e(i4Var.f74450b, num.intValue());
        }
        return false;
    }

    static boolean b(v0.b0 b0Var) {
        int[] iArr;
        if (Build.VERSION.SDK_INT > 34 && (iArr = (int[]) b0Var.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES)) != null) {
            for (int i11 : iArr) {
                if (i11 == 6) {
                    return true;
                }
            }
        }
        return false;
    }

    private void e(androidx.view.k0<Integer> k0Var, int i11) {
        if (this.f74451c.getAndSet(i11) != i11) {
            if (j1.v.d()) {
                k0Var.n(Integer.valueOf(i11));
            } else {
                k0Var.l(Integer.valueOf(i11));
            }
        }
    }

    AbstractC1396f0<Integer> c() {
        return this.f74450b;
    }

    void d(boolean z11) {
        if (this.f74456h == z11) {
            return;
        }
        this.f74456h = z11;
        if (z11) {
            return;
        }
        if (this.f74458j) {
            this.f74458j = false;
            this.f74449a.w(false);
            e(this.f74450b, -1);
        }
        c.a<Void> aVar = this.f74457i;
        if (aVar != null) {
            aVar.f(new CameraControl$OperationCanceledException("Camera is not active."));
            this.f74457i = null;
        }
    }

    void f(boolean z11) {
        synchronized (this.f74453e) {
            try {
                this.f74454f = z11;
                if (z11) {
                    if (this.f74458j) {
                        this.f74458j = false;
                        this.f74449a.w(false);
                        e(this.f74450b, -1);
                        c.a<Void> aVar = this.f74457i;
                        if (aVar != null) {
                            aVar.f(new IllegalStateException("Low-light boost is disabled when expected frame rate range exceeds 30 or HDR 10-bit is on."));
                            this.f74457i = null;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
