package kotlin;

import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import f70.o0;
import g5.g;
import kotlin.AbstractC2559j0;
import kotlin.C2572m;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.k0;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l6.a0;
import l6.e;
import l6.u;
import l6.z;
import n2.h2;
import n5.k;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: p2.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnchoredDraggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BW\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010!\u001a\u00020 *\u00020\u0019H\u0002¢\u0006\u0004\b!\u0010\u001fJ\u0013\u0010\"\u001a\u00020\u0019*\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0013\u0010$\u001a\u00020\u0019*\u00020\u001dH\u0002¢\u0006\u0004\b$\u0010#J\u0013\u0010%\u001a\u00020 *\u00020 H\u0002¢\u0006\u0004\b%\u0010&J\u0013\u0010'\u001a\u00020\u001d*\u00020\u001dH\u0002¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b(\u0010\u0015J\u000f\u0010)\u001a\u00020\u0013H\u0016¢\u0006\u0004\b)\u0010\u0015J@\u00100\u001a\u00020\u00132.\u0010/\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00130+\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130-\u0012\u0006\u0012\u0004\u0018\u00010.0*H\u0096@¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00132\u0006\u00102\u001a\u00020\u001dH\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u00132\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0007H\u0016¢\u0006\u0004\b9\u0010:J]\u0010;\u001a\u00020\u00132\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b;\u0010\u0012R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010AR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\"\u0010K\u001a\u00020\u000f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bG\u0010F\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010\u0018R\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010:¨\u0006R"}, d2 = {"Lp2/m;", "T", "Lp2/s0;", "Lp2/q;", "state", "Lp2/y1;", "orientation", "", "enabled", "reverseDirection", "Lr2/m;", "interactionSource", "Ln2/h2;", "overscrollEffect", "startDragImmediately", "Lp2/i1;", "flingBehavior", "<init>", "(Lp2/q;Lp2/y1;ZLjava/lang/Boolean;Lr2/m;Ln2/h2;Ljava/lang/Boolean;Lp2/i1;)V", "Ll30/j0;", "v4", "()V", "newFlingBehavior", "w4", "(Lp2/i1;)V", "", "velocity", "k4", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lu4/e;", "s4", "(F)J", "Ll6/z;", "t4", "q4", "(J)F", "r4", "n4", "(J)J", "o4", "I2", i.f21753n, "Lkotlin/Function2;", "Lkotlin/Function1;", "Lp2/j0$b;", "Lkotlin/coroutines/Continuation;", "", "forEachDelta", "p3", "(Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startedPosition", "F3", "(J)V", "Lp2/j0$d;", "event", "G3", "(Lp2/j0$d;)V", "X3", "()Z", "u4", "y1", "Lp2/q;", "W1", "Lp2/y1;", "X1", "Ljava/lang/Boolean;", "Y1", "Ln2/h2;", "Z1", "a2", "Lp2/i1;", "b2", "l4", "()Lp2/i1;", "p4", "resolvedFlingBehavior", "Ll6/e;", "c2", "Ll6/e;", "density", "m4", "isReverseDirection", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2572m<T> extends AbstractC2597s0 {

    /* JADX INFO: renamed from: W1, reason: from kotlin metadata */
    private EnumC2622y1 orientation;

    /* JADX INFO: renamed from: X1, reason: from kotlin metadata */
    private Boolean reverseDirection;

    /* JADX INFO: renamed from: Y1, reason: from kotlin metadata */
    private h2 overscrollEffect;

    /* JADX INFO: renamed from: Z1, reason: from kotlin metadata */
    private Boolean startDragImmediately;

    /* JADX INFO: renamed from: a2, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2555i1 flingBehavior;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    public InterfaceC2555i1 resolvedFlingBehavior;

    /* JADX INFO: renamed from: c2, reason: collision with root package name and from kotlin metadata */
    private e density;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private C2588q<T> state;

    /* JADX INFO: renamed from: p2.m$a */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @f(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$drag$2", f = "AnchoredDraggable.kt", l = {410}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lp2/a;", "Lp2/z0;", "it", "Ll30/j0;", "<anonymous>", "(Lp2/a;Lp2/z0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements q<InterfaceC2513a, InterfaceC2625z0<T>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f59771b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p<l<? super AbstractC2559j0.b, j0>, Continuation<? super j0>, Object> f59772c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C2572m<T> f59773d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(p<? super l<? super AbstractC2559j0.b, j0>, ? super Continuation<? super j0>, ? extends Object> pVar, C2572m<T> c2572m, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f59772c = pVar;
            this.f59773d = c2572m;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 n(final C2572m c2572m, final InterfaceC2513a interfaceC2513a, AbstractC2559j0.b bVar) {
            float fR4 = c2572m.r4(c2572m.o4(bVar.getDelta()));
            if (c2572m.overscrollEffect == null) {
                InterfaceC2513a.b(interfaceC2513a, c2572m.state.C(fR4), 0.0f, 2, null);
            } else {
                h2 h2Var = c2572m.overscrollEffect;
                s.f(h2Var);
                u4.e.d(h2Var.f(c2572m.s4(fR4), g.INSTANCE.b(), new l() { // from class: p2.l
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2572m.a.o(c2572m, interfaceC2513a, (u4.e) obj);
                    }
                }));
            }
            return j0.f45804a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final u4.e o(C2572m c2572m, InterfaceC2513a interfaceC2513a, u4.e eVar) {
            float fC = c2572m.state.C(c2572m.r4(eVar.getPackedValue()));
            long jS4 = c2572m.s4(fC - c2572m.state.E());
            InterfaceC2513a.b(interfaceC2513a, fC, 0.0f, 2, null);
            return u4.e.d(jS4);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f59770a;
            if (i11 == 0) {
                v.b(obj);
                final InterfaceC2513a interfaceC2513a = (InterfaceC2513a) this.f59771b;
                p<l<? super AbstractC2559j0.b, j0>, Continuation<? super j0>, Object> pVar = this.f59772c;
                final C2572m<T> c2572m = this.f59773d;
                l<? super AbstractC2559j0.b, j0> lVar = new l() { // from class: p2.k
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return C2572m.a.n(c2572m, interfaceC2513a, (AbstractC2559j0.b) obj2);
                    }
                };
                this.f59770a = 1;
                if (pVar.invoke(lVar, this) == objF) {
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

        @Override // z30.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2513a interfaceC2513a, InterfaceC2625z0<T> interfaceC2625z0, Continuation<? super j0> continuation) {
            a aVar = new a(this.f59772c, this.f59773d, continuation);
            aVar.f59771b = interfaceC2513a;
            return aVar.invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: p2.m$b */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @f(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode", f = "AnchoredDraggable.kt", l = {457, 460}, m = "fling", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f59775b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2572m<T> f59776c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f59777d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(C2572m<T> c2572m, Continuation<? super b> continuation) {
            super(continuation);
            this.f59776c = c2572m;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59775b = obj;
            this.f59777d |= Integer.MIN_VALUE;
            return this.f59776c.k4(0.0f, this);
        }
    }

    /* JADX INFO: renamed from: p2.m$c */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @f(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$fling$2", f = "AnchoredDraggable.kt", l = {471}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lp2/a;", "Lp2/z0;", "it", "Ll30/j0;", "<anonymous>", "(Lp2/a;Lp2/z0;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends m implements q<InterfaceC2513a, InterfaceC2625z0<T>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f59779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2572m<T> f59780c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ k0 f59781d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f59782e;

        /* JADX INFO: renamed from: p2.m$c$a */
        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"p2/m$c$a", "Lp2/f2;", "", "pixels", "d", "(F)F", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements InterfaceC2541f2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2572m<T> f59783a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ InterfaceC2513a f59784b;

            a(C2572m<T> c2572m, InterfaceC2513a interfaceC2513a) {
                this.f59783a = c2572m;
                this.f59784b = interfaceC2513a;
            }

            @Override // kotlin.InterfaceC2541f2
            public float d(float pixels) {
                float fC = ((C2572m) this.f59783a).state.C(pixels);
                float fU = fC - ((C2572m) this.f59783a).state.u();
                InterfaceC2513a.b(this.f59784b, fC, 0.0f, 2, null);
                return fU;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(C2572m<T> c2572m, k0 k0Var, float f11, Continuation<? super c> continuation) {
            super(3, continuation);
            this.f59780c = c2572m;
            this.f59781d = k0Var;
            this.f59782e = f11;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2513a interfaceC2513a, InterfaceC2625z0<T> interfaceC2625z0, Continuation<? super j0> continuation) {
            c cVar = new c(this.f59780c, this.f59781d, this.f59782e, continuation);
            cVar.f59779b = interfaceC2513a;
            return cVar.invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            k0 k0Var;
            Object objF = q30.b.f();
            int i11 = this.f59778a;
            if (i11 == 0) {
                v.b(obj);
                a aVar = new a(this.f59780c, (InterfaceC2513a) this.f59779b);
                InterfaceC2555i1 interfaceC2555i1L4 = this.f59780c.l4();
                k0 k0Var2 = this.f59781d;
                float f11 = this.f59782e;
                this.f59779b = k0Var2;
                this.f59778a = 1;
                obj = interfaceC2555i1L4.a(aVar, f11, this);
                if (obj == objF) {
                    return objF;
                }
                k0Var = k0Var2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                k0Var = (k0) this.f59779b;
                v.b(obj);
            }
            k0Var.f45119a = ((Number) obj).floatValue();
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: p2.m$d */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @f(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1", f = "AnchoredDraggable.kt", l = {436, 438}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2572m<T> f59786b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractC2559j0.d f59787c;

        /* JADX INFO: renamed from: p2.m$d$a */
        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @f(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1$1", f = "AnchoredDraggable.kt", l = {440}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll6/z;", "availableVelocity", "<anonymous>", "(Ll6/z;)Ll6/z;"}, k = 3, mv = {2, 0, 0})
        static final class a extends m implements p<z, Continuation<? super z>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f59788a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ long f59789b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ C2572m<T> f59790c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C2572m<T> c2572m, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f59790c = c2572m;
            }

            public final Object c(long j11, Continuation<? super z> continuation) {
                return ((a) create(z.b(j11), continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f59790c, continuation);
                aVar.f59789b = ((z) obj).getPackedValue();
                return aVar;
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ Object invoke(z zVar, Continuation<? super z> continuation) {
                return c(zVar.getPackedValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                long jT4;
                Object objF = q30.b.f();
                int i11 = this.f59788a;
                if (i11 == 0) {
                    v.b(obj);
                    long j11 = this.f59789b;
                    C2572m<T> c2572m = this.f59790c;
                    float fQ4 = c2572m.q4(j11);
                    this.f59789b = j11;
                    this.f59788a = 1;
                    obj = c2572m.k4(fQ4, this);
                    if (obj == objF) {
                        return objF;
                    }
                    jT4 = j11;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    jT4 = this.f59789b;
                    v.b(obj);
                }
                float fFloatValue = ((Number) obj).floatValue();
                float fE = ((C2572m) this.f59790c).state.E();
                float fE2 = ((C2572m) this.f59790c).state.o().e();
                if (fE >= ((C2572m) this.f59790c).state.o().f() || fE <= fE2) {
                    jT4 = this.f59790c.t4(fFloatValue);
                }
                return z.b(jT4);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(C2572m<T> c2572m, AbstractC2559j0.d dVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f59786b = c2572m;
            this.f59787c = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f59786b, this.f59787c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
        
            if (r1.k4(r8, r7) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
        
            if (r1.h(r3, r8, r7) == r0) goto L17;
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
                int r1 = r7.f59785a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r8)
                goto L64
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1a:
                l30.v.b(r8)
                goto L66
            L1e:
                l30.v.b(r8)
                p2.m<T> r8 = r7.f59786b
                p2.j0$d r1 = r7.f59787c
                long r4 = r1.getVelocity()
                long r4 = kotlin.C2572m.e4(r8, r4)
                float r8 = kotlin.C2572m.g4(r8, r4)
                p2.m<T> r1 = r7.f59786b
                n2.h2 r1 = kotlin.C2572m.c4(r1)
                if (r1 != 0) goto L44
                p2.m<T> r1 = r7.f59786b
                r7.f59785a = r3
                java.lang.Object r8 = kotlin.C2572m.b4(r1, r8, r7)
                if (r8 != r0) goto L66
                goto L63
            L44:
                p2.m<T> r1 = r7.f59786b
                n2.h2 r1 = kotlin.C2572m.c4(r1)
                kotlin.jvm.internal.s.f(r1)
                p2.m<T> r3 = r7.f59786b
                long r3 = kotlin.C2572m.j4(r3, r8)
                p2.m$d$a r8 = new p2.m$d$a
                p2.m<T> r5 = r7.f59786b
                r6 = 0
                r8.<init>(r5, r6)
                r7.f59785a = r2
                java.lang.Object r8 = r1.h(r3, r8, r7)
                if (r8 != r0) goto L64
            L63:
                return r0
            L64:
                l30.j0 r8 = l30.j0.f45804a
            L66:
                l30.j0 r8 = l30.j0.f45804a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2572m.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public C2572m(C2588q<T> c2588q, EnumC2622y1 enumC2622y1, boolean z11, Boolean bool, r2.m mVar, h2 h2Var, Boolean bool2, InterfaceC2555i1 interfaceC2555i1) {
        super(C2553i.f59630a, z11, mVar, enumC2622y1);
        this.state = c2588q;
        this.orientation = enumC2622y1;
        this.reverseDirection = bool;
        this.overscrollEffect = h2Var;
        this.startDragImmediately = bool2;
        this.flingBehavior = interfaceC2555i1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k4(float r8, kotlin.coroutines.Continuation<? super java.lang.Float> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof kotlin.C2572m.b
            if (r0 == 0) goto L14
            r0 = r9
            p2.m$b r0 = (kotlin.C2572m.b) r0
            int r1 = r0.f59777d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f59777d = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            p2.m$b r0 = new p2.m$b
            r0.<init>(r7, r9)
            goto L12
        L1a:
            java.lang.Object r9 = r4.f59775b
            java.lang.Object r0 = q30.b.f()
            int r1 = r4.f59777d
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3e
            if (r1 == r3) goto L3a
            if (r1 != r2) goto L32
            java.lang.Object r8 = r4.f59774a
            kotlin.jvm.internal.k0 r8 = (kotlin.jvm.internal.k0) r8
            l30.v.b(r9)
            goto L73
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3a:
            l30.v.b(r9)
            return r9
        L3e:
            l30.v.b(r9)
            p2.q<T> r9 = r7.state
            boolean r9 = r9.z()
            if (r9 == 0) goto L55
            p2.q<T> r9 = r7.state
            r4.f59777d = r3
            java.lang.Object r8 = r9.P(r8, r4)
            if (r8 != r0) goto L54
            goto L71
        L54:
            return r8
        L55:
            kotlin.jvm.internal.k0 r9 = new kotlin.jvm.internal.k0
            r9.<init>()
            r9.f45119a = r8
            p2.q<T> r1 = r7.state
            p2.m$c r3 = new p2.m$c
            r5 = 0
            r3.<init>(r7, r9, r8, r5)
            r4.f59774a = r9
            r4.f59777d = r2
            r2 = 0
            r5 = 1
            r6 = 0
            java.lang.Object r8 = kotlin.C2588q.m(r1, r2, r3, r4, r5, r6)
            if (r8 != r0) goto L72
        L71:
            return r0
        L72:
            r8 = r9
        L73:
            float r8 = r8.f45119a
            java.lang.Float r8 = kotlin.coroutines.jvm.internal.b.c(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2572m.k4(float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final boolean m4() {
        Boolean bool = this.reverseDirection;
        if (bool == null) {
            return k.p(this) == u.Rtl && this.orientation == EnumC2622y1.Horizontal;
        }
        s.f(bool);
        return bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long n4(long j11) {
        return z.m(j11, m4() ? -1.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long o4(long j11) {
        return u4.e.r(j11, m4() ? -1.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float q4(long j11) {
        return this.orientation == EnumC2622y1.Vertical ? z.i(j11) : z.h(j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float r4(long j11) {
        return Float.intBitsToFloat((int) (this.orientation == EnumC2622y1.Vertical ? j11 & 4294967295L : j11 >> 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long s4(float f11) {
        EnumC2622y1 enumC2622y1 = this.orientation;
        float f12 = enumC2622y1 == EnumC2622y1.Horizontal ? f11 : 0.0f;
        if (enumC2622y1 != EnumC2622y1.Vertical) {
            f11 = 0.0f;
        }
        return u4.e.e((((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long t4(float f11) {
        EnumC2622y1 enumC2622y1 = this.orientation;
        float f12 = enumC2622y1 == EnumC2622y1.Horizontal ? f11 : 0.0f;
        if (enumC2622y1 != EnumC2622y1.Vertical) {
            f11 = 0.0f;
        }
        return a0.a(f12, f11);
    }

    private final void v4() {
        e eVarM = k.m(this);
        e eVar = this.density;
        if (eVar == null || !s.e(eVar, eVarM)) {
            this.density = eVarM;
            w4(this.flingBehavior);
        }
    }

    private final void w4(InterfaceC2555i1 newFlingBehavior) {
        if (newFlingBehavior == null) {
            C2523c c2523c = C2523c.f59503a;
            i2.k<Float> kVarF = c2523c.f();
            l<Float, Float> lVarE = c2523c.e();
            e eVarM = k.m(this);
            this.density = eVarM;
            newFlingBehavior = C2553i.s(this.state, eVarM, lVarE, kVarF);
        }
        p4(newFlingBehavior);
    }

    @Override // kotlin.AbstractC2597s0
    public void G3(AbstractC2559j0.d event) {
        if (getIsAttached()) {
            f70.k.d(y2(), null, null, new d(this, event, null), 3, null);
        }
    }

    @Override // n5.j, n5.w1
    public void H() {
        E1();
        if (getIsAttached()) {
            v4();
        }
    }

    @Override // o4.m.c
    public void I2() {
        w4(this.flingBehavior);
    }

    @Override // kotlin.AbstractC2597s0
    /* JADX INFO: renamed from: X3 */
    public boolean getStartDragImmediately() {
        Boolean bool = this.startDragImmediately;
        return bool != null ? bool.booleanValue() : this.state.B();
    }

    public final InterfaceC2555i1 l4() {
        InterfaceC2555i1 interfaceC2555i1 = this.resolvedFlingBehavior;
        if (interfaceC2555i1 != null) {
            return interfaceC2555i1;
        }
        s.y("resolvedFlingBehavior");
        return null;
    }

    @Override // kotlin.AbstractC2597s0
    public Object p3(p<? super l<? super AbstractC2559j0.b, j0>, ? super Continuation<? super j0>, ? extends Object> pVar, Continuation<? super j0> continuation) {
        Object objM = C2588q.m(this.state, null, new a(pVar, this, null), continuation, 1, null);
        return objM == q30.b.f() ? objM : j0.f45804a;
    }

    public final void p4(InterfaceC2555i1 interfaceC2555i1) {
        this.resolvedFlingBehavior = interfaceC2555i1;
    }

    public final void u4(C2588q<T> state, EnumC2622y1 orientation, boolean enabled, Boolean reverseDirection, r2.m interactionSource, h2 overscrollEffect, Boolean startDragImmediately, InterfaceC2555i1 flingBehavior) {
        boolean z11;
        boolean z12;
        this.flingBehavior = flingBehavior;
        if (s.e(this.state, state)) {
            z11 = false;
        } else {
            this.state = state;
            w4(flingBehavior);
            z11 = true;
        }
        if (this.orientation != orientation) {
            this.orientation = orientation;
            z11 = true;
        }
        if (s.e(this.reverseDirection, reverseDirection)) {
            z12 = z11;
        } else {
            this.reverseDirection = reverseDirection;
            z12 = true;
        }
        this.startDragImmediately = startDragImmediately;
        this.overscrollEffect = overscrollEffect;
        AbstractC2597s0.a4(this, null, enabled, interactionSource, orientation, z12, 1, null);
    }

    @Override // kotlin.AbstractC2597s0
    public void F3(long startedPosition) {
    }
}
