package kotlin;

import com.adyen.threeds2.R;
import i2.a0;
import i2.k;
import kotlin.C2231o1;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import t2.o4;
import t2.r4;
import t2.y4;
import v4.r1;
import w3.d2;
import y3.a;
import y3.b;
import y3.c;
import y3.d;
import y3.e;
import y3.f;
import y3.u;

/* JADX INFO: renamed from: v3.jd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006JK\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJA\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0010\u0010\u0011JW\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010$\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b\u001e\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010'\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#R\u0017\u0010*\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b)\u0010#R\u0017\u0010,\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b+\u0010#R\u0017\u0010/\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b-\u0010!\u001a\u0004\b.\u0010#R\u0017\u00101\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b\u0010\u0010!\u001a\u0004\b0\u0010#R\u0017\u00103\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b2\u0010#R\u0017\u00105\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b\u000e\u0010!\u001a\u0004\b4\u0010#R\u0017\u00108\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b6\u0010!\u001a\u0004\b7\u0010#R\u0018\u0010;\u001a\u00020\u0004*\u0002098@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b(\u0010:R\u0011\u0010>\u001a\u00020<8G¢\u0006\u0006\u001a\u0004\b-\u0010=¨\u0006?"}, d2 = {"Lv3/jd;", "", "<init>", "()V", "Lv3/hd;", "h", "(Lz3/q;I)Lv3/hd;", "Lv4/r1;", "containerColor", "scrolledContainerColor", "navigationIconContentColor", "titleContentColor", "actionIconContentColor", "subtitleContentColor", "i", "(JJJJJJLz3/q;II)Lv3/hd;", "g", "(JJJJJLz3/q;II)Lv3/hd;", "Lv3/pd;", "state", "Lkotlin/Function0;", "", "canScroll", "Li2/k;", "", "snapAnimationSpec", "Li2/a0;", "flingAnimationSpec", "reverseLayout", "Lv3/md;", "b", "(Lv3/pd;Lz30/a;Li2/k;Li2/a0;ZLz3/q;II)Lv3/md;", "Ll6/i;", "F", "e", "()F", "TopAppBarExpandedHeight", "c", "getMediumAppBarCollapsedHeight-D9Ej5fM", "MediumAppBarCollapsedHeight", "d", "getMediumAppBarExpandedHeight-D9Ej5fM", "MediumAppBarExpandedHeight", "getMediumFlexibleAppBarWithoutSubtitleExpandedHeight-D9Ej5fM", "MediumFlexibleAppBarWithoutSubtitleExpandedHeight", "f", "getMediumFlexibleAppBarWithSubtitleExpandedHeight-D9Ej5fM", "MediumFlexibleAppBarWithSubtitleExpandedHeight", "getLargeAppBarCollapsedHeight-D9Ej5fM", "LargeAppBarCollapsedHeight", "getLargeAppBarExpandedHeight-D9Ej5fM", "LargeAppBarExpandedHeight", "getLargeFlexibleAppBarWithoutSubtitleExpandedHeight-D9Ej5fM", "LargeFlexibleAppBarWithoutSubtitleExpandedHeight", "j", "getLargeFlexibleAppBarWithSubtitleExpandedHeight-D9Ej5fM", "LargeFlexibleAppBarWithSubtitleExpandedHeight", "Lv3/c1;", "(Lv3/c1;)Lv3/hd;", "defaultTopAppBarColors", "Lt2/o4;", "(Lz3/q;I)Lt2/o4;", "windowInsets", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3364jd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3364jd f78397a = new C3364jd();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float TopAppBarExpandedHeight;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float MediumAppBarCollapsedHeight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float MediumAppBarExpandedHeight;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float MediumFlexibleAppBarWithoutSubtitleExpandedHeight;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float MediumFlexibleAppBarWithSubtitleExpandedHeight;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final float LargeAppBarCollapsedHeight;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final float LargeAppBarExpandedHeight;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final float LargeFlexibleAppBarWithoutSubtitleExpandedHeight;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final float LargeFlexibleAppBarWithSubtitleExpandedHeight;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f78407k = 0;

    static {
        e eVar = e.f88936a;
        TopAppBarExpandedHeight = eVar.a();
        MediumAppBarCollapsedHeight = eVar.a();
        MediumAppBarExpandedHeight = d.f88914a.a();
        c cVar = c.f88907a;
        MediumFlexibleAppBarWithoutSubtitleExpandedHeight = cVar.a();
        MediumFlexibleAppBarWithSubtitleExpandedHeight = cVar.b();
        LargeAppBarCollapsedHeight = eVar.a();
        LargeAppBarExpandedHeight = b.f88891a.a();
        a aVar = a.f88879a;
        LargeFlexibleAppBarWithoutSubtitleExpandedHeight = aVar.a();
        LargeFlexibleAppBarWithSubtitleExpandedHeight = aVar.b();
    }

    private C3364jd() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c() {
        return true;
    }

    public final InterfaceC3409md b(C3454pd c3454pd, z30.a<Boolean> aVar, k<Float> kVar, a0<Float> a0Var, boolean z11, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        InterfaceC3901q interfaceC3901q2;
        if ((i12 & 1) != 0) {
            interfaceC3901q2 = interfaceC3901q;
            c3454pd = C3246c0.I(0.0f, 0.0f, 0.0f, interfaceC3901q2, 0, 7);
        } else {
            interfaceC3901q2 = interfaceC3901q;
        }
        if ((i12 & 2) != 0) {
            Object objE = interfaceC3901q2.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: v3.id
                    @Override // z30.a
                    public final Object invoke() {
                        return Boolean.valueOf(C3364jd.c());
                    }
                };
                interfaceC3901q2.w(objE);
            }
            aVar = (z30.a) objE;
        }
        z30.a<Boolean> aVar2 = aVar;
        if ((i12 & 4) != 0) {
            kVar = C3296f5.b(u.DefaultEffects, interfaceC3901q2, 6);
        }
        if ((i12 & 8) != 0) {
            a0Var = C2231o1.b(interfaceC3901q2, 0);
        }
        if ((i12 & 16) != 0) {
            z11 = false;
        }
        if (C3804c0.m()) {
            C3804c0.q(53729710, i11, -1, "androidx.compose.material3.TopAppBarDefaults.enterAlwaysScrollBehavior (AppBar.kt:1762)");
        }
        boolean zX = ((((i11 & 14) ^ 6) > 4 && interfaceC3901q2.X(c3454pd)) || (i11 & 6) == 4) | ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q2.X(aVar2)) || (i11 & 48) == 32) | interfaceC3901q2.X(kVar) | interfaceC3901q2.X(a0Var) | ((((57344 & i11) ^ 24576) > 16384 && interfaceC3901q2.b(z11)) || (i11 & 24576) == 16384);
        Object objE2 = interfaceC3901q2.E();
        if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
            C3368k2 c3368k2 = new C3368k2(c3454pd, kVar, a0Var, aVar2, z11);
            interfaceC3901q2.w(c3368k2);
            objE2 = c3368k2;
        }
        C3368k2 c3368k22 = (C3368k2) objE2;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3368k22;
    }

    public final C3334hd d(ColorScheme colorScheme) {
        C3334hd defaultTopAppBarColorsCached = colorScheme.getDefaultTopAppBarColorsCached();
        if (defaultTopAppBarColorsCached != null) {
            return defaultTopAppBarColorsCached;
        }
        f fVar = f.f88940a;
        C3334hd c3334hd = new C3334hd(C3292f1.h(colorScheme, fVar.a()), C3292f1.h(colorScheme, fVar.c()), C3292f1.h(colorScheme, fVar.b()), C3292f1.h(colorScheme, fVar.e()), C3292f1.h(colorScheme, fVar.f()), C3292f1.h(colorScheme, fVar.d()), null);
        colorScheme.r0(c3334hd);
        return c3334hd;
    }

    public final float e() {
        return TopAppBarExpandedHeight;
    }

    public final o4 f(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(2143182847, i11, -1, "androidx.compose.material3.TopAppBarDefaults.<get-windowInsets> (AppBar.kt:1526)");
        }
        o4 o4VarA = d2.a(o4.INSTANCE, interfaceC3901q, 6);
        y4.Companion companion = y4.INSTANCE;
        o4 o4VarI = r4.i(o4VarA, y4.l(companion.f(), companion.g()));
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return o4VarI;
    }

    @l30.e
    public final C3334hd g(long j11, long j12, long j13, long j14, long j15, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        long jH = (i12 & 1) != 0 ? r1.INSTANCE.h() : j11;
        long jH2 = (i12 & 2) != 0 ? r1.INSTANCE.h() : j12;
        long jH3 = (i12 & 4) != 0 ? r1.INSTANCE.h() : j13;
        long jH4 = (i12 & 8) != 0 ? r1.INSTANCE.h() : j14;
        long jH5 = (i12 & 16) != 0 ? r1.INSTANCE.h() : j15;
        if (C3804c0.m()) {
            C3804c0.q(-582474442, i11, -1, "androidx.compose.material3.TopAppBarDefaults.mediumTopAppBarColors (AppBar.kt:1620)");
        }
        C3334hd c3334hdC = C3334hd.c(d(C3294f3.f77854a.a(interfaceC3901q, 6)), jH, jH2, jH3, jH4, jH5, 0L, 32, null);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3334hdC;
    }

    public final C3334hd h(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1388520854, i11, -1, "androidx.compose.material3.TopAppBarDefaults.topAppBarColors (AppBar.kt:1444)");
        }
        C3334hd c3334hdD = d(C3294f3.f77854a.a(interfaceC3901q, 6));
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3334hdD;
    }

    public final C3334hd i(long j11, long j12, long j13, long j14, long j15, long j16, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        long jH = (i12 & 1) != 0 ? r1.INSTANCE.h() : j11;
        long jH2 = (i12 & 2) != 0 ? r1.INSTANCE.h() : j12;
        long jH3 = (i12 & 4) != 0 ? r1.INSTANCE.h() : j13;
        long jH4 = (i12 & 8) != 0 ? r1.INSTANCE.h() : j14;
        long jH5 = (i12 & 16) != 0 ? r1.INSTANCE.h() : j15;
        long jH6 = (i12 & 32) != 0 ? r1.INSTANCE.h() : j16;
        if (C3804c0.m()) {
            C3804c0.q(-1325733438, i11, -1, "androidx.compose.material3.TopAppBarDefaults.topAppBarColors (AppBar.kt:1467)");
        }
        C3334hd c3334hdB = d(C3294f3.f77854a.a(interfaceC3901q, 6)).b(jH, jH2, jH3, jH4, jH5, jH6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3334hdB;
    }
}
