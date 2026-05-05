package w0;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import b1.f0;
import java.util.Set;
import v0.b0;

/* JADX INFO: compiled from: DynamicRangesCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f82137a;

    /* JADX INFO: compiled from: DynamicRangesCompat.java */
    interface a {
        DynamicRangeProfiles a();

        Set<f0> b();

        Set<f0> c(f0 f0Var);
    }

    e(a aVar) {
        this.f82137a = aVar;
    }

    public static e a(b0 b0Var) {
        e eVarE = Build.VERSION.SDK_INT >= 33 ? e(t0.g.a(b0Var.a(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES))) : null;
        return eVarE == null ? g.f82139a : eVarE;
    }

    public static e e(DynamicRangeProfiles dynamicRangeProfiles) {
        if (dynamicRangeProfiles == null) {
            return null;
        }
        n7.g.j(Build.VERSION.SDK_INT >= 33, "DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.");
        return new e(new f(dynamicRangeProfiles));
    }

    public Set<f0> b(f0 f0Var) {
        return this.f82137a.c(f0Var);
    }

    public Set<f0> c() {
        return this.f82137a.b();
    }

    public DynamicRangeProfiles d() {
        n7.g.j(Build.VERSION.SDK_INT >= 33, "DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.");
        return this.f82137a.a();
    }
}
