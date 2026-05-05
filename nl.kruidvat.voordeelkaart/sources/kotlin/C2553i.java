package kotlin;

import androidx.compose.foundation.gestures.AnchoredDragFinishedSignal;
import com.adyen.threeds2.R;
import f70.b2;
import f70.o0;
import f70.p0;
import h5.m0;
import i2.a0;
import i2.a2;
import i2.c0;
import i2.j;
import i2.j0;
import i2.k;
import i70.h;
import kotlin.C3837g5;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.k0;
import kotlin.jvm.internal.n0;
import l30.v;
import l6.i;
import n2.h2;
import q2.n;
import z30.l;
import z30.p;
import z30.r;

/* JADX INFO: renamed from: p2.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnchoredDraggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a[\u0010\u000e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a7\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015\"\b\b\u0000\u0010\u0000*\u00020\u00102\u0018\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0004\b\u0016\u0010\u0017\u001aw\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0018\u001a\u00028\u00002\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00112\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u001f2\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0011H\u0007¢\u0006\u0004\b\"\u0010#\u001a(\u0010%\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010$\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b%\u0010&\u001aT\u0010,\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010'\u001a\u00020\u00192\u0006\u0010)\u001a\u00020(2\f\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\u00152\u0006\u0010+\u001a\u00028\u00002\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u001dH\u0082@¢\u0006\u0004\b,\u0010-\u001aP\u0010.\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010$\u001a\u00028\u00002\u0006\u0010'\u001a\u00020\u00192\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u001d2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u001fH\u0086@¢\u0006\u0004\b.\u0010/\u001aQ\u00101\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00152\u0006\u00100\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00112\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u001bH\u0002¢\u0006\u0004\b1\u00102\u001a\u001b\u00104\u001a\u00020\u0019*\u00020\u00192\u0006\u00103\u001a\u00020\u0019H\u0002¢\u0006\u0004\b4\u00105\u001aH\u0010;\u001a\u00020\u0013\"\u0004\b\u0000\u001062\f\u00107\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b2\"\u0010:\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001309\u0012\u0006\u0012\u0004\u0018\u00010\u001008H\u0082@¢\u0006\u0004\b;\u0010<\u001a\u001b\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000=\"\u0004\b\u0000\u0010\u0000H\u0002¢\u0006\u0004\b>\u0010?\u001aM\u0010C\u001a\u00020B\"\u0004\b\u0000\u0010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010A\u001a\u00020@2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00112\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u001dH\u0000¢\u0006\u0004\bC\u0010D\u001aE\u0010F\u001a\u00020E\"\u0004\b\u0000\u0010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00112\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u001bH\u0002¢\u0006\u0004\bF\u0010G\" \u0010K\u001a\u000e\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J\" \u0010N\u001a\u000e\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020\u00190\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010J\"\u001a\u0010T\u001a\u00020O8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00190\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006X"}, d2 = {"T", "Lo4/m;", "Lp2/q;", "state", "Lp2/y1;", "orientation", "", "enabled", "Lr2/m;", "interactionSource", "Ln2/h2;", "overscrollEffect", "Lp2/i1;", "flingBehavior", "q", "(Lo4/m;Lp2/q;Lp2/y1;ZLr2/m;Ln2/h2;Lp2/i1;)Lo4/m;", "", "Lkotlin/Function1;", "Lp2/a1;", "Ll30/j0;", "builder", "Lp2/z0;", "h", "(Lz30/l;)Lp2/z0;", "initialValue", "", "positionalThreshold", "Lkotlin/Function0;", "velocityThreshold", "Li2/k;", "snapAnimationSpec", "Li2/a0;", "decayAnimationSpec", "confirmValueChange", "g", "(Ljava/lang/Object;Lz30/l;Lz30/a;Li2/k;Li2/a0;Lz30/l;)Lp2/q;", "targetValue", "C", "(Lp2/q;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "velocity", "Lp2/a;", "anchoredDragScope", "anchors", "latestTarget", "u", "(Lp2/q;FLp2/a;Lp2/z0;Ljava/lang/Object;Li2/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "w", "(Lp2/q;Ljava/lang/Object;FLi2/k;Li2/a0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currentOffset", "z", "(Lp2/z0;FFLz30/l;Lz30/a;)Ljava/lang/Object;", "target", "y", "(FF)F", "I", "inputs", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "B", "(Lz30/a;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp2/d0;", "A", "()Lp2/d0;", "Ll6/e;", "density", "Lp2/c3;", "s", "(Lp2/q;Ll6/e;Lz30/l;Li2/k;)Lp2/c3;", "Lq2/n;", "f", "(Lp2/q;Lz30/l;Lz30/a;)Lq2/n;", "Lh5/m0;", "a", "Lz30/l;", "AlwaysDrag", "", "b", "GetOrNan", "Ll6/i;", "c", "F", "getAnchoredDraggableMinFlingVelocity", "()F", "AnchoredDraggableMinFlingVelocity", "d", "Li2/a0;", "NoOpDecayAnimationSpec", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2553i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l<m0, Boolean> f59630a = new l() { // from class: p2.e
        @Override // z30.l
        public final Object invoke(Object obj) {
            return Boolean.valueOf(C2553i.e((m0) obj));
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l<Integer, Float> f59631b = new l() { // from class: p2.f
        @Override // z30.l
        public final Object invoke(Object obj) {
            return Float.valueOf(C2553i.i(((Integer) obj).intValue()));
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f59632c = i.j(R.styleable.AppCompatTheme_windowMinWidthMinor);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a0<Float> f59633d = c0.d(new b());

    /* JADX INFO: renamed from: p2.i$a */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"p2/i$a", "Lq2/n;", "", "velocity", "decayOffset", "b", "(FF)F", "a", "(F)F", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2588q<T> f59634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l<Float, Float> f59635b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<Float> f59636c;

        /* JADX WARN: Multi-variable type inference failed */
        a(C2588q<T> c2588q, l<? super Float, Float> lVar, z30.a<Float> aVar) {
            this.f59634a = c2588q;
            this.f59635b = lVar;
            this.f59636c = aVar;
        }

        @Override // q2.n
        public float a(float velocity) {
            float fE = this.f59634a.E();
            Object objZ = C2553i.z(this.f59634a.o(), fE, velocity, this.f59635b, this.f59636c);
            if (!((Boolean) this.f59634a.p().invoke(objZ)).booleanValue()) {
                objZ = this.f59634a.w();
            }
            return this.f59634a.o().c(objZ) - fE;
        }

        @Override // q2.n
        public float b(float velocity, float decayOffset) {
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: p2.i$b */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"p2/i$b", "Li2/j0;", "", "playTimeNanos", "", "initialValue", "initialVelocity", "e", "(JFF)F", "c", "(FF)J", "b", "d", "(FF)F", "a", "F", "()F", "absVelocityThreshold", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final float absVelocityThreshold;

        b() {
        }

        @Override // i2.j0
        /* JADX INFO: renamed from: a, reason: from getter */
        public float getAbsVelocityThreshold() {
            return this.absVelocityThreshold;
        }

        @Override // i2.j0
        public float b(long playTimeNanos, float initialValue, float initialVelocity) {
            return 0.0f;
        }

        @Override // i2.j0
        public long c(float initialValue, float initialVelocity) {
            return 0L;
        }

        @Override // i2.j0
        public float d(float initialValue, float initialVelocity) {
            return 0.0f;
        }

        @Override // i2.j0
        public float e(long playTimeNanos, float initialValue, float initialVelocity) {
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: p2.i$c */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt", f = "AnchoredDraggable.kt", l = {1383}, m = "animateToWithDecay", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c<T> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f59638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59639b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f59640c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f59641d;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59640c = obj;
            this.f59641d |= Integer.MIN_VALUE;
            return C2553i.w(null, null, 0.0f, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: p2.i$d */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2", f = "AnchoredDraggable.kt", l = {1394, 1412, 1436}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n"}, d2 = {"T", "Lp2/a;", "Lp2/z0;", "anchors", "latestTarget", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    static final class d<T> extends m implements r<InterfaceC2513a, InterfaceC2625z0<T>, T, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f59643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f59644c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f59645d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C2588q<T> f59646e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f59647f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ k<Float> f59648g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ k0 f59649h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ a0<Float> f59650i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(C2588q<T> c2588q, float f11, k<Float> kVar, k0 k0Var, a0<Float> a0Var, Continuation<? super d> continuation) {
            super(4, continuation);
            this.f59646e = c2588q;
            this.f59647f = f11;
            this.f59648g = kVar;
            this.f59649h = k0Var;
            this.f59650i = a0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 m(float f11, k0 k0Var, InterfaceC2513a interfaceC2513a, k0 k0Var2, j jVar) {
            if ((((Number) jVar.e()).floatValue() >= f11 || k0Var.f45119a <= f11) && (((Number) jVar.e()).floatValue() <= f11 || k0Var.f45119a >= f11)) {
                interfaceC2513a.a(((Number) jVar.e()).floatValue(), ((Number) jVar.f()).floatValue());
                k0Var2.f45119a = ((Number) jVar.f()).floatValue();
                k0Var.f45119a = ((Number) jVar.e()).floatValue();
            } else {
                float fY = C2553i.y(((Number) jVar.e()).floatValue(), f11);
                interfaceC2513a.a(fY, ((Number) jVar.f()).floatValue());
                k0Var2.f45119a = Float.isNaN(((Number) jVar.f()).floatValue()) ? 0.0f : ((Number) jVar.f()).floatValue();
                k0Var.f45119a = fY;
                jVar.a();
            }
            return l30.j0.f45804a;
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x00bd, code lost:
        
            if (i2.a2.v(r1, r1, false, r3, r24, 2, null) != r7) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00d5, code lost:
        
            if (kotlin.C2553i.u(r0, r16, r2, r4, r5, r5, r24) != r7) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00ed, code lost:
        
            if (kotlin.C2553i.u(r0, r12, r0, r4, r5, r5, r24) == r7) goto L44;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
            /*
                Method dump skipped, instruction units count: 247
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2553i.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // z30.r
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object f(InterfaceC2513a interfaceC2513a, InterfaceC2625z0<T> interfaceC2625z0, T t11, Continuation<? super l30.j0> continuation) {
            d dVar = new d(this.f59646e, this.f59647f, this.f59648g, this.f59649h, this.f59650i, continuation);
            dVar.f59643b = interfaceC2513a;
            dVar.f59644c = interfaceC2625z0;
            dVar.f59645d = t11;
            return dVar.invokeSuspend(l30.j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: p2.i$e */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt", f = "AnchoredDraggable.kt", l = {1547}, m = "restartable", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e<I> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f59651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f59652b;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f59651a = obj;
            this.f59652b |= Integer.MIN_VALUE;
            return C2553i.B(null, null, this);
        }
    }

    /* JADX INFO: renamed from: p2.i$f */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2", f = "AnchoredDraggable.kt", l = {1549}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends m implements p<o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f59654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<I> f59655c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p<I, Continuation<? super l30.j0>, Object> f59656d;

        /* JADX INFO: renamed from: p2.i$f$a */
        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a<T> implements h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n0<b2> f59657a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ o0 f59658b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ p<I, Continuation<? super l30.j0>, Object> f59659c;

            /* JADX INFO: renamed from: p2.i$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AnchoredDraggable.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2$1$2", f = "AnchoredDraggable.kt", l = {1556}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
            static final class C0922a extends m implements p<o0, Continuation<? super l30.j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f59660a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ p<I, Continuation<? super l30.j0>, Object> f59661b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ I f59662c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ o0 f59663d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0922a(p<? super I, ? super Continuation<? super l30.j0>, ? extends Object> pVar, I i11, o0 o0Var, Continuation<? super C0922a> continuation) {
                    super(2, continuation);
                    this.f59661b = pVar;
                    this.f59662c = i11;
                    this.f59663d = o0Var;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                    return new C0922a(this.f59661b, this.f59662c, this.f59663d, continuation);
                }

                @Override // z30.p
                public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
                    return ((C0922a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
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
                    int i11 = this.f59660a;
                    if (i11 == 0) {
                        v.b(obj);
                        p<I, Continuation<? super l30.j0>, Object> pVar = this.f59661b;
                        I i12 = this.f59662c;
                        this.f59660a = 1;
                        if (pVar.invoke(i12, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        v.b(obj);
                    }
                    p0.d(this.f59663d, new AnchoredDragFinishedSignal());
                    return l30.j0.f45804a;
                }
            }

            /* JADX INFO: renamed from: p2.i$f$a$b */
            /* JADX INFO: compiled from: AnchoredDraggable.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2$1", f = "AnchoredDraggable.kt", l = {1552}, m = "emit", v = 1)
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class b extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f59664a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f59665b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                /* synthetic */ Object f59666c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ a<T> f59667d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                int f59668e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                b(a<? super T> aVar, Continuation<? super b> continuation) {
                    super(continuation);
                    this.f59667d = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f59666c = obj;
                    this.f59668e |= Integer.MIN_VALUE;
                    return this.f59667d.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(n0<b2> n0Var, o0 o0Var, p<? super I, ? super Continuation<? super l30.j0>, ? extends Object> pVar) {
                this.f59657a = n0Var;
                this.f59658b = o0Var;
                this.f59659c = pVar;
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
                    boolean r0 = r8 instanceof kotlin.C2553i.f.a.b
                    if (r0 == 0) goto L13
                    r0 = r8
                    p2.i$f$a$b r0 = (kotlin.C2553i.f.a.b) r0
                    int r1 = r0.f59668e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f59668e = r1
                    goto L18
                L13:
                    p2.i$f$a$b r0 = new p2.i$f$a$b
                    r0.<init>(r6, r8)
                L18:
                    java.lang.Object r8 = r0.f59666c
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f59668e
                    r3 = 1
                    if (r2 == 0) goto L37
                    if (r2 != r3) goto L2f
                    java.lang.Object r7 = r0.f59665b
                    f70.b2 r7 = (f70.b2) r7
                    java.lang.Object r7 = r0.f59664a
                    l30.v.b(r8)
                    goto L57
                L2f:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L37:
                    l30.v.b(r8)
                    kotlin.jvm.internal.n0<f70.b2> r8 = r6.f59657a
                    T r8 = r8.f45123a
                    f70.b2 r8 = (f70.b2) r8
                    if (r8 == 0) goto L57
                    androidx.compose.foundation.gestures.AnchoredDragFinishedSignal r2 = new androidx.compose.foundation.gestures.AnchoredDragFinishedSignal
                    r2.<init>()
                    r8.k(r2)
                    r0.f59664a = r7
                    r0.f59665b = r8
                    r0.f59668e = r3
                    java.lang.Object r8 = r8.X0(r0)
                    if (r8 != r1) goto L57
                    return r1
                L57:
                    kotlin.jvm.internal.n0<f70.b2> r8 = r6.f59657a
                    f70.o0 r0 = r6.f59658b
                    f70.q0 r2 = f70.q0.UNDISPATCHED
                    p2.i$f$a$a r3 = new p2.i$f$a$a
                    z30.p<I, kotlin.coroutines.Continuation<? super l30.j0>, java.lang.Object> r1 = r6.f59659c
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
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C2553i.f.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(z30.a<? extends I> aVar, p<? super I, ? super Continuation<? super l30.j0>, ? extends Object> pVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f59655c = aVar;
            this.f59656d = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f59655c, this.f59656d, continuation);
            fVar.f59654b = obj;
            return fVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f59653a;
            if (i11 == 0) {
                v.b(obj);
                o0 o0Var = (o0) this.f59654b;
                n0 n0Var = new n0();
                i70.g gVarQ = C3837g5.q(this.f59655c);
                a aVar = new a(n0Var, o0Var, this.f59656d);
                this.f59653a = 1;
                if (gVarQ.collect(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: p2.i$g */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$snapTo$2", f = "AnchoredDraggable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n"}, d2 = {"T", "Lp2/a;", "Lp2/z0;", "anchors", "latestTarget", "Ll30/j0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    static final class g<T> extends m implements r<InterfaceC2513a, InterfaceC2625z0<T>, T, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f59670b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f59671c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f59672d;

        g(Continuation<? super g> continuation) {
            super(4, continuation);
        }

        @Override // z30.r
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object f(InterfaceC2513a interfaceC2513a, InterfaceC2625z0<T> interfaceC2625z0, T t11, Continuation<? super l30.j0> continuation) {
            g gVar = new g(continuation);
            gVar.f59670b = interfaceC2513a;
            gVar.f59671c = interfaceC2625z0;
            gVar.f59672d = t11;
            return gVar.invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f59669a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            InterfaceC2513a interfaceC2513a = (InterfaceC2513a) this.f59670b;
            float fC = ((InterfaceC2625z0) this.f59671c).c(this.f59672d);
            if (!Float.isNaN(fC)) {
                InterfaceC2513a.b(interfaceC2513a, fC, 0.0f, 2, null);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> C2529d0<T> A() {
        return new C2529d0<>(u.n(), new float[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <I> java.lang.Object B(z30.a<? extends I> r4, z30.p<? super I, ? super kotlin.coroutines.Continuation<? super l30.j0>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<? super l30.j0> r6) {
        /*
            boolean r0 = r6 instanceof kotlin.C2553i.e
            if (r0 == 0) goto L13
            r0 = r6
            p2.i$e r0 = (kotlin.C2553i.e) r0
            int r1 = r0.f59652b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f59652b = r1
            goto L18
        L13:
            p2.i$e r0 = new p2.i$e
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f59651a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f59652b
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            l30.v.b(r6)     // Catch: androidx.compose.foundation.gestures.AnchoredDragFinishedSignal -> L43
            goto L43
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            l30.v.b(r6)
            p2.i$f r6 = new p2.i$f     // Catch: androidx.compose.foundation.gestures.AnchoredDragFinishedSignal -> L43
            r2 = 0
            r6.<init>(r4, r5, r2)     // Catch: androidx.compose.foundation.gestures.AnchoredDragFinishedSignal -> L43
            r0.f59652b = r3     // Catch: androidx.compose.foundation.gestures.AnchoredDragFinishedSignal -> L43
            java.lang.Object r4 = f70.p0.f(r6, r0)     // Catch: androidx.compose.foundation.gestures.AnchoredDragFinishedSignal -> L43
            if (r4 != r1) goto L43
            return r1
        L43:
            l30.j0 r4 = l30.j0.f45804a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2553i.B(z30.a, z30.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final <T> Object C(C2588q<T> c2588q, T t11, Continuation<? super l30.j0> continuation) {
        Object objL = C2588q.l(c2588q, t11, null, new g(null), continuation, 2, null);
        return objL == q30.b.f() ? objL : l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(m0 m0Var) {
        return true;
    }

    private static final <T> n f(C2588q<T> c2588q, l<? super Float, Float> lVar, z30.a<Float> aVar) {
        return new a(c2588q, lVar, aVar);
    }

    @l30.e
    public static final <T> C2588q<T> g(T t11, l<? super Float, Float> lVar, z30.a<Float> aVar, k<Float> kVar, a0<Float> a0Var, l<? super T, Boolean> lVar2) {
        C2588q<T> c2588q = new C2588q<>(t11, lVar2);
        c2588q.L(lVar);
        c2588q.O(aVar);
        c2588q.N(kVar);
        c2588q.H(a0Var);
        return c2588q;
    }

    public static final <T> InterfaceC2625z0<T> h(l<? super C2515a1<T>, l30.j0> lVar) {
        C2515a1 c2515a1 = new C2515a1();
        lVar.invoke(c2515a1);
        return new C2529d0(c2515a1.b(), c2515a1.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float i(int i11) {
        return Float.NaN;
    }

    public static final <T> o4.m q(o4.m mVar, C2588q<T> c2588q, EnumC2622y1 enumC2622y1, boolean z11, r2.m mVar2, h2 h2Var, InterfaceC2555i1 interfaceC2555i1) {
        return mVar.x(new C2528d(c2588q, enumC2622y1, z11, null, mVar2, null, h2Var, interfaceC2555i1, 32, null));
    }

    public static /* synthetic */ o4.m r(o4.m mVar, C2588q c2588q, EnumC2622y1 enumC2622y1, boolean z11, r2.m mVar2, h2 h2Var, InterfaceC2555i1 interfaceC2555i1, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        return q(mVar, c2588q, enumC2622y1, z11, (i11 & 8) != 0 ? null : mVar2, (i11 & 16) != 0 ? null : h2Var, (i11 & 32) != 0 ? null : interfaceC2555i1);
    }

    public static final <T> InterfaceC2527c3 s(C2588q<T> c2588q, final l6.e eVar, l<? super Float, Float> lVar, k<Float> kVar) {
        return q2.m.n(f(c2588q, lVar, new z30.a() { // from class: p2.g
            @Override // z30.a
            public final Object invoke() {
                return Float.valueOf(C2553i.t(eVar));
            }
        }), f59633d, kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float t(l6.e eVar) {
        return eVar.O1(i.j(R.styleable.AppCompatTheme_windowMinWidthMinor));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> Object u(C2588q<T> c2588q, float f11, final InterfaceC2513a interfaceC2513a, InterfaceC2625z0<T> interfaceC2625z0, T t11, k<Float> kVar, Continuation<? super l30.j0> continuation) {
        Object objJ;
        float fC = interfaceC2625z0.c(t11);
        final k0 k0Var = new k0();
        k0Var.f45119a = Float.isNaN(c2588q.u()) ? 0.0f : c2588q.u();
        if (!Float.isNaN(fC)) {
            float f12 = k0Var.f45119a;
            if (f12 != fC && (objJ = a2.j(f12, fC, f11, kVar, new p() { // from class: p2.h
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2553i.v(interfaceC2513a, k0Var, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
                }
            }, continuation)) == q30.b.f()) {
                return objJ;
            }
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(InterfaceC2513a interfaceC2513a, k0 k0Var, float f11, float f12) {
        interfaceC2513a.a(f11, f12);
        k0Var.f45119a = f11;
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object w(kotlin.C2588q<T> r10, T r11, float r12, i2.k<java.lang.Float> r13, i2.a0<java.lang.Float> r14, kotlin.coroutines.Continuation<? super java.lang.Float> r15) {
        /*
            boolean r1 = r15 instanceof kotlin.C2553i.c
            if (r1 == 0) goto L14
            r1 = r15
            p2.i$c r1 = (kotlin.C2553i.c) r1
            int r3 = r1.f59641d
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L14
            int r3 = r3 - r4
            r1.f59641d = r3
        L12:
            r7 = r1
            goto L1a
        L14:
            p2.i$c r1 = new p2.i$c
            r1.<init>(r15)
            goto L12
        L1a:
            java.lang.Object r0 = r7.f59640c
            java.lang.Object r9 = q30.b.f()
            int r1 = r7.f59641d
            r8 = 1
            if (r1 == 0) goto L39
            if (r1 != r8) goto L31
            float r1 = r7.f59638a
            java.lang.Object r2 = r7.f59639b
            kotlin.jvm.internal.k0 r2 = (kotlin.jvm.internal.k0) r2
            l30.v.b(r0)
            goto L64
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L39:
            l30.v.b(r0)
            kotlin.jvm.internal.k0 r4 = new kotlin.jvm.internal.k0
            r4.<init>()
            r4.f45119a = r12
            p2.i$d r0 = new p2.i$d
            r6 = 0
            r1 = r10
            r2 = r12
            r3 = r13
            r5 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r5 = r0
            r0 = r4
            r7.f59639b = r0
            r7.f59638a = r12
            r7.f59641d = r8
            r4 = 0
            r6 = r7
            r7 = 2
            r8 = 0
            r2 = r10
            r3 = r11
            java.lang.Object r2 = kotlin.C2588q.l(r2, r3, r4, r5, r6, r7, r8)
            if (r2 != r9) goto L62
            return r9
        L62:
            r1 = r12
            r2 = r0
        L64:
            float r0 = r2.f45119a
            float r1 = r1 - r0
            java.lang.Float r0 = kotlin.coroutines.jvm.internal.b.c(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2553i.w(p2.q, java.lang.Object, float, i2.k, i2.a0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object x(C2588q c2588q, Object obj, float f11, k kVar, a0 a0Var, Continuation continuation, int i11, Object obj2) {
        if ((i11 & 4) != 0) {
            kVar = c2588q.z() ? c2588q.x() : C2523c.f59503a.f();
        }
        k kVar2 = kVar;
        if ((i11 & 8) != 0) {
            a0Var = c2588q.z() ? c2588q.r() : C2523c.f59503a.d();
        }
        return w(c2588q, obj, f11, kVar2, a0Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float y(float f11, float f12) {
        if (f12 == 0.0f) {
            return 0.0f;
        }
        return f12 > 0.0f ? f40.k.i(f11, f12) : f40.k.e(f11, f12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> T z(kotlin.InterfaceC2625z0<T> r5, float r6, float r7, z30.l<? super java.lang.Float, java.lang.Float> r8, z30.a<java.lang.Float> r9) {
        /*
            boolean r0 = java.lang.Float.isNaN(r6)
            if (r0 != 0) goto L92
            float r0 = java.lang.Math.abs(r7)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r2 = 0
            r3 = 1
            if (r0 <= 0) goto L13
            r0 = r3
            goto L14
        L13:
            r0 = r2
        L14:
            if (r0 == 0) goto L1c
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 <= 0) goto L1c
            r1 = r3
            goto L1d
        L1c:
            r1 = r2
        L1d:
            if (r0 != 0) goto L27
            java.lang.Object r5 = r5.b(r6)
            kotlin.jvm.internal.s.f(r5)
            return r5
        L27:
            float r7 = java.lang.Math.abs(r7)
            java.lang.Object r9 = r9.invoke()
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            float r9 = java.lang.Math.abs(r9)
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 < 0) goto L45
            java.lang.Object r5 = r5.a(r6, r1)
            kotlin.jvm.internal.s.f(r5)
            return r5
        L45:
            java.lang.Object r7 = r5.a(r6, r2)
            kotlin.jvm.internal.s.f(r7)
            float r9 = r5.c(r7)
            java.lang.Object r0 = r5.a(r6, r3)
            kotlin.jvm.internal.s.f(r0)
            float r5 = r5.c(r0)
            float r4 = r9 - r5
            float r4 = java.lang.Math.abs(r4)
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            java.lang.Object r8 = r8.invoke(r4)
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            float r8 = java.lang.Math.abs(r8)
            if (r1 == 0) goto L76
            goto L77
        L76:
            r9 = r5
        L77:
            float r9 = r9 - r6
            float r5 = java.lang.Math.abs(r9)
            int r5 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r5 < 0) goto L81
            r2 = r3
        L81:
            if (r2 != r3) goto L86
            if (r1 == 0) goto L8a
            goto L8b
        L86:
            if (r2 != 0) goto L8c
            if (r1 == 0) goto L8b
        L8a:
            return r7
        L8b:
            return r0
        L8c:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L92:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "The offset provided to computeTarget must not be NaN."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2553i.z(p2.z0, float, float, z30.l, z30.a):java.lang.Object");
    }
}
