package nv;

import java.util.List;

/* JADX INFO: compiled from: Bound.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f55247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<cx.x> f55248b;

    public c(List<cx.x> list, boolean z11) {
        this.f55248b = list;
        this.f55247a = z11;
    }

    public List<cx.x> a() {
        return this.f55248b;
    }

    public boolean b() {
        return this.f55247a;
    }

    public String c() {
        StringBuilder sb2 = new StringBuilder();
        boolean z11 = true;
        for (cx.x xVar : this.f55248b) {
            if (!z11) {
                sb2.append(",");
            }
            sb2.append(pv.w.c(xVar));
            z11 = false;
        }
        return sb2.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f55247a == cVar.f55247a && this.f55248b.equals(cVar.f55248b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f55247a ? 1 : 0) * 31) + this.f55248b.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Bound(inclusive=");
        sb2.append(this.f55247a);
        sb2.append(", position=");
        for (int i11 = 0; i11 < this.f55248b.size(); i11++) {
            if (i11 > 0) {
                sb2.append(" and ");
            }
            sb2.append(pv.w.c(this.f55248b.get(i11)));
        }
        sb2.append(")");
        return sb2.toString();
    }
}
