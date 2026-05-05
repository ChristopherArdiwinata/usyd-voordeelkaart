package v0;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: CameraCharacteristicsCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f76990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f76991c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<CameraCharacteristics.Key<?>, Object> f76989a = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private t0 f76992d = null;

    /* JADX INFO: compiled from: CameraCharacteristicsCompat.java */
    public interface a {
        CameraCharacteristics a();

        <T> T b(CameraCharacteristics.Key<T> key);
    }

    private b0(CameraCharacteristics cameraCharacteristics, String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f76990b = new w(cameraCharacteristics);
        } else {
            this.f76990b = new x(cameraCharacteristics);
        }
        this.f76991c = str;
    }

    private boolean f() {
        Boolean bool = (Boolean) a(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        return bool != null && bool.booleanValue();
    }

    private boolean g(CameraCharacteristics.Key<?> key) {
        return key.equals(CameraCharacteristics.SENSOR_ORIENTATION);
    }

    public static b0 k(CameraCharacteristics cameraCharacteristics, String str) {
        return new b0(cameraCharacteristics, str);
    }

    public <T> T a(CameraCharacteristics.Key<T> key) {
        if (g(key)) {
            return (T) this.f76990b.b(key);
        }
        synchronized (this) {
            try {
                T t11 = (T) this.f76989a.get(key);
                if (t11 != null) {
                    return t11;
                }
                T t12 = (T) this.f76990b.b(key);
                if (t12 != null) {
                    this.f76989a.put((CameraCharacteristics.Key<?>) key, t12);
                }
                return t12;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String b() {
        return this.f76991c;
    }

    public int c() {
        Integer num = (!f() || Build.VERSION.SDK_INT < 35) ? null : (Integer) a(CameraCharacteristics.FLASH_TORCH_STRENGTH_DEFAULT_LEVEL);
        if (num == null) {
            return 1;
        }
        return num.intValue();
    }

    public int d() {
        Integer num = (!f() || Build.VERSION.SDK_INT < 35) ? null : (Integer) a(CameraCharacteristics.FLASH_TORCH_STRENGTH_MAX_LEVEL);
        if (num == null) {
            return 1;
        }
        return num.intValue();
    }

    public t0 e() {
        if (this.f76992d == null) {
            try {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                if (streamConfigurationMap == null) {
                    throw new IllegalArgumentException("StreamConfigurationMap is null!");
                }
                this.f76992d = t0.h(streamConfigurationMap, new y0.n(this.f76991c));
            } catch (AssertionError | NullPointerException e11) {
                throw new IllegalArgumentException(e11.getMessage());
            }
        }
        return this.f76992d;
    }

    public boolean h() {
        return f() && Build.VERSION.SDK_INT >= 35 && d() > 1;
    }

    public boolean i() {
        int[] iArr;
        if (Build.VERSION.SDK_INT >= 34 && (iArr = (int[]) this.f76990b.b(CameraCharacteristics.CONTROL_AVAILABLE_SETTINGS_OVERRIDES)) != null) {
            for (int i11 : iArr) {
                if (i11 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public CameraCharacteristics j() {
        return this.f76990b.a();
    }
}
