package pm;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: AnimatablePathValue.java */
/* JADX INFO: loaded from: classes3.dex */
public class e implements o<PointF, PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<wm.a<PointF>> f61634a;

    public e(List<wm.a<PointF>> list) {
        this.f61634a = list;
    }

    @Override // pm.o
    public km.a<PointF, PointF> a() {
        return this.f61634a.get(0).i() ? new km.k(this.f61634a) : new km.j(this.f61634a);
    }

    @Override // pm.o
    public List<wm.a<PointF>> b() {
        return this.f61634a;
    }

    @Override // pm.o
    public boolean g() {
        return this.f61634a.size() == 1 && this.f61634a.get(0).i();
    }
}
