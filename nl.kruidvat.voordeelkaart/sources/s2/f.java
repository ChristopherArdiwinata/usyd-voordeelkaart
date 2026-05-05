package s2;

import b6.FontWeight;
import b6.a0;
import b6.m;
import b6.z;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import e6.LocaleList;
import i6.TextGeometricTransform;
import i6.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l6.w;
import v4.Shadow;
import v4.r1;
import x5.SpanStyle;

/* JADX INFO: compiled from: ClipboardUtils.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bA\b\u0002\u0018\u00002\u00020\u0001B§\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010?\u001a\u0004\b@\u0010A\"\u0004\b/\u0010BR\"\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\"\u001a\u0004\bC\u0010$\"\u0004\bD\u0010&R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\b'\u0010HR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010\u0017\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010\"\u001a\u0004\bU\u0010$\"\u0004\b!\u0010&R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010V\u001a\u0004\bW\u0010X\"\u0004\bO\u0010YR$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\bI\u0010^¨\u0006_"}, d2 = {"Ls2/f;", "", "Lv4/r1;", "color", "Ll6/w;", OTUXParamsKeys.OT_UX_FONT_SIZE, "Lb6/e0;", "fontWeight", "Lb6/z;", "fontStyle", "Lb6/a0;", "fontSynthesis", "Lb6/m;", "fontFamily", "", "fontFeatureSettings", "letterSpacing", "Li6/a;", "baselineShift", "Li6/q;", "textGeometricTransform", "Le6/e;", "localeList", "background", "Li6/k;", "textDecoration", "Lv4/c4;", "shadow", "<init>", "(JJLb6/e0;Lb6/z;Lb6/a0;Lb6/m;Ljava/lang/String;JLi6/a;Li6/q;Le6/e;JLi6/k;Lv4/c4;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lx5/g3;", "m", "()Lx5/g3;", "a", "J", "getColor-0d7_KjU", "()J", "c", "(J)V", "b", "getFontSize-XSAIIZE", "e", "Lb6/e0;", "getFontWeight", "()Lb6/e0;", "h", "(Lb6/e0;)V", "d", "Lb6/z;", "getFontStyle-4Lr2A7w", "()Lb6/z;", "f", "(Lb6/z;)V", "Lb6/a0;", "getFontSynthesis-ZQGJjVo", "()Lb6/a0;", "g", "(Lb6/a0;)V", "Lb6/m;", "getFontFamily", "()Lb6/m;", "setFontFamily", "(Lb6/m;)V", "Ljava/lang/String;", "getFontFeatureSettings", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "getLetterSpacing-XSAIIZE", "i", "Li6/a;", "getBaselineShift-5SSeXJ0", "()Li6/a;", "(Li6/a;)V", "j", "Li6/q;", "getTextGeometricTransform", "()Li6/q;", "l", "(Li6/q;)V", "k", "Le6/e;", "getLocaleList", "()Le6/e;", "setLocaleList", "(Le6/e;)V", "getBackground-0d7_KjU", "Li6/k;", "getTextDecoration", "()Li6/k;", "(Li6/k;)V", "n", "Lv4/c4;", "getShadow", "()Lv4/c4;", "(Lv4/c4;)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private long color;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long fontSize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private FontWeight fontWeight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private z fontStyle;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private a0 fontSynthesis;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private m fontFamily;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String fontFeatureSettings;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long letterSpacing;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private i6.a baselineShift;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private TextGeometricTransform textGeometricTransform;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private LocaleList localeList;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private long background;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private k textDecoration;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private Shadow shadow;

    public /* synthetic */ f(long j11, long j12, FontWeight fontWeight, z zVar, a0 a0Var, m mVar, String str, long j13, i6.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j14, k kVar, Shadow shadow, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, j12, fontWeight, zVar, a0Var, mVar, str, j13, aVar, textGeometricTransform, localeList, j14, kVar, shadow);
    }

    public final void a(long j11) {
        this.background = j11;
    }

    public final void b(i6.a aVar) {
        this.baselineShift = aVar;
    }

    public final void c(long j11) {
        this.color = j11;
    }

    public final void d(String str) {
        this.fontFeatureSettings = str;
    }

    public final void e(long j11) {
        this.fontSize = j11;
    }

    public final void f(z zVar) {
        this.fontStyle = zVar;
    }

    public final void g(a0 a0Var) {
        this.fontSynthesis = a0Var;
    }

    public final void h(FontWeight fontWeight) {
        this.fontWeight = fontWeight;
    }

    public final void i(long j11) {
        this.letterSpacing = j11;
    }

    public final void j(Shadow shadow) {
        this.shadow = shadow;
    }

    public final void k(k kVar) {
        this.textDecoration = kVar;
    }

    public final void l(TextGeometricTransform textGeometricTransform) {
        this.textGeometricTransform = textGeometricTransform;
    }

    public final SpanStyle m() {
        return new SpanStyle(this.color, this.fontSize, this.fontWeight, this.fontStyle, this.fontSynthesis, this.fontFamily, this.fontFeatureSettings, this.letterSpacing, this.baselineShift, this.textGeometricTransform, this.localeList, this.background, this.textDecoration, this.shadow, null, null, 49152, null);
    }

    private f(long j11, long j12, FontWeight fontWeight, z zVar, a0 a0Var, m mVar, String str, long j13, i6.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j14, k kVar, Shadow shadow) {
        this.color = j11;
        this.fontSize = j12;
        this.fontWeight = fontWeight;
        this.fontStyle = zVar;
        this.fontSynthesis = a0Var;
        this.fontFamily = mVar;
        this.fontFeatureSettings = str;
        this.letterSpacing = j13;
        this.baselineShift = aVar;
        this.textGeometricTransform = textGeometricTransform;
        this.localeList = localeList;
        this.background = j14;
        this.textDecoration = kVar;
        this.shadow = shadow;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ f(long j11, long j12, FontWeight fontWeight, z zVar, a0 a0Var, m mVar, String str, long j13, i6.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j14, k kVar, Shadow shadow, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        long jH = (i11 & 1) != 0 ? r1.INSTANCE.h() : j11;
        long jA = (i11 & 2) != 0 ? w.INSTANCE.a() : j12;
        FontWeight fontWeight2 = (i11 & 4) != 0 ? null : fontWeight;
        z zVar2 = (i11 & 8) != 0 ? null : zVar;
        a0 a0Var2 = (i11 & 16) != 0 ? null : a0Var;
        m mVar2 = (i11 & 32) != 0 ? null : mVar;
        String str2 = (i11 & 64) != 0 ? null : str;
        long jA2 = (i11 & 128) != 0 ? w.INSTANCE.a() : j13;
        i6.a aVar2 = (i11 & 256) != 0 ? null : aVar;
        TextGeometricTransform textGeometricTransform2 = (i11 & 512) != 0 ? null : textGeometricTransform;
        LocaleList localeList2 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : localeList;
        long jH2 = (i11 & 2048) != 0 ? r1.INSTANCE.h() : j14;
        z zVar3 = zVar2;
        a0 a0Var3 = a0Var2;
        m mVar3 = mVar2;
        String str3 = str2;
        long j15 = jA2;
        i6.a aVar3 = aVar2;
        TextGeometricTransform textGeometricTransform3 = textGeometricTransform2;
        LocaleList localeList3 = localeList2;
        long j16 = jH2;
        this(jH, jA, fontWeight2, zVar3, a0Var3, mVar3, str3, j15, aVar3, textGeometricTransform3, localeList3, j16, (i11 & 4096) != 0 ? null : kVar, (i11 & 8192) != 0 ? null : shadow, null);
    }
}
