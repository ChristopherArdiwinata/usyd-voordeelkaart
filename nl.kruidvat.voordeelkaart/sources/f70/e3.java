package f70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u000bJ\u0019\u0010\u0015\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u001b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lf70/e3;", "T", "Lk70/a0;", "Lp30/h;", "context", "Lkotlin/coroutines/Continuation;", "uCont", "<init>", "(Lp30/h;Lkotlin/coroutines/Continuation;)V", "Ll30/j0;", "i1", "()V", "", "oldValue", "j1", "(Lp30/h;Ljava/lang/Object;)V", "", "h1", "()Z", "g1", "state", "Z0", "(Ljava/lang/Object;)V", "Ljava/lang/ThreadLocal;", "Ll30/s;", "e", "Ljava/lang/ThreadLocal;", "threadStateToRecover", "threadLocalIsSet", "Z", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e3<T> extends k70.a0<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ThreadLocal<l30.s<p30.h, Object>> threadStateToRecover;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public e3(p30.h hVar, Continuation<? super T> continuation) {
        f3 f3Var = f3.f27489a;
        super(hVar.get(f3Var) == null ? hVar.plus(f3Var) : hVar, continuation);
        this.threadStateToRecover = new ThreadLocal<>();
        if (continuation.getContext().get(p30.e.INSTANCE) instanceof k0) {
            return;
        }
        Object objI = k70.l0.i(hVar, null);
        k70.l0.f(hVar, objI);
        j1(hVar, objI);
    }

    private final void i1() {
        if (this.threadLocalIsSet) {
            l30.s<p30.h, Object> sVar = this.threadStateToRecover.get();
            if (sVar != null) {
                k70.l0.f(sVar.a(), sVar.b());
            }
            this.threadStateToRecover.remove();
        }
    }

    @Override // k70.a0, f70.a
    protected void Z0(Object state) {
        i1();
        Object objA = d0.a(state, this.uCont);
        Continuation<T> continuation = this.uCont;
        p30.h context = continuation.getContext();
        Object objI = k70.l0.i(context, null);
        e3<?> e3VarM = objI != k70.l0.f43397a ? i0.m(continuation, context, objI) : null;
        try {
            this.uCont.resumeWith(objA);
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

    @Override // k70.a0
    public void g1() {
        i1();
    }

    public final boolean h1() {
        boolean z11 = this.threadLocalIsSet && this.threadStateToRecover.get() == null;
        this.threadStateToRecover.remove();
        return !z11;
    }

    public final void j1(p30.h context, Object oldValue) {
        this.threadLocalIsSet = true;
        this.threadStateToRecover.set(l30.z.a(context, oldValue));
    }
}
