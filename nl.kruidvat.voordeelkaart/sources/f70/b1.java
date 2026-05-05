package f70;

import com.adyen.threeds2.R;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.DispatchException;
import l30.u;

/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00060\u0002j\u0002`\u0003B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH ¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\fH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8 X \u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lf70/b1;", "T", "Lm70/h;", "Lkotlinx/coroutines/SchedulerTask;", "", "resumeMode", "<init>", "(I)V", "", "h", "()Ljava/lang/Object;", "takenState", "", "cause", "Ll30/j0;", "a", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "state", "f", "(Ljava/lang/Object;)Ljava/lang/Object;", "c", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "run", "()V", "exception", "g", "(Ljava/lang/Throwable;)V", "I", "Lkotlin/coroutines/Continuation;", "b", "()Lkotlin/coroutines/Continuation;", "delegate", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class b1<T> extends m70.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public int resumeMode;

    public b1(int i11) {
        this.resumeMode = i11;
    }

    public abstract Continuation<T> b();

    public Throwable c(Object state) {
        c0 c0Var = state instanceof c0 ? (c0) state : null;
        if (c0Var != null) {
            return c0Var.cause;
        }
        return null;
    }

    public final void g(Throwable exception) {
        m0.a(b().getContext(), new r0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", exception));
    }

    public abstract Object h();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Continuation<T> continuationB = b();
            kotlin.jvm.internal.s.g(continuationB, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            k70.h hVar = (k70.h) continuationB;
            Continuation<T> continuation = hVar.continuation;
            Object obj = hVar.countOrElement;
            p30.h context = continuation.getContext();
            Object objI = k70.l0.i(context, obj);
            b2 b2Var = null;
            e3<?> e3VarM = objI != k70.l0.f43397a ? i0.m(continuation, context, objI) : null;
            try {
                p30.h context2 = continuation.getContext();
                Object objH = h();
                Throwable thC = c(objH);
                if (thC == null && c1.b(this.resumeMode)) {
                    b2Var = (b2) context2.get(b2.INSTANCE);
                }
                if (b2Var != null && !b2Var.e()) {
                    CancellationException cancellationExceptionS = b2Var.S();
                    a(objH, cancellationExceptionS);
                    u.Companion companion = l30.u.INSTANCE;
                    continuation.resumeWith(l30.u.b(l30.v.a(cancellationExceptionS)));
                } else if (thC != null) {
                    u.Companion companion2 = l30.u.INSTANCE;
                    continuation.resumeWith(l30.u.b(l30.v.a(thC)));
                } else {
                    u.Companion companion3 = l30.u.INSTANCE;
                    continuation.resumeWith(l30.u.b(f(objH)));
                }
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
        } catch (DispatchException e11) {
            m0.a(b().getContext(), e11.getCause());
        } catch (Throwable th3) {
            g(th3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T f(Object state) {
        return state;
    }

    public void a(Object takenState, Throwable cause) {
    }
}
