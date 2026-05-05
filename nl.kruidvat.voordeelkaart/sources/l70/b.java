package l70;

import com.adyen.threeds2.R;
import f70.c0;
import f70.h2;
import k70.a0;
import k70.l0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.internal.u0;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.TimeoutCancellationException;
import l30.u;
import l30.v;
import z30.p;

/* JADX INFO: compiled from: Undispatched.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u001aQ\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00022\u0006\u0010\u0005\u001a\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001aS\u0010\f\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0005\u001a\u00028\u00012\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0000¢\u0006\u0004\b\f\u0010\r\u001aS\u0010\u000e\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0005\u001a\u00028\u00012\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\r\u001a[\u0010\u0011\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00028\u00012\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0015\u001a\u00020\u000f*\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u0019\u001a\u00020\u0018*\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u000e\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"R", "T", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "receiver", "completion", "Ll30/j0;", "c", "(Lz30/p;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V", "Lk70/a0;", "block", "d", "(Lk70/a0;Ljava/lang/Object;Lz30/p;)Ljava/lang/Object;", "e", "", "alwaysRethrow", "f", "(Lk70/a0;ZLjava/lang/Object;Lz30/p;)Ljava/lang/Object;", "", "cause", "b", "(Lk70/a0;Ljava/lang/Throwable;)Z", "Lkotlinx/coroutines/DispatchException;", "", "a", "(Lk70/a0;Lkotlinx/coroutines/DispatchException;)Ljava/lang/Void;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    private static final Void a(a0<?> a0Var, DispatchException dispatchException) throws Throwable {
        a0Var.u0(new c0(dispatchException.getCause(), false, 2, null));
        throw dispatchException.getCause();
    }

    private static final boolean b(a0<?> a0Var, Throwable th2) {
        return ((th2 instanceof TimeoutCancellationException) && ((TimeoutCancellationException) th2).coroutine == a0Var) ? false : true;
    }

    public static final <R, T> void c(p<? super R, ? super Continuation<? super T>, ? extends Object> pVar, R r11, Continuation<? super T> continuation) {
        Continuation continuationA = h.a(continuation);
        try {
            p30.h context = continuationA.getContext();
            Object objI = l0.i(context, null);
            try {
                h.b(continuationA);
                Object objD = !(pVar instanceof kotlin.coroutines.jvm.internal.a) ? q30.b.d(pVar, r11, continuationA) : ((p) u0.f(pVar, 2)).invoke(r11, continuationA);
                l0.f(context, objI);
                if (objD != q30.b.f()) {
                    continuationA.resumeWith(u.b(objD));
                }
            } catch (Throwable th2) {
                l0.f(context, objI);
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            if (th instanceof DispatchException) {
                th = ((DispatchException) th).getCause();
            }
            u.Companion companion = u.INSTANCE;
            continuationA.resumeWith(u.b(v.a(th)));
        }
    }

    public static final <T, R> Object d(a0<? super T> a0Var, R r11, p<? super R, ? super Continuation<? super T>, ? extends Object> pVar) {
        return f(a0Var, true, r11, pVar);
    }

    public static final <T, R> Object e(a0<? super T> a0Var, R r11, p<? super R, ? super Continuation<? super T>, ? extends Object> pVar) {
        return f(a0Var, false, r11, pVar);
    }

    private static final <T, R> Object f(a0<? super T> a0Var, boolean z11, R r11, p<? super R, ? super Continuation<? super T>, ? extends Object> pVar) throws Throwable {
        Object c0Var;
        try {
            c0Var = !(pVar instanceof kotlin.coroutines.jvm.internal.a) ? q30.b.d(pVar, r11, a0Var) : ((p) u0.f(pVar, 2)).invoke(r11, a0Var);
        } catch (DispatchException e11) {
            a(a0Var, e11);
            throw new KotlinNothingValueException();
        } catch (Throwable th2) {
            c0Var = new c0(th2, false, 2, null);
        }
        if (c0Var == q30.b.f()) {
            return q30.b.f();
        }
        Object objW0 = a0Var.w0(c0Var);
        if (objW0 == h2.f27513b) {
            return q30.b.f();
        }
        a0Var.g1();
        if (!(objW0 instanceof c0)) {
            return h2.h(objW0);
        }
        if (z11 || b(a0Var, ((c0) objW0).cause)) {
            throw ((c0) objW0).cause;
        }
        if (c0Var instanceof c0) {
            throw ((c0) c0Var).cause;
        }
        return c0Var;
    }
}
