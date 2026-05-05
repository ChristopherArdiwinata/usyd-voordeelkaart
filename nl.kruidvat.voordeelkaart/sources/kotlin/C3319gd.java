package kotlin;

import com.adyen.threeds2.R;
import f70.n;
import f70.o0;
import i2.a1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.h;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import n2.b2;
import n2.c2;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: v3.gd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Tooltip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0011\u0010\u0019R\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0014¨\u0006\u001f"}, d2 = {"Lv3/gd;", "Lv3/fd;", "", "initialIsVisible", "isPersistent", "Ln2/c2;", "mutatorMutex", "<init>", "(ZZLn2/c2;)V", "Ln2/b2;", "mutatePriority", "Ll30/j0;", "d", "(Ln2/b2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dismiss", "()V", "b", "a", "Z", "f", "()Z", "Ln2/c2;", "Li2/a1;", "c", "Li2/a1;", "()Li2/a1;", "transition", "Lf70/n;", "Lf70/n;", "job", "isVisible", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3319gd implements InterfaceC3304fd {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean isPersistent;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final c2 mutatorMutex;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final a1<Boolean> transition;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private n<? super j0> job;

    /* JADX INFO: renamed from: v3.gd$a */
    /* JADX INFO: compiled from: Tooltip.kt */
    @f(c = "androidx.compose.material3.TooltipStateImpl$show$2", f = "Tooltip.kt", l = {1184, 1186}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements l<Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f78120a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<Continuation<? super j0>, Object> f78122c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b2 f78123d;

        /* JADX INFO: renamed from: v3.gd$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Tooltip.kt */
        @f(c = "androidx.compose.material3.TooltipStateImpl$show$2$1", f = "Tooltip.kt", l = {1186}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class C1161a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f78124a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l<Continuation<? super j0>, Object> f78125b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C1161a(l<? super Continuation<? super j0>, ? extends Object> lVar, Continuation<? super C1161a> continuation) {
                super(2, continuation);
                this.f78125b = lVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C1161a(this.f78125b, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C1161a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f78124a;
                if (i11 == 0) {
                    v.b(obj);
                    l<Continuation<? super j0>, Object> lVar = this.f78125b;
                    this.f78124a = 1;
                    if (lVar.invoke(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(l<? super Continuation<? super j0>, ? extends Object> lVar, b2 b2Var, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f78122c = lVar;
            this.f78123d = b2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return C3319gd.this.new a(this.f78122c, this.f78123d, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
        
            if (f70.c3.c(1500, r5, r4) == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r4.f78120a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto Le
                if (r1 != r2) goto L14
            Le:
                l30.v.b(r5)     // Catch: java.lang.Throwable -> L12
                goto L45
            L12:
                r5 = move-exception
                goto L53
            L14:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1c:
                l30.v.b(r5)
                v3.gd r5 = kotlin.C3319gd.this     // Catch: java.lang.Throwable -> L12
                boolean r5 = r5.getIsPersistent()     // Catch: java.lang.Throwable -> L12
                if (r5 == 0) goto L32
                z30.l<kotlin.coroutines.Continuation<? super l30.j0>, java.lang.Object> r5 = r4.f78122c     // Catch: java.lang.Throwable -> L12
                r4.f78120a = r3     // Catch: java.lang.Throwable -> L12
                java.lang.Object r5 = r5.invoke(r4)     // Catch: java.lang.Throwable -> L12
                if (r5 != r0) goto L45
                goto L44
            L32:
                v3.gd$a$a r5 = new v3.gd$a$a     // Catch: java.lang.Throwable -> L12
                z30.l<kotlin.coroutines.Continuation<? super l30.j0>, java.lang.Object> r1 = r4.f78122c     // Catch: java.lang.Throwable -> L12
                r3 = 0
                r5.<init>(r1, r3)     // Catch: java.lang.Throwable -> L12
                r4.f78120a = r2     // Catch: java.lang.Throwable -> L12
                r1 = 1500(0x5dc, double:7.41E-321)
                java.lang.Object r5 = f70.c3.c(r1, r5, r4)     // Catch: java.lang.Throwable -> L12
                if (r5 != r0) goto L45
            L44:
                return r0
            L45:
                n2.b2 r5 = r4.f78123d
                n2.b2 r0 = n2.b2.PreventUserInput
                if (r5 == r0) goto L50
                v3.gd r5 = kotlin.C3319gd.this
                r5.dismiss()
            L50:
                l30.j0 r5 = l30.j0.f45804a
                return r5
            L53:
                n2.b2 r0 = r4.f78123d
                n2.b2 r1 = n2.b2.PreventUserInput
                if (r0 == r1) goto L5e
                v3.gd r0 = kotlin.C3319gd.this
                r0.dismiss()
            L5e:
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C3319gd.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super j0> continuation) {
            return ((a) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: v3.gd$b */
    /* JADX INFO: compiled from: Tooltip.kt */
    @f(c = "androidx.compose.material3.TooltipStateImpl$show$cancellableShow$1", f = "Tooltip.kt", l = {1655}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
    static final class b extends m implements l<Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f78126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f78127b;

        b(Continuation<? super b> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return C3319gd.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f78127b;
            if (i11 == 0) {
                v.b(obj);
                C3319gd c3319gd = C3319gd.this;
                this.f78126a = c3319gd;
                this.f78127b = 1;
                f70.p pVar = new f70.p(q30.b.c(this), 1);
                pVar.B();
                c3319gd.a().h(kotlin.coroutines.jvm.internal.b.a(true));
                c3319gd.job = pVar;
                Object objU = pVar.u();
                if (objU == q30.b.f()) {
                    h.c(this);
                }
                if (objU == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super j0> continuation) {
            return ((b) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    public C3319gd(boolean z11, boolean z12, c2 c2Var) {
        this.isPersistent = z12;
        this.mutatorMutex = c2Var;
        this.transition = new a1<>(Boolean.valueOf(z11));
    }

    @Override // kotlin.InterfaceC3304fd
    public a1<Boolean> a() {
        return this.transition;
    }

    @Override // kotlin.InterfaceC3304fd
    public void b() {
        n<? super j0> nVar = this.job;
        if (nVar != null) {
            n.a.a(nVar, null, 1, null);
        }
    }

    @Override // kotlin.InterfaceC3304fd
    public Object d(b2 b2Var, Continuation<? super j0> continuation) {
        Object objD = this.mutatorMutex.d(b2Var, new a(new b(null), b2Var, null), continuation);
        return objD == q30.b.f() ? objD : j0.f45804a;
    }

    @Override // kotlin.InterfaceC3304fd
    public void dismiss() {
        n<? super j0> nVar;
        a().h(Boolean.FALSE);
        if (!getIsPersistent() || (nVar = this.job) == null) {
            return;
        }
        n.a.a(nVar, null, 1, null);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public boolean getIsPersistent() {
        return this.isPersistent;
    }

    @Override // kotlin.InterfaceC3304fd
    public boolean isVisible() {
        return a().a().booleanValue() || a().b().booleanValue();
    }
}
