package w50;

import java.util.Collection;

/* JADX INFO: compiled from: VisibilityUtil.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class x {
    public static final p40.b a(Collection<? extends p40.b> descriptors) {
        Integer numD;
        kotlin.jvm.internal.s.i(descriptors, "descriptors");
        descriptors.isEmpty();
        p40.b bVar = null;
        for (p40.b bVar2 : descriptors) {
            if (bVar == null || ((numD = p40.t.d(bVar.getVisibility(), bVar2.getVisibility())) != null && numD.intValue() < 0)) {
                bVar = bVar2;
            }
        }
        kotlin.jvm.internal.s.f(bVar);
        return bVar;
    }
}
