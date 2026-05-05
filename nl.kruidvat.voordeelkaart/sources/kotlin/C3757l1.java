package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import f70.p0;
import i2.a2;
import i2.k;
import java.util.Map;
import k4.v;
import kotlin.AbstractC2370a;
import kotlin.C3804c0;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2541f2;
import kotlin.InterfaceC3676o1;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.k0;
import l30.j0;
import l6.d;
import l6.e;
import l6.i;
import q2.o;
import z30.p;

/* JADX INFO: renamed from: y2.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PagerState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000_\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\n*\u0001$\u001a1\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0014\u0010\n\u001a\u00020\t*\u00020\u0006H\u0080@¢\u0006\u0004\b\n\u0010\u000b\u001a\u0014\u0010\f\u001a\u00020\t*\u00020\u0006H\u0080@¢\u0006\u0004\b\f\u0010\u000b\u001a\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0012\u001a\u00020\u000e*\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001aL\u0010\u001c\u001a\u00020\t*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00022\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u00172\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\u0019H\u0082@¢\u0006\u0004\b\u001c\u0010\u001d\"\u001a\u0010#\u001a\u00020\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&\"\u001a\u0010,\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"", "initialPage", "", "initialPageOffsetFraction", "Lkotlin/Function0;", "pageCount", "Ly2/h1;", "n", "(IFLz30/a;Lz3/q;II)Ly2/h1;", "Ll30/j0;", "h", "(Ly2/h1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "Ly2/f0;", "", "j", "(Ly2/f0;I)J", "Ly2/t0;", "k", "(Ly2/t0;I)J", "Lx2/o1;", "targetPage", "targetPageOffsetToSnappedPosition", "Li2/k;", "animationSpec", "Lkotlin/Function2;", "Lp2/f2;", "updateTargetPage", "f", "(Lx2/o1;IFLi2/k;Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll6/i;", "a", "F", "l", "()F", "DefaultPositionThreshold", "y2/l1$b", "b", "Ly2/l1$b;", "UnitDensity", "c", "Ly2/t0;", "m", "()Ly2/t0;", "EmptyLayoutInfo", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3757l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f88736a = i.j(56);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f88737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C3775t0 f88738c;

    /* JADX INFO: renamed from: y2.l1$b */
    /* JADX INFO: compiled from: PagerState.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"y2/l1$b", "Ll6/e;", "", "a", "F", "getDensity", "()F", "density", "b", "N1", "fontScale", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final float density = 1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final float fontScale = 1.0f;

        b() {
        }

        @Override // l6.m
        /* JADX INFO: renamed from: N1, reason: from getter */
        public float getFontScale() {
            return this.fontScale;
        }

        @Override // l6.e
        public float getDensity() {
            return this.density;
        }
    }

    static {
        b bVar = new b();
        f88737b = bVar;
        f88738c = new C3775t0(u.n(), 0, 0, 0, EnumC2622y1.Horizontal, 0, 0, false, 0, null, null, 0.0f, 0, false, o.a.f62383a, new a(), false, null, null, p0.a(p30.i.f60821a), bVar, d.b(0, 0, 0, 0, 15, null), 393216, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object f(final InterfaceC3676o1 interfaceC3676o1, int i11, float f11, k<Float> kVar, p<? super InterfaceC2541f2, ? super Integer, j0> pVar, Continuation<? super j0> continuation) {
        pVar.invoke(interfaceC3676o1, kotlin.coroutines.jvm.internal.b.d(i11));
        boolean z11 = i11 > interfaceC3676o1.g();
        int iB = (interfaceC3676o1.b() - interfaceC3676o1.g()) + 1;
        if (((z11 && i11 > interfaceC3676o1.b()) || (!z11 && i11 < interfaceC3676o1.g())) && Math.abs(i11 - interfaceC3676o1.g()) >= 3) {
            interfaceC3676o1.c(z11 ? f40.k.f(i11 - iB, interfaceC3676o1.g()) : f40.k.j(iB + i11, interfaceC3676o1.g()), 0);
        }
        float fH = InterfaceC3676o1.h(interfaceC3676o1, i11, 0, 2, null) + f11;
        final k0 k0Var = new k0();
        Object objM = a2.m(0.0f, fH, 0.0f, kVar, new p() { // from class: y2.k1
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return C3757l1.g(k0Var, interfaceC3676o1, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
            }
        }, continuation, 4, null);
        return objM == q30.b.f() ? objM : j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(k0 k0Var, InterfaceC3676o1 interfaceC3676o1, float f11, float f12) {
        k0Var.f45119a += interfaceC3676o1.d(f11 - k0Var.f45119a);
        return j0.f45804a;
    }

    public static final Object h(AbstractC3745h1 abstractC3745h1, Continuation<? super j0> continuation) {
        if (abstractC3745h1.A() + 1 >= abstractC3745h1.N()) {
            return j0.f45804a;
        }
        Object objP = AbstractC3745h1.p(abstractC3745h1, abstractC3745h1.A() + 1, 0.0f, null, continuation, 6, null);
        return objP == q30.b.f() ? objP : j0.f45804a;
    }

    public static final Object i(AbstractC3745h1 abstractC3745h1, Continuation<? super j0> continuation) {
        if (abstractC3745h1.A() - 1 < 0) {
            return j0.f45804a;
        }
        Object objP = AbstractC3745h1.p(abstractC3745h1, abstractC3745h1.A() - 1, 0.0f, null, continuation, 6, null);
        return objP == q30.b.f() ? objP : j0.f45804a;
    }

    public static final long j(InterfaceC3738f0 interfaceC3738f0, int i11) {
        long pageSpacing = (((((long) i11) * ((long) (interfaceC3738f0.getPageSpacing() + interfaceC3738f0.getPageSize()))) + ((long) interfaceC3738f0.h())) + ((long) interfaceC3738f0.getAfterContentPadding())) - ((long) interfaceC3738f0.getPageSpacing());
        int iA = (int) (interfaceC3738f0.getOrientation() == EnumC2622y1.Horizontal ? interfaceC3738f0.a() >> 32 : interfaceC3738f0.a() & 4294967295L);
        return f40.k.g(pageSpacing - ((long) (iA - f40.k.n(interfaceC3738f0.getSnapPosition().a(iA, interfaceC3738f0.getPageSize(), interfaceC3738f0.h(), interfaceC3738f0.getAfterContentPadding(), i11 - 1, i11), 0, iA))), 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long k(C3775t0 c3775t0, int i11) {
        int iA = (int) (c3775t0.getOrientation() == EnumC2622y1.Horizontal ? c3775t0.a() >> 32 : c3775t0.a() & 4294967295L);
        return f40.k.n(c3775t0.getSnapPosition().a(iA, c3775t0.getPageSize(), c3775t0.h(), c3775t0.getAfterContentPadding(), 0, i11), 0, iA);
    }

    public static final float l() {
        return f88736a;
    }

    public static final C3775t0 m() {
        return f88738c;
    }

    public static final AbstractC3745h1 n(final int i11, final float f11, final z30.a<Integer> aVar, InterfaceC3901q interfaceC3901q, int i12, int i13) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            f11 = 0.0f;
        }
        if (C3804c0.m()) {
            C3804c0.q(-1210768637, i12, -1, "androidx.compose.foundation.pager.rememberPagerState (PagerState.kt:93)");
        }
        Object[] objArr = new Object[0];
        v<C3734e, ?> vVarA = C3734e.INSTANCE.a();
        boolean z11 = true;
        boolean z12 = ((((i12 & 14) ^ 6) > 4 && interfaceC3901q.d(i11)) || (i12 & 6) == 4) | ((((i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.c(f11)) || (i12 & 48) == 32);
        if ((((i12 & 896) ^ 384) <= 256 || !interfaceC3901q.X(aVar)) && (i12 & 384) != 256) {
            z11 = false;
        }
        boolean z13 = z12 | z11;
        Object objE = interfaceC3901q.E();
        if (z13 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: y2.j1
                @Override // z30.a
                public final Object invoke() {
                    return C3757l1.o(i11, f11, aVar);
                }
            };
            interfaceC3901q.w(objE);
        }
        C3734e c3734e = (C3734e) k4.d.e(objArr, vVarA, (z30.a) objE, interfaceC3901q, 0);
        c3734e.G0().setValue(aVar);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3734e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3734e o(int i11, float f11, z30.a aVar) {
        return new C3734e(i11, f11, aVar);
    }

    /* JADX INFO: renamed from: y2.l1$a */
    /* JADX INFO: compiled from: PagerState.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\u000b\u0010\tR,\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\r8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u000f\u0012\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"y2/l1$a", "Ll5/w0;", "Ll30/j0;", "m", "()V", "", "a", "I", "c", "()I", OTUXParamsKeys.OT_UX_WIDTH, "b", OTUXParamsKeys.OT_UX_HEIGHT, "", "Ll5/a;", "Ljava/util/Map;", "l", "()Ljava/util/Map;", "getAlignmentLines$annotations", "alignmentLines", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC2458w0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int width;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int height;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final Map<AbstractC2370a, Integer> alignmentLines = r0.i();

        a() {
        }

        @Override // kotlin.InterfaceC2458w0
        /* JADX INFO: renamed from: b, reason: from getter */
        public int getF46043b() {
            return this.height;
        }

        @Override // kotlin.InterfaceC2458w0
        /* JADX INFO: renamed from: c, reason: from getter */
        public int getF46042a() {
            return this.width;
        }

        @Override // kotlin.InterfaceC2458w0
        public Map<AbstractC2370a, Integer> l() {
            return this.alignmentLines;
        }

        @Override // kotlin.InterfaceC2458w0
        public void m() {
        }
    }
}
