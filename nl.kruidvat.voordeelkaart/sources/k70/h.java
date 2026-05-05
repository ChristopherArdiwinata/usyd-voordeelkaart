package k70;

import com.adyen.threeds2.R;
import f70.b1;
import f70.k1;
import f70.s0;
import f70.z2;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DispatchedContinuation.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00000\u0005B\u001d\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010!\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010&\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00028\u0000H\u0000¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001e\u00102\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b/\u00100\u0012\u0004\b1\u0010\u0010R\u0014\u00104\u001a\u00020\u001c8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b3\u00100R\u001a\u00106\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\u0014R\u001c\u00109\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0014\u0010$\u001a\u00020#8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0013\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0?8\u0002X\u0082\u0004¨\u0006A"}, d2 = {"Lk70/h;", "T", "Lf70/b1;", "Lkotlin/coroutines/jvm/internal/e;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lkotlin/coroutines/Continuation;", "Lf70/k0;", "dispatcher", "continuation", "<init>", "(Lf70/k0;Lkotlin/coroutines/Continuation;)V", "", "n", "()Z", "Ll30/j0;", "i", "()V", "p", "Lf70/p;", "j", "()Lf70/p;", "Lf70/n;", "", "q", "(Lf70/n;)Ljava/lang/Throwable;", "cause", "o", "(Ljava/lang/Throwable;)Z", "", "h", "()Ljava/lang/Object;", "Ll30/u;", "result", "resumeWith", "(Ljava/lang/Object;)V", "Lp30/h;", "context", "value", "k", "(Lp30/h;Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "d", "Lf70/k0;", "e", "Lkotlin/coroutines/Continuation;", "f", "Ljava/lang/Object;", "get_state$kotlinx_coroutines_core$annotations", "_state", "g", "countOrElement", "l", "reusableCancellableContinuation", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/e;", "callerFrame", "b", "()Lkotlin/coroutines/Continuation;", "delegate", "getContext", "()Lp30/h;", "Lkotlinx/atomicfu/AtomicRef;", "_reusableCancellableContinuation", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h<T> extends b1<T> implements kotlin.coroutines.jvm.internal.e, Continuation<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f43381h = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final f70.k0 dispatcher;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final Continuation<T> continuation;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public Object _state;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final Object countOrElement;

    /* JADX WARN: Multi-variable type inference failed */
    public h(f70.k0 k0Var, Continuation<? super T> continuation) {
        super(-1);
        this.dispatcher = k0Var;
        this.continuation = continuation;
        this._state = i.f43386a;
        this.countOrElement = l0.g(getContext());
    }

    private final f70.p<?> l() {
        Object obj = f43381h.get(this);
        if (obj instanceof f70.p) {
            return (f70.p) obj;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public kotlin.coroutines.jvm.internal.e getCallerFrame() {
        Continuation<T> continuation = this.continuation;
        if (continuation instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public p30.h getContext() {
        return this.continuation.getContext();
    }

    @Override // f70.b1
    public Object h() {
        Object obj = this._state;
        this._state = i.f43386a;
        return obj;
    }

    public final void i() {
        while (f43381h.get(this) == i.f43387b) {
        }
    }

    public final f70.p<T> j() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43381h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f43381h.set(this, i.f43387b);
                return null;
            }
            if (obj instanceof f70.p) {
                if (androidx.concurrent.futures.b.a(f43381h, this, obj, i.f43387b)) {
                    return (f70.p) obj;
                }
            } else if (obj != i.f43387b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final void k(p30.h context, T value) {
        this._state = value;
        this.resumeMode = 1;
        this.dispatcher.S1(context, this);
    }

    public final boolean n() {
        return f43381h.get(this) != null;
    }

    public final boolean o(Throwable cause) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43381h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            e0 e0Var = i.f43387b;
            if (kotlin.jvm.internal.s.e(obj, e0Var)) {
                if (androidx.concurrent.futures.b.a(f43381h, this, e0Var, cause)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (androidx.concurrent.futures.b.a(f43381h, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final void p() {
        i();
        f70.p<?> pVarL = l();
        if (pVarL != null) {
            pVarL.o();
        }
    }

    public final Throwable q(f70.n<?> continuation) {
        e0 e0Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43381h;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            e0Var = i.f43387b;
            if (obj != e0Var) {
                if (obj instanceof Throwable) {
                    if (androidx.concurrent.futures.b.a(f43381h, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!androidx.concurrent.futures.b.a(f43381h, this, e0Var, continuation));
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object result) {
        Object objB = f70.d0.b(result);
        if (i.d(this.dispatcher, getContext())) {
            this._state = objB;
            this.resumeMode = 0;
            i.c(this.dispatcher, getContext(), this);
            return;
        }
        k1 k1VarB = z2.f27578a.b();
        if (k1VarB.e2()) {
            this._state = objB;
            this.resumeMode = 0;
            k1VarB.a2(this);
            return;
        }
        k1VarB.c2(true);
        try {
            p30.h context = getContext();
            Object objI = l0.i(context, this.countOrElement);
            try {
                this.continuation.resumeWith(result);
                l30.j0 j0Var = l30.j0.f45804a;
                while (k1VarB.h2()) {
                }
            } finally {
                l0.f(context, objI);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public String toString() {
        return "DispatchedContinuation[" + this.dispatcher + ", " + s0.c(this.continuation) + ']';
    }

    @Override // f70.b1
    public Continuation<T> b() {
        return this;
    }
}
