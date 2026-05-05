package androidx.view;

import com.adyen.threeds2.R;
import f70.e1;
import f70.i;
import f70.o0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import p30.h;
import q30.b;
import z30.p;

/* JADX INFO: compiled from: CoroutineLiveData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000H\u0097@¢\u0006\u0004\b\u000b\u0010\fR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/lifecycle/h0;", "T", "Landroidx/lifecycle/g0;", "Landroidx/lifecycle/h;", "target", "Lp30/h;", "context", "<init>", "(Landroidx/lifecycle/h;Lp30/h;)V", "value", "Ll30/j0;", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/lifecycle/h;", "()Landroidx/lifecycle/h;", "setTarget$lifecycle_livedata", "(Landroidx/lifecycle/h;)V", "b", "Lp30/h;", "coroutineContext", "lifecycle-livedata"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h0<T> implements InterfaceC1398g0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private C1399h<T> target;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final h coroutineContext;

    /* JADX INFO: compiled from: CoroutineLiveData.kt */
    @f(c = "androidx.lifecycle.LiveDataScopeImpl$emit$2", f = "CoroutineLiveData.kt", l = {R.styleable.AppCompatTheme_spinnerStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h0<T> f7670b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ T f7671c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(h0<T> h0Var, T t11, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f7670b = h0Var;
            this.f7671c = t11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f7670b, this.f7671c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.f7669a;
            if (i11 == 0) {
                v.b(obj);
                C1399h<T> c1399hA = this.f7670b.a();
                this.f7669a = 1;
                if (c1399hA.s(this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            this.f7670b.a().n(this.f7671c);
            return j0.f45804a;
        }
    }

    public h0(C1399h<T> target, h context) {
        s.i(target, "target");
        s.i(context, "context");
        this.target = target;
        this.coroutineContext = context.plus(e1.c().Z1());
    }

    public final C1399h<T> a() {
        return this.target;
    }

    @Override // androidx.view.InterfaceC1398g0
    public Object emit(T t11, Continuation<? super j0> continuation) {
        Object objG = i.g(this.coroutineContext, new a(this, t11, null), continuation);
        return objG == b.f() ? objG : j0.f45804a;
    }
}
