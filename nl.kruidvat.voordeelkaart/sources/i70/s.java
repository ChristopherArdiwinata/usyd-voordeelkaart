package i70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Emitters.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\b\u001aM\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012(\u0010\u0007\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0004\b\b\u0010\t\u001aU\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000120\u0010\u0007\u001a,\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\n¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000e\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u0003H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\\\u0010\u0011\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000320\u0010\u0007\u001a,\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"T", "Li70/g;", "Lkotlin/Function2;", "Li70/h;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "action", "e", "(Li70/g;Lz30/p;)Li70/g;", "Lkotlin/Function3;", "", "d", "(Li70/g;Lz30/q;)Li70/g;", "b", "(Li70/h;)V", "cause", "c", "(Li70/h;Lz30/q;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class s {

    /* JADX INFO: compiled from: Emitters.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt", f = "Emitters.kt", l = {212}, m = "invokeSafely$FlowKt__EmittersKt")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a<T> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f36960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f36961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f36962c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f36961b = obj;
            this.f36962c |= Integer.MIN_VALUE;
            return s.c(null, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"i70/s$b", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b<T> implements g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f36963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.q f36964b;

        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {110, R.styleable.AppCompatTheme_windowActionBar, R.styleable.AppCompatTheme_windowMinWidthMajor}, m = "collect")
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f36965a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f36966b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f36968d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f36969e;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f36965a = obj;
                this.f36966b |= Integer.MIN_VALUE;
                return b.this.collect(null, this);
            }
        }

        public b(g gVar, z30.q qVar) {
            this.f36963a = gVar;
            this.f36964b = qVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x0088  */
        /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // i70.g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object collect(i70.h<? super T> r9, kotlin.coroutines.Continuation<? super l30.j0> r10) throws java.lang.Throwable {
            /*
                r8 = this;
                boolean r0 = r10 instanceof i70.s.b.a
                if (r0 == 0) goto L13
                r0 = r10
                i70.s$b$a r0 = (i70.s.b.a) r0
                int r1 = r0.f36966b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f36966b = r1
                goto L18
            L13:
                i70.s$b$a r0 = new i70.s$b$a
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.f36965a
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f36966b
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r2 == 0) goto L55
                if (r2 == r5) goto L47
                if (r2 == r4) goto L3e
                if (r2 != r3) goto L36
                java.lang.Object r9 = r0.f36968d
                j70.t r9 = (kotlin.C2364t) r9
                l30.v.b(r10)     // Catch: java.lang.Throwable -> L34
                goto L89
            L34:
                r10 = move-exception
                goto L93
            L36:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L3e:
                java.lang.Object r9 = r0.f36968d
                java.lang.Throwable r9 = (java.lang.Throwable) r9
                l30.v.b(r10)
                goto Lad
            L47:
                java.lang.Object r9 = r0.f36969e
                i70.h r9 = (i70.h) r9
                java.lang.Object r2 = r0.f36968d
                i70.s$b r2 = (i70.s.b) r2
                l30.v.b(r10)     // Catch: java.lang.Throwable -> L53
                goto L68
            L53:
                r9 = move-exception
                goto L99
            L55:
                l30.v.b(r10)
                i70.g r10 = r8.f36963a     // Catch: java.lang.Throwable -> L97
                r0.f36968d = r8     // Catch: java.lang.Throwable -> L97
                r0.f36969e = r9     // Catch: java.lang.Throwable -> L97
                r0.f36966b = r5     // Catch: java.lang.Throwable -> L97
                java.lang.Object r10 = r10.collect(r9, r0)     // Catch: java.lang.Throwable -> L97
                if (r10 != r1) goto L67
                goto Lac
            L67:
                r2 = r8
            L68:
                j70.t r10 = new j70.t
                p30.h r4 = r0.getContext()
                r10.<init>(r9, r4)
                z30.q r9 = r2.f36964b     // Catch: java.lang.Throwable -> L8f
                r0.f36968d = r10     // Catch: java.lang.Throwable -> L8f
                r0.f36969e = r6     // Catch: java.lang.Throwable -> L8f
                r0.f36966b = r3     // Catch: java.lang.Throwable -> L8f
                r2 = 6
                kotlin.jvm.internal.q.c(r2)     // Catch: java.lang.Throwable -> L8f
                java.lang.Object r9 = r9.invoke(r10, r6, r0)     // Catch: java.lang.Throwable -> L8f
                r0 = 7
                kotlin.jvm.internal.q.c(r0)     // Catch: java.lang.Throwable -> L8f
                if (r9 != r1) goto L88
                goto Lac
            L88:
                r9 = r10
            L89:
                r9.releaseIntercepted()
                l30.j0 r9 = l30.j0.f45804a
                return r9
            L8f:
                r9 = move-exception
                r7 = r10
                r10 = r9
                r9 = r7
            L93:
                r9.releaseIntercepted()
                throw r10
            L97:
                r9 = move-exception
                r2 = r8
            L99:
                i70.v0 r10 = new i70.v0
                r10.<init>(r9)
                z30.q r2 = r2.f36964b
                r0.f36968d = r9
                r0.f36969e = r6
                r0.f36966b = r4
                java.lang.Object r10 = i70.s.a(r10, r2, r9, r0)
                if (r10 != r1) goto Lad
            Lac:
                return r1
            Lad:
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: i70.s.b.collect(i70.h, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"i70/s$c", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c<T> implements g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p f36970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g f36971b;

        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, R.styleable.AppCompatTheme_viewInflaterClass}, m = "collect")
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f36972a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f36973b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f36975d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f36976e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            Object f36977f;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f36972a = obj;
                this.f36973b |= Integer.MIN_VALUE;
                return c.this.collect(null, this);
            }
        }

        public c(z30.p pVar, g gVar) {
            this.f36970a = pVar;
            this.f36971b = gVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
        
            if (r7.collect(r2, r0) != r1) goto L28;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // i70.g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object collect(i70.h<? super T> r7, kotlin.coroutines.Continuation<? super l30.j0> r8) throws java.lang.Throwable {
            /*
                r6 = this;
                boolean r0 = r8 instanceof i70.s.c.a
                if (r0 == 0) goto L13
                r0 = r8
                i70.s$c$a r0 = (i70.s.c.a) r0
                int r1 = r0.f36973b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f36973b = r1
                goto L18
            L13:
                i70.s$c$a r0 = new i70.s$c$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f36972a
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f36973b
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L46
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                l30.v.b(r8)
                goto L83
            L2c:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L34:
                java.lang.Object r7 = r0.f36977f
                j70.t r7 = (kotlin.C2364t) r7
                java.lang.Object r2 = r0.f36976e
                i70.h r2 = (i70.h) r2
                java.lang.Object r4 = r0.f36975d
                i70.s$c r4 = (i70.s.c) r4
                l30.v.b(r8)     // Catch: java.lang.Throwable -> L44
                goto L6e
            L44:
                r8 = move-exception
                goto L8a
            L46:
                l30.v.b(r8)
                j70.t r8 = new j70.t
                p30.h r2 = r0.getContext()
                r8.<init>(r7, r2)
                z30.p r2 = r6.f36970a     // Catch: java.lang.Throwable -> L86
                r0.f36975d = r6     // Catch: java.lang.Throwable -> L86
                r0.f36976e = r7     // Catch: java.lang.Throwable -> L86
                r0.f36977f = r8     // Catch: java.lang.Throwable -> L86
                r0.f36973b = r4     // Catch: java.lang.Throwable -> L86
                r4 = 6
                kotlin.jvm.internal.q.c(r4)     // Catch: java.lang.Throwable -> L86
                java.lang.Object r2 = r2.invoke(r8, r0)     // Catch: java.lang.Throwable -> L86
                r4 = 7
                kotlin.jvm.internal.q.c(r4)     // Catch: java.lang.Throwable -> L86
                if (r2 != r1) goto L6b
                goto L82
            L6b:
                r4 = r6
                r2 = r7
                r7 = r8
            L6e:
                r7.releaseIntercepted()
                i70.g r7 = r4.f36971b
                r8 = 0
                r0.f36975d = r8
                r0.f36976e = r8
                r0.f36977f = r8
                r0.f36973b = r3
                java.lang.Object r7 = r7.collect(r2, r0)
                if (r7 != r1) goto L83
            L82:
                return r1
            L83:
                l30.j0 r7 = l30.j0.f45804a
                return r7
            L86:
                r7 = move-exception
                r5 = r8
                r8 = r7
                r7 = r5
            L8a:
                r7.releaseIntercepted()
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: i70.s.c.collect(i70.h, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public static final void b(h<?> hVar) {
        if (hVar instanceof v0) {
            throw ((v0) hVar).e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object c(i70.h<? super T> r4, z30.q<? super i70.h<? super T>, ? super java.lang.Throwable, ? super kotlin.coroutines.Continuation<? super l30.j0>, ? extends java.lang.Object> r5, java.lang.Throwable r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
        /*
            boolean r0 = r7 instanceof i70.s.a
            if (r0 == 0) goto L13
            r0 = r7
            i70.s$a r0 = (i70.s.a) r0
            int r1 = r0.f36962c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f36962c = r1
            goto L18
        L13:
            i70.s$a r0 = new i70.s$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f36961b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f36962c
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r4 = r0.f36960a
            r6 = r4
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            l30.v.b(r7)     // Catch: java.lang.Throwable -> L2e
            goto L46
        L2e:
            r4 = move-exception
            goto L49
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            l30.v.b(r7)
            r0.f36960a = r6     // Catch: java.lang.Throwable -> L2e
            r0.f36962c = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r4 = r5.invoke(r4, r6, r0)     // Catch: java.lang.Throwable -> L2e
            if (r4 != r1) goto L46
            return r1
        L46:
            l30.j0 r4 = l30.j0.f45804a
            return r4
        L49:
            if (r6 == 0) goto L50
            if (r6 == r4) goto L50
            l30.g.a(r4, r6)
        L50:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: i70.s.c(i70.h, z30.q, java.lang.Throwable, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final <T> g<T> d(g<? extends T> gVar, z30.q<? super h<? super T>, ? super Throwable, ? super Continuation<? super l30.j0>, ? extends Object> qVar) {
        return new b(gVar, qVar);
    }

    public static final <T> g<T> e(g<? extends T> gVar, z30.p<? super h<? super T>, ? super Continuation<? super l30.j0>, ? extends Object> pVar) {
        return new c(pVar, gVar);
    }
}
