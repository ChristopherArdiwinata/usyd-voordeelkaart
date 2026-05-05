package om;

import android.graphics.PointF;

/* JADX INFO: compiled from: DocumentData.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f58256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f58257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f58258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f58259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f58260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f58261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f58262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f58263h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f58264i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f58265j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f58266k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public PointF f58267l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PointF f58268m;

    /* JADX INFO: compiled from: DocumentData.java */
    public enum a {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public b(String str, String str2, float f11, a aVar, int i11, float f12, float f13, int i12, int i13, float f14, boolean z11, PointF pointF, PointF pointF2) {
        a(str, str2, f11, aVar, i11, f12, f13, i12, i13, f14, z11, pointF, pointF2);
    }

    public void a(String str, String str2, float f11, a aVar, int i11, float f12, float f13, int i12, int i13, float f14, boolean z11, PointF pointF, PointF pointF2) {
        this.f58256a = str;
        this.f58257b = str2;
        this.f58258c = f11;
        this.f58259d = aVar;
        this.f58260e = i11;
        this.f58261f = f12;
        this.f58262g = f13;
        this.f58263h = i12;
        this.f58264i = i13;
        this.f58265j = f14;
        this.f58266k = z11;
        this.f58267l = pointF;
        this.f58268m = pointF2;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.f58256a.hashCode() * 31) + this.f58257b.hashCode()) * 31) + this.f58258c)) * 31) + this.f58259d.ordinal()) * 31) + this.f58260e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f58261f);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f58263h;
    }

    public b() {
    }
}
