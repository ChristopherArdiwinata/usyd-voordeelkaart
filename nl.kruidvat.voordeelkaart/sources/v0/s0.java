package v0;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import v0.c0;
import v0.o0;

/* JADX INFO: compiled from: CameraManagerCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class s0 implements o0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final CameraManager f77066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f77067b;

    /* JADX INFO: compiled from: CameraManagerCompatBaseImpl.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map<CameraManager.AvailabilityCallback, o0.a> f77068a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Handler f77069b;

        a(Handler handler) {
            this.f77069b = handler;
        }
    }

    s0(Context context, Object obj) {
        this.f77066a = (CameraManager) context.getSystemService("camera");
        this.f77067b = obj;
    }

    static s0 i(Context context, Handler handler) {
        return new s0(context, new a(handler));
    }

    @Override // v0.o0.b
    public CameraManager a() {
        return this.f77066a;
    }

    @Override // v0.o0.b
    public void b(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        o0.a aVar;
        if (executor == null) {
            throw new IllegalArgumentException("executor was null");
        }
        a aVar2 = (a) this.f77067b;
        if (availabilityCallback != null) {
            synchronized (aVar2.f77068a) {
                try {
                    aVar = aVar2.f77068a.get(availabilityCallback);
                    if (aVar == null) {
                        aVar = new o0.a(executor, availabilityCallback);
                        aVar2.f77068a.put(availabilityCallback, aVar);
                    }
                } finally {
                }
            }
        } else {
            aVar = null;
        }
        this.f77066a.registerAvailabilityCallback(aVar, aVar2.f77069b);
    }

    @Override // v0.o0.b
    public CameraCharacteristics c(String str) throws CameraAccessExceptionCompat {
        try {
            return this.f77066a.getCameraCharacteristics(str);
        } catch (CameraAccessException e11) {
            throw CameraAccessExceptionCompat.e(e11);
        }
    }

    @Override // v0.o0.b
    public Set<Set<String>> d() throws CameraAccessExceptionCompat {
        return Collections.EMPTY_SET;
    }

    @Override // v0.o0.b
    public void e(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat {
        n7.g.g(executor);
        n7.g.g(stateCallback);
        try {
            this.f77066a.openCamera(str, new c0.b(executor, stateCallback), ((a) this.f77067b).f77069b);
        } catch (CameraAccessException e11) {
            throw CameraAccessExceptionCompat.e(e11);
        }
    }

    @Override // v0.o0.b
    public String[] f() throws CameraAccessExceptionCompat {
        try {
            return this.f77066a.getCameraIdList();
        } catch (CameraAccessException e11) {
            throw CameraAccessExceptionCompat.e(e11);
        }
    }

    @Override // v0.o0.b
    public void g(CameraManager.AvailabilityCallback availabilityCallback) {
        o0.a aVarRemove;
        if (availabilityCallback != null) {
            a aVar = (a) this.f77067b;
            synchronized (aVar.f77068a) {
                aVarRemove = aVar.f77068a.remove(availabilityCallback);
            }
        } else {
            aVarRemove = null;
        }
        if (aVarRemove != null) {
            aVarRemove.d();
        }
        this.f77066a.unregisterAvailabilityCallback(aVarRemove);
    }
}
