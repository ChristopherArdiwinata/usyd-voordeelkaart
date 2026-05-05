package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import f40.k;
import f70.o0;
import i2.a0;
import i2.j;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.C3096n1;
import kotlin.C3454pd;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.ColorScheme;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2454v;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2457w;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3409md;
import kotlin.InterfaceC3827f2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.k0;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l6.i;
import n5.g;
import v4.r1;
import v4.t1;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: tb0.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FlexibleTopBar.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a=\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a@\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000f2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015\u001a#\u0010\u001b\u001a\u00020\u0017*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0019\u0010\u001d\u001a\u00020\u0017*\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006!²\u0006\u000e\u0010\u001f\u001a\u00020\r8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010 \u001a\u00020\u00178\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "Ltb0/g1;", "colors", "Lv3/md;", "scrollBehavior", "Lkotlin/Function0;", "Ll30/j0;", "content", "f", "(Lo4/m;Ltb0/g1;Lv3/md;Lz30/p;Lz3/q;II)V", "Lv3/pd;", "state", "", "velocity", "Li2/a0;", "flingAnimationSpec", "Li2/k;", "snapAnimationSpec", "Ll6/z;", "q", "(Lv3/pd;FLi2/a0;Li2/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lv3/c1;", "Lv4/r1;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "Ll6/i;", "elevation", "p", "(Lv3/c1;JF)J", "t", "(Lv3/c1;F)J", "heightOffsetLimit", "appBarContainerColor", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3096n1 {

    /* JADX INFO: renamed from: tb0.n1$a */
    /* JADX INFO: compiled from: FlexibleTopBar.kt */
    @f(c = "nl.kruidvat.customer.app.ui.common.FlexibleTopBarKt$FlexibleTopBar$1$1", f = "FlexibleTopBar.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f72434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3409md f72435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3827f2 f72436c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC3409md interfaceC3409md, InterfaceC3827f2 interfaceC3827f2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f72435b = interfaceC3409md;
            this.f72436c = interfaceC3827f2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f72435b, this.f72436c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            InterfaceC3409md interfaceC3409md;
            C3454pd state;
            C3454pd state2;
            q30.b.f();
            if (this.f72434a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            InterfaceC3409md interfaceC3409md2 = this.f72435b;
            if (!s.d((interfaceC3409md2 == null || (state2 = interfaceC3409md2.getState()) == null) ? null : kotlin.coroutines.jvm.internal.b.c(state2.getHeightOffsetLimit()), C3096n1.g(this.f72436c)) && (interfaceC3409md = this.f72435b) != null && (state = interfaceC3409md.getState()) != null) {
                state.m(C3096n1.g(this.f72436c));
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: tb0.n1$b */
    /* JADX INFO: compiled from: FlexibleTopBar.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3409md f72437a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3827f2 f72438b;

        b(InterfaceC3409md interfaceC3409md, InterfaceC3827f2 interfaceC3827f2) {
            this.f72437a = interfaceC3409md;
            this.f72438b = interfaceC3827f2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 c(AbstractC2444s1 abstractC2444s1, float f11, AbstractC2444s1.a layout) {
            s.i(layout, "$this$layout");
            AbstractC2444s1.a.C(layout, abstractC2444s1, 0, (int) f11, 0.0f, 4, null);
            return j0.f45804a;
        }

        @Override // kotlin.InterfaceC2455v0
        public /* bridge */ int a(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
            return super.a(interfaceC2457w, list, i11);
        }

        @Override // kotlin.InterfaceC2455v0
        public /* bridge */ int d(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
            return super.d(interfaceC2457w, list, i11);
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 Layout, List<? extends InterfaceC2451u0> measurables, long j11) {
            C3454pd state;
            s.i(Layout, "$this$Layout");
            s.i(measurables, "measurables");
            final AbstractC2444s1 abstractC2444s1N0 = ((InterfaceC2451u0) u.s0(measurables)).n0(l6.c.d(j11, 0, 0, 0, 0, 14, null));
            C3096n1.h(this.f72438b, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() * (-1));
            InterfaceC3409md interfaceC3409md = this.f72437a;
            final float fH = (interfaceC3409md == null || (state = interfaceC3409md.getState()) == null) ? 0.0f : state.h();
            return InterfaceC2461x0.U1(Layout, k.f(l6.c.l(j11), 0), k.f((int) Math.floor(abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + fH), 0), null, new l() { // from class: tb0.o1
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C3096n1.b.c(abstractC2444s1N0, fH, (AbstractC2444s1.a) obj);
                }
            }, 4, null);
        }

        @Override // kotlin.InterfaceC2455v0
        public /* bridge */ int i(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
            return super.i(interfaceC2457w, list, i11);
        }

        @Override // kotlin.InterfaceC2455v0
        public /* bridge */ int j(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
            return super.j(interfaceC2457w, list, i11);
        }
    }

    /* JADX INFO: renamed from: tb0.n1$c */
    /* JADX INFO: compiled from: FlexibleTopBar.kt */
    @f(c = "nl.kruidvat.customer.app.ui.common.FlexibleTopBarKt$FlexibleTopBar$appBarDragModifier$2$1", f = "FlexibleTopBar.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingStart}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf70/o0;", "", "velocity", "Ll30/j0;", "<anonymous>", "(Lf70/o0;F)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends m implements q<o0, Float, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f72439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ float f72440b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3409md f72441c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(InterfaceC3409md interfaceC3409md, Continuation<? super c> continuation) {
            super(3, continuation);
            this.f72441c = interfaceC3409md;
        }

        public final Object c(o0 o0Var, float f11, Continuation<? super j0> continuation) {
            c cVar = new c(this.f72441c, continuation);
            cVar.f72440b = f11;
            return cVar.invokeSuspend(j0.f45804a);
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ Object invoke(o0 o0Var, Float f11, Continuation<? super j0> continuation) {
            return c(o0Var, f11.floatValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            float f11 = this.f72440b;
            Object objF = q30.b.f();
            int i11 = this.f72439a;
            if (i11 == 0) {
                v.b(obj);
                C3454pd state = this.f72441c.getState();
                a0<Float> a0VarC = this.f72441c.c();
                i2.k<Float> kVarD = this.f72441c.d();
                this.f72440b = f11;
                this.f72439a = 1;
                if (C3096n1.q(state, f11, a0VarC, kVarD, this) == objF) {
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

    /* JADX INFO: renamed from: tb0.n1$d */
    /* JADX INFO: compiled from: FlexibleTopBar.kt */
    @f(c = "nl.kruidvat.customer.app.ui.common.FlexibleTopBarKt", f = "FlexibleTopBar.kt", l = {145, 161}, m = "settleAppBar", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f72442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f72443b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f72444c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f72445d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f72446e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f72447f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f72448g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f72449h;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f72448g = obj;
            this.f72449h |= Integer.MIN_VALUE;
            return C3096n1.q(null, 0.0f, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [v3.md] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [v3.md] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(o4.m r30, kotlin.C3026g1 r31, kotlin.InterfaceC3409md r32, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r33, kotlin.InterfaceC3901q r34, final int r35, final int r36) {
        /*
            Method dump skipped, instruction units count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3096n1.f(o4.m, tb0.g1, v3.md, z30.p, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float g(InterfaceC3827f2 interfaceC3827f2) {
        return interfaceC3827f2.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(InterfaceC3827f2 interfaceC3827f2, float f11) {
        interfaceC3827f2.J(f11);
    }

    private static final long i(InterfaceC3928t5<r1> interfaceC3928t5) {
        return interfaceC3928t5.getValue().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(InterfaceC3409md interfaceC3409md, float f11) {
        interfaceC3409md.getState().l(interfaceC3409md.getState().h() + f11);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(p pVar, o4.m mVar, InterfaceC3409md interfaceC3409md, InterfaceC3827f2 interfaceC3827f2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2014866264, i11, -1, "nl.kruidvat.customer.app.ui.common.FlexibleTopBar.<anonymous> (FlexibleTopBar.kt:101)");
            }
            boolean zX = interfaceC3901q.X(interfaceC3409md);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new b(interfaceC3409md, interfaceC3827f2);
                interfaceC3901q.w(objE);
            }
            InterfaceC2455v0 interfaceC2455v0 = (InterfaceC2455v0) objE;
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVar);
            g.Companion companion = g.INSTANCE;
            z30.a<g> aVarB = companion.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            pVar.invoke(interfaceC3901q, 0);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(o4.m mVar, C3026g1 c3026g1, InterfaceC3409md interfaceC3409md, p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, c3026g1, interfaceC3409md, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final long p(ColorScheme applyTonalElevation, long j11, float f11) {
        s.i(applyTonalElevation, "$this$applyTonalElevation");
        return r1.p(j11, applyTonalElevation.getSurface()) ? t(applyTonalElevation, f11) : j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00de, code lost:
    
        if (i2.a2.v(r4, r27, false, r7, r8, 2, null) == r12) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object q(kotlin.C3454pd r25, float r26, i2.a0<java.lang.Float> r27, i2.k<java.lang.Float> r28, kotlin.coroutines.Continuation<? super l6.z> r29) {
        /*
            Method dump skipped, instruction units count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3096n1.q(v3.pd, float, i2.a0, i2.k, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(k0 k0Var, C3454pd c3454pd, k0 k0Var2, j animateDecay) {
        s.i(animateDecay, "$this$animateDecay");
        float fFloatValue = ((Number) animateDecay.e()).floatValue() - k0Var.f45119a;
        float fH = c3454pd.h();
        c3454pd.l(fH + fFloatValue);
        float fAbs = Math.abs(fH - c3454pd.h());
        k0Var.f45119a = ((Number) animateDecay.e()).floatValue();
        k0Var2.f45119a = ((Number) animateDecay.f()).floatValue();
        if (Math.abs(fFloatValue - fAbs) > 0.5f) {
            animateDecay.a();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(C3454pd c3454pd, j animateTo) {
        s.i(animateTo, "$this$animateTo");
        c3454pd.l(((Number) animateTo.e()).floatValue());
        return j0.f45804a;
    }

    public static final long t(ColorScheme surfaceColorAtElevation, float f11) {
        s.i(surfaceColorAtElevation, "$this$surfaceColorAtElevation");
        if (i.l(f11, i.j(0))) {
            return surfaceColorAtElevation.getSurface();
        }
        return t1.g(r1.n(surfaceColorAtElevation.getSurfaceTint(), ((((float) Math.log(f11 + 1)) * 4.5f) + 2.0f) / 100.0f, 0.0f, 0.0f, 0.0f, 14, null), surfaceColorAtElevation.getSurface());
    }
}
