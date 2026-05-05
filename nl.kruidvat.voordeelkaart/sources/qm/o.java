package qm;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ShapeData.java */
/* JADX INFO: loaded from: classes3.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<om.a> f63448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PointF f63449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f63450c;

    public o(PointF pointF, boolean z11, List<om.a> list) {
        this.f63449b = pointF;
        this.f63450c = z11;
        this.f63448a = new ArrayList(list);
    }

    public List<om.a> a() {
        return this.f63448a;
    }

    public PointF b() {
        return this.f63449b;
    }

    public void c(o oVar, o oVar2, float f11) {
        if (this.f63449b == null) {
            this.f63449b = new PointF();
        }
        this.f63450c = oVar.d() || oVar2.d();
        if (oVar.a().size() != oVar2.a().size()) {
            vm.e.c("Curves must have the same number of control points. Shape 1: " + oVar.a().size() + "\tShape 2: " + oVar2.a().size());
        }
        int iMin = Math.min(oVar.a().size(), oVar2.a().size());
        if (this.f63448a.size() < iMin) {
            for (int size = this.f63448a.size(); size < iMin; size++) {
                this.f63448a.add(new om.a());
            }
        } else if (this.f63448a.size() > iMin) {
            for (int size2 = this.f63448a.size() - 1; size2 >= iMin; size2--) {
                List<om.a> list = this.f63448a;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFB = oVar.b();
        PointF pointFB2 = oVar2.b();
        f(vm.j.i(pointFB.x, pointFB2.x, f11), vm.j.i(pointFB.y, pointFB2.y, f11));
        for (int size3 = this.f63448a.size() - 1; size3 >= 0; size3--) {
            om.a aVar = oVar.a().get(size3);
            om.a aVar2 = oVar2.a().get(size3);
            PointF pointFA = aVar.a();
            PointF pointFB3 = aVar.b();
            PointF pointFC = aVar.c();
            PointF pointFA2 = aVar2.a();
            PointF pointFB4 = aVar2.b();
            PointF pointFC2 = aVar2.c();
            this.f63448a.get(size3).d(vm.j.i(pointFA.x, pointFA2.x, f11), vm.j.i(pointFA.y, pointFA2.y, f11));
            this.f63448a.get(size3).e(vm.j.i(pointFB3.x, pointFB4.x, f11), vm.j.i(pointFB3.y, pointFB4.y, f11));
            this.f63448a.get(size3).f(vm.j.i(pointFC.x, pointFC2.x, f11), vm.j.i(pointFC.y, pointFC2.y, f11));
        }
    }

    public boolean d() {
        return this.f63450c;
    }

    public void e(boolean z11) {
        this.f63450c = z11;
    }

    public void f(float f11, float f12) {
        if (this.f63449b == null) {
            this.f63449b = new PointF();
        }
        this.f63449b.set(f11, f12);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f63448a.size() + "closed=" + this.f63450c + '}';
    }

    public o() {
        this.f63448a = new ArrayList();
    }
}
