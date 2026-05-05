package kotlin;

import com.adyen.threeds2.R;
import i2.a2;
import i2.h0;
import i2.k;
import k4.v;
import k4.z;
import kotlin.C3493s7;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.k0;
import l30.j0;
import w3.w0;
import w3.y;
import z30.a;
import z30.l;
import z30.p;
import z30.r;

/* JADX INFO: renamed from: v3.s7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SheetDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0007\u0018\u0000 32\u00020\u0001:\u0001\u001fBU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0015\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0016\u0010\u0013J0\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u0005H\u0080@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0005H\u0080@¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R&\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\f\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\"R(\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050)8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u00107\u001a\b\u0012\u0004\u0012\u00020\b018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R(\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R(\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00050\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u00109\u001a\u0004\b?\u0010;\"\u0004\b@\u0010=R\u0011\u0010D\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0011\u0010\u0017\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bE\u0010CR\u0011\u0010G\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bF\u0010\"R\u0011\u0010I\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bH\u0010\"R\u0011\u0010K\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bJ\u0010\"R\u0014\u0010M\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bL\u0010\u0010¨\u0006N"}, d2 = {"Lv3/s7;", "", "", "skipPartiallyExpanded", "Lkotlin/Function0;", "", "positionalThreshold", "velocityThreshold", "Lv3/u7;", "initialValue", "Lkotlin/Function1;", "confirmValueChange", "skipHiddenState", "<init>", "(ZLz30/a;Lz30/a;Lv3/u7;Lz30/l;Z)V", "r", "()F", "Ll30/j0;", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", "w", "o", "targetValue", "Li2/h0;", "animationSpec", "velocity", "e", "(Lv3/u7;Li2/h0;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Z", "m", "()Z", "b", "Lz30/l;", "getConfirmValueChange$material3", "()Lz30/l;", "c", "getSkipHiddenState$material3", "Li2/k;", "d", "Li2/k;", "getAnchoredDraggableMotionSpec$material3", "()Li2/k;", "s", "(Li2/k;)V", "anchoredDraggableMotionSpec", "Lw3/y;", "Lw3/y;", "h", "()Lw3/y;", "setAnchoredDraggableState$material3", "(Lw3/y;)V", "anchoredDraggableState", "f", "Li2/h0;", "getShowMotionSpec$material3", "()Li2/h0;", "u", "(Li2/h0;)V", "showMotionSpec", "getHideMotionSpec$material3", "t", "hideMotionSpec", "i", "()Lv3/u7;", "currentValue", "n", "p", "isVisible", "j", "hasExpandedState", "k", "hasPartiallyExpandedState", "l", "offset", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3493s7 {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean skipPartiallyExpanded;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l<EnumC3523u7, Boolean> confirmValueChange;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean skipHiddenState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private k<Float> anchoredDraggableMotionSpec;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private y<EnumC3523u7> anchoredDraggableState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private h0<Float> showMotionSpec;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private h0<Float> hideMotionSpec;

    /* JADX INFO: renamed from: v3.s7$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SheetDefaults.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lv3/s7$a;", "", "<init>", "()V", "", "skipPartiallyExpanded", "Lkotlin/Function0;", "", "positionalThreshold", "velocityThreshold", "Lkotlin/Function1;", "Lv3/u7;", "confirmValueChange", "skipHiddenState", "Lk4/v;", "Lv3/s7;", "c", "(ZLz30/a;Lz30/a;Lz30/l;Z)Lk4/v;", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final EnumC3523u7 d(z zVar, C3493s7 c3493s7) {
            return c3493s7.i();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C3493s7 e(boolean z11, a aVar, a aVar2, l lVar, boolean z12, EnumC3523u7 enumC3523u7) {
            return new C3493s7(z11, aVar, aVar2, enumC3523u7, lVar, z12);
        }

        public final v<C3493s7, EnumC3523u7> c(final boolean skipPartiallyExpanded, final a<Float> positionalThreshold, final a<Float> velocityThreshold, final l<? super EnumC3523u7, Boolean> confirmValueChange, final boolean skipHiddenState) {
            return k4.y.e(new p() { // from class: v3.q7
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3493s7.Companion.d((z) obj, (C3493s7) obj2);
                }
            }, new l() { // from class: v3.r7
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C3493s7.Companion.e(skipPartiallyExpanded, positionalThreshold, velocityThreshold, confirmValueChange, skipHiddenState, (EnumC3523u7) obj);
                }
            });
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: v3.s7$b */
    /* JADX INFO: compiled from: SheetDefaults.kt */
    @f(c = "androidx.compose.material3.SheetState$animateTo$2", f = "SheetDefaults.kt", l = {245}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lw3/r;", "Lw3/w0;", "Lv3/u7;", "anchors", "latestTarget", "Ll30/j0;", "<anonymous>", "(Lw3/r;Lw3/w0;Lv3/u7;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends m implements r<w3.r, w0<EnumC3523u7>, EnumC3523u7, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f79316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f79317b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f79318c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f79319d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f79321f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ h0<Float> f79322g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(float f11, h0<Float> h0Var, Continuation<? super b> continuation) {
            super(4, continuation);
            this.f79321f = f11;
            this.f79322g = h0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 m(w3.r rVar, k0 k0Var, float f11, float f12) {
            rVar.a(f11, f12);
            k0Var.f45119a = f11;
            return j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f79316a;
            if (i11 == 0) {
                l30.v.b(obj);
                final w3.r rVar = (w3.r) this.f79317b;
                float fC = ((w0) this.f79318c).c((EnumC3523u7) this.f79319d);
                if (!Float.isNaN(fC)) {
                    final k0 k0Var = new k0();
                    float fL = Float.isNaN(C3493s7.this.l()) ? 0.0f : C3493s7.this.l();
                    k0Var.f45119a = fL;
                    float f11 = this.f79321f;
                    h0<Float> h0Var = this.f79322g;
                    p pVar = new p() { // from class: v3.t7
                        @Override // z30.p
                        public final Object invoke(Object obj2, Object obj3) {
                            return C3493s7.b.m(rVar, k0Var, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                        }
                    };
                    this.f79317b = null;
                    this.f79318c = null;
                    this.f79316a = 1;
                    if (a2.j(fL, fC, f11, h0Var, pVar, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }

        @Override // z30.r
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object f(w3.r rVar, w0<EnumC3523u7> w0Var, EnumC3523u7 enumC3523u7, Continuation<? super j0> continuation) {
            b bVar = C3493s7.this.new b(this.f79321f, this.f79322g, continuation);
            bVar.f79317b = rVar;
            bVar.f79318c = w0Var;
            bVar.f79319d = enumC3523u7;
            return bVar.invokeSuspend(j0.f45804a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3493s7(boolean z11, final a<Float> aVar, a<Float> aVar2, EnumC3523u7 enumC3523u7, l<? super EnumC3523u7, Boolean> lVar, boolean z12) {
        this.skipPartiallyExpanded = z11;
        this.confirmValueChange = lVar;
        this.skipHiddenState = z12;
        if (z11 && enumC3523u7 == EnumC3523u7.PartiallyExpanded) {
            throw new IllegalArgumentException("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.");
        }
        if (z12 && enumC3523u7 == EnumC3523u7.Hidden) {
            throw new IllegalArgumentException("The initial value must not be set to Hidden if skipHiddenState is set to true.");
        }
        this.anchoredDraggableMotionSpec = C3418n7.f78748b;
        this.anchoredDraggableState = new y<>(enumC3523u7, new l() { // from class: v3.o7
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Float.valueOf(C3493s7.c(aVar, ((Float) obj).floatValue()));
            }
        }, aVar2, new a() { // from class: v3.p7
            @Override // z30.a
            public final Object invoke() {
                return C3493s7.d(this.f79052a);
            }
        }, lVar);
        this.showMotionSpec = i2.l.h(0, 1, null);
        this.hideMotionSpec = i2.l.h(0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float c(a aVar, float f11) {
        return ((Number) aVar.invoke()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k d(C3493s7 c3493s7) {
        return c3493s7.anchoredDraggableMotionSpec;
    }

    public static /* synthetic */ Object f(C3493s7 c3493s7, EnumC3523u7 enumC3523u7, h0 h0Var, float f11, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            f11 = c3493s7.anchoredDraggableState.w();
        }
        return c3493s7.e(enumC3523u7, h0Var, f11, continuation);
    }

    public final Object e(EnumC3523u7 enumC3523u7, h0<Float> h0Var, float f11, Continuation<? super j0> continuation) {
        Object objK = y.k(this.anchoredDraggableState, enumC3523u7, null, new b(f11, h0Var, null), continuation, 2, null);
        return objK == q30.b.f() ? objK : j0.f45804a;
    }

    public final Object g(Continuation<? super j0> continuation) {
        l<EnumC3523u7, Boolean> lVar = this.confirmValueChange;
        EnumC3523u7 enumC3523u7 = EnumC3523u7.Expanded;
        if (!lVar.invoke(enumC3523u7).booleanValue()) {
            return j0.f45804a;
        }
        Object objF = f(this, enumC3523u7, this.showMotionSpec, 0.0f, continuation, 4, null);
        return objF == q30.b.f() ? objF : j0.f45804a;
    }

    public final y<EnumC3523u7> h() {
        return this.anchoredDraggableState;
    }

    public final EnumC3523u7 i() {
        return this.anchoredDraggableState.t();
    }

    public final boolean j() {
        return this.anchoredDraggableState.p().d(EnumC3523u7.Expanded);
    }

    public final boolean k() {
        return this.anchoredDraggableState.p().d(EnumC3523u7.PartiallyExpanded);
    }

    public final float l() {
        return this.anchoredDraggableState.x();
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getSkipPartiallyExpanded() {
        return this.skipPartiallyExpanded;
    }

    public final EnumC3523u7 n() {
        return this.anchoredDraggableState.y();
    }

    public final Object o(Continuation<? super j0> continuation) {
        if (this.skipHiddenState) {
            throw new IllegalStateException("Attempted to animate to hidden when skipHiddenState was enabled. Set skipHiddenState to false to use this function.");
        }
        l<EnumC3523u7, Boolean> lVar = this.confirmValueChange;
        EnumC3523u7 enumC3523u7 = EnumC3523u7.Hidden;
        if (!lVar.invoke(enumC3523u7).booleanValue()) {
            return j0.f45804a;
        }
        Object objF = f(this, enumC3523u7, this.hideMotionSpec, 0.0f, continuation, 4, null);
        return objF == q30.b.f() ? objF : j0.f45804a;
    }

    public final boolean p() {
        return this.anchoredDraggableState.t() != EnumC3523u7.Hidden;
    }

    public final Object q(Continuation<? super j0> continuation) {
        if (this.skipPartiallyExpanded) {
            throw new IllegalStateException("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
        }
        l<EnumC3523u7, Boolean> lVar = this.confirmValueChange;
        EnumC3523u7 enumC3523u7 = EnumC3523u7.PartiallyExpanded;
        if (!lVar.invoke(enumC3523u7).booleanValue()) {
            return j0.f45804a;
        }
        Object objF = f(this, enumC3523u7, this.hideMotionSpec, 0.0f, continuation, 4, null);
        return objF == q30.b.f() ? objF : j0.f45804a;
    }

    public final float r() {
        return this.anchoredDraggableState.C();
    }

    public final void s(k<Float> kVar) {
        this.anchoredDraggableMotionSpec = kVar;
    }

    public final void t(h0<Float> h0Var) {
        this.hideMotionSpec = h0Var;
    }

    public final void u(h0<Float> h0Var) {
        this.showMotionSpec = h0Var;
    }

    public final Object v(float f11, Continuation<? super j0> continuation) {
        Object objI = this.anchoredDraggableState.I(f11, continuation);
        return objI == q30.b.f() ? objI : j0.f45804a;
    }

    public final Object w(Continuation<? super j0> continuation) {
        EnumC3523u7 enumC3523u7 = k() ? EnumC3523u7.PartiallyExpanded : EnumC3523u7.Expanded;
        if (!this.confirmValueChange.invoke(enumC3523u7).booleanValue()) {
            return j0.f45804a;
        }
        Object objF = f(this, enumC3523u7, this.showMotionSpec, 0.0f, continuation, 4, null);
        return objF == q30.b.f() ? objF : j0.f45804a;
    }
}
