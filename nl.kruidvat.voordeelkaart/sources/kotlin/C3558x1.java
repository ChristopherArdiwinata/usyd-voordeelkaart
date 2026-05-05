package kotlin;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.adyen.threeds2.R;
import f70.o0;
import h5.h0;
import h5.t0;
import i2.a0;
import kotlin.C2207g1;
import kotlin.C2535e1;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2550h1;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import t2.j;
import t2.q3;
import t2.s4;
import t2.t3;
import t2.u3;
import t2.y;
import u5.g0;
import u5.i0;
import u5.w;
import v4.r1;
import w3.l1;
import x5.TextStyle;
import y3.u;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: v3.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0017¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002"}, d2 = {"Lv3/x1;", "Lv3/v7;", "<init>", "()V", "Lv3/w7;", "Ll30/j0;", "a", "(Lv3/w7;Lz3/q;I)V", "Lv4/r1;", "targetColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3558x1 implements InterfaceC3536v7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3558x1 f79655a = new C3558x1();

    /* JADX INFO: renamed from: v3.x1$a */
    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f79656a = new a();

        a() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h0 h0Var, Continuation<? super j0> continuation) {
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.x1$b */
    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3550w7 f79657a;

        b(C3550w7 c3550w7) {
            this.f79657a = c3550w7;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1658896622, i11, -1, "androidx.compose.material3.DefaultSingleRowTopAppBarOverride.SingleRowTopAppBar.<anonymous> (AppBar.kt:2537)");
            }
            j.e eVarF = j.f70622a.f();
            e.c cVarI = e.INSTANCE.i();
            q<t3, InterfaceC3901q, Integer, j0> qVarA = this.f79657a.a();
            m.Companion companion = m.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0B = q3.b(eVarF, cVarI, interfaceC3901q, 54);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, companion);
            g.Companion companion2 = g.INSTANCE;
            z30.a<g> aVarB = companion2.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            p<g, Integer, j0> pVarC = companion2.c();
            if (interfaceC3901qC.getInserting() || !s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            qVarA.invoke(u3.f70811a, interfaceC3901q, 6);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: v3.x1$c */
    /* JADX INFO: compiled from: AppBar.kt */
    @f(c = "androidx.compose.material3.DefaultSingleRowTopAppBarOverride$SingleRowTopAppBar$appBarDragModifier$2$1", f = "AppBar.kt", l = {2555}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf70/o0;", "", "velocity", "Ll30/j0;", "<anonymous>", "(Lf70/o0;F)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements q<o0, Float, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f79658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ float f79659b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C3550w7 f79660c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(C3550w7 c3550w7, Continuation<? super c> continuation) {
            super(3, continuation);
            this.f79660c = c3550w7;
        }

        public final Object c(o0 o0Var, float f11, Continuation<? super j0> continuation) {
            c cVar = new c(this.f79660c, continuation);
            cVar.f79659b = f11;
            return cVar.invokeSuspend(j0.f45804a);
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ Object invoke(o0 o0Var, Float f11, Continuation<? super j0> continuation) {
            return c(o0Var, f11.floatValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f79658a;
            if (i11 == 0) {
                v.b(obj);
                float f11 = this.f79659b;
                C3454pd state = this.f79660c.getScrollBehavior().getState();
                a0<Float> a0VarC = this.f79660c.getScrollBehavior().c();
                i2.k<Float> kVarD = this.f79660c.getScrollBehavior().d();
                this.f79658a = 1;
                if (C3246c0.K(state, f11, a0VarC, kVarD, this) == objF) {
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

    /* JADX INFO: renamed from: v3.x1$d */
    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d implements z30.a<r1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3550w7 f79661a;

        d(C3550w7 c3550w7) {
            this.f79661a = c3550w7;
        }

        public final long a() {
            C3454pd state;
            InterfaceC3409md scrollBehavior = this.f79661a.getScrollBehavior();
            return this.f79661a.getColors().a(((scrollBehavior == null || (state = scrollBehavior.getState()) == null) ? 0.0f : state.j()) > 0.01f ? 1.0f : 0.0f);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ r1 invoke() {
            return r1.j(a());
        }
    }

    private C3558x1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float h(C3550w7 c3550w7) {
        C3454pd state;
        InterfaceC3409md scrollBehavior = c3550w7.getScrollBehavior();
        if (scrollBehavior == null || (state = scrollBehavior.getState()) == null) {
            return 0.0f;
        }
        return state.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float i() {
        return 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(C3558x1 c3558x1, C3550w7 c3550w7, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        c3558x1.a(c3550w7, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    private static final long k(InterfaceC3928t5<r1> interfaceC3928t5) {
        return interfaceC3928t5.getValue().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(C3550w7 c3550w7, float f11) {
        C3454pd state = c3550w7.getScrollBehavior().getState();
        state.l(state.h() + f11);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(InterfaceC3928t5 interfaceC3928t5, x4.f fVar) {
        long value = ((r1) interfaceC3928t5.getValue()).getValue();
        if (!r1.p(value, r1.INSTANCE.h())) {
            x4.f.i0(fVar, value, 0L, 0L, 0.0f, null, null, 0, R.styleable.AppCompatTheme_windowNoTitle, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(i0 i0Var) {
        g0.E0(i0Var, true);
        return j0.f45804a;
    }

    @Override // kotlin.InterfaceC3536v7
    public void a(final C3550w7 c3550w7, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        m mVarG;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(2137486921);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(c3550w7) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2137486921, i12, -1, "androidx.compose.material3.DefaultSingleRowTopAppBarOverride.SingleRowTopAppBar (AppBar.kt:2510)");
            }
            if (Float.isNaN(c3550w7.getExpandedHeight()) || (Float.floatToRawIntBits(c3550w7.getExpandedHeight()) & Integer.MAX_VALUE) >= 2139095040) {
                throw new IllegalArgumentException("The expandedHeight is expected to be specified and finite");
            }
            boolean zX = interfaceC3901qJ.X(c3550w7.getColors()) | interfaceC3901qJ.X(c3550w7.getScrollBehavior());
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = C3837g5.e(new d(c3550w7));
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3928t5<r1> interfaceC3928t5A = C2207g1.a(k((InterfaceC3928t5) objE), C3296f5.b(u.DefaultEffects, interfaceC3901qJ, 6), null, null, interfaceC3901qJ, 0, 12);
            h4.f fVarE = h4.m.e(-1658896622, true, new b(c3550w7), interfaceC3901qJ, 54);
            if (c3550w7.getScrollBehavior() == null || c3550w7.getScrollBehavior().getIsPinned()) {
                interfaceC3901qJ.Y(690108113);
                interfaceC3901qJ.R();
                mVarG = m.INSTANCE;
            } else {
                interfaceC3901qJ.Y(689467622);
                m.Companion companion = m.INSTANCE;
                EnumC2622y1 enumC2622y1 = EnumC2622y1.Vertical;
                int i13 = i12 & 14;
                boolean z11 = i13 == 4;
                Object objE2 = interfaceC3901qJ.E();
                if (z11 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new l() { // from class: v3.r1
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return C3558x1.l(c3550w7, ((Float) obj).floatValue());
                        }
                    };
                    interfaceC3901qJ.w(objE2);
                }
                InterfaceC2550h1 interfaceC2550h1H = C2535e1.h((l) objE2, interfaceC3901qJ, 0);
                boolean z12 = i13 == 4;
                Object objE3 = interfaceC3901qJ.E();
                if (z12 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new c(c3550w7, null);
                    interfaceC3901qJ.w(objE3);
                }
                mVarG = C2535e1.g(companion, interfaceC2550h1H, enumC2622y1, false, null, false, null, (q) objE3, false, 188, null);
                interfaceC3901qJ.R();
            }
            m mVarX = c3550w7.getModifier().x(mVarG);
            boolean zX2 = interfaceC3901qJ.X(interfaceC3928t5A);
            Object objE4 = interfaceC3901qJ.E();
            if (zX2 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                objE4 = new l() { // from class: v3.s1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C3558x1.m(interfaceC3928t5A, (x4.f) obj);
                    }
                };
                interfaceC3901qJ.w(objE4);
            }
            m mVarB = s4.k.b(mVarX, (l) objE4);
            Object objE5 = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
            if (objE5 == companion2.a()) {
                objE5 = new l() { // from class: v3.t1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C3558x1.n((i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE5);
            }
            m mVarD = w.d(mVarB, false, (l) objE5, 1, null);
            j0 j0Var = j0.f45804a;
            Object objE6 = interfaceC3901qJ.E();
            if (objE6 == companion2.a()) {
                objE6 = a.f79656a;
                interfaceC3901qJ.w(objE6);
            }
            m mVarC = t0.c(mVarD, j0Var, (PointerInputEventHandler) objE6);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(e.INSTANCE.o(), false);
            int iA = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = k.e(interfaceC3901qJ, mVarC);
            g.Companion companion3 = g.INSTANCE;
            z30.a<g> aVarB = companion3.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            p<g, Integer, j0> pVarC = companion3.c();
            if (interfaceC3901qC.getInserting() || !s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            y yVar = y.f70889a;
            m mVarG2 = C3246c0.G(s4.f.b(s4.c(m.INSTANCE, c3550w7.getWindowInsets())), c3550w7.getScrollBehavior());
            boolean z13 = (i12 & 14) == 4;
            Object objE7 = interfaceC3901qJ.E();
            if (z13 || objE7 == companion2.a()) {
                objE7 = new l1() { // from class: v3.u1
                    @Override // w3.l1
                    public final float invoke() {
                        return C3558x1.h(c3550w7);
                    }
                };
                interfaceC3901qJ.w(objE7);
            }
            l1 l1Var = (l1) objE7;
            long navigationIconContentColor = c3550w7.getColors().getNavigationIconContentColor();
            long titleContentColor = c3550w7.getColors().getTitleContentColor();
            long actionIconContentColor = c3550w7.getColors().getActionIconContentColor();
            long subtitleContentColor = c3550w7.getColors().getSubtitleContentColor();
            p<InterfaceC3901q, Integer, j0> pVarI = c3550w7.i();
            TextStyle titleTextStyle = c3550w7.getTitleTextStyle();
            p<InterfaceC3901q, Integer, j0> pVarG = c3550w7.g();
            TextStyle subtitleTextStyle = c3550w7.getSubtitleTextStyle();
            j.f fVarE2 = j.f70622a.e();
            e.b titleHorizontalAlignment = c3550w7.getTitleHorizontalAlignment();
            p<InterfaceC3901q, Integer, j0> pVarE = c3550w7.e();
            float expandedHeight = c3550w7.getExpandedHeight();
            Object objE8 = interfaceC3901qJ.E();
            if (objE8 == companion2.a()) {
                objE8 = new z30.a() { // from class: v3.v1
                    @Override // z30.a
                    public final Object invoke() {
                        return Float.valueOf(C3558x1.i());
                    }
                };
                interfaceC3901qJ.w(objE8);
            }
            C3246c0.v(mVarG2, l1Var, navigationIconContentColor, titleContentColor, subtitleContentColor, actionIconContentColor, pVarI, titleTextStyle, pVarG, subtitleTextStyle, (z30.a) objE8, fVarE2, titleHorizontalAlignment, 0, false, pVarE, fVarE, expandedHeight, interfaceC3901qJ, 0, 1600566);
            interfaceC3901qJ = interfaceC3901qJ;
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: v3.w1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3558x1.j(this.f79606a, c3550w7, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
