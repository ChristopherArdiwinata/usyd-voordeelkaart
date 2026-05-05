package u0;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.concurrent.futures.c;
import androidx.view.AbstractC1396f0;
import java.util.Objects;
import java.util.concurrent.Executor;
import u0.x;

/* JADX INFO: compiled from: TorchControl.java */
/* JADX INFO: loaded from: classes.dex */
final class n5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f74568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.view.k0<Integer> f74569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.view.k0<Integer> f74570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f74571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f74572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f74573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f74574g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f74575h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f74576i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c.a<Void> f74577j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    c.a<Void> f74578k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f74579l;

    n5(x xVar, v0.b0 b0Var, Executor executor) {
        this.f74568a = xVar;
        this.f74572e = executor;
        Objects.requireNonNull(b0Var);
        boolean zA = y0.g.a(new b1(b0Var));
        this.f74571d = zA;
        boolean zH = b0Var.h();
        this.f74574g = zH;
        int iC = (zA && zH) ? b0Var.c() : 0;
        this.f74575h = iC;
        this.f74576i = iC;
        this.f74569b = new androidx.view.k0<>(0);
        this.f74570c = new androidx.view.k0<>(Integer.valueOf(this.f74575h));
        xVar.t(new x.c() { // from class: u0.m5
            @Override // u0.x.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                return n5.a(this.f74549a, totalCaptureResult);
            }
        });
    }

    public static /* synthetic */ boolean a(n5 n5Var, TotalCaptureResult totalCaptureResult) {
        Integer num;
        if (n5Var.f74578k != null) {
            Integer num2 = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
            if ((num2 != null && num2.intValue() == 2) == n5Var.f74579l) {
                n5Var.f74578k.c(null);
                n5Var.f74578k = null;
            }
        }
        if (n5Var.f74574g && Build.VERSION.SDK_INT >= 35 && n5Var.f74577j != null && (num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STRENGTH_LEVEL)) != null && num.intValue() == n5Var.f74576i) {
            n5Var.f74577j.c(null);
            n5Var.f74577j = null;
        }
        return false;
    }

    private <T> void g(androidx.view.k0<T> k0Var, T t11) {
        if (j1.v.d()) {
            k0Var.n(t11);
        } else {
            k0Var.l(t11);
        }
    }

    private void h(int i11) {
        g(this.f74569b, Integer.valueOf(i11 != 1 ? 0 : 1));
    }

    void b(c.a<Void> aVar, int i11) {
        if (!this.f74571d) {
            if (aVar != null) {
                aVar.f(new IllegalStateException("No flash unit"));
                return;
            }
            return;
        }
        if (!this.f74573f) {
            h(0);
            if (aVar != null) {
                aVar.f(new CameraControl$OperationCanceledException("Camera is not active."));
                return;
            }
            return;
        }
        if (this.f74568a.P()) {
            if (aVar != null) {
                aVar.f(new IllegalStateException("Torch can not be enabled when low-light boost is on!"));
                return;
            }
            return;
        }
        this.f74579l = i11 != 0;
        this.f74568a.x(i11);
        h(i11);
        c.a<Void> aVar2 = this.f74578k;
        if (aVar2 != null) {
            aVar2.f(new CameraControl$OperationCanceledException("There is a new enableTorch being set"));
        }
        this.f74578k = aVar;
    }

    void c() {
        if (this.f74579l) {
            this.f74579l = false;
            h(0);
        }
    }

    AbstractC1396f0<Integer> d() {
        return this.f74569b;
    }

    AbstractC1396f0<Integer> e() {
        return this.f74570c;
    }

    void f(boolean z11) {
        if (this.f74573f == z11) {
            return;
        }
        this.f74573f = z11;
        if (z11) {
            return;
        }
        if (this.f74579l) {
            this.f74579l = false;
            this.f74576i = this.f74575h;
            this.f74568a.x(0);
            h(0);
            g(this.f74570c, Integer.valueOf(this.f74575h));
        }
        c.a<Void> aVar = this.f74578k;
        if (aVar != null) {
            aVar.f(new CameraControl$OperationCanceledException("Camera is not active."));
            this.f74578k = null;
        }
        c.a<Void> aVar2 = this.f74577j;
        if (aVar2 != null) {
            aVar2.f(new CameraControl$OperationCanceledException("Camera is not active."));
            this.f74577j = null;
        }
    }
}
