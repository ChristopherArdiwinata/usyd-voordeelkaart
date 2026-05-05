package rm;

import java.util.List;
import java.util.Locale;
import pm.j;
import pm.k;
import pm.n;

/* JADX INFO: compiled from: Layer.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<qm.c> f66040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final hm.f f66041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f66042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f66043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f66044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f66045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f66046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<qm.i> f66047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final n f66048i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f66049j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f66050k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f66051l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f66052m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final float f66053n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final float f66054o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final float f66055p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final j f66056q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final k f66057r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final pm.b f66058s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List<wm.a<Float>> f66059t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final b f66060u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f66061v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final qm.a f66062w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final tm.j f66063x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final qm.h f66064y;

    /* JADX INFO: compiled from: Layer.java */
    public enum a {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    /* JADX INFO: compiled from: Layer.java */
    public enum b {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public e(List<qm.c> list, hm.f fVar, String str, long j11, a aVar, long j12, String str2, List<qm.i> list2, n nVar, int i11, int i12, int i13, float f11, float f12, float f13, float f14, j jVar, k kVar, List<wm.a<Float>> list3, b bVar, pm.b bVar2, boolean z11, qm.a aVar2, tm.j jVar2, qm.h hVar) {
        this.f66040a = list;
        this.f66041b = fVar;
        this.f66042c = str;
        this.f66043d = j11;
        this.f66044e = aVar;
        this.f66045f = j12;
        this.f66046g = str2;
        this.f66047h = list2;
        this.f66048i = nVar;
        this.f66049j = i11;
        this.f66050k = i12;
        this.f66051l = i13;
        this.f66052m = f11;
        this.f66053n = f12;
        this.f66054o = f13;
        this.f66055p = f14;
        this.f66056q = jVar;
        this.f66057r = kVar;
        this.f66059t = list3;
        this.f66060u = bVar;
        this.f66058s = bVar2;
        this.f66061v = z11;
        this.f66062w = aVar2;
        this.f66063x = jVar2;
        this.f66064y = hVar;
    }

    public qm.h a() {
        return this.f66064y;
    }

    public qm.a b() {
        return this.f66062w;
    }

    hm.f c() {
        return this.f66041b;
    }

    public tm.j d() {
        return this.f66063x;
    }

    public long e() {
        return this.f66043d;
    }

    List<wm.a<Float>> f() {
        return this.f66059t;
    }

    public a g() {
        return this.f66044e;
    }

    List<qm.i> h() {
        return this.f66047h;
    }

    b i() {
        return this.f66060u;
    }

    public String j() {
        return this.f66042c;
    }

    long k() {
        return this.f66045f;
    }

    float l() {
        return this.f66055p;
    }

    float m() {
        return this.f66054o;
    }

    public String n() {
        return this.f66046g;
    }

    List<qm.c> o() {
        return this.f66040a;
    }

    int p() {
        return this.f66051l;
    }

    int q() {
        return this.f66050k;
    }

    int r() {
        return this.f66049j;
    }

    float s() {
        return this.f66053n / this.f66041b.e();
    }

    j t() {
        return this.f66056q;
    }

    public String toString() {
        return z("");
    }

    k u() {
        return this.f66057r;
    }

    pm.b v() {
        return this.f66058s;
    }

    float w() {
        return this.f66052m;
    }

    n x() {
        return this.f66048i;
    }

    public boolean y() {
        return this.f66061v;
    }

    public String z(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(j());
        sb2.append("\n");
        e eVarU = this.f66041b.u(k());
        if (eVarU != null) {
            sb2.append("\t\tParents: ");
            sb2.append(eVarU.j());
            e eVarU2 = this.f66041b.u(eVarU.k());
            while (eVarU2 != null) {
                sb2.append("->");
                sb2.append(eVarU2.j());
                eVarU2 = this.f66041b.u(eVarU2.k());
            }
            sb2.append(str);
            sb2.append("\n");
        }
        if (!h().isEmpty()) {
            sb2.append(str);
            sb2.append("\tMasks: ");
            sb2.append(h().size());
            sb2.append("\n");
        }
        if (r() != 0 && q() != 0) {
            sb2.append(str);
            sb2.append("\tBackground: ");
            sb2.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(r()), Integer.valueOf(q()), Integer.valueOf(p())));
        }
        if (!this.f66040a.isEmpty()) {
            sb2.append(str);
            sb2.append("\tShapes:\n");
            for (qm.c cVar : this.f66040a) {
                sb2.append(str);
                sb2.append("\t\t");
                sb2.append(cVar);
                sb2.append("\n");
            }
        }
        return sb2.toString();
    }
}
