package f70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.u;

/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\u000b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000e\"\u0018\u0010\u0011\u001a\u00020\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0018\u0010\u0013\u001a\u00020\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, d2 = {"T", "Lf70/b1;", "", "mode", "Ll30/j0;", "a", "(Lf70/b1;I)V", "Lkotlin/coroutines/Continuation;", "delegate", "", "undispatched", "d", "(Lf70/b1;Lkotlin/coroutines/Continuation;Z)V", "e", "(Lf70/b1;)V", "b", "(I)Z", "isCancellableMode", "c", "isReusableMode", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c1 {
    public static final <T> void a(b1<? super T> b1Var, int i11) {
        Continuation<? super T> continuationB = b1Var.b();
        boolean z11 = i11 == 4;
        if (z11 || !(continuationB instanceof k70.h) || b(i11) != b(b1Var.resumeMode)) {
            d(b1Var, continuationB, z11);
            return;
        }
        k70.h hVar = (k70.h) continuationB;
        k0 k0Var = hVar.dispatcher;
        p30.h context = hVar.getContext();
        if (k70.i.d(k0Var, context)) {
            k70.i.c(k0Var, context, b1Var);
        } else {
            e(b1Var);
        }
    }

    public static final boolean b(int i11) {
        return i11 == 1 || i11 == 2;
    }

    public static final boolean c(int i11) {
        return i11 == 2;
    }

    public static final <T> void d(b1<? super T> b1Var, Continuation<? super T> continuation, boolean z11) {
        Object objF;
        Object objH = b1Var.h();
        Throwable thC = b1Var.c(objH);
        if (thC != null) {
            u.Companion companion = l30.u.INSTANCE;
            objF = l30.v.a(thC);
        } else {
            u.Companion companion2 = l30.u.INSTANCE;
            objF = b1Var.f(objH);
        }
        Object objB = l30.u.b(objF);
        if (!z11) {
            continuation.resumeWith(objB);
            return;
        }
        kotlin.jvm.internal.s.g(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        k70.h hVar = (k70.h) continuation;
        Continuation<T> continuation2 = hVar.continuation;
        Object obj = hVar.countOrElement;
        p30.h context = continuation2.getContext();
        Object objI = k70.l0.i(context, obj);
        e3<?> e3VarM = objI != k70.l0.f43397a ? i0.m(continuation2, context, objI) : null;
        try {
            hVar.continuation.resumeWith(objB);
            l30.j0 j0Var = l30.j0.f45804a;
            if (e3VarM == null || e3VarM.h1()) {
                k70.l0.f(context, objI);
            }
        } catch (Throwable th2) {
            if (e3VarM == null || e3VarM.h1()) {
                k70.l0.f(context, objI);
            }
            throw th2;
        }
    }

    private static final void e(b1<?> b1Var) {
        k1 k1VarB = z2.f27578a.b();
        if (k1VarB.e2()) {
            k1VarB.a2(b1Var);
            return;
        }
        k1VarB.c2(true);
        try {
            d(b1Var, b1Var.b(), true);
            do {
            } while (k1VarB.h2());
        } finally {
            try {
            } finally {
            }
        }
    }
}
