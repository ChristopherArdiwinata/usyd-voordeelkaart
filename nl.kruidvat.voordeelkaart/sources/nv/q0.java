package nv;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nv.g;

/* JADX INFO: compiled from: ViewSnapshot.java */
/* JADX INFO: loaded from: classes4.dex */
public class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f55352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final pv.m f55353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pv.m f55354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<g> f55355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f55356e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final cv.e<pv.k> f55357f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f55358g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f55359h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f55360i;

    public q0(d0 d0Var, pv.m mVar, pv.m mVar2, List<g> list, boolean z11, cv.e<pv.k> eVar, boolean z12, boolean z13, boolean z14) {
        this.f55352a = d0Var;
        this.f55353b = mVar;
        this.f55354c = mVar2;
        this.f55355d = list;
        this.f55356e = z11;
        this.f55357f = eVar;
        this.f55358g = z12;
        this.f55359h = z13;
        this.f55360i = z14;
    }

    public static q0 c(d0 d0Var, pv.m mVar, cv.e<pv.k> eVar, boolean z11, boolean z12, boolean z13) {
        ArrayList arrayList = new ArrayList();
        Iterator<pv.h> it = mVar.iterator();
        while (it.hasNext()) {
            arrayList.add(g.a(g.a.ADDED, it.next()));
        }
        return new q0(d0Var, mVar, pv.m.b(d0Var.a()), arrayList, z11, eVar, true, z12, z13);
    }

    public boolean a() {
        return this.f55358g;
    }

    public boolean b() {
        return this.f55359h;
    }

    public List<g> d() {
        return this.f55355d;
    }

    public pv.m e() {
        return this.f55353b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        if (this.f55356e == q0Var.f55356e && this.f55358g == q0Var.f55358g && this.f55359h == q0Var.f55359h && this.f55352a.equals(q0Var.f55352a) && this.f55357f.equals(q0Var.f55357f) && this.f55353b.equals(q0Var.f55353b) && this.f55354c.equals(q0Var.f55354c) && this.f55360i == q0Var.f55360i) {
            return this.f55355d.equals(q0Var.f55355d);
        }
        return false;
    }

    public cv.e<pv.k> f() {
        return this.f55357f;
    }

    public d0 g() {
        return this.f55352a;
    }

    public boolean h() {
        return this.f55360i;
    }

    public int hashCode() {
        return (((((((((((((((this.f55352a.hashCode() * 31) + this.f55353b.hashCode()) * 31) + this.f55354c.hashCode()) * 31) + this.f55355d.hashCode()) * 31) + this.f55357f.hashCode()) * 31) + (this.f55356e ? 1 : 0)) * 31) + (this.f55358g ? 1 : 0)) * 31) + (this.f55359h ? 1 : 0)) * 31) + (this.f55360i ? 1 : 0);
    }

    public boolean i() {
        return this.f55356e;
    }

    public String toString() {
        return "ViewSnapshot(" + this.f55352a + ", " + this.f55353b + ", " + this.f55354c + ", " + this.f55355d + ", isFromCache=" + this.f55356e + ", mutatedKeys=" + this.f55357f.size() + ", didSyncStateChange=" + this.f55358g + ", excludesMetadataChanges=" + this.f55359h + ", hasCachedResults=" + this.f55360i + ")";
    }
}
