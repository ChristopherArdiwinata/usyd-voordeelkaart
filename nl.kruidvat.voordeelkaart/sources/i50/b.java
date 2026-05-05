package i50;

import k60.k2;
import kotlin.collections.a1;
import kotlin.jvm.internal.s;
import p40.l1;

/* JADX INFO: compiled from: JavaTypeAttributes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public static final a a(k2 k2Var, boolean z11, boolean z12, l1 l1Var) {
        s.i(k2Var, "<this>");
        return new a(k2Var, null, z12, z11, l1Var != null ? a1.c(l1Var) : null, null, 34, null);
    }

    public static /* synthetic */ a b(k2 k2Var, boolean z11, boolean z12, l1 l1Var, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        if ((i11 & 2) != 0) {
            z12 = false;
        }
        if ((i11 & 4) != 0) {
            l1Var = null;
        }
        return a(k2Var, z11, z12, l1Var);
    }
}
