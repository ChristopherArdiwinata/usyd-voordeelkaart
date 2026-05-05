package i70;

import com.adyen.threeds2.R;
import f70.b2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Errors.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aS\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012.\u0010\b\u001a*\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002¢\u0006\u0004\b\t\u0010\n\u001aY\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000124\u0010\u000e\u001a0\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b¢\u0006\u0004\b\u000f\u0010\u0010\u001a0\u0010\u0012\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0080@¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0016\u001a\u00020\r*\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001d\u0010\u0019\u001a\u00020\r*\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"T", "Li70/g;", "Lkotlin/Function3;", "Li70/h;", "", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "action", "a", "(Li70/g;Lz30/q;)Li70/g;", "Lkotlin/Function4;", "", "", "predicate", "e", "(Li70/g;Lz30/r;)Li70/g;", "collector", "b", "(Li70/g;Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp30/h;", "coroutineContext", "c", "(Ljava/lang/Throwable;Lp30/h;)Z", "other", "d", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)Z", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class t {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"i70/t$a", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T> implements g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f36979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.q f36980b;

        /* JADX INFO: renamed from: i70.t$a$a, reason: collision with other inner class name */
        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1", f = "Errors.kt", l = {109, 110}, m = "collect")
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0519a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f36981a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f36982b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f36984d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f36985e;

            public C0519a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f36981a = obj;
                this.f36982b |= Integer.MIN_VALUE;
                return a.this.collect(null, this);
            }
        }

        public a(g gVar, z30.q qVar) {
            this.f36979a = gVar;
            this.f36980b = qVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
        
            if (r6 == r1) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // i70.g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object collect(i70.h<? super T> r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof i70.t.a.C0519a
                if (r0 == 0) goto L13
                r0 = r7
                i70.t$a$a r0 = (i70.t.a.C0519a) r0
                int r1 = r0.f36982b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f36982b = r1
                goto L18
            L13:
                i70.t$a$a r0 = new i70.t$a$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.f36981a
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f36982b
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L40
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                l30.v.b(r7)
                goto L6f
            L2c:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L34:
                java.lang.Object r6 = r0.f36985e
                i70.h r6 = (i70.h) r6
                java.lang.Object r2 = r0.f36984d
                i70.t$a r2 = (i70.t.a) r2
                l30.v.b(r7)
                goto L53
            L40:
                l30.v.b(r7)
                i70.g r7 = r5.f36979a
                r0.f36984d = r5
                r0.f36985e = r6
                r0.f36982b = r4
                java.lang.Object r7 = i70.i.g(r7, r6, r0)
                if (r7 != r1) goto L52
                goto L6e
            L52:
                r2 = r5
            L53:
                java.lang.Throwable r7 = (java.lang.Throwable) r7
                if (r7 == 0) goto L6f
                z30.q r2 = r2.f36980b
                r4 = 0
                r0.f36984d = r4
                r0.f36985e = r4
                r0.f36982b = r3
                r3 = 6
                kotlin.jvm.internal.q.c(r3)
                java.lang.Object r6 = r2.invoke(r6, r7, r0)
                r7 = 7
                kotlin.jvm.internal.q.c(r7)
                if (r6 != r1) goto L6f
            L6e:
                return r1
            L6f:
                l30.j0 r6 = l30.j0.f45804a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: i70.t.a.collect(i70.h, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Errors.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt", f = "Errors.kt", l = {152}, m = "catchImpl")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b<T> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f36986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f36987b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f36988c;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f36987b = obj;
            this.f36988c |= Integer.MIN_VALUE;
            return i.g(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Errors.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c<T> implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h<T> f36989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.n0<Throwable> f36990b;

        /* JADX INFO: compiled from: Errors.kt */
        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2", f = "Errors.kt", l = {154}, m = "emit")
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f36991a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f36992b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ c<T> f36993c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f36994d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(c<? super T> cVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f36993c = cVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f36992b = obj;
                this.f36994d |= Integer.MIN_VALUE;
                return this.f36993c.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        c(h<? super T> hVar, kotlin.jvm.internal.n0<Throwable> n0Var) {
            this.f36989a = hVar;
            this.f36990b = n0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // i70.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r5, kotlin.coroutines.Continuation<? super l30.j0> r6) throws java.lang.Throwable {
            /*
                r4 = this;
                boolean r0 = r6 instanceof i70.t.c.a
                if (r0 == 0) goto L13
                r0 = r6
                i70.t$c$a r0 = (i70.t.c.a) r0
                int r1 = r0.f36994d
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f36994d = r1
                goto L18
            L13:
                i70.t$c$a r0 = new i70.t$c$a
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.f36992b
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f36994d
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r5 = r0.f36991a
                i70.t$c r5 = (i70.t.c) r5
                l30.v.b(r6)     // Catch: java.lang.Throwable -> L2d
                goto L47
            L2d:
                r6 = move-exception
                goto L4c
            L2f:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L37:
                l30.v.b(r6)
                i70.h<T> r6 = r4.f36989a     // Catch: java.lang.Throwable -> L4a
                r0.f36991a = r4     // Catch: java.lang.Throwable -> L4a
                r0.f36994d = r3     // Catch: java.lang.Throwable -> L4a
                java.lang.Object r5 = r6.emit(r5, r0)     // Catch: java.lang.Throwable -> L4a
                if (r5 != r1) goto L47
                return r1
            L47:
                l30.j0 r5 = l30.j0.f45804a
                return r5
            L4a:
                r6 = move-exception
                r5 = r4
            L4c:
                kotlin.jvm.internal.n0<java.lang.Throwable> r5 = r5.f36990b
                r5.f45123a = r6
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: i70.t.c.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"i70/t$d", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d<T> implements g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f36995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.r f36996b;

        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1", f = "Errors.kt", l = {R.styleable.AppCompatTheme_toolbarStyle, R.styleable.AppCompatTheme_tooltipFrameBackground}, m = "collect")
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f36997a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f36998b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f37000d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f37001e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            Object f37002f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            long f37003g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            int f37004h;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f36997a = obj;
                this.f36998b |= Integer.MIN_VALUE;
                return d.this.collect(null, this);
            }
        }

        public d(g gVar, z30.r rVar) {
            this.f36995a = gVar;
            this.f36996b = rVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00a2  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00a8  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00ab  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00ae  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0076 -> B:30:0x00a6). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0097 -> B:27:0x009a). Please report as a decompilation issue!!! */
        @Override // i70.g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object collect(i70.h<? super T> r12, kotlin.coroutines.Continuation<? super l30.j0> r13) throws java.lang.Throwable {
            /*
                r11 = this;
                boolean r0 = r13 instanceof i70.t.d.a
                if (r0 == 0) goto L13
                r0 = r13
                i70.t$d$a r0 = (i70.t.d.a) r0
                int r1 = r0.f36998b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f36998b = r1
                goto L18
            L13:
                i70.t$d$a r0 = new i70.t$d$a
                r0.<init>(r13)
            L18:
                java.lang.Object r13 = r0.f36997a
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f36998b
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L52
                if (r2 == r4) goto L42
                if (r2 != r3) goto L3a
                long r5 = r0.f37003g
                java.lang.Object r12 = r0.f37002f
                java.lang.Throwable r12 = (java.lang.Throwable) r12
                java.lang.Object r2 = r0.f37001e
                i70.h r2 = (i70.h) r2
                java.lang.Object r7 = r0.f37000d
                i70.t$d r7 = (i70.t.d) r7
                l30.v.b(r13)
                goto L9a
            L3a:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L42:
                int r12 = r0.f37004h
                long r5 = r0.f37003g
                java.lang.Object r2 = r0.f37001e
                i70.h r2 = (i70.h) r2
                java.lang.Object r7 = r0.f37000d
                i70.t$d r7 = (i70.t.d) r7
                l30.v.b(r13)
                goto L74
            L52:
                l30.v.b(r13)
                r5 = 0
                r13 = r11
            L58:
                i70.g r2 = r13.f36995a
                r0.f37000d = r13
                r0.f37001e = r12
                r7 = 0
                r0.f37002f = r7
                r0.f37003g = r5
                r7 = 0
                r0.f37004h = r7
                r0.f36998b = r4
                java.lang.Object r2 = i70.i.g(r2, r12, r0)
                if (r2 != r1) goto L6f
                goto L96
            L6f:
                r10 = r2
                r2 = r12
                r12 = r7
                r7 = r13
                r13 = r10
            L74:
                java.lang.Throwable r13 = (java.lang.Throwable) r13
                if (r13 == 0) goto La6
                z30.r r12 = r7.f36996b
                java.lang.Long r8 = kotlin.coroutines.jvm.internal.b.e(r5)
                r0.f37000d = r7
                r0.f37001e = r2
                r0.f37002f = r13
                r0.f37003g = r5
                r0.f36998b = r3
                r9 = 6
                kotlin.jvm.internal.q.c(r9)
                java.lang.Object r12 = r12.f(r2, r13, r8, r0)
                r8 = 7
                kotlin.jvm.internal.q.c(r8)
                if (r12 != r1) goto L97
            L96:
                return r1
            L97:
                r10 = r13
                r13 = r12
                r12 = r10
            L9a:
                java.lang.Boolean r13 = (java.lang.Boolean) r13
                boolean r13 = r13.booleanValue()
                if (r13 == 0) goto La8
                r12 = 1
                long r5 = r5 + r12
                r12 = r4
            La6:
                r13 = r7
                goto La9
            La8:
                throw r12
            La9:
                if (r12 != 0) goto Lae
                l30.j0 r12 = l30.j0.f45804a
                return r12
            Lae:
                r12 = r2
                goto L58
            */
            throw new UnsupportedOperationException("Method not decompiled: i70.t.d.collect(i70.h, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public static final <T> g<T> a(g<? extends T> gVar, z30.q<? super h<? super T>, ? super Throwable, ? super Continuation<? super l30.j0>, ? extends Object> qVar) {
        return new a(gVar, qVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object b(i70.g<? extends T> r4, i70.h<? super T> r5, kotlin.coroutines.Continuation<? super java.lang.Throwable> r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof i70.t.b
            if (r0 == 0) goto L13
            r0 = r6
            i70.t$b r0 = (i70.t.b) r0
            int r1 = r0.f36988c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f36988c = r1
            goto L18
        L13:
            i70.t$b r0 = new i70.t$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f36987b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f36988c
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.f36986a
            kotlin.jvm.internal.n0 r4 = (kotlin.jvm.internal.n0) r4
            l30.v.b(r6)     // Catch: java.lang.Throwable -> L2d
            goto L4f
        L2d:
            r5 = move-exception
            goto L53
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            l30.v.b(r6)
            kotlin.jvm.internal.n0 r6 = new kotlin.jvm.internal.n0
            r6.<init>()
            i70.t$c r2 = new i70.t$c     // Catch: java.lang.Throwable -> L51
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L51
            r0.f36986a = r6     // Catch: java.lang.Throwable -> L51
            r0.f36988c = r3     // Catch: java.lang.Throwable -> L51
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch: java.lang.Throwable -> L51
            if (r4 != r1) goto L4f
            return r1
        L4f:
            r4 = 0
            return r4
        L51:
            r5 = move-exception
            r4 = r6
        L53:
            T r4 = r4.f45123a
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            boolean r6 = d(r5, r4)
            if (r6 != 0) goto L76
            p30.h r6 = r0.getContext()
            boolean r6 = c(r5, r6)
            if (r6 != 0) goto L76
            if (r4 != 0) goto L6a
            return r5
        L6a:
            boolean r6 = r5 instanceof java.util.concurrent.CancellationException
            if (r6 == 0) goto L72
            l30.g.a(r4, r5)
            throw r4
        L72:
            l30.g.a(r5, r4)
            throw r5
        L76:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: i70.t.b(i70.g, i70.h, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final boolean c(Throwable th2, p30.h hVar) {
        b2 b2Var = (b2) hVar.get(b2.INSTANCE);
        if (b2Var == null || !b2Var.isCancelled()) {
            return false;
        }
        return d(th2, b2Var.S());
    }

    private static final boolean d(Throwable th2, Throwable th3) {
        return th3 != null && kotlin.jvm.internal.s.e(th3, th2);
    }

    public static final <T> g<T> e(g<? extends T> gVar, z30.r<? super h<? super T>, ? super Throwable, ? super Long, ? super Continuation<? super Boolean>, ? extends Object> rVar) {
        return new d(gVar, rVar);
    }
}
