package androidx.view;

import com.adyen.threeds2.R;
import f70.b2;
import f70.e1;
import f70.k;
import f70.o0;
import f70.y0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import z30.p;

/* JADX INFO: renamed from: androidx.lifecycle.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CoroutineLiveData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Bg\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u00122\u0010\n\u001a.\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005j\b\u0012\u0004\u0012\u00028\u0000`\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R@\u0010\n\u001a.\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005j\b\u0012\u0004\u0012\u00028\u0000`\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\"¨\u0006%"}, d2 = {"Landroidx/lifecycle/d;", "T", "", "Landroidx/lifecycle/h;", "liveData", "Lkotlin/Function2;", "Landroidx/lifecycle/g0;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "Landroidx/lifecycle/Block;", "block", "", "timeoutInMs", "Lf70/o0;", "scope", "Lkotlin/Function0;", "onDone", "<init>", "(Landroidx/lifecycle/h;Lz30/p;JLf70/o0;Lz30/a;)V", "h", "()V", "g", "a", "Landroidx/lifecycle/h;", "b", "Lz30/p;", "c", "J", "d", "Lf70/o0;", "e", "Lz30/a;", "Lf70/b2;", "f", "Lf70/b2;", "runningJob", "cancellationJob", "lifecycle-livedata"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1391d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C1399h<T> liveData;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p<InterfaceC1398g0<T>, Continuation<? super j0>, Object> block;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long timeoutInMs;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final o0 scope;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final z30.a<j0> onDone;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private b2 runningJob;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private b2 cancellationJob;

    /* JADX INFO: renamed from: androidx.lifecycle.d$a */
    /* JADX INFO: compiled from: CoroutineLiveData.kt */
    @f(c = "androidx.lifecycle.BlockRunner$cancel$1", f = "CoroutineLiveData.kt", l = {182}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C1391d<T> f7620b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C1391d<T> c1391d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f7620b = c1391d;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f7620b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f7619a;
            if (i11 == 0) {
                v.b(obj);
                long j11 = ((C1391d) this.f7620b).timeoutInMs;
                this.f7619a = 1;
                if (y0.b(j11, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            if (!((C1391d) this.f7620b).liveData.g()) {
                b2 b2Var = ((C1391d) this.f7620b).runningJob;
                if (b2Var != null) {
                    b2.a.a(b2Var, null, 1, null);
                }
                ((C1391d) this.f7620b).runningJob = null;
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.d$b */
    /* JADX INFO: compiled from: CoroutineLiveData.kt */
    @f(c = "androidx.lifecycle.BlockRunner$maybeRun$1", f = "CoroutineLiveData.kt", l = {170}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f7622b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C1391d<T> f7623c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(C1391d<T> c1391d, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f7623c = c1391d;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f7623c, continuation);
            bVar.f7622b = obj;
            return bVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f7621a;
            if (i11 == 0) {
                v.b(obj);
                h0 h0Var = new h0(((C1391d) this.f7623c).liveData, ((o0) this.f7622b).getCoroutineContext());
                p pVar = ((C1391d) this.f7623c).block;
                this.f7621a = 1;
                if (pVar.invoke(h0Var, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            ((C1391d) this.f7623c).onDone.invoke();
            return j0.f45804a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1391d(C1399h<T> liveData, p<? super InterfaceC1398g0<T>, ? super Continuation<? super j0>, ? extends Object> block, long j11, o0 scope, z30.a<j0> onDone) {
        s.i(liveData, "liveData");
        s.i(block, "block");
        s.i(scope, "scope");
        s.i(onDone, "onDone");
        this.liveData = liveData;
        this.block = block;
        this.timeoutInMs = j11;
        this.scope = scope;
        this.onDone = onDone;
    }

    public final void g() {
        if (this.cancellationJob != null) {
            throw new IllegalStateException("Cancel call cannot happen without a maybeRun");
        }
        this.cancellationJob = k.d(this.scope, e1.c().Z1(), null, new a(this, null), 2, null);
    }

    public final void h() {
        b2 b2Var = this.cancellationJob;
        if (b2Var != null) {
            b2.a.a(b2Var, null, 1, null);
        }
        this.cancellationJob = null;
        if (this.runningJob != null) {
            return;
        }
        this.runningJob = k.d(this.scope, null, null, new b(this, null), 3, null);
    }
}
