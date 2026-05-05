package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l6.i;
import t2.e3;
import t2.h3;
import v4.r1;
import v4.t1;

/* JADX INFO: renamed from: p3.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Button.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0016\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0015\u001a\u00020\u00122\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0017\u0010\u001f\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u0017\u0010\"\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b \u0010!R\u0017\u0010$\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0017\u001a\u0004\b\u001c\u0010!R\u0017\u0010&\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b%\u0010!R\u0017\u0010)\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0017\u001a\u0004\b(\u0010!R\u0017\u0010,\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u0017\u001a\u0004\b+\u0010!R\u0014\u0010.\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0017R\u0017\u00100\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b/\u0010\u001d\u001a\u0004\b#\u0010\u001e¨\u00061"}, d2 = {"Lp3/l;", "", "<init>", "()V", "Ll6/i;", "defaultElevation", "pressedElevation", "disabledElevation", "hoveredElevation", "focusedElevation", "Lp3/m;", "b", "(FFFFFLz3/q;II)Lp3/m;", "Lv4/r1;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "contentColor", "disabledBackgroundColor", "disabledContentColor", "Lp3/k;", "a", "(JJJJLz3/q;II)Lp3/k;", "g", "(JJJLz3/q;II)Lp3/k;", "F", "ButtonHorizontalPadding", "c", "ButtonVerticalPadding", "Lt2/h3;", "d", "Lt2/h3;", "()Lt2/h3;", "ContentPadding", "e", "()F", "MinWidth", "f", "MinHeight", "getIconSize-D9Ej5fM", "IconSize", "h", "getIconSpacing-D9Ej5fM", "IconSpacing", "i", "getOutlinedBorderSize-D9Ej5fM", "OutlinedBorderSize", "j", "TextButtonHorizontalPadding", "k", "TextButtonContentPadding", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2705l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2705l f60488a = new C2705l();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float ButtonHorizontalPadding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ButtonVerticalPadding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final h3 ContentPadding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float MinWidth;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float MinHeight;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final float IconSize;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final float IconSpacing;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final float OutlinedBorderSize;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final float TextButtonHorizontalPadding;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final h3 TextButtonContentPadding;

    static {
        float fJ = i.j(16);
        ButtonHorizontalPadding = fJ;
        float f11 = 8;
        float fJ2 = i.j(f11);
        ButtonVerticalPadding = fJ2;
        h3 h3VarH = e3.h(fJ, fJ2, fJ, fJ2);
        ContentPadding = h3VarH;
        MinWidth = i.j(64);
        MinHeight = i.j(36);
        IconSize = i.j(18);
        IconSpacing = i.j(f11);
        OutlinedBorderSize = i.j(1);
        float fJ3 = i.j(f11);
        TextButtonHorizontalPadding = fJ3;
        TextButtonContentPadding = e3.h(fJ3, h3VarH.getTop(), fJ3, h3VarH.getBottom());
    }

    private C2705l() {
    }

    public final InterfaceC2698k a(long j11, long j12, long j13, long j14, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        long jG;
        long jH = (i12 & 1) != 0 ? C2762t2.f60738a.a(interfaceC3901q, 6).h() : j11;
        long jD = (i12 & 2) != 0 ? C2771v.d(jH, interfaceC3901q, i11 & 14) : j12;
        if ((i12 & 4) != 0) {
            C2762t2 c2762t2 = C2762t2.f60738a;
            jG = t1.g(r1.n(c2762t2.a(interfaceC3901q, 6).g(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), c2762t2.a(interfaceC3901q, 6).l());
        } else {
            jG = j13;
        }
        long jN = (i12 & 8) != 0 ? r1.n(C2762t2.f60738a.a(interfaceC3901q, 6).g(), C2678h0.f60377a.b(interfaceC3901q, 6), 0.0f, 0.0f, 0.0f, 14, null) : j14;
        if (C3804c0.m()) {
            C3804c0.q(1870371134, i11, -1, "androidx.compose.material.ButtonDefaults.buttonColors (Button.kt:412)");
        }
        C2706l0 c2706l0 = new C2706l0(jH, jD, jG, jN, null);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c2706l0;
    }

    public final InterfaceC2712m b(float f11, float f12, float f13, float f14, float f15, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 1) != 0) {
            f11 = i.j(2);
        }
        float f16 = f11;
        if ((i12 & 2) != 0) {
            f12 = i.j(8);
        }
        float f17 = f12;
        if ((i12 & 4) != 0) {
            f13 = i.j(0);
        }
        float f18 = f13;
        if ((i12 & 8) != 0) {
            f14 = i.j(4);
        }
        float f19 = f14;
        if ((i12 & 16) != 0) {
            f15 = i.j(4);
        }
        float f21 = f15;
        if (C3804c0.m()) {
            C3804c0.q(-737170518, i11, -1, "androidx.compose.material.ButtonDefaults.elevation (Button.kt:374)");
        }
        boolean z11 = ((((i11 & 14) ^ 6) > 4 && interfaceC3901q.c(f16)) || (i11 & 6) == 4) | ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.c(f17)) || (i11 & 48) == 32) | ((((i11 & 896) ^ 384) > 256 && interfaceC3901q.c(f18)) || (i11 & 384) == 256) | ((((i11 & 7168) ^ 3072) > 2048 && interfaceC3901q.c(f19)) || (i11 & 3072) == 2048) | ((((57344 & i11) ^ 24576) > 16384 && interfaceC3901q.c(f21)) || (i11 & 24576) == 16384);
        Object objE = interfaceC3901q.E();
        if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
            C2713m0 c2713m0 = new C2713m0(f16, f17, f18, f19, f21, null);
            interfaceC3901q.w(c2713m0);
            objE = c2713m0;
        }
        C2713m0 c2713m02 = (C2713m0) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c2713m02;
    }

    public final h3 c() {
        return ContentPadding;
    }

    public final float d() {
        return MinHeight;
    }

    public final float e() {
        return MinWidth;
    }

    public final h3 f() {
        return TextButtonContentPadding;
    }

    public final InterfaceC2698k g(long j11, long j12, long j13, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        long jG = (i12 & 1) != 0 ? r1.INSTANCE.g() : j11;
        long jH = (i12 & 2) != 0 ? C2762t2.f60738a.a(interfaceC3901q, 6).h() : j12;
        long jN = (i12 & 4) != 0 ? r1.n(C2762t2.f60738a.a(interfaceC3901q, 6).g(), C2678h0.f60377a.b(interfaceC3901q, 6), 0.0f, 0.0f, 0.0f, 14, null) : j13;
        if (C3804c0.m()) {
            C3804c0.q(182742216, i11, -1, "androidx.compose.material.ButtonDefaults.textButtonColors (Button.kt:456)");
        }
        C2706l0 c2706l0 = new C2706l0(jG, jH, jG, jN, null);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c2706l0;
    }
}
