package yb;

import com.adyen.threeds2.R;
import f70.b2;
import f70.e1;
import f70.k0;
import f70.o0;
import f70.p0;
import f70.q0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;

/* JADX INFO: compiled from: DeferredDispatch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lf70/o0;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "block", "Lf70/b2;", "a", "(Lf70/o0;Lz30/p;)Lf70/b2;", "coil-compose-core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {
    public static final b2 a(o0 o0Var, z30.p<? super o0, ? super Continuation<? super j0>, ? extends Object> pVar) {
        k0 k0VarE = o.e(o0Var.getCoroutineContext());
        return (k0VarE == null || s.e(k0VarE, e1.d())) ? f70.i.c(o0Var, e1.d(), q0.UNDISPATCHED, pVar) : f70.i.c(p0.a(new f(o0Var.getCoroutineContext())), new DeferredDispatchCoroutineDispatcher(k0VarE), q0.UNDISPATCHED, pVar);
    }
}
