package kotlin;

import androidx.camera.view.i;
import com.adyen.threeds2.R;
import f70.b2;
import f70.o0;
import f70.p0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import n2.b2;
import o70.a;
import o70.g;
import p30.h;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: p3.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InternalMutatorMutex.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ>\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u00122\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\u0019\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0015j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lp3/r2;", "", "<init>", "()V", "Lp3/r2$a;", "mutator", "Ll30/j0;", "f", "(Lp3/r2$a;)V", "R", "Ln2/b2;", "priority", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "d", "(Ln2/b2;Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function0;", "", "e", "(Lz30/a;)Z", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/material/InternalAtomicReference;", "a", "Ljava/util/concurrent/atomic/AtomicReference;", "currentMutator", "Lo70/a;", "b", "Lo70/a;", "mutex", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2750r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AtomicReference<a> currentMutator = new AtomicReference<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o70.a mutex = g.b(false, 1, null);

    /* JADX INFO: renamed from: p3.r2$a */
    /* JADX INFO: compiled from: InternalMutatorMutex.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lp3/r2$a;", "", "Ln2/b2;", "priority", "Lf70/b2;", "job", "<init>", "(Ln2/b2;Lf70/b2;)V", "other", "", "a", "(Lp3/r2$a;)Z", "Ll30/j0;", "b", "()V", "Ln2/b2;", "getPriority", "()Ln2/b2;", "Lf70/b2;", "getJob", "()Lf70/b2;", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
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
            b2.a.a(this.job, null, 1, null);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: p3.r2$b */
    /* JADX INFO: compiled from: InternalMutatorMutex.kt */
    @f(c = "androidx.compose.material.InternalMutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", l = {180, 103}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lf70/o0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    static final class b<R> extends m implements p<o0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f60700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f60701b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f60702c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f60703d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f60704e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ n2.b2 f60705f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ C2750r2 f60706g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ l<Continuation<? super R>, Object> f60707h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(n2.b2 b2Var, C2750r2 c2750r2, l<? super Continuation<? super R>, ? extends Object> lVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f60705f = b2Var;
            this.f60706g = c2750r2;
            this.f60707h = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f60705f, this.f60706g, this.f60707h, continuation);
            bVar.f60704e = obj;
            return bVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super R> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, o70.a] */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            o70.a aVar;
            a aVar2;
            C2750r2 c2750r2;
            l<Continuation<? super R>, Object> lVar;
            Throwable th2;
            C2750r2 c2750r22;
            a aVar3;
            o70.a aVar4;
            Object objF = q30.b.f();
            ?? r12 = this.f60703d;
            try {
                try {
                    if (r12 == 0) {
                        v.b(obj);
                        o0 o0Var = (o0) this.f60704e;
                        n2.b2 b2Var = this.f60705f;
                        h.b bVar = o0Var.getCoroutineContext().get(f70.b2.INSTANCE);
                        s.f(bVar);
                        a aVar5 = new a(b2Var, (f70.b2) bVar);
                        this.f60706g.f(aVar5);
                        aVar = this.f60706g.mutex;
                        l<Continuation<? super R>, Object> lVar2 = this.f60707h;
                        C2750r2 c2750r23 = this.f60706g;
                        this.f60704e = aVar5;
                        this.f60700a = aVar;
                        this.f60701b = lVar2;
                        this.f60702c = c2750r23;
                        this.f60703d = 1;
                        if (aVar.g(null, this) != objF) {
                            aVar2 = aVar5;
                            c2750r2 = c2750r23;
                            lVar = lVar2;
                        }
                        return objF;
                    }
                    if (r12 != 1) {
                        if (r12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c2750r22 = (C2750r2) this.f60701b;
                        aVar4 = (o70.a) this.f60700a;
                        aVar3 = (a) this.f60704e;
                        try {
                            v.b(obj);
                            i.a(c2750r22.currentMutator, aVar3, null);
                            aVar4.k(null);
                            return obj;
                        } catch (Throwable th3) {
                            th2 = th3;
                            i.a(c2750r22.currentMutator, aVar3, null);
                            throw th2;
                        }
                    }
                    c2750r2 = (C2750r2) this.f60702c;
                    lVar = (l) this.f60701b;
                    o70.a aVar6 = (o70.a) this.f60700a;
                    aVar2 = (a) this.f60704e;
                    v.b(obj);
                    aVar = aVar6;
                    this.f60704e = aVar2;
                    this.f60700a = aVar;
                    this.f60701b = c2750r2;
                    this.f60702c = null;
                    this.f60703d = 2;
                    Object objInvoke = lVar.invoke(this);
                    if (objInvoke != objF) {
                        c2750r22 = c2750r2;
                        aVar4 = aVar;
                        obj = objInvoke;
                        aVar3 = aVar2;
                        i.a(c2750r22.currentMutator, aVar3, null);
                        aVar4.k(null);
                        return obj;
                    }
                    return objF;
                } catch (Throwable th4) {
                    th2 = th4;
                    c2750r22 = c2750r2;
                    aVar3 = aVar2;
                    i.a(c2750r22.currentMutator, aVar3, null);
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
        } while (!i.a(this.currentMutator, aVar, mutator));
        if (aVar != null) {
            aVar.b();
        }
    }

    public final <R> Object d(n2.b2 b2Var, l<? super Continuation<? super R>, ? extends Object> lVar, Continuation<? super R> continuation) {
        return p0.f(new b(b2Var, this, lVar, null), continuation);
    }

    public final boolean e(z30.a<j0> block) {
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
