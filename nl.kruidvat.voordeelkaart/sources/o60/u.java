package o60;

import k60.p2;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: TypeSystemContext.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class u {

    /* JADX INFO: compiled from: TypeSystemContext.kt */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56803a;

        static {
            int[] iArr = new int[p2.values().length];
            try {
                iArr[p2.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p2.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p2.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f56803a = iArr;
        }
    }

    public static final y a(p2 p2Var) {
        kotlin.jvm.internal.s.i(p2Var, "<this>");
        int i11 = a.f56803a[p2Var.ordinal()];
        if (i11 == 1) {
            return y.INV;
        }
        if (i11 == 2) {
            return y.IN;
        }
        if (i11 == 3) {
            return y.OUT;
        }
        throw new NoWhenBranchMatchedException();
    }
}
