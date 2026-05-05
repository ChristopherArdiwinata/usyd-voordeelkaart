package km;

import java.util.List;

/* JADX INFO: compiled from: GradientColorKeyframeAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public class e extends g<qm.d> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final qm.d f44912i;

    public e(List<wm.a<qm.d>> list) {
        super(list);
        int iMax = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            qm.d dVar = list.get(i11).f84319b;
            if (dVar != null) {
                iMax = Math.max(iMax, dVar.f());
            }
        }
        this.f44912i = new qm.d(new float[iMax], new int[iMax]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // km.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public qm.d i(wm.a<qm.d> aVar, float f11) {
        this.f44912i.g(aVar.f84319b, aVar.f84320c, f11);
        return this.f44912i;
    }
}
