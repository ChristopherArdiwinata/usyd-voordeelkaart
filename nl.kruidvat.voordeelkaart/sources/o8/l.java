package o8;

import android.content.Context;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import f70.b2;
import f70.l0;
import f70.o0;
import i70.b0;
import i70.p0;
import kotlin.C3968z3;
import kotlin.InterfaceC3811d0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.v;

/* JADX INFO: compiled from: SessionWorker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a<\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0082@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lo8/p;", "Landroid/content/Context;", "context", "Lo8/g;", "session", "Lo8/o;", "timeouts", "Lkotlin/Function0;", "Lf70/b2;", "effectJobFactory", "Ll30/j0;", "b", "(Lo8/p;Landroid/content/Context;Lo8/g;Lo8/o;Lz30/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "glance_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {

    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"o8/l$a", "Lp30/a;", "Lf70/l0;", "Lp30/h;", "context", "", "exception", "Ll30/j0;", "handleException", "(Lp30/h;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends p30.a implements l0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f56918a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o8.g f56919b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f56920c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(l0.Companion companion, p pVar, o8.g gVar, Context context) {
            super(companion);
            this.f56918a = pVar;
            this.f56919b = gVar;
            this.f56920c = context;
        }

        @Override // f70.l0
        public void handleException(p30.h context, Throwable exception) {
            p pVar = this.f56918a;
            f70.k.d(pVar, null, null, new h(this.f56919b, this.f56920c, exception, pVar, null), 3, null);
        }
    }

    /* JADX INFO: compiled from: SessionWorker.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.session.SessionWorkerKt", f = "SessionWorker.kt", l = {230, 233}, m = "runSession")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f56921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f56922b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f56923c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f56924d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f56925e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f56926f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f56927g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f56928h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        /* synthetic */ Object f56929i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f56930j;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f56929i = obj;
            this.f56930j |= Integer.MIN_VALUE;
            return l.b(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: SessionWorker.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.session.SessionWorkerKt$runSession$3", f = "SessionWorker.kt", l = {188, 192}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f56931a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f56932b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3811d0 f56933c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o8.g f56934d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Context f56935e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ C3968z3 f56936f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ p f56937g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(InterfaceC3811d0 interfaceC3811d0, o8.g gVar, Context context, C3968z3 c3968z3, p pVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f56933c = interfaceC3811d0;
            this.f56934d = gVar;
            this.f56935e = context;
            this.f56936f = c3968z3;
            this.f56937g = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f56933c, this.f56934d, this.f56935e, this.f56936f, this.f56937g, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
        
            if (r6.X0(r5) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r5.f56932b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L24
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                java.lang.Object r0 = r5.f56931a
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                l30.v.b(r6)
                goto L4f
            L16:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1e:
                l30.v.b(r6)     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L56
                goto L56
            L22:
                r6 = move-exception
                goto L3f
            L24:
                l30.v.b(r6)
                z3.d0 r6 = r5.f56933c     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L56
                o8.g r1 = r5.f56934d     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L56
                android.content.Context r4 = r5.f56935e     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L56
                z30.p r1 = r1.j(r4)     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L56
                r6.z(r1)     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L56
                z3.z3 r6 = r5.f56936f     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L56
                r5.f56932b = r3     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L56
                java.lang.Object r6 = r6.X0(r5)     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L56
                if (r6 != r0) goto L56
                goto L4d
            L3f:
                o8.g r1 = r5.f56934d
                android.content.Context r3 = r5.f56935e
                r5.f56931a = r6
                r5.f56932b = r2
                java.lang.Object r1 = r1.f(r3, r6, r5)
                if (r1 != r0) goto L4e
            L4d:
                return r0
            L4e:
                r0 = r6
            L4f:
                o8.p r6 = r5.f56937g
                java.lang.String r1 = "Error in recomposition coroutine"
                f70.p0.c(r6, r1, r0)
            L56:
                l30.j0 r6 = l30.j0.f45804a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: o8.l.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: SessionWorker.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.session.SessionWorkerKt$runSession$4", f = "SessionWorker.kt", l = {198}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f56938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f56939b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C3968z3 f56940c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o8.g f56941d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b0<Boolean> f56942e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Context f56943f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ d8.p f56944g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ p f56945h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ TimeoutOptions f56946i;

        /* JADX INFO: compiled from: SessionWorker.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.session.SessionWorkerKt$runSession$4$1", f = "SessionWorker.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, 217}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz3/z3$d;", "state", "Ll30/j0;", "<anonymous>", "(Lz3/z3$d;)V"}, k = 3, mv = {1, 8, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<C3968z3.d, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f56947a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f56948b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ o8.g f56949c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ C3968z3 f56950d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ m0 f56951e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ b0<Boolean> f56952f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Context f56953g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ d8.p f56954h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ p f56955i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ TimeoutOptions f56956j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ o0 f56957k;

            /* JADX INFO: renamed from: o8.l$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SessionWorker.kt */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public /* synthetic */ class C0884a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f56958a;

                static {
                    int[] iArr = new int[C3968z3.d.values().length];
                    try {
                        iArr[C3968z3.d.Idle.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[C3968z3.d.ShutDown.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f56958a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(o8.g gVar, C3968z3 c3968z3, m0 m0Var, b0<Boolean> b0Var, Context context, d8.p pVar, p pVar2, TimeoutOptions timeoutOptions, o0 o0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f56949c = gVar;
                this.f56950d = c3968z3;
                this.f56951e = m0Var;
                this.f56952f = b0Var;
                this.f56953g = context;
                this.f56954h = pVar;
                this.f56955i = pVar2;
                this.f56956j = timeoutOptions;
                this.f56957k = o0Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(C3968z3.d dVar, Continuation<? super j0> continuation) {
                return ((a) create(dVar, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f56949c, this.f56950d, this.f56951e, this.f56952f, this.f56953g, this.f56954h, this.f56955i, this.f56956j, this.f56957k, continuation);
                aVar.f56948b = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:26:0x0093, code lost:
            
                if (r9.emit(r1, r8) == r0) goto L27;
             */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = q30.b.f()
                    int r1 = r8.f56947a
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1f
                    if (r1 == r3) goto L1b
                    if (r1 != r2) goto L13
                    l30.v.b(r9)
                    goto L96
                L13:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r0)
                    throw r9
                L1b:
                    l30.v.b(r9)
                    goto L71
                L1f:
                    l30.v.b(r9)
                    java.lang.Object r9 = r8.f56948b
                    z3.z3$d r9 = (kotlin.C3968z3.d) r9
                    int[] r1 = o8.l.d.a.C0884a.f56958a
                    int r9 = r9.ordinal()
                    r9 = r1[r9]
                    if (r9 == r3) goto L3b
                    if (r9 == r2) goto L34
                    goto Lab
                L34:
                    f70.o0 r9 = r8.f56957k
                    r0 = 0
                    f70.p0.e(r9, r0, r3, r0)
                    goto Lab
                L3b:
                    z3.z3 r9 = r8.f56950d
                    long r4 = r9.getChangeCount()
                    kotlin.jvm.internal.m0 r9 = r8.f56951e
                    long r6 = r9.f45122a
                    int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                    if (r9 > 0) goto L57
                    i70.b0<java.lang.Boolean> r9 = r8.f56952f
                    java.lang.Object r9 = r9.getValue()
                    java.lang.Boolean r9 = (java.lang.Boolean) r9
                    boolean r9 = r9.booleanValue()
                    if (r9 != 0) goto La1
                L57:
                    o8.g r9 = r8.f56949c
                    android.content.Context r1 = r8.f56953g
                    d8.p r4 = r8.f56954h
                    d8.k r4 = r4.copy()
                    java.lang.String r5 = "null cannot be cast to non-null type androidx.glance.EmittableWithChildren"
                    kotlin.jvm.internal.s.g(r4, r5)
                    d8.p r4 = (d8.p) r4
                    r8.f56947a = r3
                    java.lang.Object r9 = r9.h(r1, r4, r8)
                    if (r9 != r0) goto L71
                    goto L95
                L71:
                    java.lang.Boolean r9 = (java.lang.Boolean) r9
                    boolean r9 = r9.booleanValue()
                    i70.b0<java.lang.Boolean> r1 = r8.f56952f
                    java.lang.Object r1 = r1.getValue()
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    boolean r1 = r1.booleanValue()
                    if (r1 != 0) goto La1
                    if (r9 == 0) goto La1
                    i70.b0<java.lang.Boolean> r9 = r8.f56952f
                    java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.b.a(r3)
                    r8.f56947a = r2
                    java.lang.Object r9 = r9.emit(r1, r8)
                    if (r9 != r0) goto L96
                L95:
                    return r0
                L96:
                    o8.p r9 = r8.f56955i
                    o8.o r0 = r8.f56956j
                    long r0 = r0.getInitialTimeout()
                    r9.i0(r0)
                La1:
                    kotlin.jvm.internal.m0 r9 = r8.f56951e
                    z3.z3 r0 = r8.f56950d
                    long r0 = r0.getChangeCount()
                    r9.f45122a = r0
                Lab:
                    l30.j0 r9 = l30.j0.f45804a
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: o8.l.d.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(C3968z3 c3968z3, o8.g gVar, b0<Boolean> b0Var, Context context, d8.p pVar, p pVar2, TimeoutOptions timeoutOptions, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f56940c = c3968z3;
            this.f56941d = gVar;
            this.f56942e = b0Var;
            this.f56943f = context;
            this.f56944g = pVar;
            this.f56945h = pVar2;
            this.f56946i = timeoutOptions;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f56940c, this.f56941d, this.f56942e, this.f56943f, this.f56944g, this.f56945h, this.f56946i, continuation);
            dVar.f56939b = obj;
            return dVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f56938a;
            if (i11 == 0) {
                v.b(obj);
                o0 o0Var = (o0) this.f56939b;
                m0 m0Var = new m0();
                m0Var.f45122a = this.f56940c.getChangeCount();
                p0<C3968z3.d> p0VarU0 = this.f56940c.u0();
                a aVar = new a(this.f56941d, this.f56940c, m0Var, this.f56942e, this.f56943f, this.f56944g, this.f56945h, this.f56946i, o0Var, null);
                this.f56938a = 1;
                if (i70.i.j(p0VarU0, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: SessionWorker.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.session.SessionWorkerKt$runSession$5", f = "SessionWorker.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<Boolean, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f56959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ boolean f56960b;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(continuation);
            eVar.f56960b = ((Boolean) obj).booleanValue();
            return eVar;
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f56959a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            return kotlin.coroutines.jvm.internal.b.a(this.f56960b);
        }

        public final Object invoke(boolean z11, Continuation<? super Boolean> continuation) {
            return ((e) create(Boolean.valueOf(z11), continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: SessionWorker.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Ll30/j0;", "a", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 8, 0})
    static final class f extends u implements z30.l<Object, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p f56961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TimeoutOptions f56962c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o8.g f56963d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ o8.f f56964e;

        /* JADX INFO: compiled from: SessionWorker.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.session.SessionWorkerKt$runSession$6$1", f = "SessionWorker.kt", l = {239}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f56965a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ o8.f f56966b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(o8.f fVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f56966b = fVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f56966b, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f56965a;
                if (i11 == 0) {
                    v.b(obj);
                    o8.f fVar = this.f56966b;
                    this.f56965a = 1;
                    if (fVar.o(this) == objF) {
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
        f(p pVar, TimeoutOptions timeoutOptions, o8.g gVar, o8.f fVar) {
            super(1);
            this.f56961b = pVar;
            this.f56962c = timeoutOptions;
            this.f56963d = gVar;
            this.f56964e = fVar;
        }

        public final void a(Object obj) {
            if (y60.b.n(this.f56961b.b1(), this.f56962c.getAdditionalTime()) < 0) {
                this.f56961b.z(this.f56962c.getAdditionalTime());
            }
            f70.k.d(this.f56961b, null, null, new a(this.f56964e, null), 3, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Object obj) {
            a(obj);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SessionWorker.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Ll30/j0;", "a", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
    static final class g extends u implements z30.l<Throwable, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b2 f56967b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(b2 b2Var) {
            super(1);
            this.f56967b = b2Var;
        }

        public final void a(Throwable th2) {
            b2.a.a(this.f56967b, null, 1, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Throwable th2) {
            a(th2);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SessionWorker.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.session.SessionWorkerKt$runSession$effectExceptionHandler$1$1", f = "SessionWorker.kt", l = {173}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f56968a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o8.g f56969b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f56970c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Throwable f56971d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ p f56972e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(o8.g gVar, Context context, Throwable th2, p pVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f56969b = gVar;
            this.f56970c = context;
            this.f56971d = th2;
            this.f56972e = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new h(this.f56969b, this.f56970c, this.f56971d, this.f56972e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((h) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f56968a;
            if (i11 == 0) {
                v.b(obj);
                o8.g gVar = this.f56969b;
                Context context = this.f56970c;
                Throwable th2 = this.f56971d;
                this.f56968a = 1;
                if (gVar.f(context, th2, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            f70.p0.c(this.f56972e, "Error in composition effect coroutine", this.f56971d);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SessionWorker.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.glance.session.SessionWorkerKt$runSession$snapshotMonitor$1", f = "SessionWorker.kt", l = {162}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class i extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f56973a;

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new i(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((i) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f56973a;
            if (i11 == 0) {
                v.b(obj);
                this.f56973a = 1;
                if (o8.c.a(this) == objF) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0165, code lost:
    
        if (r8.k(r7, r6, r12) != r13) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r1v10, types: [z3.d0] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v9, types: [z3.d0] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v6, types: [z3.z3] */
    /* JADX WARN: Type inference failed for: r3v7, types: [z3.z3] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v6, types: [f70.b2] */
    /* JADX WARN: Type inference failed for: r4v7, types: [f70.b2] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(o8.p r18, android.content.Context r19, o8.g r20, o8.TimeoutOptions r21, z30.a<? extends f70.b2> r22, kotlin.coroutines.Continuation<? super l30.j0> r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o8.l.b(o8.p, android.content.Context, o8.g, o8.o, z30.a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
