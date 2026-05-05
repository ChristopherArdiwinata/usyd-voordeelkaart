package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.e0;
import b1.f0;
import i1.SurfaceConfig;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_AttachedSurfaceInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SurfaceConfig f3895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Size f3897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f0 f3898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<e0.b> f3899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f3900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f3901g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Range<Integer> f3902h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f3903i;

    b(SurfaceConfig surfaceConfig, int i11, Size size, f0 f0Var, List<e0.b> list, k kVar, int i12, Range<Integer> range, boolean z11) {
        if (surfaceConfig == null) {
            throw new NullPointerException("Null surfaceConfig");
        }
        this.f3895a = surfaceConfig;
        this.f3896b = i11;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f3897c = size;
        if (f0Var == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        this.f3898d = f0Var;
        if (list == null) {
            throw new NullPointerException("Null captureTypes");
        }
        this.f3899e = list;
        this.f3900f = kVar;
        this.f3901g = i12;
        if (range == null) {
            throw new NullPointerException("Null targetFrameRate");
        }
        this.f3902h = range;
        this.f3903i = z11;
    }

    @Override // androidx.camera.core.impl.a
    public List<e0.b> b() {
        return this.f3899e;
    }

    @Override // androidx.camera.core.impl.a
    public f0 c() {
        return this.f3898d;
    }

    @Override // androidx.camera.core.impl.a
    public int d() {
        return this.f3896b;
    }

    @Override // androidx.camera.core.impl.a
    public k e() {
        return this.f3900f;
    }

    public boolean equals(Object obj) {
        k kVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f3895a.equals(aVar.h()) && this.f3896b == aVar.d() && this.f3897c.equals(aVar.g()) && this.f3898d.equals(aVar.c()) && this.f3899e.equals(aVar.b()) && ((kVar = this.f3900f) != null ? kVar.equals(aVar.e()) : aVar.e() == null) && this.f3901g == aVar.f() && this.f3902h.equals(aVar.i()) && this.f3903i == aVar.j()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.a
    public int f() {
        return this.f3901g;
    }

    @Override // androidx.camera.core.impl.a
    public Size g() {
        return this.f3897c;
    }

    @Override // androidx.camera.core.impl.a
    public SurfaceConfig h() {
        return this.f3895a;
    }

    public int hashCode() {
        int iHashCode = (((((((((this.f3895a.hashCode() ^ 1000003) * 1000003) ^ this.f3896b) * 1000003) ^ this.f3897c.hashCode()) * 1000003) ^ this.f3898d.hashCode()) * 1000003) ^ this.f3899e.hashCode()) * 1000003;
        k kVar = this.f3900f;
        return ((((((iHashCode ^ (kVar == null ? 0 : kVar.hashCode())) * 1000003) ^ this.f3901g) * 1000003) ^ this.f3902h.hashCode()) * 1000003) ^ (this.f3903i ? 1231 : 1237);
    }

    @Override // androidx.camera.core.impl.a
    public Range<Integer> i() {
        return this.f3902h;
    }

    @Override // androidx.camera.core.impl.a
    public boolean j() {
        return this.f3903i;
    }

    public String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.f3895a + ", imageFormat=" + this.f3896b + ", size=" + this.f3897c + ", dynamicRange=" + this.f3898d + ", captureTypes=" + this.f3899e + ", implementationOptions=" + this.f3900f + ", sessionType=" + this.f3901g + ", targetFrameRate=" + this.f3902h + ", strictFrameRateRequired=" + this.f3903i + "}";
    }
}
