package ra;

import androidx.concurrent.futures.c;
import com.adyen.threeds2.R;
import f70.b2;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ListenableFuture.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aS\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a5\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\r*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"T", "Lp30/h;", "context", "Lf70/q0;", "start", "Lkotlin/Function2;", "Lf70/o0;", "Lkotlin/coroutines/Continuation;", "", "block", "Lcom/google/common/util/concurrent/f;", "j", "(Lp30/h;Lf70/q0;Lz30/p;)Lcom/google/common/util/concurrent/f;", "V", "Ljava/util/concurrent/Executor;", "", "debugTag", "Lkotlin/Function0;", "f", "(Ljava/util/concurrent/Executor;Ljava/lang/String;Lz30/a;)Lcom/google/common/util/concurrent/f;", "work-runtime_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u {

    /* JADX INFO: compiled from: ListenableFuture.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.work.ListenableFutureKt$launchFuture$1$2", f = "ListenableFuture.kt", l = {R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f64942b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.p<f70.o0, Continuation<? super T>, Object> f64943c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c.a<T> f64944d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(z30.p<? super f70.o0, ? super Continuation<? super T>, ? extends Object> pVar, c.a<T> aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f64943c = pVar;
            this.f64944d = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f64943c, this.f64944d, continuation);
            aVar.f64942b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to ra.u$a for r3v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r3.f64941a
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                l30.v.b(r4)     // Catch: java.lang.Throwable -> Lf java.util.concurrent.CancellationException -> L37
                goto L2b
            Lf:
                r4 = move-exception
                goto L31
            L11:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r0)
                throw r4
            L19:
                l30.v.b(r4)
                java.lang.Object r4 = r3.f64942b
                f70.o0 r4 = (f70.o0) r4
                z30.p<f70.o0, kotlin.coroutines.Continuation<? super T>, java.lang.Object> r1 = r3.f64943c     // Catch: java.lang.Throwable -> Lf java.util.concurrent.CancellationException -> L37
                r3.f64941a = r2     // Catch: java.lang.Throwable -> Lf java.util.concurrent.CancellationException -> L37
                java.lang.Object r4 = r1.invoke(r4, r3)     // Catch: java.lang.Throwable -> Lf java.util.concurrent.CancellationException -> L37
                if (r4 != r0) goto L2b
                return r0
            L2b:
                androidx.concurrent.futures.c$a<T> r0 = r3.f64944d     // Catch: java.lang.Throwable -> Lf java.util.concurrent.CancellationException -> L37
                r0.c(r4)     // Catch: java.lang.Throwable -> Lf java.util.concurrent.CancellationException -> L37
                goto L3c
            L31:
                androidx.concurrent.futures.c$a<T> r0 = r3.f64944d
                r0.f(r4)
                goto L3c
            L37:
                androidx.concurrent.futures.c$a<T> r4 = r3.f64944d
                r4.d()
            L3c:
                l30.j0 r4 = l30.j0.f45804a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: ra.u.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final <V> com.google.common.util.concurrent.f<V> f(final Executor executor, final String debugTag, final z30.a<? extends V> block) {
        kotlin.jvm.internal.s.i(executor, "<this>");
        kotlin.jvm.internal.s.i(debugTag, "debugTag");
        kotlin.jvm.internal.s.i(block, "block");
        com.google.common.util.concurrent.f<V> fVarA = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: ra.p
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return u.g(executor, debugTag, block, aVar);
            }
        });
        kotlin.jvm.internal.s.h(fVarA, "getFuture(...)");
        return fVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object g(Executor executor, String str, final z30.a aVar, final c.a completer) {
        kotlin.jvm.internal.s.i(completer, "completer");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        completer.a(new Runnable() { // from class: ra.r
            @Override // java.lang.Runnable
            public final void run() {
                u.h(atomicBoolean);
            }
        }, h.INSTANCE);
        executor.execute(new Runnable() { // from class: ra.s
            @Override // java.lang.Runnable
            public final void run() {
                u.i(atomicBoolean, completer, aVar);
            }
        });
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(AtomicBoolean atomicBoolean, c.a aVar, z30.a aVar2) {
        if (atomicBoolean.get()) {
            return;
        }
        try {
            aVar.c(aVar2.invoke());
        } catch (Throwable th2) {
            aVar.f(th2);
        }
    }

    public static final <T> com.google.common.util.concurrent.f<T> j(final p30.h context, final f70.q0 start, final z30.p<? super f70.o0, ? super Continuation<? super T>, ? extends Object> block) {
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(start, "start");
        kotlin.jvm.internal.s.i(block, "block");
        com.google.common.util.concurrent.f<T> fVarA = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: ra.q
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return u.l(context, start, block, aVar);
            }
        });
        kotlin.jvm.internal.s.h(fVarA, "getFuture(...)");
        return fVarA;
    }

    public static /* synthetic */ com.google.common.util.concurrent.f k(p30.h hVar, f70.q0 q0Var, z30.p pVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            hVar = p30.i.f60821a;
        }
        if ((i11 & 2) != 0) {
            q0Var = f70.q0.DEFAULT;
        }
        return j(hVar, q0Var, pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object l(p30.h hVar, f70.q0 q0Var, z30.p pVar, c.a completer) {
        kotlin.jvm.internal.s.i(completer, "completer");
        final b2 b2Var = (b2) hVar.get(b2.INSTANCE);
        completer.a(new Runnable() { // from class: ra.t
            @Override // java.lang.Runnable
            public final void run() {
                u.m(b2Var);
            }
        }, h.INSTANCE);
        return f70.k.d(f70.p0.a(hVar), null, q0Var, new a(pVar, completer, null), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(b2 b2Var) {
        if (b2Var != null) {
            b2.a.a(b2Var, null, 1, null);
        }
    }
}
