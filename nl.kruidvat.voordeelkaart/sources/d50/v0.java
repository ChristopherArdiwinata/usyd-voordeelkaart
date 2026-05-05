package d50;

import java.util.Iterator;
import p40.w1;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class v0 {
    public static final q40.c a(g50.k c11, k50.c0 wildcardType) {
        q40.c next;
        kotlin.jvm.internal.s.i(c11, "c");
        kotlin.jvm.internal.s.i(wildcardType, "wildcardType");
        if (wildcardType.x() == null) {
            throw new IllegalArgumentException("Nullability annotations on unbounded wildcards aren't supported");
        }
        Iterator<q40.c> it = new g50.g(c11, wildcardType, false, 4, null).iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            q40.c cVar = next;
            for (t50.c cVar2 : b0.e()) {
                if (kotlin.jvm.internal.s.e(cVar.e(), cVar2)) {
                    break loop0;
                }
            }
        }
        return next;
    }

    public static final boolean b(p40.b memberDescriptor) {
        kotlin.jvm.internal.s.i(memberDescriptor, "memberDescriptor");
        return (memberDescriptor instanceof p40.z) && kotlin.jvm.internal.s.e(memberDescriptor.H(f50.e.Z), Boolean.TRUE);
    }

    public static final boolean c(e0 javaTypeEnhancementState) {
        kotlin.jvm.internal.s.i(javaTypeEnhancementState, "javaTypeEnhancementState");
        return javaTypeEnhancementState.b().invoke(b0.d()) == p0.STRICT;
    }

    public static final p40.u d(w1 w1Var) {
        kotlin.jvm.internal.s.i(w1Var, "<this>");
        p40.u uVarG = y.g(w1Var);
        kotlin.jvm.internal.s.h(uVarG, "toDescriptorVisibility(...)");
        return uVarG;
    }
}
