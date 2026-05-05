package l60;

import k60.w1;
import l60.f;
import l60.g;

/* JADX INFO: compiled from: ClassicTypeCheckerState.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public static final w1 a(boolean z11, boolean z12, b typeSystemContext, f kotlinTypePreparator, g kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(typeSystemContext, "typeSystemContext");
        kotlin.jvm.internal.s.i(kotlinTypePreparator, "kotlinTypePreparator");
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new w1(z11, z12, false, true, typeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
    }

    public static /* synthetic */ w1 b(boolean z11, boolean z12, b bVar, f fVar, g gVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z12 = true;
        }
        if ((i11 & 4) != 0) {
            bVar = u.f46372a;
        }
        if ((i11 & 8) != 0) {
            fVar = f.a.f46345a;
        }
        if ((i11 & 16) != 0) {
            gVar = g.a.f46346a;
        }
        return a(z11, z12, bVar, fVar, gVar);
    }
}
