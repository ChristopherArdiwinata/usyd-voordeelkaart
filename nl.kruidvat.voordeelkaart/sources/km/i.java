package km;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: compiled from: PathKeyframe.java */
/* JADX INFO: loaded from: classes3.dex */
public class i extends wm.a<PointF> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Path f44916q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final wm.a<PointF> f44917r;

    public i(hm.f fVar, wm.a<PointF> aVar) {
        super(fVar, aVar.f84319b, aVar.f84320c, aVar.f84321d, aVar.f84322e, aVar.f84323f, aVar.f84324g, aVar.f84325h);
        this.f44917r = aVar;
        j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j() {
        T t11;
        T t12;
        T t13 = this.f84320c;
        boolean z11 = (t13 == 0 || (t12 = this.f84319b) == 0 || !((PointF) t12).equals(((PointF) t13).x, ((PointF) t13).y)) ? false : true;
        T t14 = this.f84319b;
        if (t14 == 0 || (t11 = this.f84320c) == 0 || z11) {
            return;
        }
        wm.a<PointF> aVar = this.f44917r;
        this.f44916q = vm.m.d((PointF) t14, (PointF) t11, aVar.f84332o, aVar.f84333p);
    }

    Path k() {
        return this.f44916q;
    }
}
