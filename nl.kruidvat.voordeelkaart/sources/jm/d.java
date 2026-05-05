package jm;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import hm.a0;
import java.util.ArrayList;
import java.util.List;
import km.a;
import vm.k;

/* JADX INFO: compiled from: ContentGroup.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements e, m, a.b, om.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k.b f42281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f42282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final vm.k f42283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Matrix f42284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Path f42285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RectF f42286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f42287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f42288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<c> f42289i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a0 f42290j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<m> f42291k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private km.s f42292l;

    public d(a0 a0Var, rm.b bVar, qm.q qVar, hm.f fVar) {
        this(a0Var, bVar, qVar.c(), qVar.d(), h(a0Var, fVar, bVar, qVar.b()), j(qVar.b()));
    }

    private static List<c> h(a0 a0Var, hm.f fVar, rm.b bVar, List<qm.c> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            c cVarA = list.get(i11).a(a0Var, fVar, bVar);
            if (cVarA != null) {
                arrayList.add(cVarA);
            }
        }
        return arrayList;
    }

    static pm.n j(List<qm.c> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            qm.c cVar = list.get(i11);
            if (cVar instanceof pm.n) {
                return (pm.n) cVar;
            }
        }
        return null;
    }

    private boolean n() {
        int i11 = 0;
        for (int i12 = 0; i12 < this.f42289i.size(); i12++) {
            if ((this.f42289i.get(i12) instanceof e) && (i11 = i11 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    @Override // km.a.b
    public void a() {
        this.f42290j.invalidateSelf();
    }

    @Override // jm.c
    public void b(List<c> list, List<c> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f42289i.size());
        arrayList.addAll(list);
        for (int size = this.f42289i.size() - 1; size >= 0; size--) {
            c cVar = this.f42289i.get(size);
            cVar.b(arrayList, this.f42289i.subList(0, size));
            arrayList.add(cVar);
        }
    }

    @Override // jm.e
    public void c(Canvas canvas, Matrix matrix, int i11, vm.b bVar) {
        if (this.f42288h) {
            return;
        }
        this.f42284d.set(matrix);
        km.s sVar = this.f42292l;
        if (sVar != null) {
            this.f42284d.preConcat(sVar.i());
            i11 = (int) (((((this.f42292l.k() == null ? 100 : this.f42292l.k().h().intValue()) / 100.0f) * i11) / 255.0f) * 255.0f);
        }
        boolean z11 = (this.f42290j.Q() && n() && i11 != 255) || (bVar != null && this.f42290j.R() && n());
        int i12 = z11 ? 255 : i11;
        if (z11) {
            this.f42282b.set(0.0f, 0.0f, 0.0f, 0.0f);
            g(this.f42282b, matrix, true);
            k.b bVar2 = this.f42281a;
            bVar2.f81329a = i11;
            if (bVar != null) {
                bVar.b(bVar2);
                bVar = null;
            } else {
                bVar2.f81332d = null;
            }
            canvas = this.f42283c.j(canvas, this.f42282b, this.f42281a);
        } else if (bVar != null) {
            vm.b bVar3 = new vm.b(bVar);
            bVar3.i(i12);
            bVar = bVar3;
        }
        for (int size = this.f42289i.size() - 1; size >= 0; size--) {
            c cVar = this.f42289i.get(size);
            if (cVar instanceof e) {
                ((e) cVar).c(canvas, this.f42284d, i12, bVar);
            }
        }
        if (z11) {
            this.f42283c.e();
        }
    }

    @Override // om.f
    public void e(om.e eVar, int i11, List<om.e> list, om.e eVar2) {
        if (eVar.g(getName(), i11) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                eVar2 = eVar2.a(getName());
                if (eVar.c(getName(), i11)) {
                    list.add(eVar2.i(this));
                }
            }
            if (eVar.h(getName(), i11)) {
                int iE = i11 + eVar.e(getName(), i11);
                for (int i12 = 0; i12 < this.f42289i.size(); i12++) {
                    c cVar = this.f42289i.get(i12);
                    if (cVar instanceof om.f) {
                        ((om.f) cVar).e(eVar, iE, list, eVar2);
                    }
                }
            }
        }
    }

    @Override // om.f
    public <T> void f(T t11, wm.c<T> cVar) {
        km.s sVar = this.f42292l;
        if (sVar != null) {
            sVar.f(t11, cVar);
        }
    }

    @Override // jm.e
    public void g(RectF rectF, Matrix matrix, boolean z11) {
        this.f42284d.set(matrix);
        km.s sVar = this.f42292l;
        if (sVar != null) {
            this.f42284d.preConcat(sVar.i());
        }
        this.f42286f.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f42289i.size() - 1; size >= 0; size--) {
            c cVar = this.f42289i.get(size);
            if (cVar instanceof e) {
                ((e) cVar).g(this.f42286f, this.f42284d, z11);
                rectF.union(this.f42286f);
            }
        }
    }

    @Override // jm.c
    public String getName() {
        return this.f42287g;
    }

    @Override // jm.m
    public Path getPath() {
        this.f42284d.reset();
        km.s sVar = this.f42292l;
        if (sVar != null) {
            this.f42284d.set(sVar.i());
        }
        this.f42285e.reset();
        if (this.f42288h) {
            return this.f42285e;
        }
        for (int size = this.f42289i.size() - 1; size >= 0; size--) {
            c cVar = this.f42289i.get(size);
            if (cVar instanceof m) {
                this.f42285e.addPath(((m) cVar).getPath(), this.f42284d);
            }
        }
        return this.f42285e;
    }

    public List<c> k() {
        return this.f42289i;
    }

    List<m> l() {
        if (this.f42291k == null) {
            this.f42291k = new ArrayList();
            for (int i11 = 0; i11 < this.f42289i.size(); i11++) {
                c cVar = this.f42289i.get(i11);
                if (cVar instanceof m) {
                    this.f42291k.add((m) cVar);
                }
            }
        }
        return this.f42291k;
    }

    Matrix m() {
        km.s sVar = this.f42292l;
        if (sVar != null) {
            return sVar.i();
        }
        this.f42284d.reset();
        return this.f42284d;
    }

    d(a0 a0Var, rm.b bVar, String str, boolean z11, List<c> list, pm.n nVar) {
        this.f42281a = new k.b();
        this.f42282b = new RectF();
        this.f42283c = new vm.k();
        this.f42284d = new Matrix();
        this.f42285e = new Path();
        this.f42286f = new RectF();
        this.f42287g = str;
        this.f42290j = a0Var;
        this.f42288h = z11;
        this.f42289i = list;
        if (nVar != null) {
            km.s sVarB = nVar.b();
            this.f42292l = sVarB;
            sVarB.d(bVar);
            this.f42292l.e(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            c cVar = list.get(size);
            if (cVar instanceof j) {
                arrayList.add((j) cVar);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((j) arrayList.get(size2)).h(list.listIterator(list.size()));
        }
    }
}
