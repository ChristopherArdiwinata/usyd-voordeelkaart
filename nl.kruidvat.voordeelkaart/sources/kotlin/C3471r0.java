package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l6.i;
import t2.e3;
import t2.h3;
import v4.e4;
import v4.r1;
import y3.g;
import y3.h;
import y3.k;
import y3.n0;
import y3.o;

/* JADX INFO: renamed from: v3.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Button.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J7\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u0006J7\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000f\u0010\rJA\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u0014\u0010\u001f\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019R\u0014\u0010!\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0019R\u0014\u0010#\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0019R\u0017\u0010(\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001c\u0010'R\u0017\u0010+\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010'R\u0014\u0010-\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\u0019R\u0017\u0010/\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b.\u0010&\u001a\u0004\b,\u0010'R\u0014\u00100\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u0017\u00102\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b\u000f\u0010&\u001a\u0004\b1\u0010'R\u0017\u00105\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b3\u0010\u0019\u001a\u0004\b%\u00104R\u0017\u00107\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b6\u0010\u0019\u001a\u0004\b\"\u00104R\u0017\u0010:\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b8\u0010\u0019\u001a\u0004\b9\u00104R\u0017\u0010=\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b;\u0010\u0019\u001a\u0004\b<\u00104R\u0011\u0010@\u001a\u00020>8G¢\u0006\u0006\u001a\u0004\b)\u0010?R\u0011\u0010A\u001a\u00020>8G¢\u0006\u0006\u001a\u0004\b.\u0010?R\u0018\u0010D\u001a\u00020\u0004*\u00020B8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010CR\u0018\u0010E\u001a\u00020\u0004*\u00020B8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b \u0010C¨\u0006F"}, d2 = {"Lv3/r0;", "", "<init>", "()V", "Lv3/q0;", "a", "(Lz3/q;I)Lv3/q0;", "Lv4/r1;", "containerColor", "contentColor", "disabledContainerColor", "disabledContentColor", "b", "(JJJJLz3/q;II)Lv3/q0;", "l", "m", "Ll6/i;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "disabledElevation", "Lv3/s0;", "c", "(FFFFFLz3/q;II)Lv3/s0;", "F", "ButtonLeadingSpace", "ButtonTrailingSpace", "d", "ButtonWithIconStartpadding", "e", "SmallStartPadding", "f", "SmallEndPadding", "g", "ButtonVerticalPadding", "Lt2/h3;", "h", "Lt2/h3;", "()Lt2/h3;", "ContentPadding", "i", "getButtonWithIconContentPadding", "ButtonWithIconContentPadding", "j", "TextButtonHorizontalPadding", "k", "TextButtonContentPadding", "TextButtonWithIconHorizontalEndPadding", "getTextButtonWithIconContentPadding", "TextButtonWithIconContentPadding", "n", "()F", "MinWidth", "o", "MinHeight", "p", "getIconSize-D9Ej5fM", "IconSize", "q", "getIconSpacing-D9Ej5fM", "IconSpacing", "Lv4/e4;", "(Lz3/q;I)Lv4/e4;", "shape", "textShape", "Lv3/c1;", "(Lv3/c1;)Lv3/q0;", "defaultButtonColors", "defaultTextButtonColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3471r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3471r0 f79157a = new C3471r0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float ButtonLeadingSpace;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ButtonTrailingSpace;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float ButtonWithIconStartpadding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float SmallStartPadding;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float SmallEndPadding;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final float ButtonVerticalPadding;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final h3 ContentPadding;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final h3 ButtonWithIconContentPadding;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final float TextButtonHorizontalPadding;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final h3 TextButtonContentPadding;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private static final float TextButtonWithIconHorizontalEndPadding;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static final h3 TextButtonWithIconContentPadding;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private static final float MinWidth;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private static final float MinHeight;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private static final float IconSize;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private static final float IconSpacing;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f79174r = 0;

    static {
        g gVar = g.f88980a;
        float fA = gVar.a();
        ButtonLeadingSpace = fA;
        float fB = gVar.b();
        ButtonTrailingSpace = fB;
        float f11 = 16;
        float fJ = i.j(f11);
        ButtonWithIconStartpadding = fJ;
        h hVar = h.f89016a;
        SmallStartPadding = hVar.d();
        SmallEndPadding = hVar.e();
        float fJ2 = i.j(8);
        ButtonVerticalPadding = fJ2;
        h3 h3VarH = e3.h(fA, fJ2, fB, fJ2);
        ContentPadding = h3VarH;
        ButtonWithIconContentPadding = e3.h(fJ, fJ2, fB, fJ2);
        float fJ3 = i.j(12);
        TextButtonHorizontalPadding = fJ3;
        TextButtonContentPadding = e3.h(fJ3, h3VarH.getTop(), fJ3, h3VarH.getBottom());
        float fJ4 = i.j(f11);
        TextButtonWithIconHorizontalEndPadding = fJ4;
        TextButtonWithIconContentPadding = e3.h(fJ3, h3VarH.getTop(), fJ4, h3VarH.getBottom());
        MinWidth = i.j(58);
        MinHeight = hVar.a();
        IconSize = i.j(18);
        IconSpacing = hVar.c();
    }

    private C3471r0() {
    }

    public final C3456q0 a(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1449248637, i11, -1, "androidx.compose.material3.ButtonDefaults.buttonColors (Button.kt:572)");
        }
        C3456q0 c3456q0E = e(C3294f3.f77854a.a(interfaceC3901q, 6));
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3456q0E;
    }

    public final C3456q0 b(long j11, long j12, long j13, long j14, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 1) != 0) {
            j11 = r1.INSTANCE.h();
        }
        if ((i12 & 2) != 0) {
            j12 = r1.INSTANCE.h();
        }
        if ((i12 & 4) != 0) {
            j13 = r1.INSTANCE.h();
        }
        if ((i12 & 8) != 0) {
            j14 = r1.INSTANCE.h();
        }
        if (C3804c0.m()) {
            C3804c0.q(-339300779, i11, -1, "androidx.compose.material3.ButtonDefaults.buttonColors (Button.kt:590)");
        }
        long j15 = j11;
        C3456q0 c3456q0C = e(C3294f3.f77854a.a(interfaceC3901q, 6)).c(j15, j12, j13, j14);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3456q0C;
    }

    public final C3486s0 c(float f11, float f12, float f13, float f14, float f15, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 1) != 0) {
            f11 = o.f89222a.b();
        }
        if ((i12 & 2) != 0) {
            f12 = o.f89222a.k();
        }
        if ((i12 & 4) != 0) {
            f13 = o.f89222a.h();
        }
        if ((i12 & 8) != 0) {
            f14 = o.f89222a.i();
        }
        float f16 = f14;
        if ((i12 & 16) != 0) {
            f15 = o.f89222a.d();
        }
        if (C3804c0.m()) {
            C3804c0.q(1827791191, i11, -1, "androidx.compose.material3.ButtonDefaults.buttonElevation (Button.kt:811)");
        }
        float f17 = f15;
        float f18 = f13;
        C3486s0 c3486s0 = new C3486s0(f11, f12, f18, f16, f17, null);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3486s0;
    }

    public final h3 d() {
        return ContentPadding;
    }

    public final C3456q0 e(ColorScheme colorScheme) {
        C3456q0 defaultButtonColorsCached = colorScheme.getDefaultButtonColorsCached();
        if (defaultButtonColorsCached != null) {
            return defaultButtonColorsCached;
        }
        o oVar = o.f89222a;
        C3456q0 c3456q0 = new C3456q0(C3292f1.h(colorScheme, oVar.a()), C3292f1.h(colorScheme, oVar.j()), r1.n(C3292f1.h(colorScheme, oVar.c()), oVar.e(), 0.0f, 0.0f, 0.0f, 14, null), r1.n(C3292f1.h(colorScheme, oVar.f()), oVar.g(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.h0(c3456q0);
        return c3456q0;
    }

    public final C3456q0 f(ColorScheme colorScheme) {
        C3456q0 defaultTextButtonColorsCached = colorScheme.getDefaultTextButtonColorsCached();
        if (defaultTextButtonColorsCached != null) {
            return defaultTextButtonColorsCached;
        }
        r1.Companion companion = r1.INSTANCE;
        long jG = companion.g();
        long jH = C3292f1.h(colorScheme, k.Primary);
        long jG2 = companion.g();
        n0 n0Var = n0.f89207a;
        C3456q0 c3456q0 = new C3456q0(jG, jH, jG2, r1.n(C3292f1.h(colorScheme, n0Var.a()), n0Var.b(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.p0(c3456q0);
        return c3456q0;
    }

    public final float g() {
        return MinHeight;
    }

    public final float h() {
        return MinWidth;
    }

    public final e4 i(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1234923021, i11, -1, "androidx.compose.material3.ButtonDefaults.<get-shape> (Button.kt:550)");
        }
        e4 e4VarG = C3328h7.g(h.f89016a.b(), interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return e4VarG;
    }

    public final h3 j() {
        return TextButtonContentPadding;
    }

    public final e4 k(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-349121587, i11, -1, "androidx.compose.material3.ButtonDefaults.<get-textShape> (Button.kt:566)");
        }
        e4 e4VarG = C3328h7.g(h.f89016a.b(), interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return e4VarG;
    }

    public final C3456q0 l(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1880341584, i11, -1, "androidx.compose.material3.ButtonDefaults.textButtonColors (Button.kt:752)");
        }
        C3456q0 c3456q0F = f(C3294f3.f77854a.a(interfaceC3901q, 6));
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3456q0F;
    }

    public final C3456q0 m(long j11, long j12, long j13, long j14, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 1) != 0) {
            j11 = r1.INSTANCE.h();
        }
        if ((i12 & 2) != 0) {
            j12 = r1.INSTANCE.h();
        }
        if ((i12 & 4) != 0) {
            j13 = r1.INSTANCE.h();
        }
        if ((i12 & 8) != 0) {
            j14 = r1.INSTANCE.h();
        }
        if (C3804c0.m()) {
            C3804c0.q(-1402274782, i11, -1, "androidx.compose.material3.ButtonDefaults.textButtonColors (Button.kt:770)");
        }
        long j15 = j11;
        C3456q0 c3456q0C = f(C3294f3.f77854a.a(interfaceC3901q, 6)).c(j15, j12, j13, j14);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3456q0C;
    }
}
