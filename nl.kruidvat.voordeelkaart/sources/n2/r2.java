package n2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import u5.ProgressBarRangeInfo;

/* JADX INFO: compiled from: ProgressSemantics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u001a5\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lo4/m;", "", "value", "Lf40/c;", "valueRange", "", "steps", "d", "(Lo4/m;FLf40/c;I)Lo4/m;", "c", "(Lo4/m;)Lo4/m;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r2 {
    public static final o4.m c(o4.m mVar) {
        return u5.w.c(mVar, true, new z30.l() { // from class: n2.q2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return r2.f((u5.i0) obj);
            }
        });
    }

    public static final o4.m d(o4.m mVar, final float f11, final f40.c<Float> cVar, final int i11) {
        return u5.w.c(mVar, true, new z30.l() { // from class: n2.p2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return r2.e(f11, cVar, i11, (u5.i0) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(float f11, f40.c cVar, int i11, u5.i0 i0Var) {
        u5.g0.o0(i0Var, new ProgressBarRangeInfo(((Number) f40.k.r(Float.valueOf(f11), cVar)).floatValue(), cVar, i11));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(u5.i0 i0Var) {
        u5.g0.o0(i0Var, ProgressBarRangeInfo.INSTANCE.a());
        return l30.j0.f45804a;
    }
}
