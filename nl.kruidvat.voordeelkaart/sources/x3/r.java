package x3;

import com.adyen.threeds2.R;
import f70.o0;
import kotlin.C3835g3;
import kotlin.InterfaceC3827f2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;

/* JADX INFO: compiled from: PullToRefresh.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J'\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b#\u0010$J\u0018\u0010&\u001a\u00020%2\u0006\u0010\u0010\u001a\u00020%H\u0096@¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0006¢\u0006\u0004\b(\u0010\u001dR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010*\u001a\u0004\b6\u0010,\"\u0004\b7\u0010.R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010\u0018\"\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER+\u0010L\u001a\u00020\u00132\u0006\u0010G\u001a\u00020\u00138B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010\u0018\"\u0004\bK\u0010BR+\u0010P\u001a\u00020\u00132\u0006\u0010G\u001a\u00020\u00138B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bM\u0010I\u001a\u0004\bN\u0010\u0018\"\u0004\bO\u0010BR\u0014\u0010R\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010\u0018R\u0014\u0010V\u001a\u00020S8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0014\u0010X\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010\u0018R\u0014\u0010Z\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010,¨\u0006["}, d2 = {"Lx3/r;", "Ln5/m;", "Lg5/a;", "", "isRefreshing", "Lkotlin/Function0;", "Ll30/j0;", "onRefresh", "enabled", "Lx3/s;", "state", "Ll6/i;", "threshold", "<init>", "(ZLz30/a;ZLx3/s;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lu4/e;", "available", "n3", "(J)J", "", "velocity", "v3", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m3", "()F", "l3", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k3", "I2", "()V", "Lg5/g;", "source", "M1", "(JI)J", "consumed", "W0", "(JJI)J", "Ll6/z;", "T1", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "D3", "r", "Z", "u3", "()Z", "z3", "(Z)V", "x", "Lz30/a;", "getOnRefresh", "()Lz30/a;", "y3", "(Lz30/a;)V", "y", "getEnabled", "x3", "A", "Lx3/s;", "r3", "()Lx3/s;", "A3", "(Lx3/s;)V", "B", "F", "getThreshold-D9Ej5fM", "B3", "(F)V", "Ln5/j;", "C", "Ln5/j;", "nestedScrollNode", "<set-?>", m20.a.f49006c, "Lz3/f2;", "t3", "C3", "verticalOffset", "E", "p3", "w3", "distancePulled", "o3", "adjustedDistancePulled", "", "s3", "()I", "thresholdPx", "q3", "progress", "D2", "shouldAutoInvalidate", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r extends n5.m implements g5.a {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private s state;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private float threshold;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private n5.j nestedScrollNode;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final InterfaceC3827f2 verticalOffset;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final InterfaceC3827f2 distancePulled;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean isRefreshing;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private z30.a<j0> onRefresh;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: compiled from: PullToRefresh.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", f = "PullToRefresh.kt", l = {384}, m = "animateToHidden")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f85755a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f85757c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f85755a = obj;
            this.f85757c |= Integer.MIN_VALUE;
            return r.this.k3(this);
        }
    }

    /* JADX INFO: compiled from: PullToRefresh.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", f = "PullToRefresh.kt", l = {371}, m = "animateToThreshold")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f85758a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f85760c;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f85758a = obj;
            this.f85760c |= Integer.MIN_VALUE;
            return r.this.l3(this);
        }
    }

    /* JADX INFO: compiled from: PullToRefresh.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$onAttach$1", f = "PullToRefresh.kt", l = {260}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f85761a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return r.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f85761a;
            if (i11 == 0) {
                l30.v.b(obj);
                s state = r.this.getState();
                float f11 = r.this.getIsRefreshing() ? 1.0f : 0.0f;
                this.f85761a = 1;
                if (state.d(f11, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PullToRefresh.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$onPostScroll$1", f = "PullToRefresh.kt", l = {288}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f85763a;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return r.this.new d(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f85763a;
            if (i11 == 0) {
                l30.v.b(obj);
                if (!r.this.getState().c()) {
                    s state = r.this.getState();
                    float fT3 = r.this.t3() / r.this.s3();
                    this.f85763a = 1;
                    if (state.d(fT3, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PullToRefresh.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", f = "PullToRefresh.kt", l = {298}, m = "onPreFling-QWom1Mo")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f85765a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f85766b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f85768d;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f85766b = obj;
            this.f85768d |= Integer.MIN_VALUE;
            return r.this.T1(0L, this);
        }
    }

    /* JADX INFO: compiled from: PullToRefresh.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", f = "PullToRefresh.kt", l = {345}, m = "onRelease")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f85769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f85770b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f85772d;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f85770b = obj;
            this.f85772d |= Integer.MIN_VALUE;
            return r.this.v3(0.0f, this);
        }
    }

    /* JADX INFO: compiled from: PullToRefresh.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$update$1", f = "PullToRefresh.kt", l = {304, 306}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f85773a;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return r.this.new g(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
        
            if (r5.k3(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
        
            if (r5.l3(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
        
            return r0;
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
                int r1 = r4.f85773a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L17:
                l30.v.b(r5)
                goto L3c
            L1b:
                l30.v.b(r5)
                x3.r r5 = x3.r.this
                boolean r5 = r5.getIsRefreshing()
                if (r5 != 0) goto L31
                x3.r r5 = x3.r.this
                r4.f85773a = r3
                java.lang.Object r5 = x3.r.f3(r5, r4)
                if (r5 != r0) goto L3c
                goto L3b
            L31:
                x3.r r5 = x3.r.this
                r4.f85773a = r2
                java.lang.Object r5 = x3.r.g3(r5, r4)
                if (r5 != r0) goto L3c
            L3b:
                return r0
            L3c:
                l30.j0 r5 = l30.j0.f45804a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: x3.r.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public /* synthetic */ r(boolean z11, z30.a aVar, boolean z12, s sVar, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, aVar, z12, sVar, f11);
    }

    private final void C3(float f11) {
        this.verticalOffset.J(f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k3(kotlin.coroutines.Continuation<? super l30.j0> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof x3.r.a
            if (r0 == 0) goto L13
            r0 = r6
            x3.r$a r0 = (x3.r.a) r0
            int r1 = r0.f85757c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f85757c = r1
            goto L18
        L13:
            x3.r$a r0 = new x3.r$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f85755a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f85757c
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            l30.v.b(r6)     // Catch: java.lang.Throwable -> L2a
            goto L42
        L2a:
            r6 = move-exception
            goto L4b
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            l30.v.b(r6)
            x3.s r6 = r5.state     // Catch: java.lang.Throwable -> L2a
            r0.f85757c = r3     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r6 = r6.b(r0)     // Catch: java.lang.Throwable -> L2a
            if (r6 != r1) goto L42
            return r1
        L42:
            r5.w3(r4)
            r5.C3(r4)
            l30.j0 r6 = l30.j0.f45804a
            return r6
        L4b:
            r5.w3(r4)
            r5.C3(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.r.k3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l3(kotlin.coroutines.Continuation<? super l30.j0> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof x3.r.b
            if (r0 == 0) goto L13
            r0 = r5
            x3.r$b r0 = (x3.r.b) r0
            int r1 = r0.f85760c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f85760c = r1
            goto L18
        L13:
            x3.r$b r0 = new x3.r$b
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f85758a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f85760c
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            l30.v.b(r5)     // Catch: java.lang.Throwable -> L29
            goto L41
        L29:
            r5 = move-exception
            goto L5a
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L33:
            l30.v.b(r5)
            x3.s r5 = r4.state     // Catch: java.lang.Throwable -> L29
            r0.f85760c = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r5 = r5.e(r0)     // Catch: java.lang.Throwable -> L29
            if (r5 != r1) goto L41
            return r1
        L41:
            boolean r5 = r4.getIsAttached()
            if (r5 == 0) goto L57
            int r5 = r4.s3()
            float r5 = (float) r5
            r4.w3(r5)
            int r5 = r4.s3()
            float r5 = (float) r5
            r4.C3(r5)
        L57:
            l30.j0 r5 = l30.j0.f45804a
            return r5
        L5a:
            boolean r0 = r4.getIsAttached()
            if (r0 == 0) goto L70
            int r0 = r4.s3()
            float r0 = (float) r0
            r4.w3(r0)
            int r0 = r4.s3()
            float r0 = (float) r0
            r4.C3(r0)
        L70:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.r.l3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final float m3() {
        if (o3() <= s3()) {
            return o3();
        }
        float fM = f40.k.m(Math.abs(q3()) - 1.0f, 0.0f, 2.0f);
        return s3() + (s3() * (fM - (((float) Math.pow(fM, 2)) / 4)));
    }

    private final long n3(long available) {
        float fP3;
        if (this.isRefreshing) {
            fP3 = 0.0f;
        } else {
            float fE = f40.k.e(p3() + Float.intBitsToFloat((int) (available & 4294967295L)), 0.0f);
            fP3 = fE - p3();
            w3(fE);
            C3(m3());
        }
        return u4.e.e((((long) Float.floatToRawIntBits(fP3)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
    }

    private final float o3() {
        return p3() * 0.5f;
    }

    private final float p3() {
        return this.distancePulled.a();
    }

    private final float q3() {
        return o3() / s3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int s3() {
        return n5.k.m(this).O0(this.threshold);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float t3() {
        return this.verticalOffset.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v3(float r6, kotlin.coroutines.Continuation<? super java.lang.Float> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof x3.r.f
            if (r0 == 0) goto L13
            r0 = r7
            x3.r$f r0 = (x3.r.f) r0
            int r1 = r0.f85772d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f85772d = r1
            goto L18
        L13:
            x3.r$f r0 = new x3.r$f
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f85770b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f85772d
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            float r6 = r0.f85769a
            l30.v.b(r7)
            goto L6c
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            l30.v.b(r7)
            boolean r7 = r5.isRefreshing
            if (r7 == 0) goto L40
            java.lang.Float r6 = kotlin.coroutines.jvm.internal.b.c(r4)
            return r6
        L40:
            float r7 = r5.o3()
            int r2 = r5.s3()
            float r2 = (float) r2
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 <= 0) goto L52
            z30.a<l30.j0> r7 = r5.onRefresh
            r7.invoke()
        L52:
            float r7 = r5.p3()
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 != 0) goto L5c
        L5a:
            r6 = r4
            goto L61
        L5c:
            int r7 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r7 >= 0) goto L61
            goto L5a
        L61:
            r0.f85769a = r6
            r0.f85772d = r3
            java.lang.Object r7 = r5.k3(r0)
            if (r7 != r1) goto L6c
            return r1
        L6c:
            r5.w3(r4)
            java.lang.Float r6 = kotlin.coroutines.jvm.internal.b.c(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.r.v3(float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void w3(float f11) {
        this.distancePulled.J(f11);
    }

    public final void A3(s sVar) {
        this.state = sVar;
    }

    public final void B3(float f11) {
        this.threshold = f11;
    }

    @Override // o4.m.c
    /* JADX INFO: renamed from: D2 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    public final void D3() {
        f70.k.d(y2(), null, null, new g(null), 3, null);
    }

    @Override // o4.m.c
    public void I2() {
        Z2(this.nestedScrollNode);
        f70.k.d(y2(), null, null, new c(null), 3, null);
        C3(this.isRefreshing ? s3() : 0.0f);
    }

    @Override // g5.a
    public long M1(long available, int source) {
        return this.state.c() ? u4.e.INSTANCE.c() : !this.enabled ? u4.e.INSTANCE.c() : (!g5.g.d(source, g5.g.INSTANCE.b()) || Float.intBitsToFloat((int) (4294967295L & available)) >= 0.0f) ? u4.e.INSTANCE.c() : n3(available);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // g5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object T1(long r5, kotlin.coroutines.Continuation<? super l6.z> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof x3.r.e
            if (r0 == 0) goto L13
            r0 = r7
            x3.r$e r0 = (x3.r.e) r0
            int r1 = r0.f85768d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f85768d = r1
            goto L18
        L13:
            x3.r$e r0 = new x3.r$e
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f85766b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f85768d
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            float r5 = r0.f85765a
            l30.v.b(r7)
            goto L47
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            l30.v.b(r7)
            float r5 = l6.z.i(r5)
            r6 = 0
            r0.f85765a = r6
            r0.f85768d = r3
            java.lang.Object r7 = r4.v3(r5, r0)
            if (r7 != r1) goto L46
            return r1
        L46:
            r5 = r6
        L47:
            java.lang.Number r7 = (java.lang.Number) r7
            float r6 = r7.floatValue()
            long r5 = l6.a0.a(r5, r6)
            l6.z r5 = l6.z.b(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.r.T1(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // g5.a
    public long W0(long consumed, long available, int source) {
        if (this.state.c()) {
            return u4.e.INSTANCE.c();
        }
        if (!this.enabled) {
            return u4.e.INSTANCE.c();
        }
        if (!g5.g.d(source, g5.g.INSTANCE.b())) {
            return u4.e.INSTANCE.c();
        }
        long jN3 = n3(available);
        f70.k.d(y2(), null, null, new d(null), 3, null);
        return jN3;
    }

    /* JADX INFO: renamed from: r3, reason: from getter */
    public final s getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: u3, reason: from getter */
    public final boolean getIsRefreshing() {
        return this.isRefreshing;
    }

    public final void x3(boolean z11) {
        this.enabled = z11;
    }

    public final void y3(z30.a<j0> aVar) {
        this.onRefresh = aVar;
    }

    public final void z3(boolean z11) {
        this.isRefreshing = z11;
    }

    private r(boolean z11, z30.a<j0> aVar, boolean z12, s sVar, float f11) {
        this.isRefreshing = z11;
        this.onRefresh = aVar;
        this.enabled = z12;
        this.state = sVar;
        this.threshold = f11;
        this.nestedScrollNode = g5.f.c(this, null);
        this.verticalOffset = C3835g3.a(0.0f);
        this.distancePulled = C3835g3.a(0.0f);
    }
}
