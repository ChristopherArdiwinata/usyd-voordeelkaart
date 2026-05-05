package f70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: AbstractCoroutine.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u0005B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0004¢\u0006\u0004\b\u001b\u0010\u0010J\u001b\u0010\u001e\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c¢\u0006\u0004\b\u001e\u0010\u0010J\u0019\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001f\u0010\u0010J\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0011H\u0000¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0016H\u0010¢\u0006\u0004\b#\u0010\u0018JG\u0010*\u001a\u00020\u000e\"\u0004\b\u0001\u0010$2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00028\u00012\"\u0010)\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00190(¢\u0006\u0004\b*\u0010+R\u001d\u00102\u001a\u00020\u00068\u0006¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u00101\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010/R\u0014\u00107\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00068"}, d2 = {"Lf70/a;", "T", "Lf70/g2;", "Lf70/b2;", "Lkotlin/coroutines/Continuation;", "Lf70/o0;", "Lp30/h;", "parentContext", "", "initParentJob", "active", "<init>", "(Lp30/h;ZZ)V", "value", "Ll30/j0;", "e1", "(Ljava/lang/Object;)V", "", "cause", "handled", "a1", "(Ljava/lang/Throwable;Z)V", "", "J", "()Ljava/lang/String;", "", "state", "F0", "Ll30/u;", "result", "resumeWith", "Z0", "exception", "j0", "(Ljava/lang/Throwable;)V", "x0", "R", "Lf70/q0;", "start", "receiver", "Lkotlin/Function2;", "block", "f1", "(Lf70/q0;Ljava/lang/Object;Lz30/p;)V", "c", "Lp30/h;", "getContext", "()Lp30/h;", "getContext$annotations", "()V", "context", "getCoroutineContext", "coroutineContext", "e", "()Z", "isActive", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class a<T> extends g2 implements b2, Continuation<T>, o0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p30.h context;

    public a(p30.h hVar, boolean z11, boolean z12) {
        super(z12);
        if (z11) {
            k0((b2) hVar.get(b2.INSTANCE));
        }
        this.context = hVar.plus(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f70.g2
    protected final void F0(Object state) {
        if (!(state instanceof c0)) {
            e1(state);
        } else {
            c0 c0Var = (c0) state;
            a1(c0Var.cause, c0Var.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // f70.g2
    public String J() {
        return s0.a(this) + " was cancelled";
    }

    protected void Z0(Object state) {
        q(state);
    }

    @Override // f70.g2, f70.b2
    public boolean e() {
        return super.e();
    }

    public final <R> void f1(q0 start, R receiver, z30.p<? super R, ? super Continuation<? super T>, ? extends Object> block) {
        start.b(block, receiver, this);
    }

    @Override // kotlin.coroutines.Continuation
    public final p30.h getContext() {
        return this.context;
    }

    @Override // f70.o0
    public p30.h getCoroutineContext() {
        return this.context;
    }

    @Override // f70.g2
    public final void j0(Throwable exception) {
        m0.a(this.context, exception);
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object result) {
        Object objW0 = w0(d0.b(result));
        if (objW0 == h2.f27513b) {
            return;
        }
        Z0(objW0);
    }

    @Override // f70.g2
    public String x0() {
        String strG = i0.g(this.context);
        if (strG == null) {
            return super.x0();
        }
        return '\"' + strG + "\":" + super.x0();
    }

    protected void e1(T value) {
    }

    protected void a1(Throwable cause, boolean handled) {
    }
}
