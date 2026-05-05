package t0;

import a1.l;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.r;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import b1.g0;

/* JADX INFO: compiled from: Camera2ImplConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends a1.l {
    public static final k.a<Integer> Q = k.a.a("camera2.captureRequest.templateType", Integer.TYPE);
    public static final k.a<Long> R = k.a.a("camera2.cameraCaptureSession.streamUseCase", Long.TYPE);
    public static final k.a<CameraDevice.StateCallback> S = k.a.a("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class);
    public static final k.a<CameraCaptureSession.StateCallback> T = k.a.a("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class);
    public static final k.a<CameraCaptureSession.CaptureCallback> U = k.a.a("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class);
    public static final k.a<Object> V = k.a.a("camera2.captureRequest.tag", Object.class);
    public static final k.a<String> W = k.a.a("camera2.cameraCaptureSession.physicalCameraId", String.class);

    /* JADX INFO: renamed from: t0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Camera2ImplConfig.java */
    public static final class C1072a implements g0<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s f70284a = s.k0();

        @Override // b1.g0
        public r a() {
            return this.f70284a;
        }

        public a c() {
            return new a(t.j0(this.f70284a));
        }

        public C1072a d(androidx.camera.core.impl.k kVar) {
            e(kVar, k.c.OPTIONAL);
            return this;
        }

        public C1072a e(androidx.camera.core.impl.k kVar, k.c cVar) {
            for (k.a<?> aVar : kVar.e()) {
                this.f70284a.q(aVar, cVar, kVar.a(aVar));
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <ValueT> C1072a f(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f70284a.t(a.h0(key), valuet);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <ValueT> C1072a g(CaptureRequest.Key<ValueT> key, ValueT valuet, k.c cVar) {
            this.f70284a.q(a.h0(key), cVar, valuet);
            return this;
        }
    }

    public a(androidx.camera.core.impl.k kVar) {
        super(kVar);
    }

    public static k.a<Object> h0(CaptureRequest.Key<?> key) {
        return k.a.b("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }

    public a1.l i0() {
        return l.a.e(m()).d();
    }

    public int j0(int i11) {
        return ((Integer) m().g(Q, Integer.valueOf(i11))).intValue();
    }

    public CameraDevice.StateCallback k0(CameraDevice.StateCallback stateCallback) {
        return (CameraDevice.StateCallback) m().g(S, stateCallback);
    }

    public String l0(String str) {
        return (String) m().g(W, str);
    }

    public CameraCaptureSession.CaptureCallback m0(CameraCaptureSession.CaptureCallback captureCallback) {
        return (CameraCaptureSession.CaptureCallback) m().g(U, captureCallback);
    }

    public CameraCaptureSession.StateCallback n0(CameraCaptureSession.StateCallback stateCallback) {
        return (CameraCaptureSession.StateCallback) m().g(T, stateCallback);
    }

    public long o0(long j11) {
        return ((Long) m().g(R, Long.valueOf(j11))).longValue();
    }
}
