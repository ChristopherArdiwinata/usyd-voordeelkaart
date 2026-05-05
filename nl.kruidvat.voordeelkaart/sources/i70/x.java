package i70;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import f70.b2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a=\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\r\u001aM\u0010\u0015\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0000*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a;\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001c¢\u0006\u0004\b\u001d\u0010\u001e\u001aM\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\b2(\u0010$\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!\u0012\u0006\u0012\u0004\u0018\u00010#0\u001f¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"T", "Li70/g;", "Lf70/o0;", "scope", "Li70/l0;", "started", "", "replay", "Li70/f0;", "f", "(Li70/g;Lf70/o0;Li70/l0;I)Li70/f0;", "Li70/k0;", "c", "(Li70/g;I)Li70/k0;", "Lp30/h;", "context", "upstream", "Li70/a0;", "shared", "initialValue", "Lf70/b2;", "d", "(Lf70/o0;Lp30/h;Li70/g;Li70/a0;Li70/l0;Ljava/lang/Object;)Lf70/b2;", "Li70/p0;", "g", "(Li70/g;Lf70/o0;Li70/l0;Ljava/lang/Object;)Li70/p0;", "a", "(Li70/a0;)Li70/f0;", "Li70/b0;", "b", "(Li70/b0;)Li70/p0;", "Lkotlin/Function2;", "Li70/h;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "action", "e", "(Li70/f0;Lz30/p;)Li70/f0;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class x {

    /* JADX INFO: compiled from: Share.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", f = "Share.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, 214, 215, 221}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37102a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l0 f37103b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g<T> f37104c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a0<T> f37105d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ T f37106e;

        /* JADX INFO: renamed from: i70.x$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Share.kt */
        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", f = "Share.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0520a extends kotlin.coroutines.jvm.internal.m implements z30.p<Integer, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f37107a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ int f37108b;

            C0520a(Continuation<? super C0520a> continuation) {
                super(2, continuation);
            }

            public final Object c(int i11, Continuation<? super Boolean> continuation) {
                return ((C0520a) create(Integer.valueOf(i11), continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                C0520a c0520a = new C0520a(continuation);
                c0520a.f37108b = ((Number) obj).intValue();
                return c0520a;
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Boolean> continuation) {
                return c(num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f37107a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                return kotlin.coroutines.jvm.internal.b.a(this.f37108b > 0);
            }
        }

        /* JADX INFO: compiled from: Share.kt */
        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", f = "Share.kt", l = {223}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Li70/j0;", "it", "Ll30/j0;", "<anonymous>", "(Li70/j0;)V"}, k = 3, mv = {2, 1, 0})
        static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<j0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f37109a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f37110b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ g<T> f37111c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ a0<T> f37112d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ T f37113e;

            /* JADX INFO: renamed from: i70.x$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Share.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public /* synthetic */ class C0521a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f37114a;

                static {
                    int[] iArr = new int[j0.values().length];
                    try {
                        iArr[j0.START.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[j0.STOP.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[j0.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f37114a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(g<? extends T> gVar, a0<T> a0Var, T t11, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f37111c = gVar;
                this.f37112d = a0Var;
                this.f37113e = t11;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(j0 j0Var, Continuation<? super l30.j0> continuation) {
                return ((b) create(j0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.f37111c, this.f37112d, this.f37113e, continuation);
                bVar.f37110b = obj;
                return bVar;
            }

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
            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f37109a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    int i12 = C0521a.f37114a[((j0) this.f37110b).ordinal()];
                    if (i12 == 1) {
                        g<T> gVar = this.f37111c;
                        g gVar2 = this.f37112d;
                        this.f37109a = 1;
                        if (gVar.collect(gVar2, this) == objF) {
                            return objF;
                        }
                    } else if (i12 != 2) {
                        if (i12 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        T t11 = this.f37113e;
                        if (t11 == h0.f36879a) {
                            this.f37112d.h();
                        } else {
                            kotlin.coroutines.jvm.internal.b.a(this.f37112d.a(t11));
                        }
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(l0 l0Var, g<? extends T> gVar, a0<T> a0Var, T t11, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f37103b = l0Var;
            this.f37104c = gVar;
            this.f37105d = a0Var;
            this.f37106e = t11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f37103b, this.f37104c, this.f37105d, this.f37106e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
        
            if (r8.collect(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
        
            if (r8.collect(r1, r7) != r0) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
        
            if (i70.i.j(r8, r1, r7) == r0) goto L28;
         */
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
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r7.f37102a
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L25
                if (r1 == r5) goto L21
                if (r1 == r4) goto L1d
                if (r1 == r3) goto L21
                if (r1 != r2) goto L15
                goto L21
            L15:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1d:
                l30.v.b(r8)
                goto L5c
            L21:
                l30.v.b(r8)
                goto L8d
            L25:
                l30.v.b(r8)
                i70.l0 r8 = r7.f37103b
                i70.l0$a r1 = i70.l0.INSTANCE
                i70.l0 r6 = r1.c()
                if (r8 != r6) goto L3f
                i70.g<T> r8 = r7.f37104c
                i70.a0<T> r1 = r7.f37105d
                r7.f37102a = r5
                java.lang.Object r8 = r8.collect(r1, r7)
                if (r8 != r0) goto L8d
                goto L8c
            L3f:
                i70.l0 r8 = r7.f37103b
                i70.l0 r1 = r1.d()
                r5 = 0
                if (r8 != r1) goto L69
                i70.a0<T> r8 = r7.f37105d
                i70.p0 r8 = r8.b()
                i70.x$a$a r1 = new i70.x$a$a
                r1.<init>(r5)
                r7.f37102a = r4
                java.lang.Object r8 = i70.i.C(r8, r1, r7)
                if (r8 != r0) goto L5c
                goto L8c
            L5c:
                i70.g<T> r8 = r7.f37104c
                i70.a0<T> r1 = r7.f37105d
                r7.f37102a = r3
                java.lang.Object r8 = r8.collect(r1, r7)
                if (r8 != r0) goto L8d
                goto L8c
            L69:
                i70.l0 r8 = r7.f37103b
                i70.a0<T> r1 = r7.f37105d
                i70.p0 r1 = r1.b()
                i70.g r8 = r8.a(r1)
                i70.g r8 = i70.i.q(r8)
                i70.x$a$b r1 = new i70.x$a$b
                i70.g<T> r3 = r7.f37104c
                i70.a0<T> r4 = r7.f37105d
                T r6 = r7.f37106e
                r1.<init>(r3, r4, r6, r5)
                r7.f37102a = r2
                java.lang.Object r8 = i70.i.j(r8, r1, r7)
                if (r8 != r0) goto L8d
            L8c:
                return r0
            L8d:
                l30.j0 r8 = l30.j0.f45804a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: i70.x.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final <T> f0<T> a(a0<T> a0Var) {
        return new c0(a0Var, null);
    }

    public static final <T> p0<T> b(b0<T> b0Var) {
        return new d0(b0Var, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final <T> i70.k0<T> c(i70.g<? extends T> r7, int r8) {
        /*
            h70.g$a r0 = h70.g.INSTANCE
            int r0 = r0.a()
            int r0 = f40.k.f(r8, r0)
            int r0 = r0 - r8
            boolean r1 = r7 instanceof kotlin.AbstractC2348d
            if (r1 == 0) goto L3c
            r1 = r7
            j70.d r1 = (kotlin.AbstractC2348d) r1
            i70.g r2 = r1.k()
            if (r2 == 0) goto L3c
            i70.k0 r7 = new i70.k0
            int r3 = r1.capacity
            r4 = -3
            if (r3 == r4) goto L26
            r4 = -2
            if (r3 == r4) goto L26
            if (r3 == 0) goto L26
            r0 = r3
            goto L34
        L26:
            h70.a r4 = r1.onBufferOverflow
            h70.a r5 = h70.a.SUSPEND
            r6 = 0
            if (r4 != r5) goto L31
            if (r3 != 0) goto L34
        L2f:
            r0 = r6
            goto L34
        L31:
            if (r8 != 0) goto L2f
            r0 = 1
        L34:
            h70.a r8 = r1.onBufferOverflow
            p30.h r1 = r1.context
            r7.<init>(r2, r0, r8, r1)
            return r7
        L3c:
            i70.k0 r8 = new i70.k0
            h70.a r1 = h70.a.SUSPEND
            p30.i r2 = p30.i.f60821a
            r8.<init>(r7, r0, r1, r2)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: i70.x.c(i70.g, int):i70.k0");
    }

    private static final <T> b2 d(f70.o0 o0Var, p30.h hVar, g<? extends T> gVar, a0<T> a0Var, l0 l0Var, T t11) {
        return f70.i.c(o0Var, hVar, kotlin.jvm.internal.s.e(l0Var, l0.INSTANCE.c()) ? f70.q0.DEFAULT : f70.q0.UNDISPATCHED, new a(l0Var, gVar, a0Var, t11, null));
    }

    public static final <T> f0<T> e(f0<? extends T> f0Var, z30.p<? super h<? super T>, ? super Continuation<? super l30.j0>, ? extends Object> pVar) {
        return new u0(f0Var, pVar);
    }

    public static final <T> f0<T> f(g<? extends T> gVar, f70.o0 o0Var, l0 l0Var, int i11) {
        k0 k0VarC = c(gVar, i11);
        a0 a0VarA = h0.a(i11, k0VarC.extraBufferCapacity, k0VarC.onBufferOverflow);
        return new c0(a0VarA, d(o0Var, k0VarC.context, k0VarC.upstream, a0VarA, l0Var, h0.f36879a));
    }

    public static final <T> p0<T> g(g<? extends T> gVar, f70.o0 o0Var, l0 l0Var, T t11) {
        k0 k0VarC = c(gVar, 1);
        b0 b0VarA = r0.a(t11);
        return new d0(b0VarA, d(o0Var, k0VarC.context, k0VarC.upstream, b0VarA, l0Var, t11));
    }
}
