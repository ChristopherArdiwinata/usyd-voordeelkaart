package f70;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import f70.m;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CompletionHandlerException;

/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\u00060\u0004j\u0002`\u00052\u00020\u0006B\u001d\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u00162\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u000fJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010'J[\u0010/\u001a\u0004\u0018\u00010\u001e\"\u0004\b\u0001\u0010(2\u0006\u0010\"\u001a\u00020)2\u0006\u0010*\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\t2 \u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+2\b\u0010.\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b/\u00100JK\u00102\u001a\u0004\u0018\u000101\"\u0004\b\u0001\u0010(2\u0006\u0010*\u001a\u00028\u00012\b\u0010.\u001a\u0004\u0018\u00010\u001e2 \u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00105\u001a\u0002042\b\u0010*\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0016H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0016H\u0016¢\u0006\u0004\b9\u00108J\u000f\u0010:\u001a\u00020\rH\u0001¢\u0006\u0004\b:\u0010\u000fJ\u0011\u0010;\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\b;\u0010<J!\u0010>\u001a\u00020\u00162\b\u0010=\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0010¢\u0006\u0004\b>\u0010?J\u0019\u0010@\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b@\u0010\u0013J\u0017\u0010A\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\bA\u0010BJ\u001f\u0010D\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020C2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bD\u0010EJC\u0010G\u001a\u00020\u0016\"\u0004\b\u0001\u0010(2\u001e\u0010-\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00160+2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010F\u001a\u00028\u0001¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020\u00102\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bK\u0010LJ\u0011\u0010M\u001a\u0004\u0018\u00010\u001eH\u0001¢\u0006\u0004\bM\u0010<J\u000f\u0010N\u001a\u00020\u0016H\u0000¢\u0006\u0004\bN\u00108J\u001d\u0010Q\u001a\u00020\u00162\f\u0010P\u001a\b\u0012\u0004\u0012\u00028\u00000OH\u0016¢\u0006\u0004\bQ\u0010!J-\u0010(\u001a\u00020\u00162\u0006\u0010F\u001a\u00028\u00002\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010RH\u0016¢\u0006\u0004\b(\u0010SJC\u0010T\u001a\u00020\u0016\"\b\b\u0001\u0010(*\u00028\u00002\u0006\u0010F\u001a\u00028\u00012 \u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+H\u0016¢\u0006\u0004\bT\u0010UJ#\u0010W\u001a\u00020\u00162\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010V\u001a\u00020\tH\u0016¢\u0006\u0004\bW\u0010XJ)\u0010Z\u001a\u00020\u00162\u0018\u0010\u001f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00160Rj\u0002`YH\u0016¢\u0006\u0004\bZ\u0010[J\u0017\u0010\\\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020CH\u0000¢\u0006\u0004\b\\\u0010]JI\u0010\u0001\u001a\u00020\u0016\"\u0004\b\u0001\u0010(2\u0006\u0010*\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\t2\"\b\u0002\u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+H\u0000¢\u0006\u0004\b\u0001\u0010^J\u000f\u0010_\u001a\u00020\u0016H\u0000¢\u0006\u0004\b_\u00108JO\u0010`\u001a\u0004\u0018\u00010\u001e\"\b\b\u0001\u0010(*\u00028\u00002\u0006\u0010F\u001a\u00028\u00012\b\u0010.\u001a\u0004\u0018\u00010\u001e2 \u0010-\u001a\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0016\u0018\u00010+H\u0016¢\u0006\u0004\b`\u0010aJ\u0019\u0010c\u001a\u0004\u0018\u00010\u001e2\u0006\u0010b\u001a\u00020\u0010H\u0016¢\u0006\u0004\bc\u0010dJ\u0017\u0010f\u001a\u00020\u00162\u0006\u0010e\u001a\u00020\u001eH\u0016¢\u0006\u0004\bf\u0010!J\u001b\u0010h\u001a\u00020\u0016*\u00020g2\u0006\u0010F\u001a\u00028\u0000H\u0016¢\u0006\u0004\bh\u0010iJ\u001f\u0010j\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\bj\u0010kJ\u001b\u0010l\u001a\u0004\u0018\u00010\u00102\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\bl\u0010mJ\u000f\u0010o\u001a\u00020nH\u0016¢\u0006\u0004\bo\u0010pJ\u000f\u0010q\u001a\u00020nH\u0014¢\u0006\u0004\bq\u0010pR \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\bW\u0010r\u001a\u0004\bs\u0010tR\u001a\u0010y\u001a\u00020,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\u0016\u0010{\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bz\u0010\u001dR\u0014\u0010}\u001a\u00020n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b|\u0010pR\u0016\u0010\"\u001a\u0004\u0018\u00010\u001e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b~\u0010<R\u0014\u0010\u007f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bu\u0010\u000fR\u0016\u0010\u0081\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010\u000fR\u001f\u0010\u0084\u0001\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\r\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004R\u0015\u0010\u0088\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u0087\u00018\u0002X\u0082\u0004R\u0015\u0010\u0089\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0087\u00018\u0002X\u0082\u0004¨\u0006\u008a\u0001"}, d2 = {"Lf70/p;", "T", "Lf70/b1;", "Lf70/n;", "Lkotlin/coroutines/jvm/internal/e;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lf70/g3;", "Lkotlin/coroutines/Continuation;", "delegate", "", "resumeMode", "<init>", "(Lkotlin/coroutines/Continuation;I)V", "", "J", "()Z", "", "cause", "n", "(Ljava/lang/Throwable;)Z", "Lk70/b0;", "segment", "Ll30/j0;", "m", "(Lk70/b0;Ljava/lang/Throwable;)V", "Y", "W", "Lf70/g1;", m20.a.f49006c, "()Lf70/g1;", "", "handler", "E", "(Ljava/lang/Object;)V", "state", "K", "(Ljava/lang/Object;Ljava/lang/Object;)V", "mode", "q", "(I)V", "R", "Lf70/o2;", "proposedUpdate", "Lkotlin/Function3;", "Lp30/h;", "onCancellation", "idempotent", "V", "(Lf70/o2;Ljava/lang/Object;ILz30/q;Ljava/lang/Object;)Ljava/lang/Object;", "Lk70/e0;", "X", "(Ljava/lang/Object;Ljava/lang/Object;Lz30/q;)Lk70/e0;", "", "j", "(Ljava/lang/Object;)Ljava/lang/Void;", "p", "()V", "B", "Q", "h", "()Ljava/lang/Object;", "takenState", "a", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "G", "N", "(Ljava/lang/Throwable;)V", "Lf70/m;", "k", "(Lf70/m;Ljava/lang/Throwable;)V", "value", "l", "(Lz30/q;Ljava/lang/Throwable;Ljava/lang/Object;)V", "Lf70/b2;", "parent", "r", "(Lf70/b2;)Ljava/lang/Throwable;", "u", "O", "Ll30/u;", "result", "resumeWith", "Lkotlin/Function1;", "(Ljava/lang/Object;Lz30/l;)V", "M", "(Ljava/lang/Object;Lz30/q;)V", "index", "d", "(Lk70/b0;I)V", "Lkotlinx/coroutines/CompletionHandler;", "v", "(Lz30/l;)V", "I", "(Lf70/m;)V", "(Ljava/lang/Object;ILz30/q;)V", "o", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Ljava/lang/Object;Ljava/lang/Object;Lz30/q;)Ljava/lang/Object;", "exception", "C", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "token", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "Lf70/k0;", "F", "(Lf70/k0;Ljava/lang/Object;)V", "f", "(Ljava/lang/Object;)Ljava/lang/Object;", "c", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "", "toString", "()Ljava/lang/String;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "Lkotlin/coroutines/Continuation;", "b", "()Lkotlin/coroutines/Continuation;", "e", "Lp30/h;", "getContext", "()Lp30/h;", "context", "t", "parentHandle", "x", "stateDebugRepresentation", "w", "isActive", "s", "isCompleted", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/e;", "callerFrame", "Lkotlinx/atomicfu/AtomicInt;", "_decisionAndIndex", "Lkotlinx/atomicfu/AtomicRef;", "_state", "_parentHandle", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class p<T> extends b1<T> implements n<T>, kotlin.coroutines.jvm.internal.e, g3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f27548f = AtomicIntegerFieldUpdater.newUpdater(p.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f27549g = AtomicReferenceFieldUpdater.newUpdater(p.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f27550h = AtomicReferenceFieldUpdater.newUpdater(p.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Continuation<T> delegate;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final p30.h context;

    /* JADX WARN: Multi-variable type inference failed */
    public p(Continuation<? super T> continuation, int i11) {
        super(i11);
        this.delegate = continuation;
        this.context = continuation.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = d.f27472a;
    }

    private final g1 D() {
        b2 b2Var = (b2) getContext().get(b2.INSTANCE);
        if (b2Var == null) {
            return null;
        }
        g1 g1VarM = e2.m(b2Var, false, new t(this), 1, null);
        androidx.concurrent.futures.b.a(f27550h, this, null, g1VarM);
        return g1VarM;
    }

    private final void E(Object handler) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f27549g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof d) {
                if (androidx.concurrent.futures.b.a(f27549g, this, obj, handler)) {
                    return;
                }
            } else if ((obj instanceof m) || (obj instanceof k70.b0)) {
                K(handler, obj);
            } else {
                if (obj instanceof c0) {
                    c0 c0Var = (c0) obj;
                    if (!c0Var.c()) {
                        K(handler, obj);
                    }
                    if (obj instanceof s) {
                        Throwable th2 = c0Var.cause;
                        if (handler instanceof m) {
                            k((m) handler, th2);
                            return;
                        } else {
                            kotlin.jvm.internal.s.g(handler, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            m((k70.b0) handler, th2);
                            return;
                        }
                    }
                    return;
                }
                if (obj instanceof CompletedContinuation) {
                    CompletedContinuation completedContinuation = (CompletedContinuation) obj;
                    if (completedContinuation.cancelHandler != null) {
                        K(handler, obj);
                    }
                    if (handler instanceof k70.b0) {
                        return;
                    }
                    kotlin.jvm.internal.s.g(handler, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    m mVar = (m) handler;
                    if (completedContinuation.c()) {
                        k(mVar, completedContinuation.cancelCause);
                        return;
                    } else {
                        if (androidx.concurrent.futures.b.a(f27549g, this, obj, CompletedContinuation.b(completedContinuation, null, mVar, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (handler instanceof k70.b0) {
                        return;
                    }
                    kotlin.jvm.internal.s.g(handler, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (androidx.concurrent.futures.b.a(f27549g, this, obj, new CompletedContinuation(obj, (m) handler, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    private final boolean J() {
        if (!c1.c(this.resumeMode)) {
            return false;
        }
        Continuation<T> continuation = this.delegate;
        kotlin.jvm.internal.s.g(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((k70.h) continuation).n();
    }

    private final void K(Object handler, Object state) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + handler + ", already has " + state).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 S(z30.l lVar, Throwable th2, Object obj, p30.h hVar) {
        lVar.invoke(th2);
        return l30.j0.f45804a;
    }

    public static /* synthetic */ void U(p pVar, Object obj, int i11, z30.q qVar, int i12, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i12 & 4) != 0) {
            qVar = null;
        }
        pVar.T(obj, i11, qVar);
    }

    private final <R> Object V(o2 state, R proposedUpdate, int resumeMode, z30.q<? super Throwable, ? super R, ? super p30.h, l30.j0> onCancellation, Object idempotent) {
        if (proposedUpdate instanceof c0) {
            return proposedUpdate;
        }
        if ((c1.b(resumeMode) || idempotent != null) && !(onCancellation == null && !(state instanceof m) && idempotent == null)) {
            return new CompletedContinuation(proposedUpdate, state instanceof m ? (m) state : null, onCancellation, idempotent, null, 16, null);
        }
        return proposedUpdate;
    }

    private final boolean W() {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f27548f;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = i11 >> 29;
            if (i12 != 0) {
                if (i12 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f27548f.compareAndSet(this, i11, WXVideoFileObject.FILE_SIZE_LIMIT + (536870911 & i11)));
        return true;
    }

    private final <R> k70.e0 X(R proposedUpdate, Object idempotent, z30.q<? super Throwable, ? super R, ? super p30.h, l30.j0> onCancellation) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f27549g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof o2)) {
                Object obj2 = idempotent;
                if ((obj instanceof CompletedContinuation) && obj2 != null && ((CompletedContinuation) obj).idempotentResume == obj2) {
                    return q.f27553a;
                }
                return null;
            }
            R r11 = proposedUpdate;
            Object obj3 = idempotent;
            z30.q<? super Throwable, ? super R, ? super p30.h, l30.j0> qVar = onCancellation;
            if (androidx.concurrent.futures.b.a(f27549g, this, obj, V((o2) obj, r11, this.resumeMode, qVar, obj3))) {
                p();
                return q.f27553a;
            }
            proposedUpdate = r11;
            onCancellation = qVar;
            idempotent = obj3;
        }
    }

    private final boolean Y() {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f27548f;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = i11 >> 29;
            if (i12 != 0) {
                if (i12 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f27548f.compareAndSet(this, i11, 536870912 + (536870911 & i11)));
        return true;
    }

    private final Void j(Object proposedUpdate) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + proposedUpdate).toString());
    }

    private final void m(k70.b0<?> segment, Throwable cause) {
        int i11 = f27548f.get(this) & 536870911;
        if (i11 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            segment.s(i11, cause, getContext());
        } catch (Throwable th2) {
            m0.a(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    private final boolean n(Throwable cause) {
        if (!J()) {
            return false;
        }
        Continuation<T> continuation = this.delegate;
        kotlin.jvm.internal.s.g(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((k70.h) continuation).o(cause);
    }

    private final void p() {
        if (J()) {
            return;
        }
        o();
    }

    private final void q(int mode) {
        if (W()) {
            return;
        }
        c1.a(this, mode);
    }

    private final g1 t() {
        return (g1) f27550h.get(this);
    }

    private final String x() {
        Object objW = w();
        return objW instanceof o2 ? "Active" : objW instanceof s ? "Cancelled" : "Completed";
    }

    public void B() {
        g1 g1VarD = D();
        if (g1VarD != null && s()) {
            g1VarD.d();
            f27550h.set(this, n2.f27544a);
        }
    }

    @Override // f70.n
    public Object C(Throwable exception) {
        return X(new c0(exception, false, 2, null), null, null);
    }

    @Override // f70.n
    public void F(k0 k0Var, T t11) {
        Continuation<T> continuation = this.delegate;
        k70.h hVar = continuation instanceof k70.h ? (k70.h) continuation : null;
        U(this, t11, (hVar != null ? hVar.dispatcher : null) == k0Var ? 4 : this.resumeMode, null, 4, null);
    }

    @Override // f70.n
    public boolean G(Throwable cause) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f27549g;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof o2)) {
                return false;
            }
        } while (!androidx.concurrent.futures.b.a(f27549g, this, obj, new s(this, cause, (obj instanceof m) || (obj instanceof k70.b0))));
        o2 o2Var = (o2) obj;
        if (o2Var instanceof m) {
            k((m) obj, cause);
        } else if (o2Var instanceof k70.b0) {
            m((k70.b0) obj, cause);
        }
        p();
        q(this.resumeMode);
        return true;
    }

    @Override // f70.n
    public <R extends T> Object H(R value, Object idempotent, z30.q<? super Throwable, ? super R, ? super p30.h, l30.j0> onCancellation) {
        return X(value, idempotent, onCancellation);
    }

    public final void I(m handler) {
        E(handler);
    }

    protected String L() {
        return "CancellableContinuation";
    }

    @Override // f70.n
    public <R extends T> void M(R value, z30.q<? super Throwable, ? super R, ? super p30.h, l30.j0> onCancellation) {
        T(value, this.resumeMode, onCancellation);
    }

    public final void N(Throwable cause) {
        if (n(cause)) {
            return;
        }
        G(cause);
        p();
    }

    public final void O() {
        Throwable thQ;
        Continuation<T> continuation = this.delegate;
        k70.h hVar = continuation instanceof k70.h ? (k70.h) continuation : null;
        if (hVar == null || (thQ = hVar.q(this)) == null) {
            return;
        }
        o();
        G(thQ);
    }

    @Override // f70.n
    public void P(Object token) {
        q(this.resumeMode);
    }

    public final boolean Q() {
        Object obj = f27549g.get(this);
        if ((obj instanceof CompletedContinuation) && ((CompletedContinuation) obj).idempotentResume != null) {
            o();
            return false;
        }
        f27548f.set(this, 536870911);
        f27549g.set(this, d.f27472a);
        return true;
    }

    public void R(T value, final z30.l<? super Throwable, l30.j0> onCancellation) {
        T(value, this.resumeMode, onCancellation != null ? new z30.q() { // from class: f70.o
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return p.S(onCancellation, (Throwable) obj, obj2, (p30.h) obj3);
            }
        } : null);
    }

    public final <R> void T(R proposedUpdate, int resumeMode, z30.q<? super Throwable, ? super R, ? super p30.h, l30.j0> onCancellation) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f27549g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof o2)) {
                R r11 = proposedUpdate;
                z30.q<? super Throwable, ? super R, ? super p30.h, l30.j0> qVar = onCancellation;
                if (obj instanceof s) {
                    s sVar = (s) obj;
                    if (sVar.e()) {
                        if (qVar != null) {
                            l(qVar, sVar.cause, r11);
                            return;
                        }
                        return;
                    }
                }
                j(r11);
                throw new KotlinNothingValueException();
            }
            R r12 = proposedUpdate;
            int i11 = resumeMode;
            z30.q<? super Throwable, ? super R, ? super p30.h, l30.j0> qVar2 = onCancellation;
            if (androidx.concurrent.futures.b.a(f27549g, this, obj, V((o2) obj, r12, i11, qVar2, null))) {
                p();
                q(i11);
                return;
            } else {
                proposedUpdate = r12;
                resumeMode = i11;
                onCancellation = qVar2;
            }
        }
    }

    @Override // f70.b1
    public void a(Object takenState, Throwable cause) {
        Throwable th2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f27549g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof o2) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof c0) {
                return;
            }
            if (obj instanceof CompletedContinuation) {
                CompletedContinuation completedContinuation = (CompletedContinuation) obj;
                if (completedContinuation.c()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                Throwable th3 = cause;
                th2 = th3;
                if (androidx.concurrent.futures.b.a(f27549g, this, obj, CompletedContinuation.b(completedContinuation, null, null, null, null, th3, 15, null))) {
                    completedContinuation.d(this, th2);
                    return;
                }
            } else {
                th2 = cause;
                if (androidx.concurrent.futures.b.a(f27549g, this, obj, new CompletedContinuation(obj, null, null, null, th2, 14, null))) {
                    return;
                }
            }
            cause = th2;
        }
    }

    @Override // f70.b1
    public final Continuation<T> b() {
        return this.delegate;
    }

    @Override // f70.b1
    public Throwable c(Object state) {
        Throwable thC = super.c(state);
        if (thC != null) {
            return thC;
        }
        return null;
    }

    @Override // f70.g3
    public void d(k70.b0<?> segment, int index) {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f27548f;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((i11 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, ((i11 >> 29) << 29) + index));
        E(segment);
    }

    @Override // f70.n
    public boolean e() {
        return w() instanceof o2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f70.b1
    public <T> T f(Object state) {
        return state instanceof CompletedContinuation ? (T) ((CompletedContinuation) state).result : state;
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public kotlin.coroutines.jvm.internal.e getCallerFrame() {
        Continuation<T> continuation = this.delegate;
        if (continuation instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public p30.h getContext() {
        return this.context;
    }

    @Override // f70.b1
    public Object h() {
        return w();
    }

    public final void k(m handler, Throwable cause) {
        try {
            handler.c(cause);
        } catch (Throwable th2) {
            m0.a(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> void l(z30.q<? super Throwable, ? super R, ? super p30.h, l30.j0> onCancellation, Throwable cause, R value) {
        try {
            onCancellation.invoke(cause, value, getContext());
        } catch (Throwable th2) {
            m0.a(getContext(), new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void o() {
        g1 g1VarT = t();
        if (g1VarT == null) {
            return;
        }
        g1VarT.d();
        f27550h.set(this, n2.f27544a);
    }

    public Throwable r(b2 parent) {
        return parent.S();
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object result) {
        U(this, d0.c(result, this), this.resumeMode, null, 4, null);
    }

    @Override // f70.n
    public boolean s() {
        return !(w() instanceof o2);
    }

    public String toString() {
        return L() + '(' + s0.c(this.delegate) + "){" + x() + "}@" + s0.b(this);
    }

    public final Object u() {
        b2 b2Var;
        boolean zJ = J();
        if (Y()) {
            if (t() == null) {
                D();
            }
            if (zJ) {
                O();
            }
            return q30.b.f();
        }
        if (zJ) {
            O();
        }
        Object objW = w();
        if (objW instanceof c0) {
            throw ((c0) objW).cause;
        }
        if (!c1.b(this.resumeMode) || (b2Var = (b2) getContext().get(b2.INSTANCE)) == null || b2Var.e()) {
            return f(objW);
        }
        CancellationException cancellationExceptionS = b2Var.S();
        a(objW, cancellationExceptionS);
        throw cancellationExceptionS;
    }

    @Override // f70.n
    public void v(z30.l<? super Throwable, l30.j0> handler) {
        r.c(this, new m.a(handler));
    }

    public final Object w() {
        return f27549g.get(this);
    }
}
