package f70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Supervisor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001aG\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00052\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006H\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lf70/b2;", "parent", "Lf70/a0;", "a", "(Lf70/b2;)Lf70/a0;", "R", "Lkotlin/Function2;", "Lf70/o0;", "Lkotlin/coroutines/Continuation;", "", "block", "c", "(Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w2 {
    public static final a0 a(b2 b2Var) {
        return new v2(b2Var);
    }

    public static /* synthetic */ a0 b(b2 b2Var, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            b2Var = null;
        }
        return a(b2Var);
    }

    public static final <R> Object c(z30.p<? super o0, ? super Continuation<? super R>, ? extends Object> pVar, Continuation<? super R> continuation) {
        u2 u2Var = new u2(continuation.getContext(), continuation);
        Object objD = l70.b.d(u2Var, u2Var, pVar);
        if (objD == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objD;
    }
}
