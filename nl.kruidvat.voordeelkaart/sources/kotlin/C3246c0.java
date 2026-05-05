package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import i2.CubicBezierEasing;
import k4.v;
import kotlin.AbstractC3870l3;
import kotlin.C2387e0;
import kotlin.C2416l1;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.k0;
import l30.j0;
import l6.i;
import l6.s;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import t2.e3;
import t2.f0;
import t2.j;
import t2.o4;
import t2.y;
import u5.i0;
import u5.w;
import v4.c3;
import v4.d3;
import v4.r1;
import w3.a2;
import w3.l1;
import x5.TextStyle;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: v3.c0, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\u001aw\u0010\u0011\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aw\u0010\u0013\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0012\u001a-\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0093\u0001\u0010!\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0003¢\u0006\u0004\b!\u0010\"\u001a\u001d\u0010#\u001a\u00020\u0003*\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b#\u0010$\u001a¿\u0001\u00104\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\u0006\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020'2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u001e\u001a\u00020\u001b2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00140\u00002\u0006\u0010.\u001a\u00020-2\u0006\u0010 \u001a\u00020\u001f2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u0002012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u00103\u001a\u00020\tH\u0003¢\u0006\u0004\b4\u00105\u001a@\u0010=\u001a\u00020<2\u0006\u00106\u001a\u00020\u00182\u0006\u00107\u001a\u00020\u00142\u000e\u00109\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001082\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010:H\u0082@¢\u0006\u0004\b=\u0010>\"\u0014\u0010A\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@\"\u001a\u0010E\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u0010@\u001a\u0004\bC\u0010D\"\u0014\u0010G\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010@\"\u0014\u0010I\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010@\"&\u0010R\u001a\b\u0012\u0004\u0012\u00020K0J8\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\bL\u0010M\u0012\u0004\bP\u0010Q\u001a\u0004\bN\u0010O\"&\u0010W\u001a\b\u0012\u0004\u0012\u00020S0J8\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\bT\u0010M\u0012\u0004\bV\u0010Q\u001a\u0004\bU\u0010O\"\u001a\u0010]\u001a\u00020X8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0014\u0010_\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010@\"\u0014\u0010a\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010@\"\u0014\u0010c\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010@\"\u0014\u0010e\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010@¨\u0006g²\u0006\f\u0010f\u001a\u0002018\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "Ll30/j0;", OTUXParamsKeys.OT_UX_TITLE, "Lo4/m;", "modifier", "navigationIcon", "Lkotlin/Function1;", "Lt2/t3;", "actions", "Ll6/i;", "expandedHeight", "Lt2/o4;", "windowInsets", "Lv3/hd;", "colors", "Lv3/md;", "scrollBehavior", "u", "(Lz30/p;Lo4/m;Lz30/p;Lz30/q;FLt2/o4;Lv3/hd;Lv3/md;Lz3/q;II)V", "o", "", "initialHeightOffsetLimit", "initialHeightOffset", "initialContentOffset", "Lv3/pd;", "I", "(FFFLz3/q;II)Lv3/pd;", "Lx5/b4;", "titleTextStyle", "subtitle", "subtitleTextStyle", "Lo4/e$b;", "titleHorizontalAlignment", "s", "(Lo4/m;Lz30/p;Lx5/b4;Lz30/p;Lx5/b4;Lo4/e$b;Lz30/p;Lz30/q;FLt2/o4;Lv3/hd;Lv3/md;Lz3/q;III)V", "G", "(Lo4/m;Lv3/md;)Lo4/m;", "Lw3/l1;", "scrolledOffset", "Lv4/r1;", "navigationIconContentColor", "titleContentColor", "subtitleContentColor", "actionIconContentColor", "titleAlpha", "Lt2/j$m;", "titleVerticalArrangement", "", "titleBottomPadding", "", "hideTitleSemantics", OTUXParamsKeys.OT_UX_HEIGHT, "v", "(Lo4/m;Lw3/l1;JJJJLz30/p;Lx5/b4;Lz30/p;Lx5/b4;Lz30/a;Lt2/j$m;Lo4/e$b;IZLz30/p;Lz30/p;FLz3/q;II)V", "state", "velocity", "Li2/a0;", "flingAnimationSpec", "Li2/k;", "snapAnimationSpec", "Ll6/z;", "K", "(Lv3/pd;FLi2/a0;Li2/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "F", "BottomAppBarHorizontalPadding", "b", "getBottomAppBarVerticalPadding", "()F", "BottomAppBarVerticalPadding", "c", "FABHorizontalPadding", "d", "FABVerticalPadding", "Lz3/l3;", "Lv3/v7;", "e", "Lz3/l3;", "getLocalSingleRowTopAppBarOverride", "()Lz3/l3;", "getLocalSingleRowTopAppBarOverride$annotations", "()V", "LocalSingleRowTopAppBarOverride", "Lv3/qd;", "f", "getLocalTwoRowsTopAppBarOverride", "getLocalTwoRowsTopAppBarOverride$annotations", "LocalTwoRowsTopAppBarOverride", "Li2/y;", "g", "Li2/y;", "getTopTitleAlphaEasing", "()Li2/y;", "TopTitleAlphaEasing", "h", "MediumTitleBottomPadding", "i", "LargeTitleBottomPadding", "j", "TopAppBarHorizontalPadding", "k", "TopAppBarTitleInset", "touchExplorationServiceEnabled", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3246c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f77571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f77572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f77573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f77574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AbstractC3870l3<InterfaceC3536v7> f77575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AbstractC3870l3<InterfaceC3469qd> f77576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final CubicBezierEasing f77577g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f77578h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f77579i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f77580j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f77581k;

    /* JADX INFO: renamed from: v3.c0$a */
    /* JADX INFO: compiled from: AppBar.kt */
    @f(c = "androidx.compose.material3.AppBarKt", f = "AppBar.kt", l = {3464, 3480}, m = "settleAppBar")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f77582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f77583b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f77584c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f77585d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f77586e;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f77585d = obj;
            this.f77586e |= Integer.MIN_VALUE;
            return C3246c0.K(null, 0.0f, null, null, this);
        }
    }

    static {
        float f11 = 16;
        float f12 = 12;
        float fJ = i.j(i.j(f11) - i.j(f12));
        f77571a = fJ;
        float fJ2 = i.j(i.j(f11) - i.j(f12));
        f77572b = fJ2;
        f77573c = i.j(i.j(f11) - fJ);
        f77574d = i.j(i.j(f12) - fJ2);
        f77575e = C3881n0.h(null, new z30.a() { // from class: v3.u
            @Override // z30.a
            public final Object invoke() {
                return C3246c0.q();
            }
        }, 1, null);
        f77576f = C3881n0.h(null, new z30.a() { // from class: v3.v
            @Override // z30.a
            public final Object invoke() {
                return C3246c0.r();
            }
        }, 1, null);
        f77577g = new CubicBezierEasing(0.8f, 0.0f, 0.8f, 0.15f);
        f77578h = i.j(24);
        f77579i = i.j(28);
        float fJ3 = i.j(4);
        f77580j = fJ3;
        f77581k = i.j(i.j(f11) - fJ3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(m mVar, l1 l1Var, long j11, long j12, long j13, long j14, p pVar, TextStyle textStyle, p pVar2, TextStyle textStyle2, z30.a aVar, j.m mVar2, e.b bVar, int i11, boolean z11, p pVar3, p pVar4, float f11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        v(mVar, l1Var, j11, j12, j13, j14, pVar, textStyle, pVar2, textStyle2, aVar, mVar2, bVar, i11, z11, pVar3, pVar4, f11, interfaceC3901q, C3905q3.a(i12 | 1), C3905q3.a(i13));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(p pVar, m mVar, p pVar2, q qVar, float f11, o4 o4Var, C3334hd c3334hd, InterfaceC3409md interfaceC3409md, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        u(pVar, mVar, pVar2, qVar, f11, o4Var, c3334hd, interfaceC3409md, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m G(m mVar, InterfaceC3409md interfaceC3409md) {
        final C3454pd state;
        m mVarA;
        return (interfaceC3409md == null || (state = interfaceC3409md.getState()) == null || (mVarA = C2416l1.a(mVar, new l() { // from class: v3.s
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3246c0.H(state, (s) obj);
            }
        })) == null) ? mVar : mVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H(C3454pd c3454pd, s sVar) {
        c3454pd.m(-(((int) (sVar.getPackedValue() & 4294967295L)) - c3454pd.h()));
        return j0.f45804a;
    }

    public static final C3454pd I(final float f11, final float f12, final float f13, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 1) != 0) {
            f11 = -3.4028235E38f;
        }
        if ((i12 & 2) != 0) {
            f12 = 0.0f;
        }
        if ((i12 & 4) != 0) {
            f13 = 0.0f;
        }
        if (C3804c0.m()) {
            C3804c0.q(1801969826, i11, -1, "androidx.compose.material3.rememberTopAppBarState (AppBar.kt:1857)");
        }
        Object[] objArr = new Object[0];
        v<C3454pd, ?> vVarA = C3454pd.INSTANCE.a();
        boolean z11 = true;
        boolean z12 = ((((i11 & 14) ^ 6) > 4 && interfaceC3901q.c(f11)) || (i11 & 6) == 4) | ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.c(f12)) || (i11 & 48) == 32);
        if ((((i11 & 896) ^ 384) <= 256 || !interfaceC3901q.c(f13)) && (i11 & 384) != 256) {
            z11 = false;
        }
        boolean z13 = z12 | z11;
        Object objE = interfaceC3901q.E();
        if (z13 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: v3.x
                @Override // z30.a
                public final Object invoke() {
                    return C3246c0.J(f11, f12, f13);
                }
            };
            interfaceC3901q.w(objE);
        }
        C3454pd c3454pd = (C3454pd) k4.d.e(objArr, vVarA, (z30.a) objE, interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3454pd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3454pd J(float f11, float f12, float f13) {
        return new C3454pd(f11, f12, f13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object K(kotlin.C3454pd r21, float r22, i2.a0<java.lang.Float> r23, i2.k<java.lang.Float> r24, kotlin.coroutines.Continuation<? super l6.z> r25) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3246c0.K(v3.pd, float, i2.a0, i2.k, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 L(k0 k0Var, C3454pd c3454pd, k0 k0Var2, i2.j jVar) {
        float fFloatValue = ((Number) jVar.e()).floatValue() - k0Var.f45119a;
        float fH = c3454pd.h();
        c3454pd.l(fH + fFloatValue);
        float fAbs = Math.abs(fH - c3454pd.h());
        k0Var.f45119a = ((Number) jVar.e()).floatValue();
        k0Var2.f45119a = ((Number) jVar.f()).floatValue();
        if (Math.abs(fFloatValue - fAbs) > 0.5f) {
            jVar.a();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 M(C3454pd c3454pd, i2.j jVar) {
        c3454pd.l(((Number) jVar.e()).floatValue());
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void o(final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r27, o4.m r28, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r29, z30.q<? super t2.t3, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r30, float r31, t2.o4 r32, kotlin.C3334hd r33, kotlin.InterfaceC3409md r34, kotlin.InterfaceC3901q r35, final int r36, final int r37) {
        /*
            Method dump skipped, instruction units count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3246c0.o(z30.p, o4.m, z30.p, z30.q, float, t2.o4, v3.hd, v3.md, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(p pVar, m mVar, p pVar2, q qVar, float f11, o4 o4Var, C3334hd c3334hd, InterfaceC3409md interfaceC3409md, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        o(pVar, mVar, pVar2, qVar, f11, o4Var, c3334hd, interfaceC3409md, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3536v7 q() {
        return C3558x1.f79655a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3469qd r() {
        return C3586z1.f79789a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void s(o4.m r31, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r32, final x5.TextStyle r33, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r34, final x5.TextStyle r35, final o4.e.b r36, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r37, final z30.q<? super t2.t3, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r38, final float r39, final t2.o4 r40, final kotlin.C3334hd r41, final kotlin.InterfaceC3409md r42, kotlin.InterfaceC3901q r43, final int r44, final int r45, final int r46) {
        /*
            Method dump skipped, instruction units count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3246c0.s(o4.m, z30.p, x5.b4, z30.p, x5.b4, o4.e$b, z30.p, z30.q, float, t2.o4, v3.hd, v3.md, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(m mVar, p pVar, TextStyle textStyle, p pVar2, TextStyle textStyle2, e.b bVar, p pVar3, q qVar, float f11, o4 o4Var, C3334hd c3334hd, InterfaceC3409md interfaceC3409md, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        s(mVar, pVar, textStyle, pVar2, textStyle2, bVar, pVar3, qVar, f11, o4Var, c3334hd, interfaceC3409md, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void u(final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r27, o4.m r28, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r29, z30.q<? super t2.t3, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r30, float r31, t2.o4 r32, kotlin.C3334hd r33, kotlin.InterfaceC3409md r34, kotlin.InterfaceC3901q r35, final int r36, final int r37) {
        /*
            Method dump skipped, instruction units count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3246c0.u(z30.p, o4.m, z30.p, z30.q, float, t2.o4, v3.hd, v3.md, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(final m mVar, final l1 l1Var, final long j11, final long j12, final long j13, final long j14, final p<? super InterfaceC3901q, ? super Integer, j0> pVar, final TextStyle textStyle, final p<? super InterfaceC3901q, ? super Integer, j0> pVar2, final TextStyle textStyle2, final z30.a<Float> aVar, final j.m mVar2, e.b bVar, final int i11, final boolean z11, final p<? super InterfaceC3901q, ? super Integer, j0> pVar3, final p<? super InterfaceC3901q, ? super Integer, j0> pVar4, final float f11, InterfaceC3901q interfaceC3901q, final int i12, final int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        e.b bVar2;
        InterfaceC3901q interfaceC3901q2;
        int i19;
        p<? super InterfaceC3901q, ? super Integer, j0> pVar5;
        int i21;
        int i22;
        m.Companion companion;
        float f12;
        m mVarA;
        boolean z12;
        m mVarA2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(126395868);
        if ((i12 & 6) == 0) {
            i14 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= (i12 & 64) == 0 ? interfaceC3901qJ.X(l1Var) : interfaceC3901qJ.G(l1Var) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i14 |= interfaceC3901qJ.e(j11) ? 256 : 128;
        }
        int i23 = i12 & 3072;
        int i24 = WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        if (i23 == 0) {
            i15 = i14 | (interfaceC3901qJ.e(j12) ? 2048 : 1024);
        } else {
            i15 = i14;
        }
        if ((i12 & 24576) == 0) {
            i15 |= interfaceC3901qJ.e(j13) ? 16384 : 8192;
        }
        int i25 = i12 & 196608;
        int i26 = WXMediaMessage.THUMB_LENGTH_LIMIT;
        if (i25 == 0) {
            i15 |= interfaceC3901qJ.e(j14) ? 131072 : 65536;
        }
        if ((i12 & 1572864) == 0) {
            i15 |= interfaceC3901qJ.G(pVar) ? 1048576 : 524288;
        }
        if ((i12 & 12582912) == 0) {
            i16 = 12582912;
            i15 |= interfaceC3901qJ.X(textStyle) ? 8388608 : 4194304;
        } else {
            i16 = 12582912;
        }
        if ((i12 & 100663296) == 0) {
            i15 |= interfaceC3901qJ.G(pVar2) ? 67108864 : 33554432;
        }
        if ((i12 & 805306368) == 0) {
            i15 |= interfaceC3901qJ.X(textStyle2) ? 536870912 : 268435456;
        }
        if ((i13 & 6) == 0) {
            i17 = i13 | (interfaceC3901qJ.G(aVar) ? 4 : 2);
        } else {
            i17 = i13;
        }
        if ((i13 & 48) == 0) {
            i17 |= interfaceC3901qJ.X(mVar2) ? 32 : 16;
        }
        if ((i13 & 384) == 0) {
            i17 |= interfaceC3901qJ.X(bVar) ? 256 : 128;
        }
        if ((i13 & 3072) == 0) {
            i18 = i11;
            if (interfaceC3901qJ.d(i18)) {
                i24 = 2048;
            }
            i17 |= i24;
        } else {
            i18 = i11;
        }
        if ((i13 & 24576) == 0) {
            i17 |= interfaceC3901qJ.b(z11) ? 16384 : 8192;
        }
        if ((i13 & 196608) == 0) {
            if (interfaceC3901qJ.G(pVar3)) {
                i26 = 131072;
            }
            i17 |= i26;
        }
        if ((i13 & 1572864) == 0) {
            i17 |= interfaceC3901qJ.G(pVar4) ? 1048576 : 524288;
        }
        if ((i13 & i16) == 0) {
            i17 |= interfaceC3901qJ.c(f11) ? 8388608 : 4194304;
        }
        int i27 = i17;
        if (interfaceC3901qJ.q(((i15 & 306783379) == 306783378 && (4793491 & i27) == 4793490) ? false : true, i15 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(126395868, i15, i27, "androidx.compose.material3.TopAppBarLayout (AppBar.kt:2994)");
            }
            int i28 = i27 & 896;
            boolean z13 = ((i15 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32 || ((i15 & 64) != 0 && interfaceC3901qJ.X(l1Var))) | ((i27 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32) | (i28 == 256) | ((i27 & 7168) == 2048) | ((29360128 & i27) == 8388608);
            Object objE = interfaceC3901qJ.E();
            if (z13 || objE == InterfaceC3901q.INSTANCE.a()) {
                i19 = i27;
                pVar5 = pVar3;
                i21 = i15;
                i22 = i28;
                C3394ld c3394ld = new C3394ld(l1Var, mVar2, bVar, i18, f11, null);
                bVar2 = bVar;
                interfaceC3901qJ.w(c3394ld);
                objE = c3394ld;
            } else {
                pVar5 = pVar3;
                i21 = i15;
                i19 = i27;
                i22 = i28;
                bVar2 = bVar;
            }
            C3394ld c3394ld2 = (C3394ld) objE;
            int iA = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = k.e(interfaceC3901qJ, mVar);
            g.Companion companion2 = g.INSTANCE;
            z30.a<g> aVarB = companion2.b();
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
            C3970z5.i(interfaceC3901qC, c3394ld2, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            p<g, Integer, j0> pVarC = companion2.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            m.Companion companion3 = m.INSTANCE;
            m mVarB = C2387e0.b(companion3, "navigationIcon");
            float f13 = f77580j;
            m mVarR = e3.r(mVarB, f13, 0.0f, 0.0f, 0.0f, 14, null);
            e.Companion companion4 = e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion4.o(), false);
            int iA2 = C3873m.a(interfaceC3901qJ, 0);
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            m mVarE2 = k.e(interfaceC3901qJ, mVarR);
            z30.a<g> aVarB2 = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB2);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            p<g, Integer, j0> pVarC2 = companion2.c();
            if (interfaceC3901qC2.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC2.E(), Integer.valueOf(iA2))) {
                interfaceC3901qC2.w(Integer.valueOf(iA2));
                interfaceC3901qC2.f(Integer.valueOf(iA2), pVarC2);
            }
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            y yVar = y.f70889a;
            C3877m3<r1> c3877m3D = C3412n1.a().d(r1.j(j11));
            int i29 = C3877m3.f91614i;
            C3881n0.c(c3877m3D, pVar5, interfaceC3901qJ, ((i19 >> 12) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | i29);
            interfaceC3901qJ.y();
            if (pVar2 != null) {
                interfaceC3901qJ.Y(-1360720648);
                m mVarP = e3.p(C2387e0.b(companion3, OTUXParamsKeys.OT_UX_TITLE), f13, 0.0f, 2, null);
                if (z11) {
                    interfaceC3901qJ.Y(510303260);
                    Object objE2 = interfaceC3901qJ.E();
                    if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                        objE2 = new l() { // from class: v3.a0
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return C3246c0.w((i0) obj);
                            }
                        };
                        interfaceC3901qJ.w(objE2);
                    }
                    mVarA2 = w.a(companion3, (l) objE2);
                    interfaceC3901qJ.R();
                } else {
                    interfaceC3901qJ.Y(510305197);
                    interfaceC3901qJ.R();
                    mVarA2 = companion3;
                }
                m mVarX = mVarP.x(mVarA2);
                z12 = (i19 & 14) == 4;
                Object objE3 = interfaceC3901qJ.E();
                if (z12 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new l() { // from class: v3.b0
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return C3246c0.x(aVar, (d3) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE3);
                }
                m mVarC = c3.c(mVarX, (l) objE3);
                InterfaceC2455v0 interfaceC2455v0A = f0.a(j.f70622a.k(), bVar2, interfaceC3901qJ, (i22 >> 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
                int iA3 = C3873m.a(interfaceC3901qJ, 0);
                InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
                m mVarE3 = k.e(interfaceC3901qJ, mVarC);
                z30.a<g> aVarB3 = companion2.b();
                if (interfaceC3901qJ.l() == null) {
                    C3873m.d();
                }
                interfaceC3901qJ.J();
                if (interfaceC3901qJ.getInserting()) {
                    interfaceC3901qJ.M(aVarB3);
                } else {
                    interfaceC3901qJ.u();
                }
                InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901qJ);
                C3970z5.i(interfaceC3901qC3, interfaceC2455v0A, companion2.d());
                C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion2.f());
                p<g, Integer, j0> pVarC3 = companion2.c();
                if (interfaceC3901qC3.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC3.E(), Integer.valueOf(iA3))) {
                    interfaceC3901qC3.w(Integer.valueOf(iA3));
                    interfaceC3901qC3.f(Integer.valueOf(iA3), pVarC3);
                }
                C3970z5.i(interfaceC3901qC3, mVarE3, companion2.e());
                t2.j0 j0Var = t2.j0.f70646a;
                int i31 = i21 >> 18;
                int i32 = i21 >> 12;
                a2.b(j12, textStyle, pVar, interfaceC3901qJ, ((i21 >> 9) & 14) | (i31 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | (i32 & 896));
                companion = companion3;
                f12 = f13;
                a2.b(j13, textStyle2, pVar2, interfaceC3901qJ, (i32 & 14) | ((i21 >> 24) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | (i31 & 896));
                interfaceC3901q2 = interfaceC3901qJ;
                interfaceC3901q2.y();
                interfaceC3901q2.R();
            } else {
                companion = companion3;
                f12 = f13;
                interfaceC3901q2 = interfaceC3901qJ;
                interfaceC3901q2.Y(-1359701523);
                m mVarP2 = e3.p(C2387e0.b(companion, OTUXParamsKeys.OT_UX_TITLE), f12, 0.0f, 2, null);
                if (z11) {
                    interfaceC3901q2.Y(510338172);
                    Object objE4 = interfaceC3901q2.E();
                    if (objE4 == InterfaceC3901q.INSTANCE.a()) {
                        objE4 = new l() { // from class: v3.p
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return C3246c0.y((i0) obj);
                            }
                        };
                        interfaceC3901q2.w(objE4);
                    }
                    mVarA = w.a(companion, (l) objE4);
                    interfaceC3901q2.R();
                } else {
                    interfaceC3901q2.Y(510340109);
                    interfaceC3901q2.R();
                    mVarA = companion;
                }
                m mVarX2 = mVarP2.x(mVarA);
                z12 = (i19 & 14) == 4;
                Object objE5 = interfaceC3901q2.E();
                if (z12 || objE5 == InterfaceC3901q.INSTANCE.a()) {
                    objE5 = new l() { // from class: v3.q
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return C3246c0.z(aVar, (d3) obj);
                        }
                    };
                    interfaceC3901q2.w(objE5);
                }
                m mVarC2 = c3.c(mVarX2, (l) objE5);
                InterfaceC2455v0 interfaceC2455v0I2 = t2.s.i(companion4.o(), false);
                int iA4 = C3873m.a(interfaceC3901q2, 0);
                InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901q2.t();
                m mVarE4 = k.e(interfaceC3901q2, mVarC2);
                z30.a<g> aVarB4 = companion2.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB4);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC4 = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC4, interfaceC2455v0I2, companion2.d());
                C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion2.f());
                p<g, Integer, j0> pVarC4 = companion2.c();
                if (interfaceC3901qC4.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC4.E(), Integer.valueOf(iA4))) {
                    interfaceC3901qC4.w(Integer.valueOf(iA4));
                    interfaceC3901qC4.f(Integer.valueOf(iA4), pVarC4);
                }
                C3970z5.i(interfaceC3901qC4, mVarE4, companion2.e());
                a2.b(j12, textStyle, pVar, interfaceC3901q2, ((i21 >> 9) & 14) | ((i21 >> 18) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | ((i21 >> 12) & 896));
                interfaceC3901q2.y();
                interfaceC3901q2.R();
            }
            m mVarR2 = e3.r(C2387e0.b(companion, "actionIcons"), 0.0f, 0.0f, f12, 0.0f, 11, null);
            InterfaceC2455v0 interfaceC2455v0I3 = t2.s.i(companion4.o(), false);
            int iA5 = C3873m.a(interfaceC3901q2, 0);
            InterfaceC3888o0 interfaceC3888o0T5 = interfaceC3901q2.t();
            m mVarE5 = k.e(interfaceC3901q2, mVarR2);
            z30.a<g> aVarB5 = companion2.b();
            if (interfaceC3901q2.l() == null) {
                C3873m.d();
            }
            interfaceC3901q2.J();
            if (interfaceC3901q2.getInserting()) {
                interfaceC3901q2.M(aVarB5);
            } else {
                interfaceC3901q2.u();
            }
            InterfaceC3901q interfaceC3901qC5 = C3970z5.c(interfaceC3901q2);
            C3970z5.i(interfaceC3901qC5, interfaceC2455v0I3, companion2.d());
            C3970z5.i(interfaceC3901qC5, interfaceC3888o0T5, companion2.f());
            p<g, Integer, j0> pVarC5 = companion2.c();
            if (interfaceC3901qC5.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC5.E(), Integer.valueOf(iA5))) {
                interfaceC3901qC5.w(Integer.valueOf(iA5));
                interfaceC3901qC5.f(Integer.valueOf(iA5), pVarC5);
            }
            C3970z5.i(interfaceC3901qC5, mVarE5, companion2.e());
            C3881n0.c(C3412n1.a().d(r1.j(j14)), pVar4, interfaceC3901q2, ((i19 >> 15) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | i29);
            interfaceC3901q2.y();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            bVar2 = bVar;
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            final e.b bVar3 = bVar2;
            interfaceC3878m4M.a(new p() { // from class: v3.r
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3246c0.A(mVar, l1Var, j11, j12, j13, j14, pVar, textStyle, pVar2, textStyle2, aVar, mVar2, bVar3, i11, z11, pVar3, pVar4, f11, i12, i13, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(i0 i0Var) {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(z30.a aVar, d3 d3Var) {
        d3Var.g(((Number) aVar.invoke()).floatValue());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(i0 i0Var) {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(z30.a aVar, d3 d3Var) {
        d3Var.g(((Number) aVar.invoke()).floatValue());
        return j0.f45804a;
    }
}
