package l9;

import com.adyen.threeds2.R;
import f70.b2;
import kotlin.Metadata;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import l9.f0;

/* JADX INFO: compiled from: CachedPageEventFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R(\u0010\u0018\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0018\u00010\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R(\u0010\u001c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0018\u00010\u00150\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR#\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Ll9/c;", "", "T", "Li70/g;", "Ll9/f0;", "src", "Lf70/o0;", "scope", "<init>", "(Li70/g;Lf70/o0;)V", "Ll30/j0;", "f", "()V", "Ll9/f0$b;", "g", "()Ll9/f0$b;", "Ll9/l;", "a", "Ll9/l;", "pageController", "Li70/a0;", "Lkotlin/collections/l0;", "b", "Li70/a0;", "mutableSharedSrc", "Li70/f0;", "c", "Li70/f0;", "sharedForDownstream", "Lf70/b2;", "d", "Lf70/b2;", "job", "e", "Li70/g;", "h", "()Li70/g;", "downstreamFlow", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l<T> pageController;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final i70.a0<IndexedValue<f0<T>>> mutableSharedSrc;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final i70.f0<IndexedValue<f0<T>>> sharedForDownstream;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final b2 job;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final i70.g<f0<T>> downstreamFlow;

    /* JADX INFO: compiled from: CachedPageEventFlow.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1", f = "CachedPageEventFlow.kt", l = {101}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Li70/h;", "Ll9/f0;", "Ll30/j0;", "<anonymous>", "(Li70/h;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<i70.h<? super f0<T>>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46435a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f46436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c<T> f46437c;

        /* JADX INFO: renamed from: l9.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CachedPageEventFlow.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1$1", f = "CachedPageEventFlow.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lkotlin/collections/l0;", "Ll9/f0;", "it", "", "<anonymous>", "(Lkotlin/collections/l0;)Z"}, k = 3, mv = {2, 0, 0})
        static final class C0663a extends kotlin.coroutines.jvm.internal.m implements z30.p<IndexedValue<? extends f0<T>>, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f46438a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f46439b;

            C0663a(Continuation<? super C0663a> continuation) {
                super(2, continuation);
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(IndexedValue<? extends f0<T>> indexedValue, Continuation<? super Boolean> continuation) {
                return ((C0663a) create(indexedValue, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                C0663a c0663a = new C0663a(continuation);
                c0663a.f46439b = obj;
                return c0663a;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f46438a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                return kotlin.coroutines.jvm.internal.b.a(((IndexedValue) this.f46439b) != null);
            }
        }

        /* JADX INFO: compiled from: CachedPageEventFlow.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class b<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.internal.l0 f46440a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i70.h<f0<T>> f46441b;

            /* JADX INFO: renamed from: l9.c$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CachedPageEventFlow.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1$2", f = "CachedPageEventFlow.kt", l = {104}, m = "emit", v = 1)
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C0664a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f46442a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                /* synthetic */ Object f46443b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ b<T> f46444c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                int f46445d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0664a(b<? super T> bVar, Continuation<? super C0664a> continuation) {
                    super(continuation);
                    this.f46444c = bVar;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f46443b = obj;
                    this.f46445d |= Integer.MIN_VALUE;
                    return this.f46444c.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            b(kotlin.jvm.internal.l0 l0Var, i70.h<? super f0<T>> hVar) {
                this.f46440a = l0Var;
                this.f46441b = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(kotlin.collections.IndexedValue<? extends l9.f0<T>> r5, kotlin.coroutines.Continuation<? super l30.j0> r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof l9.c.a.b.C0664a
                    if (r0 == 0) goto L13
                    r0 = r6
                    l9.c$a$b$a r0 = (l9.c.a.b.C0664a) r0
                    int r1 = r0.f46445d
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f46445d = r1
                    goto L18
                L13:
                    l9.c$a$b$a r0 = new l9.c$a$b$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f46443b
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f46445d
                    r3 = 1
                    if (r2 == 0) goto L35
                    if (r2 != r3) goto L2d
                    java.lang.Object r5 = r0.f46442a
                    kotlin.collections.l0 r5 = (kotlin.collections.IndexedValue) r5
                    l30.v.b(r6)
                    goto L56
                L2d:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L35:
                    l30.v.b(r6)
                    kotlin.jvm.internal.s.f(r5)
                    int r6 = r5.c()
                    kotlin.jvm.internal.l0 r2 = r4.f46440a
                    int r2 = r2.f45121a
                    if (r6 <= r2) goto L5e
                    i70.h<l9.f0<T>> r6 = r4.f46441b
                    java.lang.Object r2 = r5.d()
                    r0.f46442a = r5
                    r0.f46445d = r3
                    java.lang.Object r6 = r6.emit(r2, r0)
                    if (r6 != r1) goto L56
                    return r1
                L56:
                    kotlin.jvm.internal.l0 r6 = r4.f46440a
                    int r5 = r5.c()
                    r6.f45121a = r5
                L5e:
                    l30.j0 r5 = l30.j0.f45804a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: l9.c.a.b.emit(kotlin.collections.l0, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(c<T> cVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f46437c = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f46437c, continuation);
            aVar.f46436b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(i70.h<? super f0<T>> hVar, Continuation<? super l30.j0> continuation) {
            return ((a) create(hVar, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f46435a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.h hVar = (i70.h) this.f46436b;
                kotlin.jvm.internal.l0 l0Var = new kotlin.jvm.internal.l0();
                l0Var.f45121a = Integer.MIN_VALUE;
                i70.g gVarX = i70.i.X(((c) this.f46437c).sharedForDownstream, new C0663a(null));
                b bVar = new b(l0Var, hVar);
                this.f46435a = 1;
                if (gVarX.collect(bVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CachedPageEventFlow.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.CachedPageEventFlow$job$1", f = "CachedPageEventFlow.kt", l = {R.styleable.AppCompatTheme_listChoiceBackgroundIndicator}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i70.g<f0<T>> f46447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c<T> f46448c;

        /* JADX INFO: compiled from: CachedPageEventFlow.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c<T> f46449a;

            /* JADX INFO: renamed from: l9.c$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CachedPageEventFlow.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.CachedPageEventFlow$job$1$1", f = "CachedPageEventFlow.kt", l = {R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated, R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated}, m = "emit", v = 1)
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C0665a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f46450a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                /* synthetic */ Object f46451b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ a<T> f46452c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                int f46453d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0665a(a<? super T> aVar, Continuation<? super C0665a> continuation) {
                    super(continuation);
                    this.f46452c = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f46451b = obj;
                    this.f46453d |= Integer.MIN_VALUE;
                    return this.f46452c.emit(null, this);
                }
            }

            a(c<T> cVar) {
                this.f46449a = cVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
            
                if (r7.c(r6, r0) == r1) goto L21;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(kotlin.collections.IndexedValue<? extends l9.f0<T>> r6, kotlin.coroutines.Continuation<? super l30.j0> r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof l9.c.b.a.C0665a
                    if (r0 == 0) goto L13
                    r0 = r7
                    l9.c$b$a$a r0 = (l9.c.b.a.C0665a) r0
                    int r1 = r0.f46453d
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f46453d = r1
                    goto L18
                L13:
                    l9.c$b$a$a r0 = new l9.c$b$a$a
                    r0.<init>(r5, r7)
                L18:
                    java.lang.Object r7 = r0.f46451b
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f46453d
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3c
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    l30.v.b(r7)
                    goto L62
                L2c:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L34:
                    java.lang.Object r6 = r0.f46450a
                    kotlin.collections.l0 r6 = (kotlin.collections.IndexedValue) r6
                    l30.v.b(r7)
                    goto L50
                L3c:
                    l30.v.b(r7)
                    l9.c<T> r7 = r5.f46449a
                    i70.a0 r7 = l9.c.c(r7)
                    r0.f46450a = r6
                    r0.f46453d = r4
                    java.lang.Object r7 = r7.emit(r6, r0)
                    if (r7 != r1) goto L50
                    goto L61
                L50:
                    l9.c<T> r7 = r5.f46449a
                    l9.l r7 = l9.c.d(r7)
                    r2 = 0
                    r0.f46450a = r2
                    r0.f46453d = r3
                    java.lang.Object r6 = r7.c(r6, r0)
                    if (r6 != r1) goto L62
                L61:
                    return r1
                L62:
                    l30.j0 r6 = l30.j0.f45804a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: l9.c.b.a.emit(kotlin.collections.l0, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(i70.g<? extends f0<T>> gVar, c<T> cVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f46447b = gVar;
            this.f46448c = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f46447b, this.f46448c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f46446a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarZ = i70.i.Z(this.f46447b);
                a aVar = new a(this.f46448c);
                this.f46446a = 1;
                if (gVarZ.collect(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: l9.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CachedPageEventFlow.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.CachedPageEventFlow$sharedForDownstream$1", f = "CachedPageEventFlow.kt", l = {R.styleable.AppCompatTheme_dialogCornerRadius, R.styleable.AppCompatTheme_dropDownListViewStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0018\u00010\u00030\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Li70/h;", "Lkotlin/collections/l0;", "Ll9/f0;", "Ll30/j0;", "<anonymous>", "(Li70/h;)V"}, k = 3, mv = {2, 0, 0})
    static final class C0666c extends kotlin.coroutines.jvm.internal.m implements z30.p<i70.h<? super IndexedValue<? extends f0<T>>>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f46454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f46455b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f46456c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c<T> f46457d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0666c(c<T> cVar, Continuation<? super C0666c> continuation) {
            super(2, continuation);
            this.f46457d = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            C0666c c0666c = new C0666c(this.f46457d, continuation);
            c0666c.f46456c = obj;
            return c0666c;
        }

        @Override // z30.p
        public final Object invoke(i70.h<? super IndexedValue<? extends f0<T>>> hVar, Continuation<? super l30.j0> continuation) {
            return ((C0666c) create(hVar, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
        
            if (r5 == r0) goto L18;
         */
        /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r4.f46455b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r1 = r4.f46454a
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r3 = r4.f46456c
                i70.h r3 = (i70.h) r3
                l30.v.b(r5)
                goto L54
            L1a:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L22:
                java.lang.Object r1 = r4.f46456c
                i70.h r1 = (i70.h) r1
                l30.v.b(r5)
                goto L43
            L2a:
                l30.v.b(r5)
                java.lang.Object r5 = r4.f46456c
                r1 = r5
                i70.h r1 = (i70.h) r1
                l9.c<T> r5 = r4.f46457d
                l9.l r5 = l9.c.d(r5)
                r4.f46456c = r1
                r4.f46455b = r3
                java.lang.Object r5 = r5.b(r4)
                if (r5 != r0) goto L43
                goto L6c
            L43:
                java.util.List r5 = (java.util.List) r5
                l9.c<T> r3 = r4.f46457d
                f70.b2 r3 = l9.c.b(r3)
                r3.start()
                java.util.Iterator r5 = r5.iterator()
                r3 = r1
                r1 = r5
            L54:
                boolean r5 = r1.hasNext()
                if (r5 == 0) goto L6d
                java.lang.Object r5 = r1.next()
                kotlin.collections.l0 r5 = (kotlin.collections.IndexedValue) r5
                r4.f46456c = r3
                r4.f46454a = r1
                r4.f46455b = r2
                java.lang.Object r5 = r3.emit(r5, r4)
                if (r5 != r0) goto L54
            L6c:
                return r0
            L6d:
                l30.j0 r5 = l30.j0.f45804a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: l9.c.C0666c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public c(i70.g<? extends f0<T>> src, f70.o0 scope) {
        kotlin.jvm.internal.s.i(src, "src");
        kotlin.jvm.internal.s.i(scope, "scope");
        this.pageController = new l<>();
        i70.a0<IndexedValue<f0<T>>> a0VarA = i70.h0.a(1, Integer.MAX_VALUE, h70.a.SUSPEND);
        this.mutableSharedSrc = a0VarA;
        this.sharedForDownstream = i70.i.R(a0VarA, new C0666c(this, null));
        b2 b2VarD = f70.k.d(scope, null, f70.q0.LAZY, new b(src, this, null), 1, null);
        b2VarD.W0(new z30.l() { // from class: l9.b
            @Override // z30.l
            public final Object invoke(Object obj) {
                return c.i(this.f46425a, (Throwable) obj);
            }
        });
        this.job = b2VarD;
        this.downstreamFlow = i70.i.F(new a(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(c cVar, Throwable th2) {
        cVar.mutableSharedSrc.a(null);
        return l30.j0.f45804a;
    }

    public final void f() {
        b2.a.a(this.job, null, 1, null);
    }

    public final f0.b<T> g() {
        return this.pageController.a();
    }

    public final i70.g<f0<T>> h() {
        return this.downstreamFlow;
    }
}
