package rm;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import hm.a0;
import hm.g0;
import java.util.Collections;
import java.util.List;
import qm.q;

/* JADX INFO: compiled from: ShapeLayer.java */
/* JADX INFO: loaded from: classes3.dex */
public class g extends b {
    private final jm.d E;
    private final c F;
    private km.c G;

    g(a0 a0Var, e eVar, c cVar, hm.f fVar) {
        super(a0Var, eVar);
        this.F = cVar;
        jm.d dVar = new jm.d(a0Var, this, new q("__container", eVar.o(), false), fVar);
        this.E = dVar;
        List<jm.c> list = Collections.EMPTY_LIST;
        dVar.b(list, list);
        if (z() != null) {
            this.G = new km.c(this, this, z());
        }
    }

    @Override // rm.b
    protected void I(om.e eVar, int i11, List<om.e> list, om.e eVar2) {
        this.E.e(eVar, i11, list, eVar2);
    }

    @Override // rm.b, om.f
    public <T> void f(T t11, wm.c<T> cVar) {
        km.c cVar2;
        km.c cVar3;
        km.c cVar4;
        km.c cVar5;
        km.c cVar6;
        super.f(t11, cVar);
        if (t11 == g0.f35442e && (cVar6 = this.G) != null) {
            cVar6.c(cVar);
            return;
        }
        if (t11 == g0.J && (cVar5 = this.G) != null) {
            cVar5.f(cVar);
            return;
        }
        if (t11 == g0.K && (cVar4 = this.G) != null) {
            cVar4.d(cVar);
            return;
        }
        if (t11 == g0.L && (cVar3 = this.G) != null) {
            cVar3.e(cVar);
        } else {
            if (t11 != g0.M || (cVar2 = this.G) == null) {
                return;
            }
            cVar2.g(cVar);
        }
    }

    @Override // rm.b, jm.e
    public void g(RectF rectF, Matrix matrix, boolean z11) {
        super.g(rectF, matrix, z11);
        this.E.g(rectF, this.f66025o, z11);
    }

    @Override // rm.b
    void u(@NonNull Canvas canvas, Matrix matrix, int i11, vm.b bVar) {
        km.c cVar = this.G;
        if (cVar != null) {
            bVar = cVar.b(matrix, i11);
        }
        this.E.c(canvas, matrix, i11, bVar);
    }

    @Override // rm.b
    public qm.a x() {
        qm.a aVarX = super.x();
        return aVarX != null ? aVarX : this.F.x();
    }
}
