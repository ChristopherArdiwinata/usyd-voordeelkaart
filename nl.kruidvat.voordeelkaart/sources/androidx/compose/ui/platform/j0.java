package androidx.compose.ui.platform;

import android.view.Choreographer;
import com.adyen.threeds2.R;
import kotlin.InterfaceC3959y1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.u;
import p30.h;

/* JADX INFO: compiled from: AndroidUiFrameClock.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\tH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/platform/j0;", "Lz3/y1;", "Landroid/view/Choreographer;", "choreographer", "Landroidx/compose/ui/platform/h0;", "dispatcher", "<init>", "(Landroid/view/Choreographer;Landroidx/compose/ui/platform/h0;)V", "R", "Lkotlin/Function1;", "", "onFrame", "c1", "(Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroid/view/Choreographer;", "()Landroid/view/Choreographer;", "b", "Landroidx/compose/ui/platform/h0;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j0 implements InterfaceC3959y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Choreographer choreographer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final h0 dispatcher;

    /* JADX INFO: compiled from: AndroidUiFrameClock.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Ll30/j0;", "a", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.l<Throwable, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h0 f4646b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Choreographer.FrameCallback f4647c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(h0 h0Var, Choreographer.FrameCallback frameCallback) {
            super(1);
            this.f4646b = h0Var;
            this.f4647c = frameCallback;
        }

        public final void a(Throwable th2) {
            this.f4646b.l2(this.f4647c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Throwable th2) {
            a(th2);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidUiFrameClock.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Ll30/j0;", "a", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.l<Throwable, l30.j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Choreographer.FrameCallback f4649c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Choreographer.FrameCallback frameCallback) {
            super(1);
            this.f4649c = frameCallback;
        }

        public final void a(Throwable th2) {
            j0.this.getChoreographer().removeFrameCallback(this.f4649c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Throwable th2) {
            a(th2);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidUiFrameClock.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "frameTimeNanos", "Ll30/j0;", "doFrame", "(J)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    static final class c implements Choreographer.FrameCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f70.n<R> f4650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j0 f4651b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.l<Long, R> f4652c;

        /* JADX WARN: Multi-variable type inference failed */
        c(f70.n<? super R> nVar, j0 j0Var, z30.l<? super Long, ? extends R> lVar) {
            this.f4650a = nVar;
            this.f4651b = j0Var;
            this.f4652c = lVar;
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j11) {
            Object objB;
            Continuation continuation = this.f4650a;
            z30.l<Long, R> lVar = this.f4652c;
            try {
                u.Companion companion = l30.u.INSTANCE;
                objB = l30.u.b(lVar.invoke(Long.valueOf(j11)));
            } catch (Throwable th2) {
                u.Companion companion2 = l30.u.INSTANCE;
                objB = l30.u.b(l30.v.a(th2));
            }
            continuation.resumeWith(objB);
        }
    }

    public j0(Choreographer choreographer, h0 h0Var) {
        this.choreographer = choreographer;
        this.dispatcher = h0Var;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Choreographer getChoreographer() {
        return this.choreographer;
    }

    @Override // kotlin.InterfaceC3959y1
    public <R> Object c1(z30.l<? super Long, ? extends R> lVar, Continuation<? super R> continuation) {
        h0 h0Var = this.dispatcher;
        if (h0Var == null) {
            h.b bVar = continuation.getContext().get(p30.e.INSTANCE);
            h0Var = bVar instanceof h0 ? (h0) bVar : null;
        }
        f70.p pVar = new f70.p(q30.b.c(continuation), 1);
        pVar.B();
        c cVar = new c(pVar, this, lVar);
        if (h0Var == null || !kotlin.jvm.internal.s.e(h0Var.getChoreographer(), getChoreographer())) {
            getChoreographer().postFrameCallback(cVar);
            pVar.v(new b(cVar));
        } else {
            h0Var.k2(cVar);
            pVar.v(new a(h0Var, cVar));
        }
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objU;
    }

    @Override // p30.h
    public /* bridge */ <R> R fold(R r11, z30.p<? super R, ? super h.b, ? extends R> pVar) {
        return (R) InterfaceC3959y1.a.a(this, r11, pVar);
    }

    @Override // p30.h.b, p30.h
    public /* bridge */ <E extends h.b> E get(h.c<E> cVar) {
        return (E) InterfaceC3959y1.a.b(this, cVar);
    }

    @Override // p30.h
    public /* bridge */ p30.h minusKey(h.c<?> cVar) {
        return InterfaceC3959y1.a.c(this, cVar);
    }

    @Override // p30.h
    public /* bridge */ p30.h plus(p30.h hVar) {
        return InterfaceC3959y1.a.d(this, hVar);
    }
}
