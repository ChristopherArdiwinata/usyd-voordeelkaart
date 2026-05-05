package km;

import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: compiled from: SplitDimensionPathKeyframeAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public class n extends a<PointF, PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final PointF f44930i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final PointF f44931j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a<Float, Float> f44932k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final a<Float, Float> f44933l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected wm.c<Float> f44934m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected wm.c<Float> f44935n;

    public n(a<Float, Float> aVar, a<Float, Float> aVar2) {
        super(Collections.EMPTY_LIST);
        this.f44930i = new PointF();
        this.f44931j = new PointF();
        this.f44932k = aVar;
        this.f44933l = aVar2;
        n(f());
    }

    @Override // km.a
    public void n(float f11) {
        this.f44932k.n(f11);
        this.f44933l.n(f11);
        this.f44930i.set(this.f44932k.h().floatValue(), this.f44933l.h().floatValue());
        for (int i11 = 0; i11 < this.f44888a.size(); i11++) {
            this.f44888a.get(i11).a();
        }
    }

    @Override // km.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public PointF h() {
        return i(null, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // km.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public PointF i(wm.a<PointF> aVar, float f11) {
        Float fB;
        wm.a<Float> aVarB;
        wm.a<Float> aVarB2;
        Float fB2 = null;
        if (this.f44934m == null || (aVarB2 = this.f44932k.b()) == null) {
            fB = null;
        } else {
            Float f12 = aVarB2.f84325h;
            wm.c<Float> cVar = this.f44934m;
            float f13 = aVarB2.f84324g;
            fB = cVar.b(f13, f12 == null ? f13 : f12.floatValue(), aVarB2.f84319b, aVarB2.f84320c, this.f44932k.d(), this.f44932k.e(), this.f44932k.f());
        }
        if (this.f44935n != null && (aVarB = this.f44933l.b()) != null) {
            Float f14 = aVarB.f84325h;
            wm.c<Float> cVar2 = this.f44935n;
            float f15 = aVarB.f84324g;
            fB2 = cVar2.b(f15, f14 == null ? f15 : f14.floatValue(), aVarB.f84319b, aVarB.f84320c, this.f44933l.d(), this.f44933l.e(), this.f44933l.f());
        }
        if (fB == null) {
            this.f44931j.set(this.f44930i.x, 0.0f);
        } else {
            this.f44931j.set(fB.floatValue(), 0.0f);
        }
        if (fB2 == null) {
            PointF pointF = this.f44931j;
            pointF.set(pointF.x, this.f44930i.y);
        } else {
            PointF pointF2 = this.f44931j;
            pointF2.set(pointF2.x, fB2.floatValue());
        }
        return this.f44931j;
    }

    public void t(wm.c<Float> cVar) {
        wm.c<Float> cVar2 = this.f44934m;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.f44934m = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }

    public void u(wm.c<Float> cVar) {
        wm.c<Float> cVar2 = this.f44935n;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.f44935n = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }
}
