package m50;

import kotlin.reflect.jvm.internal.impl.protobuf.h;
import m50.a0;
import r50.a;
import s50.d;

/* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class f {
    public static final a0 a(o50.o proto, q50.d nameResolver, q50.h typeTable, boolean z11, boolean z12, boolean z13) {
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        kotlin.jvm.internal.s.i(typeTable, "typeTable");
        h.f<o50.o, a.d> propertySignature = r50.a.f64505d;
        kotlin.jvm.internal.s.h(propertySignature, "propertySignature");
        a.d dVar = (a.d) q50.f.a(proto, propertySignature);
        if (dVar == null) {
            return null;
        }
        if (z11) {
            d.a aVarC = s50.h.f67334a.c(proto, nameResolver, typeTable, z13);
            if (aVarC == null) {
                return null;
            }
            return a0.f49332b.b(aVarC);
        }
        if (!z12 || !dVar.E()) {
            return null;
        }
        a0.a aVar = a0.f49332b;
        a.c cVarY = dVar.y();
        kotlin.jvm.internal.s.h(cVarY, "getSyntheticMethod(...)");
        return aVar.c(nameResolver, cVarY);
    }

    public static /* synthetic */ a0 b(o50.o oVar, q50.d dVar, q50.h hVar, boolean z11, boolean z12, boolean z13, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        if ((i11 & 16) != 0) {
            z12 = false;
        }
        if ((i11 & 32) != 0) {
            z13 = true;
        }
        return a(oVar, dVar, hVar, z11, z12, z13);
    }
}
