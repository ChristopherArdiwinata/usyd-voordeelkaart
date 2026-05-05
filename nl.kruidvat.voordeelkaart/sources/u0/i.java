package u0;

import android.hardware.camera2.CaptureResult;
import android.os.Build;
import j1.h;
import java.nio.BufferUnderflowException;

/* JADX INFO: compiled from: Camera2CameraCaptureResult.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements i1.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i1.p2 f74441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CaptureResult f74442b;

    public i(i1.p2 p2Var, CaptureResult captureResult) {
        this.f74441a = p2Var;
        this.f74442b = captureResult;
    }

    @Override // i1.v
    public i1.u a() {
        Integer num = (Integer) this.f74442b.get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return i1.u.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            return i1.u.NONE;
        }
        if (iIntValue == 2) {
            return i1.u.READY;
        }
        if (iIntValue == 3 || iIntValue == 4) {
            return i1.u.FIRED;
        }
        b1.y0.c("C2CameraCaptureResult", "Undefined flash state: " + num);
        return i1.u.UNKNOWN;
    }

    @Override // i1.v
    public void b(h.b bVar) {
        super.b(bVar);
        try {
            Integer num = (Integer) this.f74442b.get(CaptureResult.JPEG_ORIENTATION);
            if (num != null) {
                bVar.m(num.intValue());
            }
        } catch (BufferUnderflowException unused) {
            b1.y0.l("C2CameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l11 = (Long) this.f74442b.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l11 != null) {
            bVar.f(l11.longValue());
        }
        Float f11 = (Float) this.f74442b.get(CaptureResult.LENS_APERTURE);
        if (f11 != null) {
            bVar.l(f11.floatValue());
        }
        Integer numValueOf = (Integer) this.f74442b.get(CaptureResult.SENSOR_SENSITIVITY);
        if (numValueOf != null) {
            if (((Integer) this.f74442b.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST)) != null) {
                numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) (r1.intValue() / 100.0f)));
            }
            bVar.k(numValueOf.intValue());
        }
        Float f12 = (Float) this.f74442b.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f12 != null) {
            bVar.h(f12.floatValue());
        }
        Integer num2 = (Integer) this.f74442b.get(CaptureResult.CONTROL_AWB_MODE);
        if (num2 != null) {
            h.c cVar = h.c.AUTO;
            if (num2.intValue() == 0) {
                cVar = h.c.MANUAL;
            }
            bVar.n(cVar);
        }
    }

    @Override // i1.v
    public i1.p2 c() {
        return this.f74441a;
    }

    @Override // i1.v
    public long d() {
        Long l11 = (Long) this.f74442b.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l11 == null) {
            return -1L;
        }
        return l11.longValue();
    }

    @Override // i1.v
    public i1.s e() {
        Integer num = (Integer) this.f74442b.get(CaptureResult.CONTROL_AWB_MODE);
        if (num == null) {
            return i1.s.UNKNOWN;
        }
        switch (num.intValue()) {
        }
        return i1.s.UNKNOWN;
    }

    @Override // i1.v
    public CaptureResult f() {
        return this.f74442b;
    }

    @Override // i1.v
    public i1.o g() {
        Integer num = (Integer) this.f74442b.get(CaptureResult.CONTROL_AE_MODE);
        if (num == null) {
            return i1.o.UNKNOWN;
        }
        int iIntValue = num.intValue();
        return iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? iIntValue != 4 ? iIntValue != 5 ? i1.o.UNKNOWN : Build.VERSION.SDK_INT >= 28 ? i1.o.ON_EXTERNAL_FLASH : i1.o.UNKNOWN : i1.o.ON_AUTO_FLASH_REDEYE : i1.o.ON_ALWAYS_FLASH : i1.o.ON_AUTO_FLASH : i1.o.ON : i1.o.OFF;
    }

    @Override // i1.v
    public i1.r h() {
        Integer num = (Integer) this.f74442b.get(CaptureResult.CONTROL_AF_STATE);
        if (num == null) {
            return i1.r.UNKNOWN;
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
                b1.y0.c("C2CameraCaptureResult", "Undefined af state: " + num);
                break;
        }
        return i1.r.UNKNOWN;
    }

    @Override // i1.v
    public i1.t i() {
        Integer num = (Integer) this.f74442b.get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return i1.t.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return i1.t.INACTIVE;
        }
        if (iIntValue == 1) {
            return i1.t.METERING;
        }
        if (iIntValue == 2) {
            return i1.t.CONVERGED;
        }
        if (iIntValue == 3) {
            return i1.t.LOCKED;
        }
        b1.y0.c("C2CameraCaptureResult", "Undefined awb state: " + num);
        return i1.t.UNKNOWN;
    }

    @Override // i1.v
    public i1.q j() {
        Integer num = (Integer) this.f74442b.get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return i1.q.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue == 2) {
                return i1.q.ON_MANUAL_AUTO;
            }
            if (iIntValue == 3 || iIntValue == 4) {
                return i1.q.ON_CONTINUOUS_AUTO;
            }
            if (iIntValue != 5) {
                b1.y0.c("C2CameraCaptureResult", "Undefined af mode: " + num);
                return i1.q.UNKNOWN;
            }
        }
        return i1.q.OFF;
    }

    @Override // i1.v
    public i1.p k() {
        Integer num = (Integer) this.f74442b.get(CaptureResult.CONTROL_AE_STATE);
        if (num == null) {
            return i1.p.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return i1.p.INACTIVE;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return i1.p.CONVERGED;
            }
            if (iIntValue == 3) {
                return i1.p.LOCKED;
            }
            if (iIntValue == 4) {
                return i1.p.FLASH_REQUIRED;
            }
            if (iIntValue != 5) {
                b1.y0.c("C2CameraCaptureResult", "Undefined ae state: " + num);
                return i1.p.UNKNOWN;
            }
        }
        return i1.p.SEARCHING;
    }

    public i(CaptureResult captureResult) {
        this(i1.p2.b(), captureResult);
    }
}
