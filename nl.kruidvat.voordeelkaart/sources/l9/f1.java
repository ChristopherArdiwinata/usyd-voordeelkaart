package l9;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.u;

/* JADX INFO: compiled from: SimpleChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\f\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00028\u0000H\u0096A¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\u0006\u0010\u000e\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Ll9/f1;", "T", "Ll9/e1;", "Lf70/o0;", "Lh70/x;", "scope", "channel", "<init>", "(Lf70/o0;Lh70/x;)V", "Lkotlin/Function0;", "Ll30/j0;", "block", "D0", "(Lz30/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "element", "j", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lh70/k;", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "cause", "", "i", "(Ljava/lang/Throwable;)Z", "b", "Lh70/x;", "getChannel", "()Lh70/x;", "Lp30/h;", "getCoroutineContext", "()Lp30/h;", "coroutineContext", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f1<T> implements e1<T>, f70.o0, h70.x<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ f70.o0 f46543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final h70.x<T> channel;

    /* JADX INFO: compiled from: SimpleChannelFlow.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.SimpleProducerScopeImpl", f = "SimpleChannelFlow.kt", l = {R.styleable.AppCompatTheme_seekBarStyle}, m = "awaitClose", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f46545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f46546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f46547c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f1<T> f46548d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f46549e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(f1<T> f1Var, Continuation<? super a> continuation) {
            super(continuation);
            this.f46548d = f1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f46547c = obj;
            this.f46549e |= Integer.MIN_VALUE;
            return this.f46548d.D0(null, this);
        }
    }

    /* JADX INFO: compiled from: SimpleChannelFlow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.l<Throwable, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f70.n<l30.j0> f46550a;

        /* JADX WARN: Multi-variable type inference failed */
        b(f70.n<? super l30.j0> nVar) {
            this.f46550a = nVar;
        }

        public final void a(Throwable th2) {
            f70.n<l30.j0> nVar = this.f46550a;
            u.Companion companion = l30.u.INSTANCE;
            nVar.resumeWith(l30.u.b(l30.j0.f45804a));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(Throwable th2) {
            a(th2);
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f1(f70.o0 scope, h70.x<? super T> channel) {
        kotlin.jvm.internal.s.i(scope, "scope");
        kotlin.jvm.internal.s.i(channel, "channel");
        this.f46543a = scope;
        this.channel = channel;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // l9.e1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object D0(z30.a<l30.j0> r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof l9.f1.a
            if (r0 == 0) goto L13
            r0 = r7
            l9.f1$a r0 = (l9.f1.a) r0
            int r1 = r0.f46549e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f46549e = r1
            goto L18
        L13:
            l9.f1$a r0 = new l9.f1$a
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f46547c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f46549e
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r6 = r0.f46546b
            f70.b2 r6 = (f70.b2) r6
            java.lang.Object r6 = r0.f46545a
            z30.a r6 = (z30.a) r6
            l30.v.b(r7)     // Catch: java.lang.Throwable -> L31
            goto L76
        L31:
            r7 = move-exception
            goto L84
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            l30.v.b(r7)
            p30.h r7 = r5.getCoroutineContext()     // Catch: java.lang.Throwable -> L31
            f70.b2$b r2 = f70.b2.INSTANCE     // Catch: java.lang.Throwable -> L31
            p30.h$b r7 = r7.get(r2)     // Catch: java.lang.Throwable -> L31
            if (r7 == 0) goto L7c
            f70.b2 r7 = (f70.b2) r7     // Catch: java.lang.Throwable -> L31
            r0.f46545a = r6     // Catch: java.lang.Throwable -> L31
            r0.f46546b = r7     // Catch: java.lang.Throwable -> L31
            r0.f46549e = r3     // Catch: java.lang.Throwable -> L31
            f70.p r2 = new f70.p     // Catch: java.lang.Throwable -> L31
            kotlin.coroutines.Continuation r4 = q30.b.c(r0)     // Catch: java.lang.Throwable -> L31
            r2.<init>(r4, r3)     // Catch: java.lang.Throwable -> L31
            r2.B()     // Catch: java.lang.Throwable -> L31
            l9.f1$b r3 = new l9.f1$b     // Catch: java.lang.Throwable -> L31
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L31
            r7.W0(r3)     // Catch: java.lang.Throwable -> L31
            java.lang.Object r7 = r2.u()     // Catch: java.lang.Throwable -> L31
            java.lang.Object r2 = q30.b.f()     // Catch: java.lang.Throwable -> L31
            if (r7 != r2) goto L73
            kotlin.coroutines.jvm.internal.h.c(r0)     // Catch: java.lang.Throwable -> L31
        L73:
            if (r7 != r1) goto L76
            return r1
        L76:
            r6.invoke()
            l30.j0 r6 = l30.j0.f45804a
            return r6
        L7c:
            java.lang.String r7 = "Internal error, context should have a job."
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L31
            r0.<init>(r7)     // Catch: java.lang.Throwable -> L31
            throw r0     // Catch: java.lang.Throwable -> L31
        L84:
            r6.invoke()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.f1.D0(z30.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // h70.x
    public Object a(T element) {
        return this.channel.a(element);
    }

    @Override // f70.o0
    public p30.h getCoroutineContext() {
        return this.f46543a.getCoroutineContext();
    }

    @Override // h70.x
    public boolean i(Throwable cause) {
        return this.channel.i(cause);
    }

    @Override // h70.x
    public Object j(T t11, Continuation<? super l30.j0> continuation) {
        return this.channel.j(t11, continuation);
    }
}
