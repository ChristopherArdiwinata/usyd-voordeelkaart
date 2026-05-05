package f70;

import com.adyen.threeds2.R;
import java.util.concurrent.CancellationException;
import k70.CoroutineScope;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CoroutineScope.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u001c\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\r\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001aG\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\bH\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u0014\u001a\u00020\u0013*\u00020\u00002\u0010\b\u0002\u0010\u0012\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u0011¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u0019\u001a\u00020\u0013*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0011\u0010\u001b\u001a\u00020\u0013*\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001c\"\u001b\u0010!\u001a\u00020\u001d*\u00020\u00008F¢\u0006\f\u0012\u0004\b \u0010\u001c\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lf70/o0;", "Lp30/h;", "context", "i", "(Lf70/o0;Lp30/h;)Lf70/o0;", "b", "()Lf70/o0;", "R", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "block", "f", "(Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(Lp30/h;)Lf70/o0;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "Ll30/j0;", "d", "(Lf70/o0;Ljava/util/concurrent/CancellationException;)V", "", "message", "", "c", "(Lf70/o0;Ljava/lang/String;Ljava/lang/Throwable;)V", "g", "(Lf70/o0;)V", "", "h", "(Lf70/o0;)Z", "isActive$annotations", "isActive", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p0 {
    public static final o0 a(p30.h hVar) {
        if (hVar.get(b2.INSTANCE) == null) {
            hVar = hVar.plus(e2.b(null, 1, null));
        }
        return new CoroutineScope(hVar);
    }

    public static final o0 b() {
        return new CoroutineScope(w2.b(null, 1, null).plus(e1.c()));
    }

    public static final void c(o0 o0Var, String str, Throwable th2) {
        d(o0Var, p1.a(str, th2));
    }

    public static final void d(o0 o0Var, CancellationException cancellationException) {
        b2 b2Var = (b2) o0Var.getCoroutineContext().get(b2.INSTANCE);
        if (b2Var != null) {
            b2Var.k(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + o0Var).toString());
    }

    public static /* synthetic */ void e(o0 o0Var, CancellationException cancellationException, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cancellationException = null;
        }
        d(o0Var, cancellationException);
    }

    public static final <R> Object f(z30.p<? super o0, ? super Continuation<? super R>, ? extends Object> pVar, Continuation<? super R> continuation) {
        k70.a0 a0Var = new k70.a0(continuation.getContext(), continuation);
        Object objD = l70.b.d(a0Var, a0Var, pVar);
        if (objD == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objD;
    }

    public static final void g(o0 o0Var) {
        d2.j(o0Var.getCoroutineContext());
    }

    public static final boolean h(o0 o0Var) {
        b2 b2Var = (b2) o0Var.getCoroutineContext().get(b2.INSTANCE);
        if (b2Var != null) {
            return b2Var.e();
        }
        return true;
    }

    public static final o0 i(o0 o0Var, p30.h hVar) {
        return new CoroutineScope(o0Var.getCoroutineContext().plus(hVar));
    }
}
