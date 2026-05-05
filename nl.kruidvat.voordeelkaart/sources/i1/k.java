package i1;

import android.util.Size;
import java.util.Map;

/* JADX INFO: compiled from: AutoValue_SurfaceSizeDefinition.java */
/* JADX INFO: loaded from: classes.dex */
final class k extends n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Size f35901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Integer, Size> f35902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Size f35903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Integer, Size> f35904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Size f35905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<Integer, Size> f35906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<Integer, Size> f35907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<Integer, Size> f35908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<Integer, Size> f35909i;

    k(Size size, Map<Integer, Size> map, Size size2, Map<Integer, Size> map2, Size size3, Map<Integer, Size> map3, Map<Integer, Size> map4, Map<Integer, Size> map5, Map<Integer, Size> map6) {
        if (size == null) {
            throw new NullPointerException("Null analysisSize");
        }
        this.f35901a = size;
        if (map == null) {
            throw new NullPointerException("Null s720pSizeMap");
        }
        this.f35902b = map;
        if (size2 == null) {
            throw new NullPointerException("Null previewSize");
        }
        this.f35903c = size2;
        if (map2 == null) {
            throw new NullPointerException("Null s1440pSizeMap");
        }
        this.f35904d = map2;
        if (size3 == null) {
            throw new NullPointerException("Null recordSize");
        }
        this.f35905e = size3;
        if (map3 == null) {
            throw new NullPointerException("Null maximumSizeMap");
        }
        this.f35906f = map3;
        if (map4 == null) {
            throw new NullPointerException("Null maximum4x3SizeMap");
        }
        this.f35907g = map4;
        if (map5 == null) {
            throw new NullPointerException("Null maximum16x9SizeMap");
        }
        this.f35908h = map5;
        if (map6 == null) {
            throw new NullPointerException("Null ultraMaximumSizeMap");
        }
        this.f35909i = map6;
    }

    @Override // i1.n2
    public Size b() {
        return this.f35901a;
    }

    @Override // i1.n2
    public Map<Integer, Size> d() {
        return this.f35908h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n2) {
            n2 n2Var = (n2) obj;
            if (this.f35901a.equals(n2Var.b()) && this.f35902b.equals(n2Var.n()) && this.f35903c.equals(n2Var.i()) && this.f35904d.equals(n2Var.l()) && this.f35905e.equals(n2Var.j()) && this.f35906f.equals(n2Var.h()) && this.f35907g.equals(n2Var.f()) && this.f35908h.equals(n2Var.d()) && this.f35909i.equals(n2Var.p())) {
                return true;
            }
        }
        return false;
    }

    @Override // i1.n2
    public Map<Integer, Size> f() {
        return this.f35907g;
    }

    @Override // i1.n2
    public Map<Integer, Size> h() {
        return this.f35906f;
    }

    public int hashCode() {
        return ((((((((((((((((this.f35901a.hashCode() ^ 1000003) * 1000003) ^ this.f35902b.hashCode()) * 1000003) ^ this.f35903c.hashCode()) * 1000003) ^ this.f35904d.hashCode()) * 1000003) ^ this.f35905e.hashCode()) * 1000003) ^ this.f35906f.hashCode()) * 1000003) ^ this.f35907g.hashCode()) * 1000003) ^ this.f35908h.hashCode()) * 1000003) ^ this.f35909i.hashCode();
    }

    @Override // i1.n2
    public Size i() {
        return this.f35903c;
    }

    @Override // i1.n2
    public Size j() {
        return this.f35905e;
    }

    @Override // i1.n2
    public Map<Integer, Size> l() {
        return this.f35904d;
    }

    @Override // i1.n2
    public Map<Integer, Size> n() {
        return this.f35902b;
    }

    @Override // i1.n2
    public Map<Integer, Size> p() {
        return this.f35909i;
    }

    public String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.f35901a + ", s720pSizeMap=" + this.f35902b + ", previewSize=" + this.f35903c + ", s1440pSizeMap=" + this.f35904d + ", recordSize=" + this.f35905e + ", maximumSizeMap=" + this.f35906f + ", maximum4x3SizeMap=" + this.f35907g + ", maximum16x9SizeMap=" + this.f35908h + ", ultraMaximumSizeMap=" + this.f35909i + "}";
    }
}
