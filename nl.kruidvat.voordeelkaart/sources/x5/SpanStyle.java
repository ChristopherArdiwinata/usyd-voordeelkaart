package x5;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import e6.LocaleList;
import i6.TextGeometricTransform;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import v4.Shadow;
import x5.e;

/* JADX INFO: renamed from: x5.g3, reason: from toString */
/* JADX INFO: compiled from: SpanStyle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B¿\u0001\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"BÁ\u0001\b\u0016\u0012\b\b\u0002\u0010#\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010$J\u001b\u0010&\u001a\u00020\u00002\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b&\u0010'JÅ\u0001\u0010(\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u00172\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020+2\b\u0010%\u001a\u0004\u0018\u00010*H\u0096\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020+2\u0006\u0010%\u001a\u00020\u0000H\u0000¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020+2\u0006\u0010%\u001a\u00020\u0000H\u0000¢\u0006\u0004\b0\u0010/J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u000201H\u0000¢\u0006\u0004\b4\u00103J\u000f\u00105\u001a\u00020\u000eH\u0016¢\u0006\u0004\b5\u00106R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u00106R\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bQ\u0010;\u001a\u0004\bR\u0010=R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bL\u0010S\u001a\u0004\bF\u0010TR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bP\u0010U\u001a\u0004\bV\u0010WR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b<\u0010X\u001a\u0004\bY\u0010ZR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bD\u0010;\u001a\u0004\bB\u0010=R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bH\u0010[\u001a\u0004\b\\\u0010]R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b@\u0010^\u001a\u0004\b_\u0010`R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bR\u0010a\u001a\u0004\bb\u0010cR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\bY\u0010d\u001a\u0004\bQ\u0010eR\u0011\u0010#\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\bN\u0010=R\u0013\u0010h\u001a\u0004\u0018\u00010f8F¢\u0006\u0006\u001a\u0004\bJ\u0010gR\u0011\u0010k\u001a\u00020i8F¢\u0006\u0006\u001a\u0004\b>\u0010j¨\u0006l"}, d2 = {"Lx5/g3;", "Lx5/e$a;", "Li6/p;", "textForegroundStyle", "Ll6/w;", OTUXParamsKeys.OT_UX_FONT_SIZE, "Lb6/e0;", "fontWeight", "Lb6/z;", "fontStyle", "Lb6/a0;", "fontSynthesis", "Lb6/m;", "fontFamily", "", "fontFeatureSettings", "letterSpacing", "Li6/a;", "baselineShift", "Li6/q;", "textGeometricTransform", "Le6/e;", "localeList", "Lv4/r1;", "background", "Li6/k;", "textDecoration", "Lv4/c4;", "shadow", "Lx5/i0;", "platformStyle", "Lx4/g;", "drawStyle", "<init>", "(Li6/p;JLb6/e0;Lb6/z;Lb6/a0;Lb6/m;Ljava/lang/String;JLi6/a;Li6/q;Le6/e;JLi6/k;Lv4/c4;Lx5/i0;Lx4/g;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "color", "(JJLb6/e0;Lb6/z;Lb6/a0;Lb6/m;Ljava/lang/String;JLi6/a;Li6/q;Le6/e;JLi6/k;Lv4/c4;Lx5/i0;Lx4/g;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "y", "(Lx5/g3;)Lx5/g3;", "a", "(JJLb6/e0;Lb6/z;Lb6/a0;Lb6/m;Ljava/lang/String;JLi6/a;Li6/q;Le6/e;JLi6/k;Lv4/c4;Lx5/i0;Lx4/g;)Lx5/g3;", "", "", "equals", "(Ljava/lang/Object;)Z", "v", "(Lx5/g3;)Z", "w", "", "hashCode", "()I", "x", "toString", "()Ljava/lang/String;", "Li6/p;", "t", "()Li6/p;", "b", "J", "k", "()J", "c", "Lb6/e0;", "n", "()Lb6/e0;", "d", "Lb6/z;", "l", "()Lb6/z;", "e", "Lb6/a0;", "m", "()Lb6/a0;", "f", "Lb6/m;", "i", "()Lb6/m;", "g", "Ljava/lang/String;", "j", "h", "o", "Li6/a;", "()Li6/a;", "Li6/q;", "u", "()Li6/q;", "Le6/e;", "p", "()Le6/e;", "Li6/k;", "s", "()Li6/k;", "Lv4/c4;", "r", "()Lv4/c4;", "Lx5/i0;", "q", "()Lx5/i0;", "Lx4/g;", "()Lx4/g;", "Lv4/j1;", "()Lv4/j1;", "brush", "", "()F", "alpha", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class SpanStyle implements e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i6.p textForegroundStyle;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final long fontSize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final FontWeight fontWeight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final b6.z fontStyle;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final b6.a0 fontSynthesis;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final b6.m fontFamily;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final String fontFeatureSettings;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final long letterSpacing;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final i6.a baselineShift;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextGeometricTransform textGeometricTransform;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final LocaleList localeList;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final long background;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final i6.k textDecoration;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final Shadow shadow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private final i0 platformStyle;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private final x4.g drawStyle;

    public /* synthetic */ SpanStyle(long j11, long j12, FontWeight fontWeight, b6.z zVar, b6.a0 a0Var, b6.m mVar, String str, long j13, i6.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j14, i6.k kVar, Shadow shadow, i0 i0Var, x4.g gVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, j12, fontWeight, zVar, a0Var, mVar, str, j13, aVar, textGeometricTransform, localeList, j14, kVar, shadow, i0Var, gVar);
    }

    public static /* synthetic */ SpanStyle b(SpanStyle spanStyle, long j11, long j12, FontWeight fontWeight, b6.z zVar, b6.a0 a0Var, b6.m mVar, String str, long j13, i6.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j14, i6.k kVar, Shadow shadow, i0 i0Var, x4.g gVar, int i11, Object obj) {
        long jG = (i11 & 1) != 0 ? spanStyle.g() : j11;
        return spanStyle.a(jG, (i11 & 2) != 0 ? spanStyle.fontSize : j12, (i11 & 4) != 0 ? spanStyle.fontWeight : fontWeight, (i11 & 8) != 0 ? spanStyle.fontStyle : zVar, (i11 & 16) != 0 ? spanStyle.fontSynthesis : a0Var, (i11 & 32) != 0 ? spanStyle.fontFamily : mVar, (i11 & 64) != 0 ? spanStyle.fontFeatureSettings : str, (i11 & 128) != 0 ? spanStyle.letterSpacing : j13, (i11 & 256) != 0 ? spanStyle.baselineShift : aVar, (i11 & 512) != 0 ? spanStyle.textGeometricTransform : textGeometricTransform, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? spanStyle.localeList : localeList, (i11 & 2048) != 0 ? spanStyle.background : j14, (i11 & 4096) != 0 ? spanStyle.textDecoration : kVar, (i11 & 8192) != 0 ? spanStyle.shadow : shadow, (i11 & 16384) != 0 ? spanStyle.platformStyle : i0Var, (i11 & 32768) != 0 ? spanStyle.drawStyle : gVar);
    }

    public final SpanStyle a(long color, long fontSize, FontWeight fontWeight, b6.z fontStyle, b6.a0 fontSynthesis, b6.m fontFamily, String fontFeatureSettings, long letterSpacing, i6.a baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long background, i6.k textDecoration, Shadow shadow, i0 platformStyle, x4.g drawStyle) {
        return new SpanStyle(v4.r1.p(color, g()) ? this.textForegroundStyle : i6.p.INSTANCE.b(color), fontSize, fontWeight, fontStyle, fontSynthesis, fontFamily, fontFeatureSettings, letterSpacing, baselineShift, textGeometricTransform, localeList, background, textDecoration, shadow, platformStyle, drawStyle, (DefaultConstructorMarker) null);
    }

    public final float c() {
        return this.textForegroundStyle.a();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final i6.a getBaselineShift() {
        return this.baselineShift;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpanStyle)) {
            return false;
        }
        SpanStyle spanStyle = (SpanStyle) other;
        return v(spanStyle) && w(spanStyle);
    }

    public final v4.j1 f() {
        return this.textForegroundStyle.k();
    }

    public final long g() {
        return this.textForegroundStyle.d();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final x4.g getDrawStyle() {
        return this.drawStyle;
    }

    public int hashCode() {
        int iV = v4.r1.v(g()) * 31;
        v4.j1 j1VarF = f();
        int iHashCode = (((((iV + (j1VarF != null ? j1VarF.hashCode() : 0)) * 31) + Float.hashCode(c())) * 31) + l6.w.i(this.fontSize)) * 31;
        FontWeight fontWeight = this.fontWeight;
        int weight = (iHashCode + (fontWeight != null ? fontWeight.getWeight() : 0)) * 31;
        b6.z zVar = this.fontStyle;
        int iG = (weight + (zVar != null ? b6.z.g(zVar.getValue()) : 0)) * 31;
        b6.a0 a0Var = this.fontSynthesis;
        int i11 = (iG + (a0Var != null ? b6.a0.i(a0Var.getValue()) : 0)) * 31;
        b6.m mVar = this.fontFamily;
        int iHashCode2 = (i11 + (mVar != null ? mVar.hashCode() : 0)) * 31;
        String str = this.fontFeatureSettings;
        int iHashCode3 = (((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + l6.w.i(this.letterSpacing)) * 31;
        i6.a aVar = this.baselineShift;
        int iG2 = (iHashCode3 + (aVar != null ? i6.a.g(aVar.getMultiplier()) : 0)) * 31;
        TextGeometricTransform textGeometricTransform = this.textGeometricTransform;
        int iHashCode4 = (iG2 + (textGeometricTransform != null ? textGeometricTransform.hashCode() : 0)) * 31;
        LocaleList localeList = this.localeList;
        int iHashCode5 = (((iHashCode4 + (localeList != null ? localeList.hashCode() : 0)) * 31) + v4.r1.v(this.background)) * 31;
        i6.k kVar = this.textDecoration;
        int iHashCode6 = (iHashCode5 + (kVar != null ? kVar.hashCode() : 0)) * 31;
        Shadow shadow = this.shadow;
        int iHashCode7 = (iHashCode6 + (shadow != null ? shadow.hashCode() : 0)) * 31;
        i0 i0Var = this.platformStyle;
        int iHashCode8 = (iHashCode7 + (i0Var != null ? i0Var.hashCode() : 0)) * 31;
        x4.g gVar = this.drawStyle;
        return iHashCode8 + (gVar != null ? gVar.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final b6.m getFontFamily() {
        return this.fontFamily;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getFontFeatureSettings() {
        return this.fontFeatureSettings;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getFontSize() {
        return this.fontSize;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final b6.z getFontStyle() {
        return this.fontStyle;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final b6.a0 getFontSynthesis() {
        return this.fontSynthesis;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final FontWeight getFontWeight() {
        return this.fontWeight;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final long getLetterSpacing() {
        return this.letterSpacing;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final LocaleList getLocaleList() {
        return this.localeList;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final i0 getPlatformStyle() {
        return this.platformStyle;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final Shadow getShadow() {
        return this.shadow;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final i6.k getTextDecoration() {
        return this.textDecoration;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final i6.p getTextForegroundStyle() {
        return this.textForegroundStyle;
    }

    public String toString() {
        return "SpanStyle(color=" + ((Object) v4.r1.w(g())) + ", brush=" + f() + ", alpha=" + c() + ", fontSize=" + ((Object) l6.w.k(this.fontSize)) + ", fontWeight=" + this.fontWeight + ", fontStyle=" + this.fontStyle + ", fontSynthesis=" + this.fontSynthesis + ", fontFamily=" + this.fontFamily + ", fontFeatureSettings=" + this.fontFeatureSettings + ", letterSpacing=" + ((Object) l6.w.k(this.letterSpacing)) + ", baselineShift=" + this.baselineShift + ", textGeometricTransform=" + this.textGeometricTransform + ", localeList=" + this.localeList + ", background=" + ((Object) v4.r1.w(this.background)) + ", textDecoration=" + this.textDecoration + ", shadow=" + this.shadow + ", platformStyle=" + this.platformStyle + ", drawStyle=" + this.drawStyle + ')';
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final TextGeometricTransform getTextGeometricTransform() {
        return this.textGeometricTransform;
    }

    public final boolean v(SpanStyle other) {
        if (this == other) {
            return true;
        }
        return l6.w.e(this.fontSize, other.fontSize) && kotlin.jvm.internal.s.e(this.fontWeight, other.fontWeight) && kotlin.jvm.internal.s.e(this.fontStyle, other.fontStyle) && kotlin.jvm.internal.s.e(this.fontSynthesis, other.fontSynthesis) && kotlin.jvm.internal.s.e(this.fontFamily, other.fontFamily) && kotlin.jvm.internal.s.e(this.fontFeatureSettings, other.fontFeatureSettings) && l6.w.e(this.letterSpacing, other.letterSpacing) && kotlin.jvm.internal.s.e(this.baselineShift, other.baselineShift) && kotlin.jvm.internal.s.e(this.textGeometricTransform, other.textGeometricTransform) && kotlin.jvm.internal.s.e(this.localeList, other.localeList) && v4.r1.p(this.background, other.background) && kotlin.jvm.internal.s.e(this.platformStyle, other.platformStyle);
    }

    public final boolean w(SpanStyle other) {
        return kotlin.jvm.internal.s.e(this.textForegroundStyle, other.textForegroundStyle) && kotlin.jvm.internal.s.e(this.textDecoration, other.textDecoration) && kotlin.jvm.internal.s.e(this.shadow, other.shadow) && kotlin.jvm.internal.s.e(this.drawStyle, other.drawStyle);
    }

    public final int x() {
        int i11 = l6.w.i(this.fontSize) * 31;
        FontWeight fontWeight = this.fontWeight;
        int weight = (i11 + (fontWeight != null ? fontWeight.getWeight() : 0)) * 31;
        b6.z zVar = this.fontStyle;
        int iG = (weight + (zVar != null ? b6.z.g(zVar.getValue()) : 0)) * 31;
        b6.a0 a0Var = this.fontSynthesis;
        int i12 = (iG + (a0Var != null ? b6.a0.i(a0Var.getValue()) : 0)) * 31;
        b6.m mVar = this.fontFamily;
        int iHashCode = (i12 + (mVar != null ? mVar.hashCode() : 0)) * 31;
        String str = this.fontFeatureSettings;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + l6.w.i(this.letterSpacing)) * 31;
        i6.a aVar = this.baselineShift;
        int iG2 = (iHashCode2 + (aVar != null ? i6.a.g(aVar.getMultiplier()) : 0)) * 31;
        TextGeometricTransform textGeometricTransform = this.textGeometricTransform;
        int iHashCode3 = (iG2 + (textGeometricTransform != null ? textGeometricTransform.hashCode() : 0)) * 31;
        LocaleList localeList = this.localeList;
        int iHashCode4 = (((iHashCode3 + (localeList != null ? localeList.hashCode() : 0)) * 31) + v4.r1.v(this.background)) * 31;
        i0 i0Var = this.platformStyle;
        return iHashCode4 + (i0Var != null ? i0Var.hashCode() : 0);
    }

    public final SpanStyle y(SpanStyle other) {
        return other == null ? this : i3.b(this, other.textForegroundStyle.d(), other.textForegroundStyle.k(), other.textForegroundStyle.a(), other.fontSize, other.fontWeight, other.fontStyle, other.fontSynthesis, other.fontFamily, other.fontFeatureSettings, other.letterSpacing, other.baselineShift, other.textGeometricTransform, other.localeList, other.background, other.textDecoration, other.shadow, other.platformStyle, other.drawStyle);
    }

    public /* synthetic */ SpanStyle(i6.p pVar, long j11, FontWeight fontWeight, b6.z zVar, b6.a0 a0Var, b6.m mVar, String str, long j12, i6.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j13, i6.k kVar, Shadow shadow, i0 i0Var, x4.g gVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(pVar, j11, fontWeight, zVar, a0Var, mVar, str, j12, aVar, textGeometricTransform, localeList, j13, kVar, shadow, i0Var, gVar);
    }

    private SpanStyle(i6.p pVar, long j11, FontWeight fontWeight, b6.z zVar, b6.a0 a0Var, b6.m mVar, String str, long j12, i6.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j13, i6.k kVar, Shadow shadow, i0 i0Var, x4.g gVar) {
        this.textForegroundStyle = pVar;
        this.fontSize = j11;
        this.fontWeight = fontWeight;
        this.fontStyle = zVar;
        this.fontSynthesis = a0Var;
        this.fontFamily = mVar;
        this.fontFeatureSettings = str;
        this.letterSpacing = j12;
        this.baselineShift = aVar;
        this.textGeometricTransform = textGeometricTransform;
        this.localeList = localeList;
        this.background = j13;
        this.textDecoration = kVar;
        this.shadow = shadow;
        this.platformStyle = i0Var;
        this.drawStyle = gVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SpanStyle(long j11, long j12, FontWeight fontWeight, b6.z zVar, b6.a0 a0Var, b6.m mVar, String str, long j13, i6.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j14, i6.k kVar, Shadow shadow, i0 i0Var, x4.g gVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        long jH = (i11 & 1) != 0 ? v4.r1.INSTANCE.h() : j11;
        long jA = (i11 & 2) != 0 ? l6.w.INSTANCE.a() : j12;
        FontWeight fontWeight2 = (i11 & 4) != 0 ? null : fontWeight;
        b6.z zVar2 = (i11 & 8) != 0 ? null : zVar;
        b6.a0 a0Var2 = (i11 & 16) != 0 ? null : a0Var;
        b6.m mVar2 = (i11 & 32) != 0 ? null : mVar;
        String str2 = (i11 & 64) != 0 ? null : str;
        long jA2 = (i11 & 128) != 0 ? l6.w.INSTANCE.a() : j13;
        i6.a aVar2 = (i11 & 256) != 0 ? null : aVar;
        TextGeometricTransform textGeometricTransform2 = (i11 & 512) != 0 ? null : textGeometricTransform;
        LocaleList localeList2 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : localeList;
        long jH2 = (i11 & 2048) != 0 ? v4.r1.INSTANCE.h() : j14;
        i6.k kVar2 = (i11 & 4096) != 0 ? null : kVar;
        long j15 = jH;
        Shadow shadow2 = (i11 & 8192) != 0 ? null : shadow;
        i0 i0Var2 = (i11 & 16384) != 0 ? null : i0Var;
        long j16 = jA;
        FontWeight fontWeight3 = fontWeight2;
        i6.k kVar3 = kVar2;
        b6.z zVar3 = zVar2;
        b6.a0 a0Var3 = a0Var2;
        b6.m mVar3 = mVar2;
        String str3 = str2;
        long j17 = jA2;
        i6.a aVar3 = aVar2;
        TextGeometricTransform textGeometricTransform3 = textGeometricTransform2;
        LocaleList localeList3 = localeList2;
        long j18 = jH2;
        this(j15, j16, fontWeight3, zVar3, a0Var3, mVar3, str3, j17, aVar3, textGeometricTransform3, localeList3, j18, kVar3, shadow2, i0Var2, (i11 & 32768) != 0 ? null : gVar, (DefaultConstructorMarker) null);
    }

    private SpanStyle(long j11, long j12, FontWeight fontWeight, b6.z zVar, b6.a0 a0Var, b6.m mVar, String str, long j13, i6.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j14, i6.k kVar, Shadow shadow, i0 i0Var, x4.g gVar) {
        this(i6.p.INSTANCE.b(j11), j12, fontWeight, zVar, a0Var, mVar, str, j13, aVar, textGeometricTransform, localeList, j14, kVar, shadow, i0Var, gVar, (DefaultConstructorMarker) null);
    }
}
