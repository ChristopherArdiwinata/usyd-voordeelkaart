package x5;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import e6.LocaleList;
import i6.TextGeometricTransform;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import v4.Shadow;
import v4.r1;

/* JADX INFO: compiled from: SpanStyle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\u0001\u001a\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a½\u0001\u0010\u0002\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020\u00002\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010-\u001a\u00020\u00162\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00101\u001a\u0004\u0018\u0001002\b\u00102\u001a\u0004\u0018\u00010\u00102\b\u00104\u001a\u0004\u0018\u000103H\u0000¢\u0006\u0004\b\u0002\u00105\u001a\u001f\u00107\u001a\u0004\u0018\u00010\u0010*\u00020\u000b2\b\u00106\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b7\u00108\"\u0014\u0010:\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u00109\"\u0014\u0010;\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u00109\"\u0014\u0010<\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00109\"\u0014\u0010=\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00109\"\u0014\u0010@\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010?¨\u0006A"}, d2 = {"Ll6/w;", "a", "b", "", "t", "f", "(JJF)J", "T", "fraction", "d", "(Ljava/lang/Object;Ljava/lang/Object;F)Ljava/lang/Object;", "Lx5/g3;", "start", "stop", "c", "(Lx5/g3;Lx5/g3;F)Lx5/g3;", "Lx5/i0;", "e", "(Lx5/i0;Lx5/i0;F)Lx5/i0;", "style", "h", "(Lx5/g3;)Lx5/g3;", "Lv4/r1;", "color", "Lv4/j1;", "brush", "alpha", OTUXParamsKeys.OT_UX_FONT_SIZE, "Lb6/e0;", "fontWeight", "Lb6/z;", "fontStyle", "Lb6/a0;", "fontSynthesis", "Lb6/m;", "fontFamily", "", "fontFeatureSettings", "letterSpacing", "Li6/a;", "baselineShift", "Li6/q;", "textGeometricTransform", "Le6/e;", "localeList", "background", "Li6/k;", "textDecoration", "Lv4/c4;", "shadow", "platformStyle", "Lx4/g;", "drawStyle", "(Lx5/g3;JLv4/j1;FJLb6/e0;Lb6/z;Lb6/a0;Lb6/m;Ljava/lang/String;JLi6/a;Li6/q;Le6/e;JLi6/k;Lv4/c4;Lx5/i0;Lx4/g;)Lx5/g3;", "other", "g", "(Lx5/g3;Lx5/i0;)Lx5/i0;", "J", "DefaultFontSize", "DefaultLetterSpacing", "DefaultBackgroundColor", "DefaultColor", "Li6/p;", "Li6/p;", "DefaultColorForegroundStyle", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f85896a = l6.x.g(14);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f85897b = l6.x.g(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f85898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f85899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final i6.p f85900e;

    static {
        r1.Companion companion = v4.r1.INSTANCE;
        f85898c = companion.g();
        long jA = companion.a();
        f85899d = jA;
        f85900e = i6.p.INSTANCE.b(jA);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003a A[PHI: r11
      0x003a: PHI (r11v7 long) = 
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v1 long)
      (r11v8 long)
     binds: [B:41:0x00ab, B:53:0x00dd, B:50:0x00d1, B:47:0x00c5, B:44:0x00b9, B:39:0x009d, B:34:0x008e, B:28:0x0076, B:25:0x006e, B:22:0x0062, B:19:0x0056, B:9:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final x5.SpanStyle b(x5.SpanStyle r23, long r24, v4.j1 r26, float r27, long r28, b6.FontWeight r30, b6.z r31, b6.a0 r32, b6.m r33, java.lang.String r34, long r35, i6.a r37, i6.TextGeometricTransform r38, e6.LocaleList r39, long r40, i6.k r42, v4.Shadow r43, x5.i0 r44, x4.g r45) {
        /*
            Method dump skipped, instruction units count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x5.i3.b(x5.g3, long, v4.j1, float, long, b6.e0, b6.z, b6.a0, b6.m, java.lang.String, long, i6.a, i6.q, e6.e, long, i6.k, v4.c4, x5.i0, x4.g):x5.g3");
    }

    public static final SpanStyle c(SpanStyle spanStyle, SpanStyle spanStyle2, float f11) {
        i6.p pVarB = i6.m.b(spanStyle.getTextForegroundStyle(), spanStyle2.getTextForegroundStyle(), f11);
        b6.m mVar = (b6.m) d(spanStyle.getFontFamily(), spanStyle2.getFontFamily(), f11);
        long jF = f(spanStyle.getFontSize(), spanStyle2.getFontSize(), f11);
        FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight == null) {
            fontWeight = FontWeight.INSTANCE.f();
        }
        FontWeight fontWeight2 = spanStyle2.getFontWeight();
        if (fontWeight2 == null) {
            fontWeight2 = FontWeight.INSTANCE.f();
        }
        FontWeight fontWeightA = b6.h0.a(fontWeight, fontWeight2, f11);
        b6.z zVar = (b6.z) d(spanStyle.getFontStyle(), spanStyle2.getFontStyle(), f11);
        b6.a0 a0Var = (b6.a0) d(spanStyle.getFontSynthesis(), spanStyle2.getFontSynthesis(), f11);
        String str = (String) d(spanStyle.getFontFeatureSettings(), spanStyle2.getFontFeatureSettings(), f11);
        long jF2 = f(spanStyle.getLetterSpacing(), spanStyle2.getLetterSpacing(), f11);
        i6.a baselineShift = spanStyle.getBaselineShift();
        float multiplier = baselineShift != null ? baselineShift.getMultiplier() : i6.a.d(0.0f);
        i6.a baselineShift2 = spanStyle2.getBaselineShift();
        float fA = i6.b.a(multiplier, baselineShift2 != null ? baselineShift2.getMultiplier() : i6.a.d(0.0f), f11);
        TextGeometricTransform textGeometricTransform = spanStyle.getTextGeometricTransform();
        if (textGeometricTransform == null) {
            textGeometricTransform = TextGeometricTransform.INSTANCE.a();
        }
        TextGeometricTransform textGeometricTransform2 = spanStyle2.getTextGeometricTransform();
        if (textGeometricTransform2 == null) {
            textGeometricTransform2 = TextGeometricTransform.INSTANCE.a();
        }
        TextGeometricTransform textGeometricTransformA = i6.r.a(textGeometricTransform, textGeometricTransform2, f11);
        LocaleList localeList = (LocaleList) d(spanStyle.getLocaleList(), spanStyle2.getLocaleList(), f11);
        long jH = v4.t1.h(spanStyle.getBackground(), spanStyle2.getBackground(), f11);
        i6.k kVar = (i6.k) d(spanStyle.getTextDecoration(), spanStyle2.getTextDecoration(), f11);
        Shadow shadow = spanStyle.getShadow();
        if (shadow == null) {
            shadow = new Shadow(0L, 0L, 0.0f, 7, null);
        }
        Shadow shadow2 = spanStyle2.getShadow();
        if (shadow2 == null) {
            shadow2 = new Shadow(0L, 0L, 0.0f, 7, null);
        }
        return new SpanStyle(pVarB, jF, fontWeightA, zVar, a0Var, mVar, str, jF2, i6.a.c(fA), textGeometricTransformA, localeList, jH, kVar, v4.d4.a(shadow, shadow2, f11), e(spanStyle.getPlatformStyle(), spanStyle2.getPlatformStyle(), f11), (x4.g) d(spanStyle.getDrawStyle(), spanStyle2.getDrawStyle(), f11), (DefaultConstructorMarker) null);
    }

    public static final <T> T d(T t11, T t12, float f11) {
        return ((double) f11) < 0.5d ? t11 : t12;
    }

    private static final i0 e(i0 i0Var, i0 i0Var2, float f11) {
        if (i0Var == null && i0Var2 == null) {
            return null;
        }
        if (i0Var == null) {
            i0Var = i0.INSTANCE.a();
        }
        if (i0Var2 == null) {
            i0Var2 = i0.INSTANCE.a();
        }
        return d.c(i0Var, i0Var2, f11);
    }

    public static final long f(long j11, long j12, float f11) {
        return (l6.w.f(j11) == 0 || l6.w.f(j12) == 0) ? ((l6.w) d(l6.w.b(j11), l6.w.b(j12), f11)).getPackedValue() : l6.x.h(j11, j12, f11);
    }

    private static final i0 g(SpanStyle spanStyle, i0 i0Var) {
        return spanStyle.getPlatformStyle() == null ? i0Var : i0Var == null ? spanStyle.getPlatformStyle() : spanStyle.getPlatformStyle().b(i0Var);
    }

    public static final SpanStyle h(SpanStyle spanStyle) {
        i6.p pVarE = spanStyle.getTextForegroundStyle().e(new z30.a() { // from class: x5.h3
            @Override // z30.a
            public final Object invoke() {
                return i3.i();
            }
        });
        long fontSize = l6.w.f(spanStyle.getFontSize()) == 0 ? f85896a : spanStyle.getFontSize();
        FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight == null) {
            fontWeight = FontWeight.INSTANCE.f();
        }
        FontWeight fontWeight2 = fontWeight;
        b6.z fontStyle = spanStyle.getFontStyle();
        b6.z zVarC = b6.z.c(fontStyle != null ? fontStyle.getValue() : b6.z.INSTANCE.b());
        b6.a0 fontSynthesis = spanStyle.getFontSynthesis();
        b6.a0 a0VarE = b6.a0.e(fontSynthesis != null ? fontSynthesis.getValue() : b6.a0.INSTANCE.a());
        b6.m fontFamily = spanStyle.getFontFamily();
        if (fontFamily == null) {
            fontFamily = b6.m.INSTANCE.a();
        }
        b6.m mVar = fontFamily;
        String fontFeatureSettings = spanStyle.getFontFeatureSettings();
        if (fontFeatureSettings == null) {
            fontFeatureSettings = "";
        }
        String str = fontFeatureSettings;
        long letterSpacing = l6.w.f(spanStyle.getLetterSpacing()) == 0 ? f85897b : spanStyle.getLetterSpacing();
        i6.a baselineShift = spanStyle.getBaselineShift();
        float multiplier = baselineShift != null ? baselineShift.getMultiplier() : i6.a.INSTANCE.a();
        if (Float.isNaN(multiplier)) {
            multiplier = i6.a.INSTANCE.a();
        }
        i6.a aVarC = i6.a.c(multiplier);
        TextGeometricTransform textGeometricTransform = spanStyle.getTextGeometricTransform();
        if (textGeometricTransform == null) {
            textGeometricTransform = TextGeometricTransform.INSTANCE.a();
        }
        TextGeometricTransform textGeometricTransform2 = textGeometricTransform;
        LocaleList localeList = spanStyle.getLocaleList();
        if (localeList == null) {
            localeList = LocaleList.INSTANCE.a();
        }
        LocaleList localeList2 = localeList;
        long background = spanStyle.getBackground();
        if (background == 16) {
            background = f85898c;
        }
        long j11 = background;
        i6.k textDecoration = spanStyle.getTextDecoration();
        if (textDecoration == null) {
            textDecoration = i6.k.INSTANCE.c();
        }
        i6.k kVar = textDecoration;
        Shadow shadow = spanStyle.getShadow();
        if (shadow == null) {
            shadow = Shadow.INSTANCE.a();
        }
        Shadow shadow2 = shadow;
        i0 platformStyle = spanStyle.getPlatformStyle();
        x4.g drawStyle = spanStyle.getDrawStyle();
        if (drawStyle == null) {
            drawStyle = x4.j.f85798b;
        }
        return new SpanStyle(pVarE, fontSize, fontWeight2, zVarC, a0VarE, mVar, str, letterSpacing, aVarC, textGeometricTransform2, localeList2, j11, kVar, shadow2, platformStyle, drawStyle, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i6.p i() {
        return f85900e;
    }
}
