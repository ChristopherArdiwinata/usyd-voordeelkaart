package i70;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import kotlin.C2357m;
import kotlin.C2362r;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Delay.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a9\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"T", "Li70/g;", "", "timeoutMillis", "b", "(Li70/g;J)Li70/g;", "Lkotlin/Function1;", "timeoutMillisSelector", "d", "(Li70/g;Lz30/l;)Li70/g;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class o {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Delay.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", f = "Delay.kt", l = {215, 415}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lf70/o0;", "Li70/h;", "downstream", "Ll30/j0;", "<anonymous>", "(Lf70/o0;Li70/h;)V"}, k = 3, mv = {2, 1, 0})
    static final class a<T> extends kotlin.coroutines.jvm.internal.m implements z30.q<f70.o0, h<? super T>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f36916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f36917b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f36918c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f36919d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f36920e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.l<T, Long> f36921f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ g<T> f36922g;

        /* JADX INFO: renamed from: i70.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Delay.kt */
        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$1", f = "Delay.kt", l = {226}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "<anonymous>", "()V"}, k = 3, mv = {2, 1, 0})
        static final class C0516a extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f36923a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h<T> f36924b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.internal.n0<Object> f36925c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0516a(h<? super T> hVar, kotlin.jvm.internal.n0<Object> n0Var, Continuation<? super C0516a> continuation) {
                super(1, continuation);
                this.f36924b = hVar;
                this.f36925c = n0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Continuation<?> continuation) {
                return new C0516a(this.f36924b, this.f36925c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f36923a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    h<T> hVar = this.f36924b;
                    k70.e0 e0Var = C2362r.f41547a;
                    T t11 = this.f36925c.f45123a;
                    if (t11 == e0Var) {
                        t11 = null;
                    }
                    this.f36923a = 1;
                    if (hVar.emit(t11, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                this.f36925c.f45123a = null;
                return l30.j0.f45804a;
            }

            @Override // z30.l
            public final Object invoke(Continuation<? super l30.j0> continuation) {
                return ((C0516a) create(continuation)).invokeSuspend(l30.j0.f45804a);
            }
        }

        /* JADX INFO: compiled from: Delay.kt */
        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2", f = "Delay.kt", l = {236}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lh70/k;", "", "value", "Ll30/j0;", "<anonymous>", "(Lh70/k;)V"}, k = 3, mv = {2, 1, 0})
        static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<h70.k<? extends Object>, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f36926a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f36927b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f36928c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.internal.n0<Object> f36929d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ h<T> f36930e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(kotlin.jvm.internal.n0<Object> n0Var, h<? super T> hVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f36929d = n0Var;
                this.f36930e = hVar;
            }

            public final Object c(Object obj, Continuation<? super l30.j0> continuation) {
                return ((b) create(h70.k.b(obj), continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.f36929d, this.f36930e, continuation);
                bVar.f36928c = obj;
                return bVar;
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ Object invoke(h70.k<? extends Object> kVar, Continuation<? super l30.j0> continuation) {
                return c(kVar.getHolder(), continuation);
            }

            /* JADX WARN: Type inference failed for: r7v6, types: [T, k70.e0] */
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to i70.o$a$b for r6v1 'this'  kotlin.coroutines.Continuation
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // kotlin.coroutines.jvm.internal.a
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = q30.b.f()
                    int r1 = r6.f36927b
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    java.lang.Object r0 = r6.f36926a
                    kotlin.jvm.internal.n0 r0 = (kotlin.jvm.internal.n0) r0
                    l30.v.b(r7)
                    goto L4f
                L13:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r0)
                    throw r7
                L1b:
                    l30.v.b(r7)
                    java.lang.Object r7 = r6.f36928c
                    h70.k r7 = (h70.k) r7
                    java.lang.Object r7 = r7.getHolder()
                    kotlin.jvm.internal.n0<java.lang.Object> r1 = r6.f36929d
                    boolean r3 = r7 instanceof h70.k.c
                    if (r3 != 0) goto L2e
                    r1.f45123a = r7
                L2e:
                    i70.h<T> r4 = r6.f36930e
                    if (r3 == 0) goto L56
                    java.lang.Throwable r3 = h70.k.e(r7)
                    if (r3 != 0) goto L55
                    T r3 = r1.f45123a
                    if (r3 == 0) goto L50
                    k70.e0 r5 = kotlin.C2362r.f41547a
                    if (r3 != r5) goto L41
                    r3 = 0
                L41:
                    r6.f36928c = r7
                    r6.f36926a = r1
                    r6.f36927b = r2
                    java.lang.Object r7 = r4.emit(r3, r6)
                    if (r7 != r0) goto L4e
                    return r0
                L4e:
                    r0 = r1
                L4f:
                    r1 = r0
                L50:
                    k70.e0 r7 = kotlin.C2362r.f41549c
                    r1.f45123a = r7
                    goto L56
                L55:
                    throw r3
                L56:
                    l30.j0 r7 = l30.j0.f45804a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: i70.o.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: compiled from: Delay.kt */
        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1", f = "Delay.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh70/u;", "", "Ll30/j0;", "<anonymous>", "(Lh70/u;)V"}, k = 3, mv = {2, 1, 0})
        static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<h70.u<? super Object>, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f36931a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f36932b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ g<T> f36933c;

            /* JADX INFO: renamed from: i70.o$a$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Delay.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C0517a<T> implements h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ h70.u<Object> f36934a;

                /* JADX INFO: renamed from: i70.o$a$c$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Delay.kt */
                @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1$1", f = "Delay.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                static final class C0518a extends kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f36935a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ C0517a<T> f36936b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    int f36937c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C0518a(C0517a<? super T> c0517a, Continuation<? super C0518a> continuation) {
                        super(continuation);
                        this.f36936b = c0517a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f36935a = obj;
                        this.f36937c |= Integer.MIN_VALUE;
                        return this.f36936b.emit(null, this);
                    }
                }

                C0517a(h70.u<Object> uVar) {
                    this.f36934a = uVar;
                }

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
                public final java.lang.Object emit(T r5, kotlin.coroutines.Continuation<? super l30.j0> r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof i70.o.a.c.C0517a.C0518a
                        if (r0 == 0) goto L13
                        r0 = r6
                        i70.o$a$c$a$a r0 = (i70.o.a.c.C0517a.C0518a) r0
                        int r1 = r0.f36937c
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f36937c = r1
                        goto L18
                    L13:
                        i70.o$a$c$a$a r0 = new i70.o$a$c$a$a
                        r0.<init>(r4, r6)
                    L18:
                        java.lang.Object r6 = r0.f36935a
                        java.lang.Object r1 = q30.b.f()
                        int r2 = r0.f36937c
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        l30.v.b(r6)
                        goto L43
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        l30.v.b(r6)
                        h70.u<java.lang.Object> r6 = r4.f36934a
                        if (r5 != 0) goto L3a
                        k70.e0 r5 = kotlin.C2362r.f41547a
                    L3a:
                        r0.f36937c = r3
                        java.lang.Object r5 = r6.j(r5, r0)
                        if (r5 != r1) goto L43
                        return r1
                    L43:
                        l30.j0 r5 = l30.j0.f45804a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: i70.o.a.c.C0517a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            c(g<? extends T> gVar, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f36933c = gVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                c cVar = new c(this.f36933c, continuation);
                cVar.f36932b = obj;
                return cVar;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(h70.u<Object> uVar, Continuation<? super l30.j0> continuation) {
                return ((c) create(uVar, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f36931a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    h70.u uVar = (h70.u) this.f36932b;
                    g<T> gVar = this.f36933c;
                    C0517a c0517a = new C0517a(uVar);
                    this.f36931a = 1;
                    if (gVar.collect(c0517a, this) == objF) {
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

            @Override // z30.p
            public /* bridge */ /* synthetic */ Object invoke(h70.u<? super Object> uVar, Continuation<? super l30.j0> continuation) {
                return invoke2((h70.u<Object>) uVar, continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(z30.l<? super T, Long> lVar, g<? extends T> gVar, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f36921f = lVar;
            this.f36922g = gVar;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(f70.o0 o0Var, h<? super T> hVar, Continuation<? super l30.j0> continuation) {
            a aVar = new a(this.f36921f, this.f36922g, continuation);
            aVar.f36919d = o0Var;
            aVar.f36920e = hVar;
            return aVar.invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x009f, code lost:
        
            if (r7.emit(r15, r14) == r0) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00e2, code lost:
        
            if (r7.o(r14) != r0) goto L7;
         */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00a4 A[PHI: r1 r5 r6 r7
          0x00a4: PHI (r1v3 kotlin.jvm.internal.m0) = (r1v5 kotlin.jvm.internal.m0), (r1v7 kotlin.jvm.internal.m0), (r1v7 kotlin.jvm.internal.m0) binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]
          0x00a4: PHI (r5v3 kotlin.jvm.internal.n0) = (r5v5 kotlin.jvm.internal.n0), (r5v6 kotlin.jvm.internal.n0), (r5v6 kotlin.jvm.internal.n0) binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]
          0x00a4: PHI (r6v2 h70.w) = (r6v4 h70.w), (r6v5 h70.w), (r6v5 h70.w) binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]
          0x00a4: PHI (r7v2 i70.h) = (r7v4 i70.h), (r7v5 i70.h), (r7v5 i70.h) binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00be  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00e5  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00e2 -> B:7:0x001e). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 232
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: i70.o.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> g<T> b(g<? extends T> gVar, final long j11) {
        if (j11 >= 0) {
            return j11 == 0 ? gVar : d(gVar, new z30.l() { // from class: i70.n
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return Long.valueOf(o.c(j11, obj));
                }
            });
        }
        throw new IllegalArgumentException("Debounce timeout should not be negative");
    }

    private static final <T> g<T> d(g<? extends T> gVar, z30.l<? super T, Long> lVar) {
        return C2357m.b(new a(lVar, gVar, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long c(long j11, Object obj) {
        return j11;
    }
}
