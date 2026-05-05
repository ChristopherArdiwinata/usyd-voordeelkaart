package u0;

import android.util.Range;
import u0.y4;

/* JADX INFO: compiled from: AutoValue_SupportedSurfaceCombination_FeatureSettings.java */
/* JADX INFO: loaded from: classes.dex */
final class f extends y4.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f74350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f74351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f74352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f74353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f74354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f74355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f74356g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f74357h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Range<Integer> f74358i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f74359j;

    f(int i11, boolean z11, int i12, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, Range<Integer> range, boolean z17) {
        this.f74350a = i11;
        this.f74351b = z11;
        this.f74352c = i12;
        this.f74353d = z12;
        this.f74354e = z13;
        this.f74355f = z14;
        this.f74356g = z15;
        this.f74357h = z16;
        if (range == null) {
            throw new NullPointerException("Null getTargetFpsRange");
        }
        this.f74358i = range;
        this.f74359j = z17;
    }

    @Override // u0.y4.d
    int a() {
        return this.f74350a;
    }

    @Override // u0.y4.d
    int b() {
        return this.f74352c;
    }

    @Override // u0.y4.d
    Range<Integer> c() {
        return this.f74358i;
    }

    @Override // u0.y4.d
    boolean d() {
        return this.f74351b;
    }

    @Override // u0.y4.d
    boolean e() {
        return this.f74356g;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y4.d) {
            y4.d dVar = (y4.d) obj;
            if (this.f74350a == dVar.a() && this.f74351b == dVar.d() && this.f74352c == dVar.b() && this.f74353d == dVar.g() && this.f74354e == dVar.i() && this.f74355f == dVar.f() && this.f74356g == dVar.e() && this.f74357h == dVar.k() && this.f74358i.equals(dVar.c()) && this.f74359j == dVar.h()) {
                return true;
            }
        }
        return false;
    }

    @Override // u0.y4.d
    boolean f() {
        return this.f74355f;
    }

    @Override // u0.y4.d
    boolean g() {
        return this.f74353d;
    }

    @Override // u0.y4.d
    boolean h() {
        return this.f74359j;
    }

    public int hashCode() {
        return ((((((((((((((((((this.f74350a ^ 1000003) * 1000003) ^ (this.f74351b ? 1231 : 1237)) * 1000003) ^ this.f74352c) * 1000003) ^ (this.f74353d ? 1231 : 1237)) * 1000003) ^ (this.f74354e ? 1231 : 1237)) * 1000003) ^ (this.f74355f ? 1231 : 1237)) * 1000003) ^ (this.f74356g ? 1231 : 1237)) * 1000003) ^ (this.f74357h ? 1231 : 1237)) * 1000003) ^ this.f74358i.hashCode()) * 1000003) ^ (this.f74359j ? 1231 : 1237);
    }

    @Override // u0.y4.d
    boolean i() {
        return this.f74354e;
    }

    @Override // u0.y4.d
    boolean k() {
        return this.f74357h;
    }

    public String toString() {
        return "FeatureSettings{getCameraMode=" + this.f74350a + ", hasVideoCapture=" + this.f74351b + ", getRequiredMaxBitDepth=" + this.f74352c + ", isPreviewStabilizationOn=" + this.f74353d + ", isUltraHdrOn=" + this.f74354e + ", isHighSpeedOn=" + this.f74355f + ", isFeatureComboInvocation=" + this.f74356g + ", requiresFeatureComboQuery=" + this.f74357h + ", getTargetFpsRange=" + this.f74358i + ", isStrictFpsRequired=" + this.f74359j + "}";
    }
}
