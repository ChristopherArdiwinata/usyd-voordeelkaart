package i50;

import java.util.List;
import k60.c2;
import k60.d2;
import k60.f2;
import k60.h0;
import k60.i0;
import k60.l2;
import k60.p2;
import k60.t0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;
import p40.l1;

/* JADX INFO: compiled from: RawProjectionComputer.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends h0 {

    /* JADX INFO: compiled from: RawProjectionComputer.kt */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36592a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.FLEXIBLE_LOWER_BOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.FLEXIBLE_UPPER_BOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.INFLEXIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f36592a = iArr;
        }
    }

    @Override // k60.h0
    public d2 a(l1 parameter, i0 typeAttr, c2 typeParameterUpperBoundEraser, t0 erasedUpperBound) {
        s.i(parameter, "parameter");
        s.i(typeAttr, "typeAttr");
        s.i(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        s.i(erasedUpperBound, "erasedUpperBound");
        if (!(typeAttr instanceof i50.a)) {
            return super.a(parameter, typeAttr, typeParameterUpperBoundEraser, erasedUpperBound);
        }
        i50.a aVarL = (i50.a) typeAttr;
        if (!aVarL.i()) {
            aVarL = aVarL.l(c.INFLEXIBLE);
        }
        int i11 = a.f36592a[aVarL.g().ordinal()];
        if (i11 == 1) {
            return new f2(p2.INVARIANT, erasedUpperBound);
        }
        if (i11 != 2 && i11 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (!parameter.k().b()) {
            return new f2(p2.INVARIANT, a60.e.m(parameter).I());
        }
        List<l1> parameters = erasedUpperBound.M0().getParameters();
        s.h(parameters, "getParameters(...)");
        if (!parameters.isEmpty()) {
            return new f2(p2.OUT_VARIANCE, erasedUpperBound);
        }
        d2 d2VarT = l2.t(parameter, aVarL);
        s.f(d2VarT);
        return d2VarT;
    }
}
