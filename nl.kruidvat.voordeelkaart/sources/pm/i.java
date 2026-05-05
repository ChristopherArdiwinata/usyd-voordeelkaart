package pm;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: AnimatableSplitDimensionPathValue.java */
/* JADX INFO: loaded from: classes3.dex */
public class i implements o<PointF, PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f61635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f61636b;

    public i(b bVar, b bVar2) {
        this.f61635a = bVar;
        this.f61636b = bVar2;
    }

    @Override // pm.o
    public km.a<PointF, PointF> a() {
        return new km.n(this.f61635a.a(), this.f61636b.a());
    }

    @Override // pm.o
    public List<wm.a<PointF>> b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // pm.o
    public boolean g() {
        return this.f61635a.g() && this.f61636b.g();
    }
}
