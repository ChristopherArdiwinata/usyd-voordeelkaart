package i2;

import androidx.compose.animation.core.MutationInterruptedException;
import com.adyen.threeds2.R;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p30.h;

/* JADX INFO: compiled from: InternalMutatorMutex.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ>\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R(\u0010\u0015\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0011j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Li2/c1;", "", "<init>", "()V", "Li2/c1$a;", "mutator", "Ll30/j0;", "f", "(Li2/c1$a;)V", "R", "Li2/b1;", "priority", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "d", "(Li2/b1;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/animation/core/AtomicReference;", "a", "Ljava/util/concurrent/atomic/AtomicReference;", "currentMutator", "Lo70/a;", "b", "Lo70/a;", "mutex", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AtomicReference<a> currentMutator = new AtomicReference<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o70.a mutex = o70.g.b(false, 1, null);

    /* JADX INFO: compiled from: InternalMutatorMutex.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Li2/c1$a;", "", "Li2/b1;", "priority", "Lf70/b2;", "job", "<init>", "(Li2/b1;Lf70/b2;)V", "other", "", "a", "(Li2/c1$a;)Z", "Ll30/j0;", "b", "()V", "Li2/b1;", "getPriority", "()Li2/b1;", "Lf70/b2;", "getJob", "()Lf70/b2;", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final b1 priority;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final f70.b2 job;

        public a(b1 b1Var, f70.b2 b2Var) {
            this.priority = b1Var;
            this.job = b2Var;
        }

        public final boolean a(a other) {
            return this.priority.compareTo(other.priority) >= 0;
        }

        public final void b() {
            this.job.k(new MutationInterruptedException());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: InternalMutatorMutex.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.animation.core.MutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", l = {178, R.styleable.AppCompatTheme_windowNoTitle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lf70/o0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    static final class b<R> extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f36071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f36072b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f36073c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f36074d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f36075e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ b1 f36076f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ c1 f36077g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ z30.l<Continuation<? super R>, Object> f36078h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(b1 b1Var, c1 c1Var, z30.l<? super Continuation<? super R>, ? extends Object> lVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f36076f = b1Var;
            this.f36077g = c1Var;
            this.f36078h = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f36076f, this.f36077g, this.f36078h, continuation);
            bVar.f36075e = obj;
            return bVar;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super R> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, o70.a] */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            o70.a aVar;
            a aVar2;
            c1 c1Var;
            z30.l<Continuation<? super R>, Object> lVar;
            Throwable th2;
            c1 c1Var2;
            a aVar3;
            o70.a aVar4;
            Object objF = q30.b.f();
            ?? r12 = this.f36074d;
            try {
                try {
                    if (r12 == 0) {
                        l30.v.b(obj);
                        f70.o0 o0Var = (f70.o0) this.f36075e;
                        b1 b1Var = this.f36076f;
                        h.b bVar = o0Var.getCoroutineContext().get(f70.b2.INSTANCE);
                        kotlin.jvm.internal.s.f(bVar);
                        a aVar5 = new a(b1Var, (f70.b2) bVar);
                        this.f36077g.f(aVar5);
                        aVar = this.f36077g.mutex;
                        z30.l<Continuation<? super R>, Object> lVar2 = this.f36078h;
                        c1 c1Var3 = this.f36077g;
                        this.f36075e = aVar5;
                        this.f36071a = aVar;
                        this.f36072b = lVar2;
                        this.f36073c = c1Var3;
                        this.f36074d = 1;
                        if (aVar.g(null, this) != objF) {
                            aVar2 = aVar5;
                            c1Var = c1Var3;
                            lVar = lVar2;
                        }
                        return objF;
                    }
                    if (r12 != 1) {
                        if (r12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c1Var2 = (c1) this.f36072b;
                        aVar4 = (o70.a) this.f36071a;
                        aVar3 = (a) this.f36075e;
                        try {
                            l30.v.b(obj);
                            androidx.camera.view.i.a(c1Var2.currentMutator, aVar3, null);
                            aVar4.k(null);
                            return obj;
                        } catch (Throwable th3) {
                            th2 = th3;
                            androidx.camera.view.i.a(c1Var2.currentMutator, aVar3, null);
                            throw th2;
                        }
                    }
                    c1Var = (c1) this.f36073c;
                    lVar = (z30.l) this.f36072b;
                    o70.a aVar6 = (o70.a) this.f36071a;
                    aVar2 = (a) this.f36075e;
                    l30.v.b(obj);
                    aVar = aVar6;
                    this.f36075e = aVar2;
                    this.f36071a = aVar;
                    this.f36072b = c1Var;
                    this.f36073c = null;
                    this.f36074d = 2;
                    Object objInvoke = lVar.invoke(this);
                    if (objInvoke != objF) {
                        c1Var2 = c1Var;
                        aVar4 = aVar;
                        obj = objInvoke;
                        aVar3 = aVar2;
                        androidx.camera.view.i.a(c1Var2.currentMutator, aVar3, null);
                        aVar4.k(null);
                        return obj;
                    }
                    return objF;
                } catch (Throwable th4) {
                    th2 = th4;
                    c1Var2 = c1Var;
                    aVar3 = aVar2;
                    androidx.camera.view.i.a(c1Var2.currentMutator, aVar3, null);
                    throw th2;
                }
            } catch (Throwable th5) {
                r12.k(null);
                throw th5;
            }
        }
    }

    public static /* synthetic */ Object e(c1 c1Var, b1 b1Var, z30.l lVar, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            b1Var = b1.Default;
        }
        return c1Var.d(b1Var, lVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(a mutator) {
        a aVar;
        do {
            aVar = this.currentMutator.get();
            if (aVar != null && !mutator.a(aVar)) {
                throw new CancellationException("Current mutation had a higher priority");
            }
        } while (!androidx.camera.view.i.a(this.currentMutator, aVar, mutator));
        if (aVar != null) {
            aVar.b();
        }
    }

    public final <R> Object d(b1 b1Var, z30.l<? super Continuation<? super R>, ? extends Object> lVar, Continuation<? super R> continuation) {
        return f70.p0.f(new b(b1Var, this, lVar, null), continuation);
    }
}
