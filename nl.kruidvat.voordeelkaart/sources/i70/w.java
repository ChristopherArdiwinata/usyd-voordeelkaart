package i70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: compiled from: Reduce.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a \u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0002\u0010\u0003\u001aD\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0086@¢\u0006\u0004\b\t\u0010\n\u001a\"\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u000b\u0010\u0003\u001aF\u0010\f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0086@¢\u0006\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"T", "Li70/g;", "a", "(Li70/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "predicate", "b", "(Li70/g;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "d", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class w {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"i70/w$a", "Li70/h;", "value", "Ll30/j0;", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T> implements i70.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.n0 f37070a;

        public a(kotlin.jvm.internal.n0 n0Var) {
            this.f37070a = n0Var;
        }

        @Override // i70.h
        public Object emit(T t11, Continuation<? super l30.j0> continuation) {
            this.f37070a.f45123a = t11;
            throw new AbortFlowException(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"i70/w$b", "Li70/h;", "value", "Ll30/j0;", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b<T> implements i70.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p f37071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.n0 f37072b;

        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$2", f = "Reduce.kt", l = {132}, m = "emit")
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f37073a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f37074b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f37075c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f37077e;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f37074b = obj;
                this.f37075c |= Integer.MIN_VALUE;
                return b.this.emit(null, this);
            }
        }

        public b(z30.p pVar, kotlin.jvm.internal.n0 n0Var) {
            this.f37071a = pVar;
            this.f37072b = n0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // i70.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object emit(T r5, kotlin.coroutines.Continuation<? super l30.j0> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof i70.w.b.a
                if (r0 == 0) goto L13
                r0 = r6
                i70.w$b$a r0 = (i70.w.b.a) r0
                int r1 = r0.f37075c
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f37075c = r1
                goto L18
            L13:
                i70.w$b$a r0 = new i70.w$b$a
                r0.<init>(r6)
            L18:
                java.lang.Object r6 = r0.f37074b
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f37075c
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r5 = r0.f37077e
                java.lang.Object r0 = r0.f37073a
                i70.w$b r0 = (i70.w.b) r0
                l30.v.b(r6)
                goto L52
            L2f:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L37:
                l30.v.b(r6)
                z30.p r6 = r4.f37071a
                r0.f37073a = r4
                r0.f37077e = r5
                r0.f37075c = r3
                r2 = 6
                kotlin.jvm.internal.q.c(r2)
                java.lang.Object r6 = r6.invoke(r5, r0)
                r0 = 7
                kotlin.jvm.internal.q.c(r0)
                if (r6 != r1) goto L51
                return r1
            L51:
                r0 = r4
            L52:
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                if (r6 != 0) goto L5d
                l30.j0 r5 = l30.j0.f45804a
                return r5
            L5d:
                kotlin.jvm.internal.n0 r6 = r0.f37072b
                r6.f45123a = r5
                kotlinx.coroutines.flow.internal.AbortFlowException r5 = new kotlinx.coroutines.flow.internal.AbortFlowException
                r5.<init>(r0)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: i70.w.b.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {179}, m = "first")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c<T> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f37078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f37079b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f37080c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f37081d;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f37080c = obj;
            this.f37081d |= Integer.MIN_VALUE;
            return i.B(null, this);
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {179}, m = "first")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d<T> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f37082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f37083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f37084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f37085d;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f37084c = obj;
            this.f37085d |= Integer.MIN_VALUE;
            return i.C(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"i70/w$e", "Li70/h;", "value", "Ll30/j0;", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e<T> implements i70.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.n0 f37086a;

        public e(kotlin.jvm.internal.n0 n0Var) {
            this.f37086a = n0Var;
        }

        @Override // i70.h
        public Object emit(T t11, Continuation<? super l30.j0> continuation) {
            this.f37086a.f45123a = t11;
            throw new AbortFlowException(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"i70/w$f", "Li70/h;", "value", "Ll30/j0;", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f<T> implements i70.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p f37087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.n0 f37088b;

        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2", f = "Reduce.kt", l = {132}, m = "emit")
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f37089a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f37090b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f37091c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f37093e;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f37090b = obj;
                this.f37091c |= Integer.MIN_VALUE;
                return f.this.emit(null, this);
            }
        }

        public f(z30.p pVar, kotlin.jvm.internal.n0 n0Var) {
            this.f37087a = pVar;
            this.f37088b = n0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // i70.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object emit(T r5, kotlin.coroutines.Continuation<? super l30.j0> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof i70.w.f.a
                if (r0 == 0) goto L13
                r0 = r6
                i70.w$f$a r0 = (i70.w.f.a) r0
                int r1 = r0.f37091c
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f37091c = r1
                goto L18
            L13:
                i70.w$f$a r0 = new i70.w$f$a
                r0.<init>(r6)
            L18:
                java.lang.Object r6 = r0.f37090b
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f37091c
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r5 = r0.f37093e
                java.lang.Object r0 = r0.f37089a
                i70.w$f r0 = (i70.w.f) r0
                l30.v.b(r6)
                goto L52
            L2f:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L37:
                l30.v.b(r6)
                z30.p r6 = r4.f37087a
                r0.f37089a = r4
                r0.f37093e = r5
                r0.f37091c = r3
                r2 = 6
                kotlin.jvm.internal.q.c(r2)
                java.lang.Object r6 = r6.invoke(r5, r0)
                r0 = 7
                kotlin.jvm.internal.q.c(r0)
                if (r6 != r1) goto L51
                return r1
            L51:
                r0 = r4
            L52:
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                if (r6 != 0) goto L5d
                l30.j0 r5 = l30.j0.f45804a
                return r5
            L5d:
                kotlin.jvm.internal.n0 r6 = r0.f37088b
                r6.f45123a = r5
                kotlinx.coroutines.flow.internal.AbortFlowException r5 = new kotlinx.coroutines.flow.internal.AbortFlowException
                r5.<init>(r0)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: i70.w.f.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {179}, m = "firstOrNull")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g<T> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f37094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f37095b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f37096c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f37097d;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f37096c = obj;
            this.f37097d |= Integer.MIN_VALUE;
            return i.D(null, this);
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {179}, m = "firstOrNull")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h<T> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f37098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f37099b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f37100c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f37101d;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f37100c = obj;
            this.f37101d |= Integer.MIN_VALUE;
            return i.E(null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object a(i70.g<? extends T> r4, kotlin.coroutines.Continuation<? super T> r5) {
        /*
            boolean r0 = r5 instanceof i70.w.c
            if (r0 == 0) goto L13
            r0 = r5
            i70.w$c r0 = (i70.w.c) r0
            int r1 = r0.f37081d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37081d = r1
            goto L18
        L13:
            i70.w$c r0 = new i70.w$c
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f37080c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f37081d
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.f37079b
            i70.w$a r4 = (i70.w.a) r4
            java.lang.Object r1 = r0.f37078a
            kotlin.jvm.internal.n0 r1 = (kotlin.jvm.internal.n0) r1
            l30.v.b(r5)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L31
            goto L69
        L31:
            r5 = move-exception
            goto L5f
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            l30.v.b(r5)
            kotlin.jvm.internal.n0 r5 = new kotlin.jvm.internal.n0
            r5.<init>()
            k70.e0 r2 = kotlin.C2362r.f41547a
            r5.f45123a = r2
            i70.w$a r2 = new i70.w$a
            r2.<init>(r5)
            r0.f37078a = r5     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            r0.f37079b = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            r0.f37081d = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            if (r4 != r1) goto L59
            return r1
        L59:
            r1 = r5
            goto L69
        L5b:
            r4 = move-exception
            r1 = r5
            r5 = r4
            r4 = r2
        L5f:
            kotlin.C2358n.a(r5, r4)
            p30.h r4 = r0.getContext()
            f70.d2.j(r4)
        L69:
            T r4 = r1.f45123a
            k70.e0 r5 = kotlin.C2362r.f41547a
            if (r4 == r5) goto L70
            return r4
        L70:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            java.lang.String r5 = "Expected at least one element"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: i70.w.a(i70.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object b(i70.g<? extends T> r4, z30.p<? super T, ? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<? super T> r6) {
        /*
            boolean r0 = r6 instanceof i70.w.d
            if (r0 == 0) goto L13
            r0 = r6
            i70.w$d r0 = (i70.w.d) r0
            int r1 = r0.f37085d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37085d = r1
            goto L18
        L13:
            i70.w$d r0 = new i70.w$d
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f37084c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f37085d
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.f37083b
            i70.w$b r4 = (i70.w.b) r4
            java.lang.Object r5 = r0.f37082a
            kotlin.jvm.internal.n0 r5 = (kotlin.jvm.internal.n0) r5
            l30.v.b(r6)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L31
            goto L69
        L31:
            r6 = move-exception
            goto L5f
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            l30.v.b(r6)
            kotlin.jvm.internal.n0 r6 = new kotlin.jvm.internal.n0
            r6.<init>()
            k70.e0 r2 = kotlin.C2362r.f41547a
            r6.f45123a = r2
            i70.w$b r2 = new i70.w$b
            r2.<init>(r5, r6)
            r0.f37082a = r6     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            r0.f37083b = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            r0.f37085d = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            if (r4 != r1) goto L59
            return r1
        L59:
            r5 = r6
            goto L69
        L5b:
            r4 = move-exception
            r5 = r6
            r6 = r4
            r4 = r2
        L5f:
            kotlin.C2358n.a(r6, r4)
            p30.h r4 = r0.getContext()
            f70.d2.j(r4)
        L69:
            T r4 = r5.f45123a
            k70.e0 r5 = kotlin.C2362r.f41547a
            if (r4 == r5) goto L70
            return r4
        L70:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            java.lang.String r5 = "Expected at least one element matching the predicate"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: i70.w.b(i70.g, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object c(i70.g<? extends T> r4, kotlin.coroutines.Continuation<? super T> r5) {
        /*
            boolean r0 = r5 instanceof i70.w.g
            if (r0 == 0) goto L13
            r0 = r5
            i70.w$g r0 = (i70.w.g) r0
            int r1 = r0.f37097d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37097d = r1
            goto L18
        L13:
            i70.w$g r0 = new i70.w$g
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f37096c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f37097d
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.f37095b
            i70.w$e r4 = (i70.w.e) r4
            java.lang.Object r1 = r0.f37094a
            kotlin.jvm.internal.n0 r1 = (kotlin.jvm.internal.n0) r1
            l30.v.b(r5)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L31
            goto L65
        L31:
            r5 = move-exception
            goto L5b
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            l30.v.b(r5)
            kotlin.jvm.internal.n0 r5 = new kotlin.jvm.internal.n0
            r5.<init>()
            i70.w$e r2 = new i70.w$e
            r2.<init>(r5)
            r0.f37094a = r5     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L57
            r0.f37095b = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L57
            r0.f37097d = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L57
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L57
            if (r4 != r1) goto L55
            return r1
        L55:
            r1 = r5
            goto L65
        L57:
            r4 = move-exception
            r1 = r5
            r5 = r4
            r4 = r2
        L5b:
            kotlin.C2358n.a(r5, r4)
            p30.h r4 = r0.getContext()
            f70.d2.j(r4)
        L65:
            T r4 = r1.f45123a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: i70.w.c(i70.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object d(i70.g<? extends T> r4, z30.p<? super T, ? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<? super T> r6) {
        /*
            boolean r0 = r6 instanceof i70.w.h
            if (r0 == 0) goto L13
            r0 = r6
            i70.w$h r0 = (i70.w.h) r0
            int r1 = r0.f37101d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37101d = r1
            goto L18
        L13:
            i70.w$h r0 = new i70.w$h
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f37100c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f37101d
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.f37099b
            i70.w$f r4 = (i70.w.f) r4
            java.lang.Object r5 = r0.f37098a
            kotlin.jvm.internal.n0 r5 = (kotlin.jvm.internal.n0) r5
            l30.v.b(r6)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L31
            goto L65
        L31:
            r6 = move-exception
            goto L5b
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            l30.v.b(r6)
            kotlin.jvm.internal.n0 r6 = new kotlin.jvm.internal.n0
            r6.<init>()
            i70.w$f r2 = new i70.w$f
            r2.<init>(r5, r6)
            r0.f37098a = r6     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L57
            r0.f37099b = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L57
            r0.f37101d = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L57
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L57
            if (r4 != r1) goto L55
            return r1
        L55:
            r5 = r6
            goto L65
        L57:
            r4 = move-exception
            r5 = r6
            r6 = r4
            r4 = r2
        L5b:
            kotlin.C2358n.a(r6, r4)
            p30.h r4 = r0.getContext()
            f70.d2.j(r4)
        L65:
            T r4 = r5.f45123a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: i70.w.d(i70.g, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
