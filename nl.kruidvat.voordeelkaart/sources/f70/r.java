package f70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CancellableContinuation.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000e\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"T", "Lf70/n;", "Lf70/m;", "handler", "Ll30/j0;", "c", "(Lf70/n;Lf70/m;)V", "Lkotlin/coroutines/Continuation;", "delegate", "Lf70/p;", "b", "(Lkotlin/coroutines/Continuation;)Lf70/p;", "Lf70/g1;", "handle", "a", "(Lf70/n;Lf70/g1;)V", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r {
    public static final void a(n<?> nVar, g1 g1Var) {
        c(nVar, new h1(g1Var));
    }

    public static final <T> p<T> b(Continuation<? super T> continuation) {
        if (!(continuation instanceof k70.h)) {
            return new p<>(continuation, 1);
        }
        p<T> pVarJ = ((k70.h) continuation).j();
        if (pVarJ != null) {
            if (!pVarJ.Q()) {
                pVarJ = null;
            }
            if (pVarJ != null) {
                return pVarJ;
            }
        }
        return new p<>(continuation, 2);
    }

    public static final <T> void c(n<? super T> nVar, m mVar) {
        if (!(nVar instanceof p)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((p) nVar).I(mVar);
    }
}
