package kotlin;

import com.adyen.threeds2.R;
import f70.d2;
import i70.h;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.e;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.u;
import p30.h;
import p30.i;
import q30.b;
import x60.r;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: j70.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000f\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u00032\u00020\u0004B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u000e2\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020(8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010'R\u001e\u00100\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00106\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Lj70/t;", "T", "Li70/h;", "Lkotlin/coroutines/jvm/internal/d;", "Lkotlin/coroutines/jvm/internal/e;", "collector", "Lp30/h;", "collectContext", "<init>", "(Li70/h;Lp30/h;)V", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "uCont", "value", "", "n", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)Ljava/lang/Object;", "currentContext", "previousContext", "l", "(Lp30/h;Lp30/h;Ljava/lang/Object;)V", "Lj70/k;", "exception", "o", "(Lj70/k;Ljava/lang/Object;)V", "Ljava/lang/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "Ll30/u;", "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "releaseIntercepted", "()V", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Li70/h;", "b", "Lp30/h;", "", "c", "I", "collectContextSize", "d", "lastEmissionContext", "e", "Lkotlin/coroutines/Continuation;", "completion_", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/e;", "callerFrame", "getContext", "()Lp30/h;", "context", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2364t<T> extends d implements h<T>, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final h<T> collector;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final p30.h collectContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final int collectContextSize;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private p30.h lastEmissionContext;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Continuation<? super j0> completion_;

    /* JADX WARN: Multi-variable type inference failed */
    public C2364t(h<? super T> hVar, p30.h hVar2) {
        super(C2360p.f41544a, i.f60821a);
        this.collector = hVar;
        this.collectContext = hVar2;
        this.collectContextSize = ((Number) hVar2.fold(0, new p() { // from class: j70.s
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C2364t.m(((Integer) obj).intValue(), (h.b) obj2));
            }
        })).intValue();
    }

    private final void l(p30.h currentContext, p30.h previousContext, T value) {
        if (previousContext instanceof C2355k) {
            o((C2355k) previousContext, value);
        }
        C2366w.b(this, currentContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int m(int i11, h.b bVar) {
        return i11 + 1;
    }

    private final Object n(Continuation<? super j0> uCont, T value) {
        p30.h context = uCont.getContext();
        d2.j(context);
        p30.h hVar = this.lastEmissionContext;
        if (hVar != context) {
            l(context, hVar, value);
            this.lastEmissionContext = context;
        }
        this.completion_ = uCont;
        q qVar = Function3.f41555a;
        i70.h<T> hVar2 = this.collector;
        s.g(hVar2, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        s.g(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object objInvoke = qVar.invoke(hVar2, value, this);
        if (!s.e(objInvoke, b.f())) {
            this.completion_ = null;
        }
        return objInvoke;
    }

    private final void o(C2355k exception, Object value) {
        throw new IllegalStateException(r.n("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + exception.e + ", but then emission attempt of value '" + value + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // i70.h
    public Object emit(T t11, Continuation<? super j0> continuation) {
        try {
            Object objN = n(continuation, t11);
            if (objN == b.f()) {
                kotlin.coroutines.jvm.internal.h.c(continuation);
            }
            return objN == b.f() ? objN : j0.f45804a;
        } catch (Throwable th2) {
            this.lastEmissionContext = new C2355k(th2, continuation.getContext());
            throw th2;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.a, kotlin.coroutines.jvm.internal.e
    public e getCallerFrame() {
        Continuation<? super j0> continuation = this.completion_;
        if (continuation instanceof e) {
            return (e) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.d, kotlin.coroutines.Continuation
    public p30.h getContext() {
        p30.h hVar = this.lastEmissionContext;
        return hVar == null ? i.f60821a : hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    protected Object invokeSuspend(Object result) {
        Throwable thE = u.e(result);
        if (thE != null) {
            this.lastEmissionContext = new C2355k(thE, getContext());
        }
        Continuation<? super j0> continuation = this.completion_;
        if (continuation != null) {
            continuation.resumeWith(result);
        }
        return b.f();
    }

    @Override // kotlin.coroutines.jvm.internal.d, kotlin.coroutines.jvm.internal.a
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
