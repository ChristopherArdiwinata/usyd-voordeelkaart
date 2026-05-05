package k60;

/* JADX INFO: compiled from: ErasureProjectionComputer.kt */
/* JADX INFO: loaded from: classes5.dex */
public class h0 {
    public static /* synthetic */ d2 b(h0 h0Var, p40.l1 l1Var, i0 i0Var, c2 c2Var, t0 t0Var, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: computeProjection");
        }
        if ((i11 & 8) != 0) {
            t0Var = c2Var.e(l1Var, i0Var);
        }
        return h0Var.a(l1Var, i0Var, c2Var, t0Var);
    }

    public d2 a(p40.l1 parameter, i0 typeAttr, c2 typeParameterUpperBoundEraser, t0 erasedUpperBound) {
        kotlin.jvm.internal.s.i(parameter, "parameter");
        kotlin.jvm.internal.s.i(typeAttr, "typeAttr");
        kotlin.jvm.internal.s.i(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        kotlin.jvm.internal.s.i(erasedUpperBound, "erasedUpperBound");
        return new f2(p2.OUT_VARIANCE, erasedUpperBound);
    }
}
