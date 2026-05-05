package x6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DependencyNode.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    p f86061d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f86063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f86064g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f86058a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f86059b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f86060c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    a f86062e = a.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f86065h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    g f86066i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f86067j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    List<d> f86068k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    List<f> f86069l = new ArrayList();

    /* JADX INFO: compiled from: DependencyNode.java */
    enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public f(p pVar) {
        this.f86061d = pVar;
    }

    @Override // x6.d
    public void a(d dVar) {
        Iterator<f> it = this.f86069l.iterator();
        while (it.hasNext()) {
            if (!it.next().f86067j) {
                return;
            }
        }
        this.f86060c = true;
        d dVar2 = this.f86058a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f86059b) {
            this.f86061d.a(this);
            return;
        }
        f fVar = null;
        int i11 = 0;
        for (f fVar2 : this.f86069l) {
            if (!(fVar2 instanceof g)) {
                i11++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i11 == 1 && fVar.f86067j) {
            g gVar = this.f86066i;
            if (gVar != null) {
                if (!gVar.f86067j) {
                    return;
                } else {
                    this.f86063f = this.f86065h * gVar.f86064g;
                }
            }
            d(fVar.f86064g + this.f86063f);
        }
        d dVar3 = this.f86058a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b(d dVar) {
        this.f86068k.add(dVar);
        if (this.f86067j) {
            dVar.a(dVar);
        }
    }

    public void c() {
        this.f86069l.clear();
        this.f86068k.clear();
        this.f86067j = false;
        this.f86064g = 0;
        this.f86060c = false;
        this.f86059b = false;
    }

    public void d(int i11) {
        if (this.f86067j) {
            return;
        }
        this.f86067j = true;
        this.f86064g = i11;
        for (d dVar : this.f86068k) {
            dVar.a(dVar);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f86061d.f86102b.v());
        sb2.append(":");
        sb2.append(this.f86062e);
        sb2.append("(");
        sb2.append(this.f86067j ? Integer.valueOf(this.f86064g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f86069l.size());
        sb2.append(":d=");
        sb2.append(this.f86068k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
