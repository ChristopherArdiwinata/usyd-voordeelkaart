package kotlin;

import androidx.compose.material.AnchoredDragFinishedSignal;
import com.adyen.threeds2.R;
import f70.b2;
import f70.k;
import f70.o0;
import f70.p0;
import i2.a2;
import i70.g;
import i70.h;
import kotlin.C2535e1;
import kotlin.C2635b;
import kotlin.C3837g5;
import kotlin.EnumC2622y1;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.k0;
import kotlin.jvm.internal.n0;
import l30.j0;
import l30.v;
import q30.b;
import z30.l;
import z30.p;
import z30.q;
import z30.r;

/* JADX INFO: renamed from: p3.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnchoredDraggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0018\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001aY\u0010\u0014\u001a\u00020\t\"\u0004\b\u0000\u0010\u0001*\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a2\u0010\u0019\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0016\u001a\u00028\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0081@¢\u0006\u0004\b\u0019\u0010\u001a\u001aH\u0010!\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\"\u0010 \u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u001eH\u0082@¢\u0006\u0004\b!\u0010\"\u001a\u001b\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#\"\u0004\b\u0000\u0010\u0001H\u0002¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"", "T", "Lkotlin/Function1;", "Lp3/u0;", "Ll30/j0;", "builder", "Lp3/t0;", "a", "(Lz30/l;)Lp3/t0;", "Lo4/m;", "Lp3/h;", "state", "Lp2/y1;", "orientation", "", "enabled", "reverseDirection", "Lr2/m;", "interactionSource", "startDragImmediately", "d", "(Lo4/m;Lp3/h;Lp2/y1;ZZLr2/m;Z)Lo4/m;", "targetValue", "", "velocity", "f", "(Lp3/h;Ljava/lang/Object;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I", "Lkotlin/Function0;", "inputs", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "i", "(Lz30/a;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp3/s2;", "h", "()Lp3/s2;", "material"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2635b {

    /* JADX INFO: renamed from: p3.b$a */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @f(c = "androidx.compose.material.AnchoredDraggableKt$anchoredDraggable$1", f = "AnchoredDraggable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf70/o0;", "", "velocity", "Ll30/j0;", "<anonymous>", "(Lf70/o0;F)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements q<o0, Float, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f60159b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ float f60160c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C2677h<T> f60161d;

        /* JADX INFO: renamed from: p3.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @f(c = "androidx.compose.material.AnchoredDraggableKt$anchoredDraggable$1$1", f = "AnchoredDraggable.kt", l = {180}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0927a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60162a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2677h<T> f60163b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ float f60164c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0927a(C2677h<T> c2677h, float f11, Continuation<? super C0927a> continuation) {
                super(2, continuation);
                this.f60163b = c2677h;
                this.f60164c = f11;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C0927a(this.f60163b, this.f60164c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C0927a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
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
                Object objF = b.f();
                int i11 = this.f60162a;
                if (i11 == 0) {
                    v.b(obj);
                    C2677h<T> c2677h = this.f60163b;
                    float f11 = this.f60164c;
                    this.f60162a = 1;
                    if (c2677h.H(f11, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C2677h<T> c2677h, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f60161d = c2677h;
        }

        public final Object c(o0 o0Var, float f11, Continuation<? super j0> continuation) {
            a aVar = new a(this.f60161d, continuation);
            aVar.f60159b = o0Var;
            aVar.f60160c = f11;
            return aVar.invokeSuspend(j0.f45804a);
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ Object invoke(o0 o0Var, Float f11, Continuation<? super j0> continuation) {
            return c(o0Var, f11.floatValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.f60158a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            k.d((o0) this.f60159b, null, null, new C0927a(this.f60161d, this.f60160c, null), 3, null);
            return j0.f45804a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: p3.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @f(c = "androidx.compose.material.AnchoredDraggableKt$animateTo$2", f = "AnchoredDraggable.kt", l = {691}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n"}, d2 = {"T", "Lp3/a;", "Lp3/t0;", "anchors", "latestTarget", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    static final class C0928b<T> extends m implements r<InterfaceC2628a, InterfaceC2760t0<T>, T, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f60166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f60167c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f60168d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C2677h<T> f60169e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f60170f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0928b(C2677h<T> c2677h, float f11, Continuation<? super C0928b> continuation) {
            super(4, continuation);
            this.f60169e = c2677h;
            this.f60170f = f11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 m(InterfaceC2628a interfaceC2628a, k0 k0Var, float f11, float f12) {
            interfaceC2628a.a(f11, f12);
            k0Var.f45119a = f11;
            return j0.f45804a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.f60165a;
            if (i11 == 0) {
                v.b(obj);
                final InterfaceC2628a interfaceC2628a = (InterfaceC2628a) this.f60166b;
                float fC = ((InterfaceC2760t0) this.f60167c).c(this.f60168d);
                if (!Float.isNaN(fC)) {
                    final k0 k0Var = new k0();
                    float fW = Float.isNaN(this.f60169e.w()) ? 0.0f : this.f60169e.w();
                    k0Var.f45119a = fW;
                    float f11 = this.f60170f;
                    i2.k<Float> kVarP = this.f60169e.p();
                    p pVar = new p() { // from class: p3.c
                        @Override // z30.p
                        public final Object invoke(Object obj2, Object obj3) {
                            return C2635b.C0928b.m(interfaceC2628a, k0Var, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                        }
                    };
                    this.f60166b = null;
                    this.f60167c = null;
                    this.f60165a = 1;
                    if (a2.j(fW, fC, f11, kVarP, pVar, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }

        @Override // z30.r
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object f(InterfaceC2628a interfaceC2628a, InterfaceC2760t0<T> interfaceC2760t0, T t11, Continuation<? super j0> continuation) {
            C0928b c0928b = new C0928b(this.f60169e, this.f60170f, continuation);
            c0928b.f60166b = interfaceC2628a;
            c0928b.f60167c = interfaceC2760t0;
            c0928b.f60168d = t11;
            return c0928b.invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: p3.b$c */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @f(c = "androidx.compose.material.AnchoredDraggableKt", f = "AnchoredDraggable.kt", l = {716}, m = "restartable", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c<I> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f60171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f60172b;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f60171a = obj;
            this.f60172b |= Integer.MIN_VALUE;
            return C2635b.i(null, null, this);
        }
    }

    /* JADX INFO: renamed from: p3.b$d */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @f(c = "androidx.compose.material.AnchoredDraggableKt$restartable$2", f = "AnchoredDraggable.kt", l = {718}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f60174b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<I> f60175c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p<I, Continuation<? super j0>, Object> f60176d;

        /* JADX INFO: renamed from: p3.b$d$a */
        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a<T> implements h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n0<b2> f60177a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ o0 f60178b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ p<I, Continuation<? super j0>, Object> f60179c;

            /* JADX INFO: renamed from: p3.b$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AnchoredDraggable.kt */
            @f(c = "androidx.compose.material.AnchoredDraggableKt$restartable$2$1$2", f = "AnchoredDraggable.kt", l = {725}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class C0929a extends m implements p<o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f60180a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ p<I, Continuation<? super j0>, Object> f60181b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ I f60182c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ o0 f60183d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0929a(p<? super I, ? super Continuation<? super j0>, ? extends Object> pVar, I i11, o0 o0Var, Continuation<? super C0929a> continuation) {
                    super(2, continuation);
                    this.f60181b = pVar;
                    this.f60182c = i11;
                    this.f60183d = o0Var;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new C0929a(this.f60181b, this.f60182c, this.f60183d, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                    return ((C0929a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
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
                    Object objF = b.f();
                    int i11 = this.f60180a;
                    if (i11 == 0) {
                        v.b(obj);
                        p<I, Continuation<? super j0>, Object> pVar = this.f60181b;
                        I i12 = this.f60182c;
                        this.f60180a = 1;
                        if (pVar.invoke(i12, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        v.b(obj);
                    }
                    p0.d(this.f60183d, new AnchoredDragFinishedSignal());
                    return j0.f45804a;
                }
            }

            /* JADX INFO: renamed from: p3.b$d$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AnchoredDraggable.kt */
            @f(c = "androidx.compose.material.AnchoredDraggableKt$restartable$2$1", f = "AnchoredDraggable.kt", l = {721}, m = "emit", v = 1)
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C0930b extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f60184a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f60185b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                /* synthetic */ Object f60186c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ a<T> f60187d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                int f60188e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0930b(a<? super T> aVar, Continuation<? super C0930b> continuation) {
                    super(continuation);
                    this.f60187d = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f60186c = obj;
                    this.f60188e |= Integer.MIN_VALUE;
                    return this.f60187d.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(n0<b2> n0Var, o0 o0Var, p<? super I, ? super Continuation<? super j0>, ? extends Object> pVar) {
                this.f60177a = n0Var;
                this.f60178b = o0Var;
                this.f60179c = pVar;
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
                    boolean r0 = r8 instanceof kotlin.C2635b.d.a.C0930b
                    if (r0 == 0) goto L13
                    r0 = r8
                    p3.b$d$a$b r0 = (kotlin.C2635b.d.a.C0930b) r0
                    int r1 = r0.f60188e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f60188e = r1
                    goto L18
                L13:
                    p3.b$d$a$b r0 = new p3.b$d$a$b
                    r0.<init>(r6, r8)
                L18:
                    java.lang.Object r8 = r0.f60186c
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f60188e
                    r3 = 1
                    if (r2 == 0) goto L37
                    if (r2 != r3) goto L2f
                    java.lang.Object r7 = r0.f60185b
                    f70.b2 r7 = (f70.b2) r7
                    java.lang.Object r7 = r0.f60184a
                    l30.v.b(r8)
                    goto L57
                L2f:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L37:
                    l30.v.b(r8)
                    kotlin.jvm.internal.n0<f70.b2> r8 = r6.f60177a
                    T r8 = r8.f45123a
                    f70.b2 r8 = (f70.b2) r8
                    if (r8 == 0) goto L57
                    androidx.compose.material.AnchoredDragFinishedSignal r2 = new androidx.compose.material.AnchoredDragFinishedSignal
                    r2.<init>()
                    r8.k(r2)
                    r0.f60184a = r7
                    r0.f60185b = r8
                    r0.f60188e = r3
                    java.lang.Object r8 = r8.X0(r0)
                    if (r8 != r1) goto L57
                    return r1
                L57:
                    kotlin.jvm.internal.n0<f70.b2> r8 = r6.f60177a
                    f70.o0 r0 = r6.f60178b
                    f70.q0 r2 = f70.q0.UNDISPATCHED
                    p3.b$d$a$a r3 = new p3.b$d$a$a
                    z30.p<I, kotlin.coroutines.Continuation<? super l30.j0>, java.lang.Object> r1 = r6.f60179c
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
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C2635b.d.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(z30.a<? extends I> aVar, p<? super I, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f60175c = aVar;
            this.f60176d = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f60175c, this.f60176d, continuation);
            dVar.f60174b = obj;
            return dVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.f60173a;
            if (i11 == 0) {
                v.b(obj);
                o0 o0Var = (o0) this.f60174b;
                n0 n0Var = new n0();
                g gVarQ = C3837g5.q(this.f60175c);
                a aVar = new a(n0Var, o0Var, this.f60176d);
                this.f60173a = 1;
                if (gVarQ.collect(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    public static final <T> InterfaceC2760t0<T> a(l<? super C2766u0<T>, j0> lVar) {
        C2766u0 c2766u0 = new C2766u0();
        lVar.invoke(c2766u0);
        return new MapDraggableAnchors(c2766u0.b());
    }

    public static final <T> o4.m d(o4.m mVar, C2677h<T> c2677h, EnumC2622y1 enumC2622y1, boolean z11, boolean z12, r2.m mVar2, boolean z13) {
        return C2535e1.g(mVar, c2677h.getDraggableState(), enumC2622y1, z11, mVar2, z13, null, new a(c2677h, null), z12, 32, null);
    }

    public static /* synthetic */ o4.m e(o4.m mVar, C2677h c2677h, EnumC2622y1 enumC2622y1, boolean z11, boolean z12, r2.m mVar2, boolean z13, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        boolean z14 = z11;
        if ((i11 & 8) != 0) {
            z12 = false;
        }
        boolean z15 = z12;
        if ((i11 & 16) != 0) {
            mVar2 = null;
        }
        r2.m mVar3 = mVar2;
        if ((i11 & 32) != 0) {
            z13 = c2677h.y();
        }
        return d(mVar, c2677h, enumC2622y1, z14, z15, mVar3, z13);
    }

    public static final <T> Object f(C2677h<T> c2677h, T t11, float f11, Continuation<? super j0> continuation) {
        Object objK = C2677h.k(c2677h, t11, null, new C0928b(c2677h, f11, null), continuation, 2, null);
        return objK == b.f() ? objK : j0.f45804a;
    }

    public static /* synthetic */ Object g(C2677h c2677h, Object obj, float f11, Continuation continuation, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            f11 = c2677h.v();
        }
        return f(c2677h, obj, f11, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> MapDraggableAnchors<T> h() {
        return new MapDraggableAnchors<>(r0.i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <I> java.lang.Object i(z30.a<? extends I> r4, z30.p<? super I, ? super kotlin.coroutines.Continuation<? super l30.j0>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<? super l30.j0> r6) {
        /*
            boolean r0 = r6 instanceof kotlin.C2635b.c
            if (r0 == 0) goto L13
            r0 = r6
            p3.b$c r0 = (kotlin.C2635b.c) r0
            int r1 = r0.f60172b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60172b = r1
            goto L18
        L13:
            p3.b$c r0 = new p3.b$c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f60171a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f60172b
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            l30.v.b(r6)     // Catch: androidx.compose.material.AnchoredDragFinishedSignal -> L43
            goto L43
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            l30.v.b(r6)
            p3.b$d r6 = new p3.b$d     // Catch: androidx.compose.material.AnchoredDragFinishedSignal -> L43
            r2 = 0
            r6.<init>(r4, r5, r2)     // Catch: androidx.compose.material.AnchoredDragFinishedSignal -> L43
            r0.f60172b = r3     // Catch: androidx.compose.material.AnchoredDragFinishedSignal -> L43
            java.lang.Object r4 = f70.p0.f(r6, r0)     // Catch: androidx.compose.material.AnchoredDragFinishedSignal -> L43
            if (r4 != r1) goto L43
            return r1
        L43:
            l30.j0 r4 = l30.j0.f45804a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2635b.i(z30.a, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
