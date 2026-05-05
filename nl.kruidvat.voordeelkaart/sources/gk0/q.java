package gk0;

import com.adyen.threeds2.R;
import kotlin.KotlinNullPointerException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import l30.u;
import retrofit2.HttpException;

/* JADX INFO: compiled from: KotlinExtensions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a$\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004\u001a(\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002H\u0087@¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001a\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00060\u0002H\u0087@¢\u0006\u0004\b\u0007\u0010\u0004\u001a&\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\t\u0010\u0004\u001a\u0014\u0010\f\u001a\u00020\u000b*\u00020\nH\u0080@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "T", "Lgk0/d;", "a", "(Lgk0/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Ll30/j0;", "d", "Lgk0/y;", "c", "", "", "e", "(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrofit"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q {

    /* JADX INFO: compiled from: KotlinExtensions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.l<Throwable, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ gk0.d<T> f32592a;

        a(gk0.d<T> dVar) {
            this.f32592a = dVar;
        }

        public final void a(Throwable th2) {
            this.f32592a.cancel();
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Throwable th2) {
            a(th2);
            return j0.f45804a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: KotlinExtensions.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"gk0/q$b", "Lgk0/f;", "Lgk0/d;", "call", "Lgk0/y;", "response", "Ll30/j0;", "b", "(Lgk0/d;Lgk0/y;)V", "", "t", "a", "(Lgk0/d;Ljava/lang/Throwable;)V", "retrofit"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b<T> implements gk0.f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f70.n<T> f32593a;

        /* JADX WARN: Multi-variable type inference failed */
        b(f70.n<? super T> nVar) {
            this.f32593a = nVar;
        }

        @Override // gk0.f
        public void a(gk0.d<T> call, Throwable t11) {
            kotlin.jvm.internal.s.i(call, "call");
            kotlin.jvm.internal.s.i(t11, "t");
            f70.n<T> nVar = this.f32593a;
            u.Companion companion = l30.u.INSTANCE;
            nVar.resumeWith(l30.u.b(l30.v.a(t11)));
        }

        @Override // gk0.f
        public void b(gk0.d<T> call, y<T> response) {
            kotlin.jvm.internal.s.i(call, "call");
            kotlin.jvm.internal.s.i(response, "response");
            if (!response.g()) {
                f70.n<T> nVar = this.f32593a;
                u.Companion companion = l30.u.INSTANCE;
                nVar.resumeWith(l30.u.b(l30.v.a(new HttpException(response))));
                return;
            }
            T tA = response.a();
            if (tA != null) {
                this.f32593a.resumeWith(l30.u.b(tA));
                return;
            }
            Object objI = call.f().i(p.class);
            kotlin.jvm.internal.s.f(objI);
            p pVar = (p) objI;
            KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException("Response from " + pVar.b().getName() + com.modiface.mfecommon.utils.h.f20778d + pVar.a().getName() + " was null but response body type was declared as non-null");
            f70.n<T> nVar2 = this.f32593a;
            u.Companion companion2 = l30.u.INSTANCE;
            nVar2.resumeWith(l30.u.b(l30.v.a(kotlinNullPointerException)));
        }
    }

    /* JADX INFO: compiled from: KotlinExtensions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements z30.l<Throwable, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ gk0.d<T> f32594a;

        c(gk0.d<T> dVar) {
            this.f32594a = dVar;
        }

        public final void a(Throwable th2) {
            this.f32594a.cancel();
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Throwable th2) {
            a(th2);
            return j0.f45804a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: KotlinExtensions.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J/\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00022\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000b\u001a\u00020\u00062\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"gk0/q$d", "Lgk0/f;", "Lgk0/d;", "call", "Lgk0/y;", "response", "Ll30/j0;", "b", "(Lgk0/d;Lgk0/y;)V", "", "t", "a", "(Lgk0/d;Ljava/lang/Throwable;)V", "retrofit"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d<T> implements gk0.f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f70.n<T> f32595a;

        /* JADX WARN: Multi-variable type inference failed */
        d(f70.n<? super T> nVar) {
            this.f32595a = nVar;
        }

        @Override // gk0.f
        public void a(gk0.d<T> call, Throwable t11) {
            kotlin.jvm.internal.s.i(call, "call");
            kotlin.jvm.internal.s.i(t11, "t");
            f70.n<T> nVar = this.f32595a;
            u.Companion companion = l30.u.INSTANCE;
            nVar.resumeWith(l30.u.b(l30.v.a(t11)));
        }

        @Override // gk0.f
        public void b(gk0.d<T> call, y<T> response) {
            kotlin.jvm.internal.s.i(call, "call");
            kotlin.jvm.internal.s.i(response, "response");
            if (response.g()) {
                f70.n<T> nVar = this.f32595a;
                u.Companion companion = l30.u.INSTANCE;
                nVar.resumeWith(l30.u.b(response.a()));
            } else {
                f70.n<T> nVar2 = this.f32595a;
                u.Companion companion2 = l30.u.INSTANCE;
                nVar2.resumeWith(l30.u.b(l30.v.a(new HttpException(response))));
            }
        }
    }

    /* JADX INFO: compiled from: KotlinExtensions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements z30.l<Throwable, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ gk0.d<T> f32596a;

        e(gk0.d<T> dVar) {
            this.f32596a = dVar;
        }

        public final void a(Throwable th2) {
            this.f32596a.cancel();
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Throwable th2) {
            a(th2);
            return j0.f45804a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: KotlinExtensions.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"gk0/q$f", "Lgk0/f;", "Lgk0/d;", "call", "Lgk0/y;", "response", "Ll30/j0;", "b", "(Lgk0/d;Lgk0/y;)V", "", "t", "a", "(Lgk0/d;Ljava/lang/Throwable;)V", "retrofit"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f<T> implements gk0.f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f70.n<y<T>> f32597a;

        /* JADX WARN: Multi-variable type inference failed */
        f(f70.n<? super y<T>> nVar) {
            this.f32597a = nVar;
        }

        @Override // gk0.f
        public void a(gk0.d<T> call, Throwable t11) {
            kotlin.jvm.internal.s.i(call, "call");
            kotlin.jvm.internal.s.i(t11, "t");
            f70.n<y<T>> nVar = this.f32597a;
            u.Companion companion = l30.u.INSTANCE;
            nVar.resumeWith(l30.u.b(l30.v.a(t11)));
        }

        @Override // gk0.f
        public void b(gk0.d<T> call, y<T> response) {
            kotlin.jvm.internal.s.i(call, "call");
            kotlin.jvm.internal.s.i(response, "response");
            this.f32597a.resumeWith(l30.u.b(response));
        }
    }

    /* JADX INFO: compiled from: KotlinExtensions.kt */
    @kotlin.coroutines.jvm.internal.f(c = "retrofit2.KotlinExtensions", f = "KotlinExtensions.kt", l = {R.styleable.AppCompatTheme_windowActionModeOverlay}, m = "suspendAndThrow")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f32598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f32599b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f32600c;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f32599b = obj;
            this.f32600c |= Integer.MIN_VALUE;
            return q.e(null, this);
        }
    }

    /* JADX INFO: compiled from: KotlinExtensions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Continuation<?> f32601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Throwable f32602b;

        h(Continuation<?> continuation, Throwable th2) {
            this.f32601a = continuation;
            this.f32602b = th2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Continuation continuationC = q30.b.c(this.f32601a);
            u.Companion companion = l30.u.INSTANCE;
            continuationC.resumeWith(l30.u.b(l30.v.a(this.f32602b)));
        }
    }

    public static final <T> Object a(gk0.d<T> dVar, Continuation<? super T> continuation) {
        f70.p pVar = new f70.p(q30.b.c(continuation), 1);
        pVar.B();
        pVar.v(new a(dVar));
        dVar.r0(new b(pVar));
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objU;
    }

    public static final <T> Object b(gk0.d<T> dVar, Continuation<? super T> continuation) {
        f70.p pVar = new f70.p(q30.b.c(continuation), 1);
        pVar.B();
        pVar.v(new c(dVar));
        dVar.r0(new d(pVar));
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objU;
    }

    public static final <T> Object c(gk0.d<T> dVar, Continuation<? super y<T>> continuation) {
        f70.p pVar = new f70.p(q30.b.c(continuation), 1);
        pVar.B();
        pVar.v(new e(dVar));
        dVar.r0(new f(pVar));
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objU;
    }

    public static final Object d(gk0.d<j0> dVar, Continuation<? super j0> continuation) {
        kotlin.jvm.internal.s.g(dVar, "null cannot be cast to non-null type retrofit2.Call<kotlin.Unit?>");
        return b(dVar, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(java.lang.Throwable r4, kotlin.coroutines.Continuation<?> r5) {
        /*
            boolean r0 = r5 instanceof gk0.q.g
            if (r0 == 0) goto L13
            r0 = r5
            gk0.q$g r0 = (gk0.q.g) r0
            int r1 = r0.f32600c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f32600c = r1
            goto L18
        L13:
            gk0.q$g r0 = new gk0.q$g
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f32599b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f32600c
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            java.lang.Object r4 = r0.f32598a
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            l30.v.b(r5)
            goto L5c
        L35:
            l30.v.b(r5)
            r0.f32598a = r4
            r0.f32600c = r3
            f70.k0 r5 = f70.e1.a()
            p30.h r2 = r0.getContext()
            gk0.q$h r3 = new gk0.q$h
            r3.<init>(r0, r4)
            r5.R1(r2, r3)
            java.lang.Object r4 = q30.b.f()
            java.lang.Object r5 = q30.b.f()
            if (r4 != r5) goto L59
            kotlin.coroutines.jvm.internal.h.c(r0)
        L59:
            if (r4 != r1) goto L5c
            return r1
        L5c:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: gk0.q.e(java.lang.Throwable, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
