package m40;

import java.util.Set;
import kotlin.collections.u;

/* JADX INFO: compiled from: CompanionObjectMappingUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class e {
    public static final boolean a(d dVar, p40.e classDescriptor) {
        kotlin.jvm.internal.s.i(dVar, "<this>");
        kotlin.jvm.internal.s.i(classDescriptor, "classDescriptor");
        if (!w50.i.x(classDescriptor)) {
            return false;
        }
        Set<t50.b> setB = dVar.b();
        t50.b bVarN = a60.e.n(classDescriptor);
        return u.h0(setB, bVarN != null ? bVarN.e() : null);
    }
}
