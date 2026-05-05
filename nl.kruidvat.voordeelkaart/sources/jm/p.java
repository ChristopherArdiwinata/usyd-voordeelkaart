package jm;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import hm.a0;
import hm.g0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import km.a;

/* JADX INFO: compiled from: RepeaterContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class p implements e, m, j, a.b, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matrix f42380a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f42381b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0 f42382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final rm.b f42383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f42384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f42385f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final km.a<Float, Float> f42386g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final km.a<Float, Float> f42387h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final km.s f42388i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f42389j;

    public p(a0 a0Var, rm.b bVar, qm.m mVar) {
        this.f42382c = a0Var;
        this.f42383d = bVar;
        this.f42384e = mVar.c();
        this.f42385f = mVar.f();
        km.d dVarA = mVar.b().a();
        this.f42386g = dVarA;
        bVar.j(dVarA);
        dVarA.a(this);
        km.d dVarA2 = mVar.d().a();
        this.f42387h = dVarA2;
        bVar.j(dVarA2);
        dVarA2.a(this);
        km.s sVarB = mVar.e().b();
        this.f42388i = sVarB;
        sVarB.d(bVar);
        sVarB.e(this);
    }

    @Override // km.a.b
    public void a() {
        this.f42382c.invalidateSelf();
    }

    @Override // jm.c
    public void b(List<c> list, List<c> list2) {
        this.f42389j.b(list, list2);
    }

    @Override // jm.e
    public void c(Canvas canvas, Matrix matrix, int i11, vm.b bVar) {
        float fFloatValue = this.f42386g.h().floatValue();
        float fFloatValue2 = this.f42387h.h().floatValue();
        float fFloatValue3 = this.f42388i.l().h().floatValue() / 100.0f;
        float fFloatValue4 = this.f42388i.h().h().floatValue() / 100.0f;
        for (int i12 = ((int) fFloatValue) - 1; i12 >= 0; i12--) {
            this.f42380a.set(matrix);
            float f11 = i12;
            this.f42380a.preConcat(this.f42388i.j(f11 + fFloatValue2));
            this.f42389j.c(canvas, this.f42380a, (int) (i11 * vm.j.i(fFloatValue3, fFloatValue4, f11 / fFloatValue)), bVar);
        }
    }

    @Override // om.f
    public void e(om.e eVar, int i11, List<om.e> list, om.e eVar2) {
        vm.j.k(eVar, i11, list, eVar2, this);
        for (int i12 = 0; i12 < this.f42389j.k().size(); i12++) {
            c cVar = this.f42389j.k().get(i12);
            if (cVar instanceof k) {
                vm.j.k(eVar, i11, list, eVar2, (k) cVar);
            }
        }
    }

    @Override // om.f
    public <T> void f(T t11, wm.c<T> cVar) {
        if (this.f42388i.f(t11, cVar)) {
            return;
        }
        if (t11 == g0.f35461x) {
            this.f42386g.o(cVar);
        } else if (t11 == g0.f35462y) {
            this.f42387h.o(cVar);
        }
    }

    @Override // jm.e
    public void g(RectF rectF, Matrix matrix, boolean z11) {
        this.f42389j.g(rectF, matrix, z11);
    }

    @Override // jm.c
    public String getName() {
        return this.f42384e;
    }

    @Override // jm.m
    public Path getPath() {
        Path path = this.f42389j.getPath();
        this.f42381b.reset();
        float fFloatValue = this.f42386g.h().floatValue();
        float fFloatValue2 = this.f42387h.h().floatValue();
        for (int i11 = ((int) fFloatValue) - 1; i11 >= 0; i11--) {
            this.f42380a.set(this.f42388i.j(i11 + fFloatValue2));
            this.f42381b.addPath(path, this.f42380a);
        }
        return this.f42381b;
    }

    @Override // jm.j
    public void h(ListIterator<c> listIterator) {
        if (this.f42389j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f42389j = new d(this.f42382c, this.f42383d, "Repeater", this.f42385f, arrayList, null);
    }
}
