package vo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.lang.reflect.Member;
import java.util.HashMap;
import wo.h0;

/* JADX INFO: compiled from: CreatorCollector.java */
/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected static final String[] f81414j = {"default", "from-String", "from-int", "from-long", "from-big-integer", "from-double", "from-big-decimal", "from-boolean", "delegate", "property-based", "array-delegate"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ro.c f81415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final boolean f81416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final boolean f81417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final yo.p[] f81418d = new yo.p[11];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f81419e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f81420f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected uo.u[] f81421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected uo.u[] f81422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected uo.u[] f81423i;

    public e(ro.c cVar, to.q<?> qVar) {
        this.f81415a = cVar;
        this.f81416b = qVar.b();
        this.f81417c = qVar.E(ro.q.OVERRIDE_PUBLIC_ACCESS_MODIFIERS);
    }

    private ro.k a(ro.g gVar, yo.p pVar, uo.u[] uVarArr) throws JsonMappingException {
        if (!this.f81420f || pVar == null) {
            return null;
        }
        int i11 = 0;
        if (uVarArr != null) {
            int length = uVarArr.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    break;
                }
                if (uVarArr[i12] == null) {
                    i11 = i12;
                    break;
                }
                i12++;
            }
        }
        ro.f fVarK = gVar.k();
        ro.k kVarX = pVar.x(i11);
        ro.b bVarG = fVarK.g();
        if (bVarG == null) {
            return kVarX;
        }
        yo.o oVarT = pVar.t(i11);
        Object objM = bVarG.m(oVarT);
        return objM != null ? kVarX.Y(gVar.D(oVarT, objM)) : bVarG.w0(fVarK, oVarT, kVarX);
    }

    private <T extends yo.k> T b(T t11) {
        if (t11 != null && this.f81416b) {
            ip.h.g((Member) t11.b(), this.f81417c);
        }
        return t11;
    }

    protected boolean c(yo.p pVar) {
        return ip.h.M(pVar.k()) && "valueOf".equals(pVar.d());
    }

    protected void d(int i11, boolean z11, yo.p pVar, yo.p pVar2) {
        throw new IllegalArgumentException(String.format("Conflicting %s creators: already had %s creator %s, encountered another: %s", f81414j[i11], z11 ? "explicitly marked" : "implicitly discovered", pVar, pVar2));
    }

    public void e(yo.p pVar, boolean z11) {
        s(pVar, 6, z11);
    }

    public void f(yo.p pVar, boolean z11) {
        s(pVar, 4, z11);
    }

    public void g(yo.p pVar, boolean z11) {
        s(pVar, 7, z11);
    }

    public void h(yo.p pVar, boolean z11, uo.u[] uVarArr, int i11) {
        if (pVar.x(i11).C()) {
            if (s(pVar, 10, z11)) {
                this.f81422h = uVarArr;
            }
        } else if (s(pVar, 8, z11)) {
            this.f81421g = uVarArr;
        }
    }

    public void i(yo.p pVar, boolean z11) {
        s(pVar, 5, z11);
    }

    public void j(yo.p pVar, boolean z11) {
        s(pVar, 2, z11);
    }

    public void k(yo.p pVar, boolean z11) {
        s(pVar, 3, z11);
    }

    public void l(yo.p pVar, boolean z11, uo.u[] uVarArr) {
        Integer num;
        if (s(pVar, 9, z11)) {
            if (uVarArr.length > 1) {
                HashMap map = new HashMap();
                int length = uVarArr.length;
                for (int i11 = 0; i11 < length; i11++) {
                    String name = uVarArr[i11].getName();
                    if ((!name.isEmpty() || uVarArr[i11].r() == null) && (num = (Integer) map.put(name, Integer.valueOf(i11))) != null) {
                        throw new IllegalArgumentException(String.format("Duplicate creator property \"%s\" (index %s vs %d) for type %s ", name, num, Integer.valueOf(i11), ip.h.Y(this.f81415a.q())));
                    }
                }
            }
            this.f81423i = uVarArr;
        }
    }

    public void m(yo.p pVar, boolean z11) {
        s(pVar, 1, z11);
    }

    public uo.w n(ro.g gVar) throws JsonMappingException {
        ro.f fVarK = gVar.k();
        ro.k kVarA = a(gVar, this.f81418d[8], this.f81421g);
        ro.k kVarA2 = a(gVar, this.f81418d[10], this.f81422h);
        h0 h0Var = new h0(fVarK, this.f81415a.z());
        yo.p[] pVarArr = this.f81418d;
        h0Var.Q(pVarArr[0], pVarArr[8], kVarA, this.f81421g, pVarArr[9], this.f81423i);
        h0Var.J(this.f81418d[10], kVarA2, this.f81422h);
        h0Var.R(this.f81418d[1]);
        h0Var.O(this.f81418d[2]);
        h0Var.P(this.f81418d[3]);
        h0Var.L(this.f81418d[4]);
        h0Var.N(this.f81418d[5]);
        h0Var.K(this.f81418d[6]);
        h0Var.M(this.f81418d[7]);
        return h0Var;
    }

    public boolean o() {
        return this.f81418d[0] != null;
    }

    public boolean p() {
        return this.f81418d[8] != null;
    }

    public boolean q() {
        return this.f81418d[9] != null;
    }

    public void r(yo.p pVar) {
        this.f81418d[0] = (yo.p) b(pVar);
    }

    protected boolean s(yo.p pVar, int i11, boolean z11) {
        boolean z12;
        int i12 = 1 << i11;
        this.f81420f = true;
        yo.p pVar2 = this.f81418d[i11];
        if (pVar2 != null) {
            if ((this.f81419e & i12) == 0) {
                z12 = !z11;
            } else {
                if (!z11) {
                    return false;
                }
                z12 = true;
            }
            if (z12 && pVar2.getClass() == pVar.getClass()) {
                Class<?> clsY = pVar2.y(0);
                Class<?> clsY2 = pVar.y(0);
                if (clsY == clsY2) {
                    if (c(pVar)) {
                        return false;
                    }
                    if (!c(pVar2)) {
                        d(i11, z11, pVar2, pVar);
                    }
                } else {
                    if (clsY2.isAssignableFrom(clsY)) {
                        return false;
                    }
                    if (!clsY.isAssignableFrom(clsY2)) {
                        if (clsY.isPrimitive() == clsY2.isPrimitive()) {
                            d(i11, z11, pVar2, pVar);
                        } else if (clsY.isPrimitive()) {
                            return false;
                        }
                    }
                }
            }
        }
        if (z11) {
            this.f81419e |= i12;
        }
        this.f81418d[i11] = (yo.p) b(pVar);
        return true;
    }
}
