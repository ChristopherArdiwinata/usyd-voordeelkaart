package u0;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import u0.z4;

/* JADX INFO: compiled from: SynchronizedCaptureSessionStateCallbacks.java */
/* JADX INFO: loaded from: classes.dex */
final class k5 extends z4.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<z4.c> f74513a;

    k5(List<z4.c> list) {
        ArrayList arrayList = new ArrayList();
        this.f74513a = arrayList;
        arrayList.addAll(list);
    }

    static z4.c y(z4.c... cVarArr) {
        return new k5(Arrays.asList(cVarArr));
    }

    @Override // u0.z4.c
    public void q(z4 z4Var) {
        Iterator<z4.c> it = this.f74513a.iterator();
        while (it.hasNext()) {
            it.next().q(z4Var);
        }
    }

    @Override // u0.z4.c
    public void r(z4 z4Var) {
        Iterator<z4.c> it = this.f74513a.iterator();
        while (it.hasNext()) {
            it.next().r(z4Var);
        }
    }

    @Override // u0.z4.c
    public void s(z4 z4Var) {
        Iterator<z4.c> it = this.f74513a.iterator();
        while (it.hasNext()) {
            it.next().s(z4Var);
        }
    }

    @Override // u0.z4.c
    public void t(z4 z4Var) {
        Iterator<z4.c> it = this.f74513a.iterator();
        while (it.hasNext()) {
            it.next().t(z4Var);
        }
    }

    @Override // u0.z4.c
    public void u(z4 z4Var) {
        Iterator<z4.c> it = this.f74513a.iterator();
        while (it.hasNext()) {
            it.next().u(z4Var);
        }
    }

    @Override // u0.z4.c
    public void v(z4 z4Var) {
        Iterator<z4.c> it = this.f74513a.iterator();
        while (it.hasNext()) {
            it.next().v(z4Var);
        }
    }

    @Override // u0.z4.c
    void w(z4 z4Var) {
        Iterator<z4.c> it = this.f74513a.iterator();
        while (it.hasNext()) {
            it.next().w(z4Var);
        }
    }

    @Override // u0.z4.c
    public void x(z4 z4Var, Surface surface) {
        Iterator<z4.c> it = this.f74513a.iterator();
        while (it.hasNext()) {
            it.next().x(z4Var, surface);
        }
    }

    /* JADX INFO: compiled from: SynchronizedCaptureSessionStateCallbacks.java */
    static class a extends z4.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CameraCaptureSession.StateCallback f74514a;

        a(CameraCaptureSession.StateCallback stateCallback) {
            this.f74514a = stateCallback;
        }

        @Override // u0.z4.c
        public void q(z4 z4Var) {
            this.f74514a.onActive(z4Var.n().d());
        }

        @Override // u0.z4.c
        public void r(z4 z4Var) {
            v0.d.a(this.f74514a, z4Var.n().d());
        }

        @Override // u0.z4.c
        public void s(z4 z4Var) {
            this.f74514a.onClosed(z4Var.n().d());
        }

        @Override // u0.z4.c
        public void t(z4 z4Var) {
            this.f74514a.onConfigureFailed(z4Var.n().d());
        }

        @Override // u0.z4.c
        public void u(z4 z4Var) {
            this.f74514a.onConfigured(z4Var.n().d());
        }

        @Override // u0.z4.c
        public void v(z4 z4Var) {
            this.f74514a.onReady(z4Var.n().d());
        }

        @Override // u0.z4.c
        public void x(z4 z4Var, Surface surface) {
            v0.b.a(this.f74514a, z4Var.n().d(), surface);
        }

        a(List<CameraCaptureSession.StateCallback> list) {
            this(u2.a(list));
        }

        @Override // u0.z4.c
        void w(z4 z4Var) {
        }
    }
}
