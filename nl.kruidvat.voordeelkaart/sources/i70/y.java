package i70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Transform.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u0006\u0012\u0002\b\u00030\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0007*\u00020\u0000*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002¢\u0006\u0004\b\b\u0010\t\u001a)\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\u0002\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u000b\u0010\t\u001aG\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00000\u00022\"\u0010\u000f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00000\f¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"", "R", "Li70/g;", "Lg40/d;", "klass", "a", "(Li70/g;Lg40/d;)Li70/g;", "T", "b", "(Li70/g;)Li70/g;", "Lkotlin/collections/l0;", "d", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "action", "c", "(Li70/g;Lz30/p;)Li70/g;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class y {

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements g<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f37115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g40.d f37116b;

        /* JADX INFO: renamed from: i70.y$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0522a<T> implements h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h f37117a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g40.d f37118b;

            /* JADX INFO: renamed from: i70.y$a$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterIsInstance$$inlined$filter$2$2", f = "Transform.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C0523a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f37119a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f37120b;

                public C0523a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f37119a = obj;
                    this.f37120b |= Integer.MIN_VALUE;
                    return C0522a.this.emit(null, this);
                }
            }

            public C0522a(h hVar, g40.d dVar) {
                this.f37117a = hVar;
                this.f37118b = dVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof i70.y.a.C0522a.C0523a
                    if (r0 == 0) goto L13
                    r0 = r6
                    i70.y$a$a$a r0 = (i70.y.a.C0522a.C0523a) r0
                    int r1 = r0.f37120b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f37120b = r1
                    goto L18
                L13:
                    i70.y$a$a$a r0 = new i70.y$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f37119a
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f37120b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    l30.v.b(r6)
                    goto L47
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    l30.v.b(r6)
                    i70.h r6 = r4.f37117a
                    g40.d r2 = r4.f37118b
                    boolean r2 = r2.s(r5)
                    if (r2 == 0) goto L47
                    r0.f37120b = r3
                    java.lang.Object r5 = r6.emit(r5, r0)
                    if (r5 != r1) goto L47
                    return r1
                L47:
                    l30.j0 r5 = l30.j0.f45804a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: i70.y.a.C0522a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(g gVar, g40.d dVar) {
            this.f37115a = gVar;
            this.f37116b = dVar;
        }

        @Override // i70.g
        public Object collect(h<? super Object> hVar, Continuation continuation) {
            Object objCollect = this.f37115a.collect(new C0522a(hVar, this.f37116b), continuation);
            return objCollect == q30.b.f() ? objCollect : l30.j0.f45804a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b<T> implements g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f37122a;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a<T> implements h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h f37123a;

            /* JADX INFO: renamed from: i70.y$b$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2", f = "Transform.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C0524a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f37124a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f37125b;

                public C0524a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f37124a = obj;
                    this.f37125b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(h hVar) {
                this.f37123a = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(T r5, kotlin.coroutines.Continuation<? super l30.j0> r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof i70.y.b.a.C0524a
                    if (r0 == 0) goto L13
                    r0 = r6
                    i70.y$b$a$a r0 = (i70.y.b.a.C0524a) r0
                    int r1 = r0.f37125b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f37125b = r1
                    goto L18
                L13:
                    i70.y$b$a$a r0 = new i70.y$b$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f37124a
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f37125b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    l30.v.b(r6)
                    goto L41
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    l30.v.b(r6)
                    i70.h r6 = r4.f37123a
                    if (r5 == 0) goto L41
                    r0.f37125b = r3
                    java.lang.Object r5 = r6.emit(r5, r0)
                    if (r5 != r1) goto L41
                    return r1
                L41:
                    l30.j0 r5 = l30.j0.f45804a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: i70.y.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public b(g gVar) {
            this.f37122a = gVar;
        }

        @Override // i70.g
        public Object collect(h hVar, Continuation continuation) {
            Object objCollect = this.f37122a.collect(new a(hVar), continuation);
            return objCollect == q30.b.f() ? objCollect : l30.j0.f45804a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c<T> implements g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f37127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.p f37128b;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a<T> implements h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h f37129a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z30.p f37130b;

            /* JADX INFO: renamed from: i70.y$c$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2", f = "Transform.kt", l = {50, R.styleable.AppCompatTheme_colorBackgroundFloating}, m = "emit")
            @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C0525a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f37131a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f37132b;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Object f37134d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                Object f37135e;

                public C0525a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f37131a = obj;
                    this.f37132b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(h hVar, z30.p pVar) {
                this.f37129a = hVar;
                this.f37130b = pVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
            
                if (r6.emit(r2, r0) == r1) goto L22;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(T r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof i70.y.c.a.C0525a
                    if (r0 == 0) goto L13
                    r0 = r7
                    i70.y$c$a$a r0 = (i70.y.c.a.C0525a) r0
                    int r1 = r0.f37132b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f37132b = r1
                    goto L18
                L13:
                    i70.y$c$a$a r0 = new i70.y$c$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.f37131a
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f37132b
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3e
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    l30.v.b(r7)
                    goto L6a
                L2c:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L34:
                    java.lang.Object r6 = r0.f37135e
                    i70.h r6 = (i70.h) r6
                    java.lang.Object r2 = r0.f37134d
                    l30.v.b(r7)
                    goto L5c
                L3e:
                    l30.v.b(r7)
                    i70.h r7 = r5.f37129a
                    z30.p r2 = r5.f37130b
                    r0.f37134d = r6
                    r0.f37135e = r7
                    r0.f37132b = r4
                    r4 = 6
                    kotlin.jvm.internal.q.c(r4)
                    java.lang.Object r2 = r2.invoke(r6, r0)
                    r4 = 7
                    kotlin.jvm.internal.q.c(r4)
                    if (r2 != r1) goto L5a
                    goto L69
                L5a:
                    r2 = r6
                    r6 = r7
                L5c:
                    r7 = 0
                    r0.f37134d = r7
                    r0.f37135e = r7
                    r0.f37132b = r3
                    java.lang.Object r6 = r6.emit(r2, r0)
                    if (r6 != r1) goto L6a
                L69:
                    return r1
                L6a:
                    l30.j0 r6 = l30.j0.f45804a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: i70.y.c.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public c(g gVar, z30.p pVar) {
            this.f37127a = gVar;
            this.f37128b = pVar;
        }

        @Override // i70.g
        public Object collect(h hVar, Continuation continuation) {
            Object objCollect = this.f37127a.collect(new a(hVar, this.f37128b), continuation);
            return objCollect == q30.b.f() ? objCollect : l30.j0.f45804a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"i70/y$d", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d<T> implements g<IndexedValue<? extends T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f37136a;

        public d(g gVar) {
            this.f37136a = gVar;
        }

        @Override // i70.g
        public Object collect(h<? super IndexedValue<? extends T>> hVar, Continuation<? super l30.j0> continuation) {
            Object objCollect = this.f37136a.collect(new e(hVar, new kotlin.jvm.internal.l0()), continuation);
            return objCollect == q30.b.f() ? objCollect : l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Transform.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e<T> implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h<IndexedValue<? extends T>> f37137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.l0 f37138b;

        /* JADX INFO: compiled from: Transform.kt */
        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$1$1", f = "Transform.kt", l = {R.styleable.AppCompatTheme_dropdownListPreferredItemHeight}, m = "emit")
        @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f37139a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ e<T> f37140b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f37141c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(e<? super T> eVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f37140b = eVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f37139a = obj;
                this.f37141c |= Integer.MIN_VALUE;
                return this.f37140b.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        e(h<? super IndexedValue<? extends T>> hVar, kotlin.jvm.internal.l0 l0Var) {
            this.f37137a = hVar;
            this.f37138b = l0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // i70.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r8, kotlin.coroutines.Continuation<? super l30.j0> r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof i70.y.e.a
                if (r0 == 0) goto L13
                r0 = r9
                i70.y$e$a r0 = (i70.y.e.a) r0
                int r1 = r0.f37141c
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f37141c = r1
                goto L18
            L13:
                i70.y$e$a r0 = new i70.y$e$a
                r0.<init>(r7, r9)
            L18:
                java.lang.Object r9 = r0.f37139a
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f37141c
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                l30.v.b(r9)
                goto L4e
            L29:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L31:
                l30.v.b(r9)
                i70.h<kotlin.collections.l0<? extends T>> r9 = r7.f37137a
                kotlin.collections.l0 r2 = new kotlin.collections.l0
                kotlin.jvm.internal.l0 r4 = r7.f37138b
                int r5 = r4.f45121a
                int r6 = r5 + 1
                r4.f45121a = r6
                if (r5 < 0) goto L51
                r2.<init>(r5, r8)
                r0.f37141c = r3
                java.lang.Object r8 = r9.emit(r2, r0)
                if (r8 != r1) goto L4e
                return r1
            L4e:
                l30.j0 r8 = l30.j0.f45804a
                return r8
            L51:
                java.lang.ArithmeticException r8 = new java.lang.ArithmeticException
                java.lang.String r9 = "Index overflow has happened"
                r8.<init>(r9)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: i70.y.e.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public static final <R> g<R> a(g<?> gVar, g40.d<R> dVar) {
        return new a(gVar, dVar);
    }

    public static final <T> g<T> b(g<? extends T> gVar) {
        return new b(gVar);
    }

    public static final <T> g<T> c(g<? extends T> gVar, z30.p<? super T, ? super Continuation<? super l30.j0>, ? extends Object> pVar) {
        return new c(gVar, pVar);
    }

    public static final <T> g<IndexedValue<T>> d(g<? extends T> gVar) {
        return new d(gVar);
    }
}
