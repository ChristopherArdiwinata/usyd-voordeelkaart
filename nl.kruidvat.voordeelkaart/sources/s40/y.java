package s40;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import k60.e1;
import k60.g2;
import k60.i2;
import k60.l2;
import k60.p2;
import k60.x1;
import p40.b1;
import p40.g1;
import p40.l1;
import p40.q1;

/* JADX INFO: compiled from: LazySubstitutingClassDescriptor.java */
/* JADX INFO: loaded from: classes5.dex */
public class y extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z f67298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i2 f67299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i2 f67300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<l1> f67301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<l1> f67302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private x1 f67303g;

    /* JADX INFO: compiled from: LazySubstitutingClassDescriptor.java */
    class a implements z30.l<l1, Boolean> {
        a() {
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(l1 l1Var) {
            return Boolean.valueOf(!l1Var.O());
        }
    }

    /* JADX INFO: compiled from: LazySubstitutingClassDescriptor.java */
    class b implements z30.l<e1, e1> {
        b() {
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e1 invoke(e1 e1Var) {
            return y.this.L0(e1Var);
        }
    }

    public y(z zVar, i2 i2Var) {
        this.f67298b = zVar;
        this.f67299c = i2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ void D0(int r15) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s40.y.D0(int):void");
    }

    private i2 J0() {
        if (this.f67300d == null) {
            if (this.f67299c.l()) {
                this.f67300d = this.f67299c;
            } else {
                List<l1> parameters = this.f67298b.j().getParameters();
                this.f67301e = new ArrayList(parameters.size());
                this.f67300d = k60.d0.b(parameters, this.f67299c.k(), this, this.f67301e);
                this.f67302f = kotlin.collections.u.o0(this.f67301e, new a());
            }
        }
        return this.f67300d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e1 L0(e1 e1Var) {
        return (e1Var == null || this.f67299c.l()) ? e1Var : (e1) J0().q(e1Var, p2.INVARIANT);
    }

    @Override // p40.e
    public d60.k D(g2 g2Var) {
        if (g2Var == null) {
            D0(10);
        }
        d60.k kVarE0 = e0(g2Var, a60.e.r(w50.i.g(this)));
        if (kVarE0 == null) {
            D0(11);
        }
        return kVarE0;
    }

    @Override // p40.e
    public boolean H0() {
        return this.f67298b.H0();
    }

    @Override // p40.e
    public b1 I0() {
        throw new UnsupportedOperationException();
    }

    @Override // p40.i1
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public p40.e c(i2 i2Var) {
        if (i2Var == null) {
            D0(23);
        }
        return i2Var.l() ? this : new y(this, i2.i(i2Var.k(), J0().k()));
    }

    @Override // p40.e
    public d60.k R() {
        d60.k kVarR = this.f67298b.R();
        if (kVarR == null) {
            D0(28);
        }
        return kVarR;
    }

    @Override // p40.e
    public q1<e1> S() {
        q1<e1> q1VarS = this.f67298b.S();
        if (q1VarS == null) {
            return null;
        }
        return q1VarS.b(new b());
    }

    @Override // p40.e
    public d60.k U() {
        d60.k kVarZ0 = z0(a60.e.r(w50.i.g(this.f67298b)));
        if (kVarZ0 == null) {
            D0(12);
        }
        return kVarZ0;
    }

    @Override // p40.d0
    public boolean V() {
        return this.f67298b.V();
    }

    @Override // p40.e
    public List<b1> W() {
        List<b1> list = Collections.EMPTY_LIST;
        if (list == null) {
            D0(17);
        }
        return list;
    }

    @Override // p40.d0
    public boolean X() {
        return this.f67298b.X();
    }

    @Override // p40.e
    public boolean Y() {
        return this.f67298b.Y();
    }

    @Override // p40.e, p40.n, p40.m
    public p40.m b() {
        p40.m mVarB = this.f67298b.b();
        if (mVarB == null) {
            D0(22);
        }
        return mVarB;
    }

    @Override // p40.e
    public boolean b0() {
        return this.f67298b.b0();
    }

    @Override // s40.z
    public d60.k e0(g2 g2Var, l60.g gVar) {
        if (g2Var == null) {
            D0(5);
        }
        if (gVar == null) {
            D0(6);
        }
        d60.k kVarE0 = this.f67298b.e0(g2Var, gVar);
        if (!this.f67299c.l()) {
            return new d60.t(kVarE0, J0());
        }
        if (kVarE0 == null) {
            D0(7);
        }
        return kVarE0;
    }

    @Override // p40.p
    public g1 g() {
        g1 g1Var = g1.f60915a;
        if (g1Var == null) {
            D0(29);
        }
        return g1Var;
    }

    @Override // p40.d0
    public boolean g0() {
        return this.f67298b.g0();
    }

    @Override // q40.a
    public q40.h getAnnotations() {
        q40.h annotations = this.f67298b.getAnnotations();
        if (annotations == null) {
            D0(19);
        }
        return annotations;
    }

    @Override // p40.e
    public p40.f getKind() {
        p40.f kind = this.f67298b.getKind();
        if (kind == null) {
            D0(25);
        }
        return kind;
    }

    @Override // p40.j0
    public t50.f getName() {
        t50.f name = this.f67298b.getName();
        if (name == null) {
            D0(20);
        }
        return name;
    }

    @Override // p40.e, p40.d0, p40.q
    public p40.u getVisibility() {
        p40.u visibility = this.f67298b.getVisibility();
        if (visibility == null) {
            D0(27);
        }
        return visibility;
    }

    @Override // p40.e
    public boolean h() {
        return this.f67298b.h();
    }

    @Override // p40.e
    public d60.k i0() {
        d60.k kVarI0 = this.f67298b.i0();
        if (kVarI0 == null) {
            D0(15);
        }
        return kVarI0;
    }

    @Override // p40.h
    public x1 j() {
        x1 x1VarJ = this.f67298b.j();
        if (this.f67299c.l()) {
            if (x1VarJ == null) {
                D0(0);
            }
            return x1VarJ;
        }
        if (this.f67303g == null) {
            i2 i2VarJ0 = J0();
            Collection<k60.t0> collectionM = x1VarJ.m();
            ArrayList arrayList = new ArrayList(collectionM.size());
            Iterator<k60.t0> it = collectionM.iterator();
            while (it.hasNext()) {
                arrayList.add(i2VarJ0.q(it.next(), p2.INVARIANT));
            }
            this.f67303g = new k60.v(this, this.f67301e, arrayList, j60.f.f41432e);
        }
        x1 x1Var = this.f67303g;
        if (x1Var == null) {
            D0(1);
        }
        return x1Var;
    }

    @Override // p40.e
    public p40.e j0() {
        return this.f67298b.j0();
    }

    @Override // p40.e
    public Collection<p40.d> l() {
        Collection<p40.d> collectionL = this.f67298b.l();
        ArrayList arrayList = new ArrayList(collectionL.size());
        for (p40.d dVar : collectionL) {
            arrayList.add(((p40.d) dVar.t().j(dVar.J0()).r(dVar.q()).n(dVar.getVisibility()).c(dVar.getKind()).o(false).build()).c(J0()));
        }
        return arrayList;
    }

    @Override // p40.e, p40.h
    public e1 o() {
        e1 e1VarM = k60.w0.m(k60.y.f43297a.a(getAnnotations(), null, null), j(), l2.g(j().getParameters()), false, U());
        if (e1VarM == null) {
            D0(16);
        }
        return e1VarM;
    }

    @Override // p40.e, p40.i
    public List<l1> p() {
        J0();
        List<l1> list = this.f67302f;
        if (list == null) {
            D0(30);
        }
        return list;
    }

    @Override // p40.e, p40.d0
    public p40.e0 q() {
        p40.e0 e0VarQ = this.f67298b.q();
        if (e0VarQ == null) {
            D0(26);
        }
        return e0VarQ;
    }

    @Override // p40.e
    public boolean r() {
        return this.f67298b.r();
    }

    @Override // p40.m
    public <R, D> R r0(p40.o<R, D> oVar, D d11) {
        return oVar.e(this, d11);
    }

    @Override // p40.i
    public boolean w() {
        return this.f67298b.w();
    }

    @Override // p40.e
    public p40.d z() {
        return this.f67298b.z();
    }

    @Override // s40.z
    public d60.k z0(l60.g gVar) {
        if (gVar == null) {
            D0(13);
        }
        d60.k kVarZ0 = this.f67298b.z0(gVar);
        if (!this.f67299c.l()) {
            return new d60.t(kVarZ0, J0());
        }
        if (kVarZ0 == null) {
            D0(14);
        }
        return kVarZ0;
    }

    @Override // s40.z, p40.m
    /* JADX INFO: renamed from: a */
    public p40.e J0() {
        p40.e eVarA = this.f67298b.J0();
        if (eVarA == null) {
            D0(21);
        }
        return eVarA;
    }
}
