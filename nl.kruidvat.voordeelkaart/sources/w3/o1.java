package w3;

import com.adyen.threeds2.R;
import f70.b2;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import o70.a;
import p30.h;

/* JADX INFO: compiled from: InternalMutatorMutex.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ>\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u00122\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\u0019\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0015j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lw3/o1;", "", "<init>", "()V", "Lw3/o1$a;", "mutator", "Ll30/j0;", "f", "(Lw3/o1$a;)V", "R", "Ln2/b2;", "priority", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "d", "(Ln2/b2;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function0;", "", "e", "(Lz30/a;)Z", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/material3/internal/InternalAtomicReference;", "a", "Ljava/util/concurrent/atomic/AtomicReference;", "currentMutator", "Lo70/a;", "b", "Lo70/a;", "mutex", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AtomicReference<a> currentMutator = new AtomicReference<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o70.a mutex = o70.g.b(false, 1, null);

    /* JADX INFO: compiled from: InternalMutatorMutex.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lw3/o1$a;", "", "Ln2/b2;", "priority", "Lf70/b2;", "job", "<init>", "(Ln2/b2;Lf70/b2;)V", "other", "", "a", "(Lw3/o1$a;)Z", "Ll30/j0;", "b", "()V", "Ln2/b2;", "getPriority", "()Ln2/b2;", "Lf70/b2;", "getJob", "()Lf70/b2;", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final n2.b2 priority;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final f70.b2 job;

        public a(n2.b2 b2Var, f70.b2 b2Var2) {
            this.priority = b2Var;
            this.job = b2Var2;
        }

        public final boolean a(a other) {
            return this.priority.compareTo(other.priority) >= 0;
        }

        public final void b() {
            b2.a.a(this.job, null, 1, null);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: InternalMutatorMutex.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.internal.InternalMutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", l = {179, 103}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lf70/o0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    static final class b<R> extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f82668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f82669b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f82670c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f82671d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f82672e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ n2.b2 f82673f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ o1 f82674g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ z30.l<Continuation<? super R>, Object> f82675h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(n2.b2 b2Var, o1 o1Var, z30.l<? super Continuation<? super R>, ? extends Object> lVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f82673f = b2Var;
            this.f82674g = o1Var;
            this.f82675h = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f82673f, this.f82674g, this.f82675h, continuation);
            bVar.f82672e = obj;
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
            o1 o1Var;
            z30.l<Continuation<? super R>, Object> lVar;
            Throwable th2;
            o1 o1Var2;
            a aVar3;
            o70.a aVar4;
            Object objF = q30.b.f();
            ?? r12 = this.f82671d;
            try {
                try {
                    if (r12 == 0) {
                        l30.v.b(obj);
                        f70.o0 o0Var = (f70.o0) this.f82672e;
                        n2.b2 b2Var = this.f82673f;
                        h.b bVar = o0Var.getCoroutineContext().get(f70.b2.INSTANCE);
                        kotlin.jvm.internal.s.f(bVar);
                        a aVar5 = new a(b2Var, (f70.b2) bVar);
                        this.f82674g.f(aVar5);
                        aVar = this.f82674g.mutex;
                        z30.l<Continuation<? super R>, Object> lVar2 = this.f82675h;
                        o1 o1Var3 = this.f82674g;
                        this.f82672e = aVar5;
                        this.f82668a = aVar;
                        this.f82669b = lVar2;
                        this.f82670c = o1Var3;
                        this.f82671d = 1;
                        if (aVar.g(null, this) != objF) {
                            aVar2 = aVar5;
                            o1Var = o1Var3;
                            lVar = lVar2;
                        }
                        return objF;
                    }
                    if (r12 != 1) {
                        if (r12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o1Var2 = (o1) this.f82669b;
                        aVar4 = (o70.a) this.f82668a;
                        aVar3 = (a) this.f82672e;
                        try {
                            l30.v.b(obj);
                            androidx.camera.view.i.a(o1Var2.currentMutator, aVar3, null);
                            aVar4.k(null);
                            return obj;
                        } catch (Throwable th3) {
                            th2 = th3;
                            androidx.camera.view.i.a(o1Var2.currentMutator, aVar3, null);
                            throw th2;
                        }
                    }
                    o1Var = (o1) this.f82670c;
                    lVar = (z30.l) this.f82669b;
                    o70.a aVar6 = (o70.a) this.f82668a;
                    aVar2 = (a) this.f82672e;
                    l30.v.b(obj);
                    aVar = aVar6;
                    this.f82672e = aVar2;
                    this.f82668a = aVar;
                    this.f82669b = o1Var;
                    this.f82670c = null;
                    this.f82671d = 2;
                    Object objInvoke = lVar.invoke(this);
                    if (objInvoke != objF) {
                        o1Var2 = o1Var;
                        aVar4 = aVar;
                        obj = objInvoke;
                        aVar3 = aVar2;
                        androidx.camera.view.i.a(o1Var2.currentMutator, aVar3, null);
                        aVar4.k(null);
                        return obj;
                    }
                    return objF;
                } catch (Throwable th4) {
                    th2 = th4;
                    o1Var2 = o1Var;
                    aVar3 = aVar2;
                    androidx.camera.view.i.a(o1Var2.currentMutator, aVar3, null);
                    throw th2;
                }
            } catch (Throwable th5) {
                r12.k(null);
                throw th5;
            }
        }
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

    public final <R> Object d(n2.b2 b2Var, z30.l<? super Continuation<? super R>, ? extends Object> lVar, Continuation<? super R> continuation) {
        return f70.p0.f(new b(b2Var, this, lVar, null), continuation);
    }

    public final boolean e(z30.a<l30.j0> block) {
        boolean zB = a.C0881a.b(this.mutex, null, 1, null);
        if (!zB) {
            return zB;
        }
        try {
            block.invoke();
            return zB;
        } finally {
            a.C0881a.c(this.mutex, null, 1, null);
        }
    }
}
