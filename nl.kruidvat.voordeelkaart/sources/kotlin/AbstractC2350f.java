package kotlin;

import com.adyen.threeds2.R;
import f70.i0;
import h70.u;
import i70.g;
import i70.h;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import p30.e;
import q30.b;
import z30.p;

/* JADX INFO: renamed from: j70.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b \u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B-\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ&\u0010\u0012\u001a\u00020\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0014\u001a\u00020\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH¤@¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\u0018\u001a\u00020\u00112\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0016H\u0094@¢\u0006\u0004\b\u0018\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0096@¢\u0006\u0004\b\u001a\u0010\u0015J\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lj70/f;", m20.a.f49005b, "T", "Lj70/d;", "Li70/g;", "flow", "Lp30/h;", "context", "", "capacity", "Lh70/a;", "onBufferOverflow", "<init>", "(Li70/g;Lp30/h;ILh70/a;)V", "Li70/h;", "collector", "newContext", "Ll30/j0;", "q", "(Li70/h;Lp30/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "r", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lh70/u;", "scope", "i", "(Lh70/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collect", "", "toString", "()Ljava/lang/String;", "d", "Li70/g;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class AbstractC2350f<S, T> extends AbstractC2348d<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    protected final g<S> flow;

    /* JADX INFO: renamed from: j70.f$a */
    /* JADX INFO: compiled from: ChannelFlow.kt */
    @f(c = "kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2", f = "ChannelFlow.kt", l = {148}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Li70/h;", "it", "Ll30/j0;", "<anonymous>", "(Li70/h;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends m implements p<h<? super T>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f41492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC2350f<S, T> f41493c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC2350f<S, T> abstractC2350f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f41493c = abstractC2350f;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f41493c, continuation);
            aVar.f41492b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(h<? super T> hVar, Continuation<? super j0> continuation) {
            return ((a) create(hVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.f41491a;
            if (i11 == 0) {
                v.b(obj);
                h<? super T> hVar = (h) this.f41492b;
                AbstractC2350f<S, T> abstractC2350f = this.f41493c;
                this.f41491a = 1;
                if (abstractC2350f.r(hVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC2350f(g<? extends S> gVar, p30.h hVar, int i11, h70.a aVar) {
        super(hVar, i11, aVar);
        this.flow = gVar;
    }

    static /* synthetic */ <S, T> Object o(AbstractC2350f<S, T> abstractC2350f, h<? super T> hVar, Continuation<? super j0> continuation) {
        if (abstractC2350f.capacity == -3) {
            p30.h context = continuation.getContext();
            p30.h hVarK = i0.k(context, abstractC2350f.context);
            if (s.e(hVarK, context)) {
                Object objR = abstractC2350f.r(hVar, continuation);
                return objR == b.f() ? objR : j0.f45804a;
            }
            e.Companion companion = e.INSTANCE;
            if (s.e(hVarK.get(companion), context.get(companion))) {
                Object objQ = abstractC2350f.q(hVar, hVarK, continuation);
                return objQ == b.f() ? objQ : j0.f45804a;
            }
        }
        Object objCollect = super.collect(hVar, continuation);
        return objCollect == b.f() ? objCollect : j0.f45804a;
    }

    static /* synthetic */ <S, T> Object p(AbstractC2350f<S, T> abstractC2350f, u<? super T> uVar, Continuation<? super j0> continuation) {
        Object objR = abstractC2350f.r(new C2367x(uVar), continuation);
        return objR == b.f() ? objR : j0.f45804a;
    }

    private final Object q(h<? super T> hVar, p30.h hVar2, Continuation<? super j0> continuation) {
        return C2349e.c(hVar2, C2349e.d(hVar, continuation.getContext()), null, new a(this, null), continuation, 4, null);
    }

    @Override // kotlin.AbstractC2348d, i70.g
    public Object collect(h<? super T> hVar, Continuation<? super j0> continuation) {
        return o(this, hVar, continuation);
    }

    @Override // kotlin.AbstractC2348d
    protected Object i(u<? super T> uVar, Continuation<? super j0> continuation) {
        return p(this, uVar, continuation);
    }

    protected abstract Object r(h<? super T> hVar, Continuation<? super j0> continuation);

    @Override // kotlin.AbstractC2348d
    public String toString() {
        return this.flow + " -> " + super.toString();
    }
}
