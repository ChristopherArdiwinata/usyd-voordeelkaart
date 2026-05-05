package nv;

import java.util.Iterator;
import java.util.List;
import nv.y;

/* JADX INFO: compiled from: Target.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f55301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<y> f55302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<j> f55303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final pv.t f55304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f55305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f55306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c f55307g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c f55308h;

    public h0(pv.t tVar, String str, List<j> list, List<y> list2, long j11, c cVar, c cVar2) {
        this.f55304d = tVar;
        this.f55305e = str;
        this.f55302b = list2;
        this.f55303c = list;
        this.f55306f = j11;
        this.f55307g = cVar;
        this.f55308h = cVar2;
    }

    public String a() {
        String str = this.f55301a;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(g().c());
        if (this.f55305e != null) {
            sb2.append("|cg:");
            sb2.append(this.f55305e);
        }
        sb2.append("|f:");
        Iterator<j> it = d().iterator();
        while (it.hasNext()) {
            sb2.append(it.next().a());
        }
        sb2.append("|ob:");
        for (y yVar : f()) {
            sb2.append(yVar.c().c());
            sb2.append(yVar.b().equals(y.a.ASCENDING) ? "asc" : "desc");
        }
        if (i()) {
            sb2.append("|l:");
            sb2.append(e());
        }
        if (this.f55307g != null) {
            sb2.append("|lb:");
            sb2.append(this.f55307g.b() ? "b:" : "a:");
            sb2.append(this.f55307g.c());
        }
        if (this.f55308h != null) {
            sb2.append("|ub:");
            sb2.append(this.f55308h.b() ? "a:" : "b:");
            sb2.append(this.f55308h.c());
        }
        String string = sb2.toString();
        this.f55301a = string;
        return string;
    }

    public String b() {
        return this.f55305e;
    }

    public c c() {
        return this.f55308h;
    }

    public List<j> d() {
        return this.f55303c;
    }

    public long e() {
        return this.f55306f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h0.class == obj.getClass()) {
            h0 h0Var = (h0) obj;
            String str = this.f55305e;
            if (str == null ? h0Var.f55305e != null : !str.equals(h0Var.f55305e)) {
                return false;
            }
            if (this.f55306f != h0Var.f55306f || !this.f55302b.equals(h0Var.f55302b) || !this.f55303c.equals(h0Var.f55303c) || !this.f55304d.equals(h0Var.f55304d)) {
                return false;
            }
            c cVar = this.f55307g;
            if (cVar == null ? h0Var.f55307g != null : !cVar.equals(h0Var.f55307g)) {
                return false;
            }
            c cVar2 = this.f55308h;
            c cVar3 = h0Var.f55308h;
            if (cVar2 != null) {
                return cVar2.equals(cVar3);
            }
            if (cVar3 == null) {
                return true;
            }
        }
        return false;
    }

    public List<y> f() {
        return this.f55302b;
    }

    public pv.t g() {
        return this.f55304d;
    }

    public c h() {
        return this.f55307g;
    }

    public int hashCode() {
        int iHashCode = this.f55302b.hashCode() * 31;
        String str = this.f55305e;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f55303c.hashCode()) * 31) + this.f55304d.hashCode()) * 31;
        long j11 = this.f55306f;
        int i11 = (iHashCode2 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        c cVar = this.f55307g;
        int iHashCode3 = (i11 + (cVar != null ? cVar.hashCode() : 0)) * 31;
        c cVar2 = this.f55308h;
        return iHashCode3 + (cVar2 != null ? cVar2.hashCode() : 0);
    }

    public boolean i() {
        return this.f55306f != -1;
    }

    public boolean j() {
        return pv.k.o(this.f55304d) && this.f55305e == null && this.f55303c.isEmpty();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Query(");
        sb2.append(this.f55304d.c());
        if (this.f55305e != null) {
            sb2.append(" collectionGroup=");
            sb2.append(this.f55305e);
        }
        if (!this.f55303c.isEmpty()) {
            sb2.append(" where ");
            for (int i11 = 0; i11 < this.f55303c.size(); i11++) {
                if (i11 > 0) {
                    sb2.append(" and ");
                }
                sb2.append(this.f55303c.get(i11));
            }
        }
        if (!this.f55302b.isEmpty()) {
            sb2.append(" order by ");
            for (int i12 = 0; i12 < this.f55302b.size(); i12++) {
                if (i12 > 0) {
                    sb2.append(", ");
                }
                sb2.append(this.f55302b.get(i12));
            }
        }
        sb2.append(")");
        return sb2.toString();
    }
}
