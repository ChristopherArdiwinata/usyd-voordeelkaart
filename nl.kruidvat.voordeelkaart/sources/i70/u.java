package i70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Limit.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001aG\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u0005\u001a0\u0010\u0012\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013\u001aG\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0004\b\u0014\u0010\f¨\u0006\u0015"}, d2 = {"T", "Li70/g;", "", "count", "b", "(Li70/g;I)Li70/g;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "predicate", "c", "(Li70/g;Lz30/p;)Li70/g;", "e", "Li70/h;", "value", "ownershipMarker", "Ll30/j0;", "d", "(Li70/h;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class u {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"i70/u$a", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T> implements i70.g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i70.g f37012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f37013b;

        public a(i70.g gVar, int i11) {
            this.f37012a = gVar;
            this.f37013b = i11;
        }

        @Override // i70.g
        public Object collect(i70.h<? super T> hVar, Continuation<? super l30.j0> continuation) {
            Object objCollect = this.f37012a.collect(new b(new kotlin.jvm.internal.l0(), this.f37013b, hVar), continuation);
            return objCollect == q30.b.f() ? objCollect : l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b<T> implements i70.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.l0 f37014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f37015b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i70.h<T> f37016c;

        /* JADX INFO: compiled from: Limit.kt */
        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$drop$2$1", f = "Limit.kt", l = {22}, m = "emit")
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f37017a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b<T> f37018b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f37019c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(b<? super T> bVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f37018b = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f37017a = obj;
                this.f37019c |= Integer.MIN_VALUE;
                return this.f37018b.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(kotlin.jvm.internal.l0 l0Var, int i11, i70.h<? super T> hVar) {
            this.f37014a = l0Var;
            this.f37015b = i11;
            this.f37016c = hVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // i70.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof i70.u.b.a
                if (r0 == 0) goto L13
                r0 = r7
                i70.u$b$a r0 = (i70.u.b.a) r0
                int r1 = r0.f37019c
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f37019c = r1
                goto L18
            L13:
                i70.u$b$a r0 = new i70.u$b$a
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.f37017a
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f37019c
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                l30.v.b(r7)
                goto L47
            L29:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L31:
                l30.v.b(r7)
                kotlin.jvm.internal.l0 r7 = r5.f37014a
                int r2 = r7.f45121a
                int r4 = r5.f37015b
                if (r2 < r4) goto L4a
                i70.h<T> r7 = r5.f37016c
                r0.f37019c = r3
                java.lang.Object r6 = r7.emit(r6, r0)
                if (r6 != r1) goto L47
                return r1
            L47:
                l30.j0 r6 = l30.j0.f45804a
                return r6
            L4a:
                int r2 = r2 + r3
                r7.f45121a = r2
                l30.j0 r6 = l30.j0.f45804a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: i70.u.b.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"i70/u$c", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c<T> implements i70.g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i70.g f37020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.p f37021b;

        public c(i70.g gVar, z30.p pVar) {
            this.f37020a = gVar;
            this.f37021b = pVar;
        }

        @Override // i70.g
        public Object collect(i70.h<? super T> hVar, Continuation<? super l30.j0> continuation) {
            Object objCollect = this.f37020a.collect(new d(new kotlin.jvm.internal.j0(), hVar, this.f37021b), continuation);
            return objCollect == q30.b.f() ? objCollect : l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d<T> implements i70.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.j0 f37022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i70.h<T> f37023b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.p<T, Continuation<? super Boolean>, Object> f37024c;

        /* JADX INFO: compiled from: Limit.kt */
        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1", f = "Limit.kt", l = {34, 35, 37}, m = "emit")
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f37025a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f37026b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f37027c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ d<T> f37028d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f37029e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(d<? super T> dVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f37028d = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f37027c = obj;
                this.f37029e |= Integer.MIN_VALUE;
                return this.f37028d.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        d(kotlin.jvm.internal.j0 j0Var, i70.h<? super T> hVar, z30.p<? super T, ? super Continuation<? super Boolean>, ? extends Object> pVar) {
            this.f37022a = j0Var;
            this.f37023b = hVar;
            this.f37024c = pVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        
            if (r8.emit(r7, r0) == r1) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
        
            if (r8.emit(r7, r0) == r1) goto L33;
         */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // i70.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r7, kotlin.coroutines.Continuation<? super l30.j0> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof i70.u.d.a
                if (r0 == 0) goto L13
                r0 = r8
                i70.u$d$a r0 = (i70.u.d.a) r0
                int r1 = r0.f37029e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f37029e = r1
                goto L18
            L13:
                i70.u$d$a r0 = new i70.u$d$a
                r0.<init>(r6, r8)
            L18:
                java.lang.Object r8 = r0.f37027c
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f37029e
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L45
                if (r2 == r5) goto L41
                if (r2 == r4) goto L37
                if (r2 != r3) goto L2f
                l30.v.b(r8)
                goto L88
            L2f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L37:
                java.lang.Object r7 = r0.f37026b
                java.lang.Object r2 = r0.f37025a
                i70.u$d r2 = (i70.u.d) r2
                l30.v.b(r8)
                goto L6c
            L41:
                l30.v.b(r8)
                goto L59
            L45:
                l30.v.b(r8)
                kotlin.jvm.internal.j0 r8 = r6.f37022a
                boolean r8 = r8.f45117a
                if (r8 == 0) goto L5c
                i70.h<T> r8 = r6.f37023b
                r0.f37029e = r5
                java.lang.Object r7 = r8.emit(r7, r0)
                if (r7 != r1) goto L59
                goto L87
            L59:
                l30.j0 r7 = l30.j0.f45804a
                return r7
            L5c:
                z30.p<T, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> r8 = r6.f37024c
                r0.f37025a = r6
                r0.f37026b = r7
                r0.f37029e = r4
                java.lang.Object r8 = r8.invoke(r7, r0)
                if (r8 != r1) goto L6b
                goto L87
            L6b:
                r2 = r6
            L6c:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 != 0) goto L8b
                kotlin.jvm.internal.j0 r8 = r2.f37022a
                r8.f45117a = r5
                i70.h<T> r8 = r2.f37023b
                r2 = 0
                r0.f37025a = r2
                r0.f37026b = r2
                r0.f37029e = r3
                java.lang.Object r7 = r8.emit(r7, r0)
                if (r7 != r1) goto L88
            L87:
                return r1
            L88:
                l30.j0 r7 = l30.j0.f45804a
                return r7
            L8b:
                l30.j0 r7 = l30.j0.f45804a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: i70.u.d.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Limit.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt", f = "Limit.kt", l = {R.styleable.AppCompatTheme_homeAsUpIndicator}, m = "emitAbort$FlowKt__LimitKt")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e<T> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f37030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f37031b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f37032c;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f37031b = obj;
            this.f37032c |= Integer.MIN_VALUE;
            return u.d(null, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"i70/u$f", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f<T> implements i70.g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i70.g f37033a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f37034b;

        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1", f = "Limit.kt", l = {R.styleable.AppCompatTheme_toolbarNavigationButtonStyle}, m = "collect")
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f37035a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f37036b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f37038d;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f37035a = obj;
                this.f37036b |= Integer.MIN_VALUE;
                return f.this.collect(null, this);
            }
        }

        public f(i70.g gVar, int i11) {
            this.f37033a = gVar;
            this.f37034b = i11;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // i70.g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object collect(i70.h<? super T> r9, kotlin.coroutines.Continuation<? super l30.j0> r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof i70.u.f.a
                if (r0 == 0) goto L13
                r0 = r10
                i70.u$f$a r0 = (i70.u.f.a) r0
                int r1 = r0.f37036b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f37036b = r1
                goto L18
            L13:
                i70.u$f$a r0 = new i70.u$f$a
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.f37035a
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f37036b
                r3 = 1
                if (r2 == 0) goto L35
                if (r2 != r3) goto L2d
                java.lang.Object r9 = r0.f37038d
                l30.v.b(r10)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L2b
                goto L5d
            L2b:
                r10 = move-exception
                goto L5a
            L2d:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L35:
                l30.v.b(r10)
                java.lang.Object r10 = new java.lang.Object
                r10.<init>()
                kotlin.jvm.internal.l0 r2 = new kotlin.jvm.internal.l0
                r2.<init>()
                i70.g r4 = r8.f37033a     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
                i70.u$g r5 = new i70.u$g     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
                int r6 = r8.f37034b     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
                r5.<init>(r2, r6, r9, r10)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
                r0.f37038d = r10     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
                r0.f37036b = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
                java.lang.Object r9 = r4.collect(r5, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
                if (r9 != r1) goto L5d
                return r1
            L56:
                r9 = move-exception
                r7 = r10
                r10 = r9
                r9 = r7
            L5a:
                kotlin.C2358n.a(r10, r9)
            L5d:
                l30.j0 r9 = l30.j0.f45804a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: i70.u.f.collect(i70.h, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g<T> implements i70.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.l0 f37039a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f37040b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i70.h<T> f37041c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object f37042d;

        /* JADX INFO: compiled from: Limit.kt */
        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1", f = "Limit.kt", l = {R.styleable.AppCompatTheme_colorSwitchThumbNormal, R.styleable.AppCompatTheme_dialogCornerRadius}, m = "emit")
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f37043a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g<T> f37044b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f37045c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(g<? super T> gVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f37044b = gVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f37043a = obj;
                this.f37045c |= Integer.MIN_VALUE;
                return this.f37044b.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        g(kotlin.jvm.internal.l0 l0Var, int i11, i70.h<? super T> hVar, Object obj) {
            this.f37039a = l0Var;
            this.f37040b = i11;
            this.f37041c = hVar;
            this.f37042d = obj;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
        
            if (r7.emit(r6, r0) == r1) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
        
            if (i70.u.d(r7, r6, r2, r0) == r1) goto L25;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // i70.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof i70.u.g.a
                if (r0 == 0) goto L13
                r0 = r7
                i70.u$g$a r0 = (i70.u.g.a) r0
                int r1 = r0.f37045c
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f37045c = r1
                goto L18
            L13:
                i70.u$g$a r0 = new i70.u$g$a
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.f37043a
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f37045c
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L38
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                l30.v.b(r7)
                goto L61
            L2c:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L34:
                l30.v.b(r7)
                goto L51
            L38:
                l30.v.b(r7)
                kotlin.jvm.internal.l0 r7 = r5.f37039a
                int r2 = r7.f45121a
                int r2 = r2 + r4
                r7.f45121a = r2
                int r7 = r5.f37040b
                if (r2 >= r7) goto L54
                i70.h<T> r7 = r5.f37041c
                r0.f37045c = r4
                java.lang.Object r6 = r7.emit(r6, r0)
                if (r6 != r1) goto L51
                goto L60
            L51:
                l30.j0 r6 = l30.j0.f45804a
                return r6
            L54:
                i70.h<T> r7 = r5.f37041c
                java.lang.Object r2 = r5.f37042d
                r0.f37045c = r3
                java.lang.Object r6 = i70.u.a(r7, r6, r2, r0)
                if (r6 != r1) goto L61
            L60:
                return r1
            L61:
                l30.j0 r6 = l30.j0.f45804a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: i70.u.g.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"i70/u$h", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h<T> implements i70.g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i70.g f37046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.p f37047b;

        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1", f = "Limit.kt", l = {R.styleable.AppCompatTheme_windowFixedHeightMajor}, m = "collect")
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f37048a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f37049b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f37051d;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f37048a = obj;
                this.f37049b |= Integer.MIN_VALUE;
                return h.this.collect(null, this);
            }
        }

        public h(i70.g gVar, z30.p pVar) {
            this.f37046a = gVar;
            this.f37047b = pVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // i70.g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object collect(i70.h<? super T> r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof i70.u.h.a
                if (r0 == 0) goto L13
                r0 = r7
                i70.u$h$a r0 = (i70.u.h.a) r0
                int r1 = r0.f37049b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f37049b = r1
                goto L18
            L13:
                i70.u$h$a r0 = new i70.u$h$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.f37048a
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f37049b
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r6 = r0.f37051d
                i70.u$i r6 = (i70.u.i) r6
                l30.v.b(r7)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L2d
                goto L5a
            L2d:
                r7 = move-exception
                goto L50
            L2f:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L37:
                l30.v.b(r7)
                i70.g r7 = r5.f37046a
                i70.u$i r2 = new i70.u$i
                z30.p r4 = r5.f37047b
                r2.<init>(r4, r6)
                r0.f37051d = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L4e
                r0.f37049b = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L4e
                java.lang.Object r6 = r7.collect(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L4e
                if (r6 != r1) goto L5a
                return r1
            L4e:
                r7 = move-exception
                r6 = r2
            L50:
                kotlin.C2358n.a(r7, r6)
                p30.h r6 = r0.getContext()
                f70.d2.j(r6)
            L5a:
                l30.j0 r6 = l30.j0.f45804a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: i70.u.h.collect(i70.h, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"i70/u$i", "Li70/h;", "value", "Ll30/j0;", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i<T> implements i70.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.p f37052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i70.h f37053b;

        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1", f = "Limit.kt", l = {132, 133}, m = "emit")
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f37054a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f37055b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f37056c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f37058e;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f37055b = obj;
                this.f37056c |= Integer.MIN_VALUE;
                return i.this.emit(null, this);
            }
        }

        public i(z30.p pVar, i70.h hVar) {
            this.f37052a = pVar;
            this.f37053b = hVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
        
            if (r2.emit(r9, r0) == r1) goto L24;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // i70.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object emit(T r8, kotlin.coroutines.Continuation<? super l30.j0> r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof i70.u.i.a
                if (r0 == 0) goto L13
                r0 = r9
                i70.u$i$a r0 = (i70.u.i.a) r0
                int r1 = r0.f37056c
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f37056c = r1
                goto L18
            L13:
                i70.u$i$a r0 = new i70.u$i$a
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.f37055b
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f37056c
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L46
                if (r2 == r4) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r8 = r0.f37054a
                i70.u$i r8 = (i70.u.i) r8
                l30.v.b(r9)
                goto L7c
            L30:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L38:
                java.lang.Object r8 = r0.f37058e
                java.lang.Object r2 = r0.f37054a
                i70.u$i r2 = (i70.u.i) r2
                l30.v.b(r9)
                r6 = r9
                r9 = r8
                r8 = r2
                r2 = r6
                goto L63
            L46:
                l30.v.b(r9)
                z30.p r9 = r7.f37052a
                r0.f37054a = r7
                r0.f37058e = r8
                r0.f37056c = r4
                r2 = 6
                kotlin.jvm.internal.q.c(r2)
                java.lang.Object r9 = r9.invoke(r8, r0)
                r2 = 7
                kotlin.jvm.internal.q.c(r2)
                if (r9 != r1) goto L60
                goto L7a
            L60:
                r2 = r9
                r9 = r8
                r8 = r7
            L63:
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 == 0) goto L7b
                i70.h r2 = r8.f37053b
                r0.f37054a = r8
                r5 = 0
                r0.f37058e = r5
                r0.f37056c = r3
                java.lang.Object r9 = r2.emit(r9, r0)
                if (r9 != r1) goto L7c
            L7a:
                return r1
            L7b:
                r4 = 0
            L7c:
                if (r4 == 0) goto L81
                l30.j0 r8 = l30.j0.f45804a
                return r8
            L81:
                kotlinx.coroutines.flow.internal.AbortFlowException r9 = new kotlinx.coroutines.flow.internal.AbortFlowException
                r9.<init>(r8)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: i70.u.i.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public static final <T> i70.g<T> b(i70.g<? extends T> gVar, int i11) {
        if (i11 >= 0) {
            return new a(gVar, i11);
        }
        throw new IllegalArgumentException(("Drop count should be non-negative, but had " + i11).toString());
    }

    public static final <T> i70.g<T> c(i70.g<? extends T> gVar, z30.p<? super T, ? super Continuation<? super Boolean>, ? extends Object> pVar) {
        return new c(gVar, pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object d(i70.h<? super T> r4, T r5, java.lang.Object r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
        /*
            boolean r0 = r7 instanceof i70.u.e
            if (r0 == 0) goto L13
            r0 = r7
            i70.u$e r0 = (i70.u.e) r0
            int r1 = r0.f37032c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37032c = r1
            goto L18
        L13:
            i70.u$e r0 = new i70.u$e
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f37031b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f37032c
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            java.lang.Object r6 = r0.f37030a
            l30.v.b(r7)
            goto L41
        L33:
            l30.v.b(r7)
            r0.f37030a = r6
            r0.f37032c = r3
            java.lang.Object r4 = r4.emit(r5, r0)
            if (r4 != r1) goto L41
            return r1
        L41:
            kotlinx.coroutines.flow.internal.AbortFlowException r4 = new kotlinx.coroutines.flow.internal.AbortFlowException
            r4.<init>(r6)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: i70.u.d(i70.h, java.lang.Object, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final <T> i70.g<T> e(i70.g<? extends T> gVar, int i11) {
        if (i11 > 0) {
            return new f(gVar, i11);
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " should be positive").toString());
    }

    public static final <T> i70.g<T> f(i70.g<? extends T> gVar, z30.p<? super T, ? super Continuation<? super Boolean>, ? extends Object> pVar) {
        return new h(gVar, pVar);
    }
}
