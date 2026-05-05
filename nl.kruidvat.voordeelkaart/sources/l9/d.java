package l9;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CachedPagingData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001aI\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"", "T", "Li70/g;", "Ll9/n0;", "Lf70/o0;", "scope", "a", "(Li70/g;Lf70/o0;)Li70/g;", "Ll9/a;", "tracker", "b", "(Li70/g;Lf70/o0;Ll9/a;)Li70/g;", "paging-common"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T> implements i70.g<n0<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i70.g f46461a;

        /* JADX INFO: renamed from: l9.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0667a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.h f46462a;

            /* JADX INFO: renamed from: l9.d$a$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.CachedPagingDataKt$cachedIn$$inlined$map$1$2", f = "CachedPagingData.kt", l = {50}, m = "emit", v = 1)
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C0668a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f46463a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f46464b;

                public C0668a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f46463a = obj;
                    this.f46464b |= Integer.MIN_VALUE;
                    return C0667a.this.emit(null, this);
                }
            }

            public C0667a(i70.h hVar) {
                this.f46462a = hVar;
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
                    boolean r0 = r6 instanceof l9.d.a.C0667a.C0668a
                    if (r0 == 0) goto L13
                    r0 = r6
                    l9.d$a$a$a r0 = (l9.d.a.C0667a.C0668a) r0
                    int r1 = r0.f46464b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f46464b = r1
                    goto L18
                L13:
                    l9.d$a$a$a r0 = new l9.d$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f46463a
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f46464b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    l30.v.b(r6)
                    goto L45
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    l30.v.b(r6)
                    i70.h r6 = r4.f46462a
                    l9.a0 r5 = (l9.a0) r5
                    l9.n0 r5 = r5.b()
                    r0.f46464b = r3
                    java.lang.Object r5 = r6.emit(r5, r0)
                    if (r5 != r1) goto L45
                    return r1
                L45:
                    l30.j0 r5 = l30.j0.f45804a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: l9.d.a.C0667a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(i70.g gVar) {
            this.f46461a = gVar;
        }

        @Override // i70.g
        public Object collect(i70.h hVar, Continuation continuation) {
            Object objCollect = this.f46461a.collect(new C0667a(hVar), continuation);
            return objCollect == q30.b.f() ? objCollect : l30.j0.f45804a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FlowExt.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.CachedPagingDataKt$cachedIn$$inlined$simpleMapLatest$1", f = "CachedPagingData.kt", l = {R.styleable.AppCompatTheme_radioButtonStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Li70/h;", "it", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    public static final class b<T> extends kotlin.coroutines.jvm.internal.m implements z30.q<i70.h<? super a0<T>>, n0<T>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f46467b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f46468c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f70.o0 f46469d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Continuation continuation, f70.o0 o0Var, l9.a aVar) {
            super(3, continuation);
            this.f46469d = o0Var;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i70.h<? super a0<T>> hVar, n0<T> n0Var, Continuation<? super l30.j0> continuation) {
            b bVar = new b(continuation, this.f46469d, null);
            bVar.f46467b = hVar;
            bVar.f46468c = n0Var;
            return bVar.invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f46466a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.h hVar = (i70.h) this.f46467b;
                a0 a0Var = new a0(this.f46469d, (n0) this.f46468c, null);
                this.f46466a = 1;
                if (hVar.emit(a0Var, this) == objF) {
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

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: CachedPagingData.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.CachedPagingDataKt$cachedIn$2", f = "CachedPagingData.kt", l = {R.styleable.AppCompatTheme_spinnerDropDownItemStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Ll9/a0;", "prev", "next", "<anonymous>", "(Ll9/a0;Ll9/a0;)Ll9/a0;"}, k = 3, mv = {2, 0, 0})
    static final class c<T> extends kotlin.coroutines.jvm.internal.m implements z30.q<a0<T>, a0<T>, Continuation<? super a0<T>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46470a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f46471b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f46472c;

        c(Continuation<? super c> continuation) {
            super(3, continuation);
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(a0<T> a0Var, a0<T> a0Var2, Continuation<? super a0<T>> continuation) {
            c cVar = new c(continuation);
            cVar.f46471b = a0Var;
            cVar.f46472c = a0Var2;
            return cVar.invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f46470a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                a0 a0Var = (a0) this.f46471b;
                l30.v.b(obj);
                return a0Var;
            }
            l30.v.b(obj);
            a0 a0Var2 = (a0) this.f46471b;
            a0 a0Var3 = (a0) this.f46472c;
            this.f46471b = a0Var3;
            this.f46470a = 1;
            return a0Var2.d(this) == objF ? objF : a0Var3;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: l9.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CachedPagingData.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.CachedPagingDataKt$cachedIn$4", f = "CachedPagingData.kt", l = {103}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Li70/h;", "Ll9/n0;", "Ll30/j0;", "<anonymous>", "(Li70/h;)V"}, k = 3, mv = {2, 0, 0})
    static final class C0669d<T> extends kotlin.coroutines.jvm.internal.m implements z30.p<i70.h<? super n0<T>>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46473a;

        C0669d(l9.a aVar, Continuation<? super C0669d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new C0669d(null, continuation);
        }

        @Override // z30.p
        public final Object invoke(i70.h<? super n0<T>> hVar, Continuation<? super l30.j0> continuation) {
            return ((C0669d) create(hVar, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            int i11 = this.f46473a;
            if (i11 != 0 && i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: CachedPagingData.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.CachedPagingDataKt$cachedIn$5", f = "CachedPagingData.kt", l = {104}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "T", "Li70/h;", "Ll9/n0;", "", "it", "Ll30/j0;", "<anonymous>", "(Li70/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 0, 0})
    static final class e<T> extends kotlin.coroutines.jvm.internal.m implements z30.q<i70.h<? super n0<T>>, Throwable, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46474a;

        e(l9.a aVar, Continuation<? super e> continuation) {
            super(3, continuation);
        }

        @Override // z30.q
        public final Object invoke(i70.h<? super n0<T>> hVar, Throwable th2, Continuation<? super l30.j0> continuation) {
            return new e(null, continuation).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            int i11 = this.f46474a;
            if (i11 != 0 && i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            return l30.j0.f45804a;
        }
    }

    public static final <T> i70.g<n0<T>> a(i70.g<n0<T>> gVar, f70.o0 scope) {
        kotlin.jvm.internal.s.i(gVar, "<this>");
        kotlin.jvm.internal.s.i(scope, "scope");
        return b(gVar, scope, null);
    }

    public static final <T> i70.g<n0<T>> b(i70.g<n0<T>> gVar, f70.o0 scope, l9.a aVar) {
        kotlin.jvm.internal.s.i(gVar, "<this>");
        kotlin.jvm.internal.s.i(scope, "scope");
        return i70.i.U(i70.i.O(i70.i.Q(new a(n.b(n.d(gVar, new b(null, scope, aVar)), new c(null))), new C0669d(aVar, null)), new e(aVar, null)), scope, i70.l0.INSTANCE.d(), 1);
    }
}
