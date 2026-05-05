package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureResult;
import b1.y0;
import i1.o;
import i1.p;
import i1.p2;
import i1.q;
import i1.r;
import i1.s;
import i1.t;
import i1.u;
import i1.v;
import j1.h;
import java.nio.BufferUnderflowException;
import java.util.Map;

/* JADX INFO: compiled from: KeyValueMapCameraCaptureResult.java */
/* JADX INFO: loaded from: classes.dex */
class e implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<CaptureResult.Key, Object> f4154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p2 f4155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f4156c;

    e(long j11, p2 p2Var, Map<CaptureResult.Key, Object> map) {
        this.f4154a = map;
        this.f4155b = p2Var;
        this.f4156c = j11;
    }

    @Override // i1.v
    public u a() {
        Integer num = (Integer) this.f4154a.get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return u.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            return u.NONE;
        }
        if (iIntValue == 2) {
            return u.READY;
        }
        if (iIntValue == 3 || iIntValue == 4) {
            return u.FIRED;
        }
        y0.c("KeyValueMapCameraCaptureResult", "Undefined flash state: " + num);
        return u.UNKNOWN;
    }

    @Override // i1.v
    public void b(h.b bVar) {
        super.b(bVar);
        try {
            Integer num = (Integer) this.f4154a.get(CaptureResult.JPEG_ORIENTATION);
            if (num != null) {
                bVar.m(num.intValue());
            }
        } catch (BufferUnderflowException unused) {
            y0.l("KeyValueMapCameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l11 = (Long) this.f4154a.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l11 != null) {
            bVar.f(l11.longValue());
        }
        Float f11 = (Float) this.f4154a.get(CaptureResult.LENS_APERTURE);
        if (f11 != null) {
            bVar.l(f11.floatValue());
        }
        Integer numValueOf = (Integer) this.f4154a.get(CaptureResult.SENSOR_SENSITIVITY);
        if (numValueOf != null) {
            if (((Integer) this.f4154a.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST)) != null) {
                numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) (r1.intValue() / 100.0f)));
            }
            bVar.k(numValueOf.intValue());
        }
        Float f12 = (Float) this.f4154a.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f12 != null) {
            bVar.h(f12.floatValue());
        }
        Integer num2 = (Integer) this.f4154a.get(CaptureResult.CONTROL_AWB_MODE);
        if (num2 != null) {
            h.c cVar = h.c.AUTO;
            if (num2.intValue() == 0) {
                cVar = h.c.MANUAL;
            }
            bVar.n(cVar);
        }
    }

    @Override // i1.v
    public p2 c() {
        return this.f4155b;
    }

    @Override // i1.v
    public long d() {
        return this.f4156c;
    }

    @Override // i1.v
    public s e() {
        Integer num = (Integer) this.f4154a.get(CaptureResult.CONTROL_AWB_MODE);
        if (num == null) {
            return s.UNKNOWN;
        }
        switch (num.intValue()) {
        }
        return s.UNKNOWN;
    }

    @Override // i1.v
    public CaptureResult f() {
        return null;
    }

    @Override // i1.v
    public o g() {
        Integer num = (Integer) this.f4154a.get(CaptureResult.CONTROL_AE_MODE);
        if (num == null) {
            return o.UNKNOWN;
        }
        int iIntValue = num.intValue();
        return iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? iIntValue != 4 ? iIntValue != 5 ? o.UNKNOWN : o.ON_EXTERNAL_FLASH : o.ON_AUTO_FLASH_REDEYE : o.ON_ALWAYS_FLASH : o.ON_AUTO_FLASH : o.ON : o.OFF;
    }

    @Override // i1.v
    public r h() {
        Integer num = (Integer) this.f4154a.get(CaptureResult.CONTROL_AF_STATE);
        if (num == null) {
            return r.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                break;
            case 1:
            case 3:
                break;
            case 2:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            default:
                y0.c("KeyValueMapCameraCaptureResult", "Undefined af state: " + num);
                break;
        }
        return r.UNKNOWN;
    }

    @Override // i1.v
    public t i() {
        Integer num = (Integer) this.f4154a.get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return t.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return t.INACTIVE;
        }
        if (iIntValue == 1) {
            return t.METERING;
        }
        if (iIntValue == 2) {
            return t.CONVERGED;
        }
        if (iIntValue == 3) {
            return t.LOCKED;
        }
        y0.c("KeyValueMapCameraCaptureResult", "Undefined awb state: " + num);
        return t.UNKNOWN;
    }

    @Override // i1.v
    public q j() {
        Integer num = (Integer) this.f4154a.get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return q.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue == 2) {
                return q.ON_MANUAL_AUTO;
            }
            if (iIntValue == 3 || iIntValue == 4) {
                return q.ON_CONTINUOUS_AUTO;
            }
            if (iIntValue != 5) {
                y0.c("KeyValueMapCameraCaptureResult", "Undefined af mode: " + num);
                return q.UNKNOWN;
            }
        }
        return q.OFF;
    }

    @Override // i1.v
    public p k() {
        Integer num = (Integer) this.f4154a.get(CaptureResult.CONTROL_AE_STATE);
        if (num == null) {
            return p.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return p.INACTIVE;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return p.CONVERGED;
            }
            if (iIntValue == 3) {
                return p.LOCKED;
            }
            if (iIntValue == 4) {
                return p.FLASH_REQUIRED;
            }
            if (iIntValue != 5) {
                y0.c("KeyValueMapCameraCaptureResult", "Undefined ae state: " + num);
                return p.UNKNOWN;
            }
        }
        return p.SEARCHING;
    }
}
