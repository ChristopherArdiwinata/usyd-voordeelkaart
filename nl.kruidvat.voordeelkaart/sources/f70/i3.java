package f70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Yield.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Ll30/j0;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i3 {
    public static final Object a(Continuation<? super l30.j0> continuation) {
        Object objF;
        p30.h context = continuation.getContext();
        d2.j(context);
        Continuation continuationC = q30.b.c(continuation);
        k70.h hVar = continuationC instanceof k70.h ? (k70.h) continuationC : null;
        if (hVar == null) {
            objF = l30.j0.f45804a;
        } else {
            if (k70.i.d(hVar.dispatcher, context)) {
                hVar.k(context, l30.j0.f45804a);
            } else {
                h3 h3Var = new h3();
                p30.h hVarPlus = context.plus(h3Var);
                l30.j0 j0Var = l30.j0.f45804a;
                hVar.k(hVarPlus, j0Var);
                objF = (!h3Var.dispatcherWasUnconfined || k70.i.e(hVar)) ? q30.b.f() : j0Var;
            }
            objF = q30.b.f();
        }
        if (objF == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objF == q30.b.f() ? objF : l30.j0.f45804a;
    }
}
