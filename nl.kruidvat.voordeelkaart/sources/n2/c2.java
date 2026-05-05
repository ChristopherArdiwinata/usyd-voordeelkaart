package n2;

import androidx.compose.foundation.MutationInterruptedException;
import com.adyen.threeds2.R;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import o70.a;
import p30.h;

/* JADX INFO: compiled from: MutatorMutex.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ>\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010JR\u0010\u0014\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0011\"\u0004\b\u0001\u0010\t2\u0006\u0010\u0012\u001a\u00028\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\"\u0010\u000e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0019\u0010\u0003R(\u0010\u001e\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001aj\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Ln2/c2;", "", "<init>", "()V", "Ln2/c2$a;", "mutator", "Ll30/j0;", "h", "(Ln2/c2$a;)V", "R", "Ln2/b2;", "priority", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "d", "(Ln2/b2;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "receiver", "Lkotlin/Function2;", "f", "(Ljava/lang/Object;Ln2/b2;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "g", "()Z", "i", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/foundation/AtomicReference;", "a", "Ljava/util/concurrent/atomic/AtomicReference;", "currentMutator", "Lo70/a;", "b", "Lo70/a;", "mutex", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AtomicReference<a> currentMutator = new AtomicReference<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o70.a mutex = o70.g.b(false, 1, null);

    /* JADX INFO: compiled from: MutatorMutex.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Ln2/c2$a;", "", "Ln2/b2;", "priority", "Lf70/b2;", "job", "<init>", "(Ln2/b2;Lf70/b2;)V", "other", "", "a", "(Ln2/c2$a;)Z", "Ll30/j0;", "b", "()V", "Ln2/b2;", "getPriority", "()Ln2/b2;", "Lf70/b2;", "getJob", "()Lf70/b2;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final b2 priority;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final f70.b2 job;

        public a(b2 b2Var, f70.b2 b2Var2) {
            this.priority = b2Var;
            this.job = b2Var2;
        }

        public final boolean a(a other) {
            return this.priority.compareTo(other.priority) >= 0;
        }

        public final void b() {
            this.job.k(new MutationInterruptedException());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: MutatorMutex.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.MutatorMutex$mutate$2", f = "MutatorMutex.kt", l = {212, 127}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lf70/o0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    static final class b<R> extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f50470a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f50471b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f50472c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f50473d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f50474e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ b2 f50475f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ c2 f50476g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ z30.l<Continuation<? super R>, Object> f50477h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(b2 b2Var, c2 c2Var, z30.l<? super Continuation<? super R>, ? extends Object> lVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f50475f = b2Var;
            this.f50476g = c2Var;
            this.f50477h = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f50475f, this.f50476g, this.f50477h, continuation);
            bVar.f50474e = obj;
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
            c2 c2Var;
            z30.l<Continuation<? super R>, Object> lVar;
            Throwable th2;
            c2 c2Var2;
            a aVar3;
            o70.a aVar4;
            Object objF = q30.b.f();
            ?? r12 = this.f50473d;
            try {
                try {
                    if (r12 == 0) {
                        l30.v.b(obj);
                        f70.o0 o0Var = (f70.o0) this.f50474e;
                        b2 b2Var = this.f50475f;
                        h.b bVar = o0Var.getCoroutineContext().get(f70.b2.INSTANCE);
                        kotlin.jvm.internal.s.f(bVar);
                        a aVar5 = new a(b2Var, (f70.b2) bVar);
                        this.f50476g.h(aVar5);
                        aVar = this.f50476g.mutex;
                        z30.l<Continuation<? super R>, Object> lVar2 = this.f50477h;
                        c2 c2Var3 = this.f50476g;
                        this.f50474e = aVar5;
                        this.f50470a = aVar;
                        this.f50471b = lVar2;
                        this.f50472c = c2Var3;
                        this.f50473d = 1;
                        if (aVar.g(null, this) != objF) {
                            aVar2 = aVar5;
                            c2Var = c2Var3;
                            lVar = lVar2;
                        }
                        return objF;
                    }
                    if (r12 != 1) {
                        if (r12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c2Var2 = (c2) this.f50471b;
                        aVar4 = (o70.a) this.f50470a;
                        aVar3 = (a) this.f50474e;
                        try {
                            l30.v.b(obj);
                            androidx.camera.view.i.a(c2Var2.currentMutator, aVar3, null);
                            aVar4.k(null);
                            return obj;
                        } catch (Throwable th3) {
                            th2 = th3;
                            androidx.camera.view.i.a(c2Var2.currentMutator, aVar3, null);
                            throw th2;
                        }
                    }
                    c2Var = (c2) this.f50472c;
                    lVar = (z30.l) this.f50471b;
                    o70.a aVar6 = (o70.a) this.f50470a;
                    aVar2 = (a) this.f50474e;
                    l30.v.b(obj);
                    aVar = aVar6;
                    this.f50474e = aVar2;
                    this.f50470a = aVar;
                    this.f50471b = c2Var;
                    this.f50472c = null;
                    this.f50473d = 2;
                    Object objInvoke = lVar.invoke(this);
                    if (objInvoke != objF) {
                        c2Var2 = c2Var;
                        aVar4 = aVar;
                        obj = objInvoke;
                        aVar3 = aVar2;
                        androidx.camera.view.i.a(c2Var2.currentMutator, aVar3, null);
                        aVar4.k(null);
                        return obj;
                    }
                    return objF;
                } catch (Throwable th4) {
                    th2 = th4;
                    c2Var2 = c2Var;
                    aVar3 = aVar2;
                    androidx.camera.view.i.a(c2Var2.currentMutator, aVar3, null);
                    throw th2;
                }
            } catch (Throwable th5) {
                r12.k(null);
                throw th5;
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: MutatorMutex.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.MutatorMutex$mutateWith$2", f = "MutatorMutex.kt", l = {212, 167}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lf70/o0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    static final class c<R> extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f50478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f50479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f50480c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f50481d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f50482e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private /* synthetic */ Object f50483f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ b2 f50484g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ c2 f50485h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ z30.p<T, Continuation<? super R>, Object> f50486i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ T f50487j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(b2 b2Var, c2 c2Var, z30.p<? super T, ? super Continuation<? super R>, ? extends Object> pVar, T t11, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f50484g = b2Var;
            this.f50485h = c2Var;
            this.f50486i = pVar;
            this.f50487j = t11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f50484g, this.f50485h, this.f50486i, this.f50487j, continuation);
            cVar.f50483f = obj;
            return cVar;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super R> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, o70.a] */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            o70.a aVar;
            z30.p pVar;
            a aVar2;
            c2 c2Var;
            Object obj2;
            Throwable th2;
            c2 c2Var2;
            a aVar3;
            o70.a aVar4;
            Object objF = q30.b.f();
            ?? r12 = this.f50482e;
            try {
                try {
                    if (r12 == 0) {
                        l30.v.b(obj);
                        f70.o0 o0Var = (f70.o0) this.f50483f;
                        b2 b2Var = this.f50484g;
                        h.b bVar = o0Var.getCoroutineContext().get(f70.b2.INSTANCE);
                        kotlin.jvm.internal.s.f(bVar);
                        a aVar5 = new a(b2Var, (f70.b2) bVar);
                        this.f50485h.h(aVar5);
                        aVar = this.f50485h.mutex;
                        pVar = this.f50486i;
                        Object obj3 = this.f50487j;
                        c2 c2Var3 = this.f50485h;
                        this.f50483f = aVar5;
                        this.f50478a = aVar;
                        this.f50479b = pVar;
                        this.f50480c = obj3;
                        this.f50481d = c2Var3;
                        this.f50482e = 1;
                        if (aVar.g(null, this) != objF) {
                            aVar2 = aVar5;
                            c2Var = c2Var3;
                            obj2 = obj3;
                        }
                        return objF;
                    }
                    if (r12 != 1) {
                        if (r12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c2Var2 = (c2) this.f50479b;
                        aVar4 = (o70.a) this.f50478a;
                        aVar3 = (a) this.f50483f;
                        try {
                            l30.v.b(obj);
                            androidx.camera.view.i.a(c2Var2.currentMutator, aVar3, null);
                            aVar4.k(null);
                            return obj;
                        } catch (Throwable th3) {
                            th2 = th3;
                            androidx.camera.view.i.a(c2Var2.currentMutator, aVar3, null);
                            throw th2;
                        }
                    }
                    c2Var = (c2) this.f50481d;
                    obj2 = this.f50480c;
                    pVar = (z30.p) this.f50479b;
                    o70.a aVar6 = (o70.a) this.f50478a;
                    aVar2 = (a) this.f50483f;
                    l30.v.b(obj);
                    aVar = aVar6;
                    this.f50483f = aVar2;
                    this.f50478a = aVar;
                    this.f50479b = c2Var;
                    this.f50480c = null;
                    this.f50481d = null;
                    this.f50482e = 2;
                    Object objInvoke = pVar.invoke(obj2, this);
                    if (objInvoke != objF) {
                        c2Var2 = c2Var;
                        aVar4 = aVar;
                        obj = objInvoke;
                        aVar3 = aVar2;
                        androidx.camera.view.i.a(c2Var2.currentMutator, aVar3, null);
                        aVar4.k(null);
                        return obj;
                    }
                    return objF;
                } catch (Throwable th4) {
                    th2 = th4;
                    c2Var2 = c2Var;
                    aVar3 = aVar2;
                    androidx.camera.view.i.a(c2Var2.currentMutator, aVar3, null);
                    throw th2;
                }
            } catch (Throwable th5) {
                r12.k(null);
                throw th5;
            }
        }
    }

    public static /* synthetic */ Object e(c2 c2Var, b2 b2Var, z30.l lVar, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            b2Var = b2.Default;
        }
        return c2Var.d(b2Var, lVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(a mutator) {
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

    public final <R> Object d(b2 b2Var, z30.l<? super Continuation<? super R>, ? extends Object> lVar, Continuation<? super R> continuation) {
        return f70.p0.f(new b(b2Var, this, lVar, null), continuation);
    }

    public final <T, R> Object f(T t11, b2 b2Var, z30.p<? super T, ? super Continuation<? super R>, ? extends Object> pVar, Continuation<? super R> continuation) {
        return f70.p0.f(new c(b2Var, this, pVar, t11, null), continuation);
    }

    public final boolean g() {
        return a.C0881a.b(this.mutex, null, 1, null);
    }

    public final void i() {
        a.C0881a.c(this.mutex, null, 1, null);
    }
}
