package w3;

import androidx.compose.material3.internal.AnchoredDragFinishedSignal;
import com.adyen.threeds2.R;
import kotlin.C3837g5;
import kotlin.EnumC2622y1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import w3.t;

/* JADX INFO: compiled from: AnchoredDraggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0018\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a2\u0010\r\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\n\u001a\u00028\u00002\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0080@¢\u0006\u0004\b\r\u0010\u000e\u001aH\u0010\u0015\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\"\u0010\u0014\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0012H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u0001H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a[\u0010\"\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0001*\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u001d\u001a\u00020\u001c2*\u0010!\u001a&\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0004\u0012\u00028\u00000 0\u0012H\u0000¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"", "T", "Lkotlin/Function1;", "Lw3/x0;", "Ll30/j0;", "builder", "Lw3/w0;", "a", "(Lz30/l;)Lw3/w0;", "Lw3/y;", "targetValue", "", "velocity", "d", "(Lw3/y;Ljava/lang/Object;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I", "Lkotlin/Function0;", "inputs", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "g", "(Lz30/a;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lw3/r1;", "f", "()Lw3/r1;", "Lo4/m;", "state", "Lp2/y1;", "orientation", "Ll6/s;", "Ll6/c;", "Ll30/s;", "anchors", "e", "(Lo4/m;Lw3/y;Lp2/y1;Lz30/p;)Lo4/m;", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.internal.AnchoredDraggableKt$animateTo$2", f = "AnchoredDraggable.kt", l = {682}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n"}, d2 = {"T", "Lw3/r;", "Lw3/w0;", "anchors", "latestTarget", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    static final class a<T> extends kotlin.coroutines.jvm.internal.m implements z30.r<r, w0<T>, T, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f82768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f82769b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f82770c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f82771d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ y<T> f82772e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f82773f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(y<T> yVar, float f11, Continuation<? super a> continuation) {
            super(4, continuation);
            this.f82772e = yVar;
            this.f82773f = f11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 m(r rVar, kotlin.jvm.internal.k0 k0Var, float f11, float f12) {
            rVar.a(f11, f12);
            k0Var.f45119a = f11;
            return l30.j0.f45804a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f82768a;
            if (i11 == 0) {
                l30.v.b(obj);
                final r rVar = (r) this.f82769b;
                float fC = ((w0) this.f82770c).c(this.f82771d);
                if (!Float.isNaN(fC)) {
                    final kotlin.jvm.internal.k0 k0Var = new kotlin.jvm.internal.k0();
                    float fX = Float.isNaN(this.f82772e.x()) ? 0.0f : this.f82772e.x();
                    k0Var.f45119a = fX;
                    float f11 = this.f82773f;
                    i2.k<Float> kVarInvoke = this.f82772e.q().invoke();
                    z30.p pVar = new z30.p() { // from class: w3.s
                        @Override // z30.p
                        public final Object invoke(Object obj2, Object obj3) {
                            return t.a.m(rVar, k0Var, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                        }
                    };
                    this.f82769b = null;
                    this.f82770c = null;
                    this.f82768a = 1;
                    if (i2.a2.j(fX, fC, f11, kVarInvoke, pVar, this) == objF) {
                        return objF;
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

        @Override // z30.r
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object f(r rVar, w0<T> w0Var, T t11, Continuation<? super l30.j0> continuation) {
            a aVar = new a(this.f82772e, this.f82773f, continuation);
            aVar.f82769b = rVar;
            aVar.f82770c = w0Var;
            aVar.f82771d = t11;
            return aVar.invokeSuspend(l30.j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.internal.AnchoredDraggableKt", f = "AnchoredDraggable.kt", l = {706}, m = "restartable")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b<I> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f82774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f82775b;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f82774a = obj;
            this.f82775b |= Integer.MIN_VALUE;
            return t.g(null, null, this);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2", f = "AnchoredDraggable.kt", l = {708}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f82776a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f82777b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<I> f82778c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.p<I, Continuation<? super l30.j0>, Object> f82779d;

        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.internal.n0<f70.b2> f82780a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f70.o0 f82781b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ z30.p<I, Continuation<? super l30.j0>, Object> f82782c;

            /* JADX INFO: renamed from: w3.t$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AnchoredDraggable.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2$1$2", f = "AnchoredDraggable.kt", l = {715}, m = "invokeSuspend")
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class C1234a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f82783a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ z30.p<I, Continuation<? super l30.j0>, Object> f82784b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ I f82785c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ f70.o0 f82786d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C1234a(z30.p<? super I, ? super Continuation<? super l30.j0>, ? extends Object> pVar, I i11, f70.o0 o0Var, Continuation<? super C1234a> continuation) {
                    super(2, continuation);
                    this.f82784b = pVar;
                    this.f82785c = i11;
                    this.f82786d = o0Var;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                    return new C1234a(this.f82784b, this.f82785c, this.f82786d, continuation);
                }

                @Override // z30.p
                public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
                    return ((C1234a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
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
                    int i11 = this.f82783a;
                    if (i11 == 0) {
                        l30.v.b(obj);
                        z30.p<I, Continuation<? super l30.j0>, Object> pVar = this.f82784b;
                        I i12 = this.f82785c;
                        this.f82783a = 1;
                        if (pVar.invoke(i12, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        l30.v.b(obj);
                    }
                    f70.p0.d(this.f82786d, new AnchoredDragFinishedSignal());
                    return l30.j0.f45804a;
                }
            }

            /* JADX INFO: compiled from: AnchoredDraggable.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.material3.internal.AnchoredDraggableKt$restartable$2$1", f = "AnchoredDraggable.kt", l = {711}, m = "emit")
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class b extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f82787a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f82788b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                /* synthetic */ Object f82789c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ a<T> f82790d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                int f82791e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                b(a<? super T> aVar, Continuation<? super b> continuation) {
                    super(continuation);
                    this.f82790d = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f82789c = obj;
                    this.f82791e |= Integer.MIN_VALUE;
                    return this.f82790d.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(kotlin.jvm.internal.n0<f70.b2> n0Var, f70.o0 o0Var, z30.p<? super I, ? super Continuation<? super l30.j0>, ? extends Object> pVar) {
                this.f82780a = n0Var;
                this.f82781b = o0Var;
                this.f82782c = pVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(I r7, kotlin.coroutines.Continuation<? super l30.j0> r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof w3.t.c.a.b
                    if (r0 == 0) goto L13
                    r0 = r8
                    w3.t$c$a$b r0 = (w3.t.c.a.b) r0
                    int r1 = r0.f82791e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f82791e = r1
                    goto L18
                L13:
                    w3.t$c$a$b r0 = new w3.t$c$a$b
                    r0.<init>(r6, r8)
                L18:
                    java.lang.Object r8 = r0.f82789c
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f82791e
                    r3 = 1
                    if (r2 == 0) goto L37
                    if (r2 != r3) goto L2f
                    java.lang.Object r7 = r0.f82788b
                    f70.b2 r7 = (f70.b2) r7
                    java.lang.Object r7 = r0.f82787a
                    l30.v.b(r8)
                    goto L57
                L2f:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L37:
                    l30.v.b(r8)
                    kotlin.jvm.internal.n0<f70.b2> r8 = r6.f82780a
                    T r8 = r8.f45123a
                    f70.b2 r8 = (f70.b2) r8
                    if (r8 == 0) goto L57
                    androidx.compose.material3.internal.AnchoredDragFinishedSignal r2 = new androidx.compose.material3.internal.AnchoredDragFinishedSignal
                    r2.<init>()
                    r8.k(r2)
                    r0.f82787a = r7
                    r0.f82788b = r8
                    r0.f82791e = r3
                    java.lang.Object r8 = r8.X0(r0)
                    if (r8 != r1) goto L57
                    return r1
                L57:
                    kotlin.jvm.internal.n0<f70.b2> r8 = r6.f82780a
                    f70.o0 r0 = r6.f82781b
                    f70.q0 r2 = f70.q0.UNDISPATCHED
                    w3.t$c$a$a r3 = new w3.t$c$a$a
                    z30.p<I, kotlin.coroutines.Continuation<? super l30.j0>, java.lang.Object> r1 = r6.f82782c
                    r4 = 0
                    r3.<init>(r1, r7, r0, r4)
                    r4 = 1
                    r5 = 0
                    r1 = 0
                    f70.b2 r7 = f70.i.d(r0, r1, r2, r3, r4, r5)
                    r8.f45123a = r7
                    l30.j0 r7 = l30.j0.f45804a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: w3.t.c.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(z30.a<? extends I> aVar, z30.p<? super I, ? super Continuation<? super l30.j0>, ? extends Object> pVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f82778c = aVar;
            this.f82779d = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f82778c, this.f82779d, continuation);
            cVar.f82777b = obj;
            return cVar;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f82776a;
            if (i11 == 0) {
                l30.v.b(obj);
                f70.o0 o0Var = (f70.o0) this.f82777b;
                kotlin.jvm.internal.n0 n0Var = new kotlin.jvm.internal.n0();
                i70.g gVarQ = C3837g5.q(this.f82778c);
                a aVar = new a(n0Var, o0Var, this.f82779d);
                this.f82776a = 1;
                if (gVarQ.collect(aVar, this) == objF) {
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

    public static final <T> w0<T> a(z30.l<? super x0<T>, l30.j0> lVar) {
        x0 x0Var = new x0();
        lVar.invoke(x0Var);
        return new MapDraggableAnchors(x0Var.b());
    }

    public static final <T> Object d(y<T> yVar, T t11, float f11, Continuation<? super l30.j0> continuation) {
        Object objK = y.k(yVar, t11, null, new a(yVar, f11, null), continuation, 2, null);
        return objK == q30.b.f() ? objK : l30.j0.f45804a;
    }

    public static final <T> o4.m e(o4.m mVar, y<T> yVar, EnumC2622y1 enumC2622y1, z30.p<? super l6.s, ? super l6.c, ? extends l30.s<? extends w0<T>, ? extends T>> pVar) {
        return mVar.x(new y0(yVar, pVar, enumC2622y1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> MapDraggableAnchors<T> f() {
        return new MapDraggableAnchors<>(kotlin.collections.r0.i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <I> java.lang.Object g(z30.a<? extends I> r4, z30.p<? super I, ? super kotlin.coroutines.Continuation<? super l30.j0>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<? super l30.j0> r6) {
        /*
            boolean r0 = r6 instanceof w3.t.b
            if (r0 == 0) goto L13
            r0 = r6
            w3.t$b r0 = (w3.t.b) r0
            int r1 = r0.f82775b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f82775b = r1
            goto L18
        L13:
            w3.t$b r0 = new w3.t$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f82774a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f82775b
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            l30.v.b(r6)     // Catch: androidx.compose.material3.internal.AnchoredDragFinishedSignal -> L43
            goto L43
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            l30.v.b(r6)
            w3.t$c r6 = new w3.t$c     // Catch: androidx.compose.material3.internal.AnchoredDragFinishedSignal -> L43
            r2 = 0
            r6.<init>(r4, r5, r2)     // Catch: androidx.compose.material3.internal.AnchoredDragFinishedSignal -> L43
            r0.f82775b = r3     // Catch: androidx.compose.material3.internal.AnchoredDragFinishedSignal -> L43
            java.lang.Object r4 = f70.p0.f(r6, r0)     // Catch: androidx.compose.material3.internal.AnchoredDragFinishedSignal -> L43
            if (r4 != r1) goto L43
            return r1
        L43:
            l30.j0 r4 = l30.j0.f45804a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: w3.t.g(z30.a, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
