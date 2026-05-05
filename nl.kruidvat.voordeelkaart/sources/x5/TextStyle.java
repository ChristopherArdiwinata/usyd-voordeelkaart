package x5;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import e6.LocaleList;
import i6.LineHeightStyle;
import i6.TextGeometricTransform;
import i6.TextIndent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import v4.Shadow;

/* JADX INFO: renamed from: x5.b4, reason: from toString */
/* JADX INFO: compiled from: TextStyle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b'\b\u0007\u0018\u0000 `2\u00020\u0001:\u0001PB%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nB\u0097\u0002\b\u0016\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u000b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\b\b\u0002\u0010(\u001a\u00020'\u0012\b\b\u0002\u0010*\u001a\u00020)\u0012\b\b\u0002\u0010+\u001a\u00020\r\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012\b\b\u0002\u00101\u001a\u000200\u0012\b\b\u0002\u00103\u001a\u000202\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b\b\u00106J\u000f\u00107\u001a\u00020\u0002H\u0007¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0004H\u0007¢\u0006\u0004\b9\u0010:J\u001b\u0010<\u001a\u00020\u00002\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b<\u0010=J\u009d\u0002\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u000b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010+\u001a\u00020\r2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\b\b\u0002\u00101\u001a\u0002002\b\b\u0002\u00103\u001a\u0002022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00105\u001a\u0004\u0018\u000104H\u0007¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u0004H\u0007¢\u0006\u0004\b@\u0010AJ\u009b\u0002\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\r2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u000b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010+\u001a\u00020\r2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\b\b\u0002\u00101\u001a\u0002002\b\b\u0002\u00103\u001a\u0002022\n\b\u0002\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\bB\u0010CJ\u001a\u0010E\u001a\u00020D2\b\u0010;\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\bE\u0010FJ\u0015\u0010G\u001a\u00020D2\u0006\u0010;\u001a\u00020\u0000¢\u0006\u0004\bG\u0010HJ\u0015\u0010I\u001a\u00020D2\u0006\u0010;\u001a\u00020\u0000¢\u0006\u0004\bI\u0010HJ\u000f\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020JH\u0000¢\u0006\u0004\bM\u0010LJ\u000f\u0010N\u001a\u00020\u0017H\u0016¢\u0006\u0004\bN\u0010OR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u00108R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u0010S\u001a\u0004\bT\u0010:R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0013\u0010\\\u001a\u0004\u0018\u00010Y8F¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0011\u0010\f\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0011\u0010b\u001a\u00020_8F¢\u0006\u0006\u001a\u0004\b`\u0010aR\u0011\u0010\u000e\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\bc\u0010^R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\bd\u0010eR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\bf\u0010gR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\bh\u0010iR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00158F¢\u0006\u0006\u001a\u0004\bj\u0010kR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\bl\u0010OR\u0011\u0010\u0019\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\bm\u0010^R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001a8F¢\u0006\u0006\u001a\u0004\bn\u0010oR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001c8F¢\u0006\u0006\u001a\u0004\bp\u0010qR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u001e8F¢\u0006\u0006\u001a\u0004\br\u0010sR\u0011\u0010 \u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bt\u0010^R\u0013\u0010\"\u001a\u0004\u0018\u00010!8F¢\u0006\u0006\u001a\u0004\bu\u0010vR\u0013\u0010$\u001a\u0004\u0018\u00010#8F¢\u0006\u0006\u001a\u0004\bw\u0010xR\u0013\u0010&\u001a\u0004\u0018\u00010%8F¢\u0006\u0006\u001a\u0004\by\u0010zR\u0011\u0010(\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b{\u0010LR\u0011\u0010*\u001a\u00020)8F¢\u0006\u0006\u001a\u0004\b|\u0010LR\u0011\u0010+\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b}\u0010^R\u0013\u0010-\u001a\u0004\u0018\u00010,8F¢\u0006\u0006\u001a\u0004\b~\u0010\u007fR\u0015\u0010/\u001a\u0004\u0018\u00010.8F¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0012\u00103\u001a\u0002028F¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010LR\u0012\u00101\u001a\u0002008F¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010LR\u0015\u00105\u001a\u0004\u0018\u0001048F¢\u0006\b\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001¨\u0006\u0086\u0001"}, d2 = {"Lx5/b4;", "", "Lx5/g3;", "spanStyle", "Lx5/d0;", "paragraphStyle", "Lx5/j0;", "platformStyle", "<init>", "(Lx5/g3;Lx5/d0;Lx5/j0;)V", "(Lx5/g3;Lx5/d0;)V", "Lv4/r1;", "color", "Ll6/w;", OTUXParamsKeys.OT_UX_FONT_SIZE, "Lb6/e0;", "fontWeight", "Lb6/z;", "fontStyle", "Lb6/a0;", "fontSynthesis", "Lb6/m;", "fontFamily", "", "fontFeatureSettings", "letterSpacing", "Li6/a;", "baselineShift", "Li6/q;", "textGeometricTransform", "Le6/e;", "localeList", "background", "Li6/k;", "textDecoration", "Lv4/c4;", "shadow", "Lx4/g;", "drawStyle", "Li6/j;", "textAlign", "Li6/l;", "textDirection", "lineHeight", "Li6/s;", "textIndent", "Li6/h;", "lineHeightStyle", "Li6/f;", "lineBreak", "Li6/e;", "hyphens", "Li6/u;", "textMotion", "(JJLb6/e0;Lb6/z;Lb6/a0;Lb6/m;Ljava/lang/String;JLi6/a;Li6/q;Le6/e;JLi6/k;Lv4/c4;Lx4/g;IIJLi6/s;Lx5/j0;Li6/h;IILi6/u;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "N", "()Lx5/g3;", "M", "()Lx5/d0;", "other", "J", "(Lx5/b4;)Lx5/b4;", "K", "(JJLb6/e0;Lb6/z;Lb6/a0;Lb6/m;Ljava/lang/String;JLi6/a;Li6/q;Le6/e;JLi6/k;Lv4/c4;Lx4/g;IIJLi6/s;Li6/h;IILx5/j0;Li6/u;)Lx5/b4;", "I", "(Lx5/d0;)Lx5/b4;", "b", "(JJLb6/e0;Lb6/z;Lb6/a0;Lb6/m;Ljava/lang/String;JLi6/a;Li6/q;Le6/e;JLi6/k;Lv4/c4;Lx4/g;IIJLi6/s;Lx5/j0;Li6/h;IILi6/u;)Lx5/b4;", "", "equals", "(Ljava/lang/Object;)Z", "G", "(Lx5/b4;)Z", "F", "", "hashCode", "()I", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "toString", "()Ljava/lang/String;", "a", "Lx5/g3;", "y", "Lx5/d0;", "v", "c", "Lx5/j0;", "w", "()Lx5/j0;", "Lv4/j1;", "g", "()Lv4/j1;", "brush", "h", "()J", "", "d", "()F", "alpha", "l", "o", "()Lb6/e0;", "m", "()Lb6/z;", "n", "()Lb6/a0;", "j", "()Lb6/m;", "k", "q", "f", "()Li6/a;", "C", "()Li6/q;", "u", "()Le6/e;", "e", "A", "()Li6/k;", "x", "()Lv4/c4;", "i", "()Lx4/g;", "z", "B", "s", m20.a.f49006c, "()Li6/s;", "t", "()Li6/h;", "p", "r", "E", "()Li6/u;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class TextStyle {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final TextStyle f85819e = new TextStyle(0, 0, null, null, null, null, null, 0, null, null, null, 0, null, null, null, 0, 0, 0, null, null, null, 0, 0, null, 16777215, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SpanStyle spanStyle;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ParagraphStyle paragraphStyle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final PlatformTextStyle platformStyle;

    /* JADX INFO: renamed from: x5.b4$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TextStyle.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lx5/b4$a;", "", "<init>", "()V", "Lx5/b4;", "Default", "Lx5/b4;", "a", "()Lx5/b4;", "getDefault$annotations", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TextStyle a() {
            return TextStyle.f85819e;
        }

        private Companion() {
        }
    }

    public /* synthetic */ TextStyle(long j11, long j12, FontWeight fontWeight, b6.z zVar, b6.a0 a0Var, b6.m mVar, String str, long j13, i6.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j14, i6.k kVar, Shadow shadow, x4.g gVar, int i11, int i12, long j15, TextIndent textIndent, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, int i13, int i14, i6.u uVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, j12, fontWeight, zVar, a0Var, mVar, str, j13, aVar, textGeometricTransform, localeList, j14, kVar, shadow, gVar, i11, i12, j15, textIndent, platformTextStyle, lineHeightStyle, i13, i14, uVar);
    }

    public static /* synthetic */ TextStyle c(TextStyle textStyle, long j11, long j12, FontWeight fontWeight, b6.z zVar, b6.a0 a0Var, b6.m mVar, String str, long j13, i6.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j14, i6.k kVar, Shadow shadow, x4.g gVar, int i11, int i12, long j15, TextIndent textIndent, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, int i13, int i14, i6.u uVar, int i15, Object obj) {
        i6.u uVarK;
        int i16;
        long jG = (i15 & 1) != 0 ? textStyle.spanStyle.g() : j11;
        long fontSize = (i15 & 2) != 0 ? textStyle.spanStyle.getFontSize() : j12;
        FontWeight fontWeight2 = (i15 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : fontWeight;
        b6.z fontStyle = (i15 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : zVar;
        b6.a0 fontSynthesis = (i15 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : a0Var;
        b6.m fontFamily = (i15 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : mVar;
        String fontFeatureSettings = (i15 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : str;
        long letterSpacing = (i15 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : j13;
        i6.a baselineShift = (i15 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : aVar;
        TextGeometricTransform textGeometricTransform2 = (i15 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : textGeometricTransform;
        LocaleList localeList2 = (i15 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? textStyle.spanStyle.getLocaleList() : localeList;
        long j16 = jG;
        long background = (i15 & 2048) != 0 ? textStyle.spanStyle.getBackground() : j14;
        i6.k textDecoration = (i15 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : kVar;
        Shadow shadow2 = (i15 & 8192) != 0 ? textStyle.spanStyle.getShadow() : shadow;
        i6.k kVar2 = textDecoration;
        x4.g drawStyle = (i15 & 16384) != 0 ? textStyle.spanStyle.getDrawStyle() : gVar;
        int iH = (i15 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : i11;
        int i17 = (i15 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? textStyle.paragraphStyle.getTextDirection() : i12;
        long jE = (i15 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? textStyle.paragraphStyle.getLineHeight() : j15;
        TextIndent textIndentJ = (i15 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : textIndent;
        PlatformTextStyle platformTextStyle2 = (i15 & 524288) != 0 ? textStyle.platformStyle : platformTextStyle;
        LineHeightStyle lineHeightStyleF = (i15 & 1048576) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : lineHeightStyle;
        int iD = (i15 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : i13;
        int iC = (i15 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : i14;
        if ((i15 & 8388608) != 0) {
            i16 = iC;
            uVarK = textStyle.paragraphStyle.getTextMotion();
        } else {
            uVarK = uVar;
            i16 = iC;
        }
        return textStyle.b(j16, fontSize, fontWeight2, fontStyle, fontSynthesis, fontFamily, fontFeatureSettings, letterSpacing, baselineShift, textGeometricTransform2, localeList2, background, kVar2, shadow2, drawStyle, iH, i17, jE, textIndentJ, platformTextStyle2, lineHeightStyleF, iD, i16, uVarK);
    }

    public final i6.k A() {
        return this.spanStyle.getTextDecoration();
    }

    public final int B() {
        return this.paragraphStyle.getTextDirection();
    }

    public final TextGeometricTransform C() {
        return this.spanStyle.getTextGeometricTransform();
    }

    public final TextIndent D() {
        return this.paragraphStyle.getTextIndent();
    }

    public final i6.u E() {
        return this.paragraphStyle.getTextMotion();
    }

    public final boolean F(TextStyle other) {
        return this == other || this.spanStyle.w(other.spanStyle);
    }

    public final boolean G(TextStyle other) {
        if (this != other) {
            return kotlin.jvm.internal.s.e(this.paragraphStyle, other.paragraphStyle) && this.spanStyle.v(other.spanStyle);
        }
        return true;
    }

    public final int H() {
        int iX = ((this.spanStyle.x() * 31) + this.paragraphStyle.hashCode()) * 31;
        PlatformTextStyle platformTextStyle = this.platformStyle;
        return iX + (platformTextStyle != null ? platformTextStyle.hashCode() : 0);
    }

    public final TextStyle I(ParagraphStyle other) {
        return new TextStyle(getSpanStyle(), getParagraphStyle().l(other));
    }

    public final TextStyle J(TextStyle other) {
        return (other == null || kotlin.jvm.internal.s.e(other, f85819e)) ? this : new TextStyle(getSpanStyle().y(other.getSpanStyle()), getParagraphStyle().l(other.getParagraphStyle()));
    }

    public final TextStyle K(long color, long fontSize, FontWeight fontWeight, b6.z fontStyle, b6.a0 fontSynthesis, b6.m fontFamily, String fontFeatureSettings, long letterSpacing, i6.a baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long background, i6.k textDecoration, Shadow shadow, x4.g drawStyle, int textAlign, int textDirection, long lineHeight, TextIndent textIndent, LineHeightStyle lineHeightStyle, int lineBreak, int hyphens, PlatformTextStyle platformStyle, i6.u textMotion) {
        SpanStyle spanStyleB = i3.b(this.spanStyle, color, null, Float.NaN, fontSize, fontWeight, fontStyle, fontSynthesis, fontFamily, fontFeatureSettings, letterSpacing, baselineShift, textGeometricTransform, localeList, background, textDecoration, shadow, platformStyle != null ? platformStyle.getSpanStyle() : null, drawStyle);
        ParagraphStyle d0VarA = e0.a(this.paragraphStyle, textAlign, textDirection, lineHeight, textIndent, platformStyle != null ? platformStyle.getParagraphSyle() : null, lineHeightStyle, lineBreak, hyphens, textMotion);
        return (this.spanStyle == spanStyleB && this.paragraphStyle == d0VarA) ? this : new TextStyle(spanStyleB, d0VarA);
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final ParagraphStyle getParagraphStyle() {
        return this.paragraphStyle;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final SpanStyle getSpanStyle() {
        return this.spanStyle;
    }

    public final TextStyle b(long color, long fontSize, FontWeight fontWeight, b6.z fontStyle, b6.a0 fontSynthesis, b6.m fontFamily, String fontFeatureSettings, long letterSpacing, i6.a baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long background, i6.k textDecoration, Shadow shadow, x4.g drawStyle, int textAlign, int textDirection, long lineHeight, TextIndent textIndent, PlatformTextStyle platformStyle, LineHeightStyle lineHeightStyle, int lineBreak, int hyphens, i6.u textMotion) {
        return new TextStyle(new SpanStyle(v4.r1.p(color, this.spanStyle.g()) ? this.spanStyle.getTextForegroundStyle() : i6.p.INSTANCE.b(color), fontSize, fontWeight, fontStyle, fontSynthesis, fontFamily, fontFeatureSettings, letterSpacing, baselineShift, textGeometricTransform, localeList, background, textDecoration, shadow, platformStyle != null ? platformStyle.getSpanStyle() : null, drawStyle, (DefaultConstructorMarker) null), new ParagraphStyle(textAlign, textDirection, lineHeight, textIndent, platformStyle != null ? platformStyle.getParagraphSyle() : null, lineHeightStyle, lineBreak, hyphens, textMotion, null), platformStyle);
    }

    public final float d() {
        return this.spanStyle.c();
    }

    public final long e() {
        return this.spanStyle.getBackground();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextStyle)) {
            return false;
        }
        TextStyle textStyle = (TextStyle) other;
        return kotlin.jvm.internal.s.e(this.spanStyle, textStyle.spanStyle) && kotlin.jvm.internal.s.e(this.paragraphStyle, textStyle.paragraphStyle) && kotlin.jvm.internal.s.e(this.platformStyle, textStyle.platformStyle);
    }

    public final i6.a f() {
        return this.spanStyle.getBaselineShift();
    }

    public final v4.j1 g() {
        return this.spanStyle.f();
    }

    public final long h() {
        return this.spanStyle.g();
    }

    public int hashCode() {
        int iHashCode = ((this.spanStyle.hashCode() * 31) + this.paragraphStyle.hashCode()) * 31;
        PlatformTextStyle platformTextStyle = this.platformStyle;
        return iHashCode + (platformTextStyle != null ? platformTextStyle.hashCode() : 0);
    }

    public final x4.g i() {
        return this.spanStyle.getDrawStyle();
    }

    public final b6.m j() {
        return this.spanStyle.getFontFamily();
    }

    public final String k() {
        return this.spanStyle.getFontFeatureSettings();
    }

    public final long l() {
        return this.spanStyle.getFontSize();
    }

    public final b6.z m() {
        return this.spanStyle.getFontStyle();
    }

    public final b6.a0 n() {
        return this.spanStyle.getFontSynthesis();
    }

    public final FontWeight o() {
        return this.spanStyle.getFontWeight();
    }

    public final int p() {
        return this.paragraphStyle.getHyphens();
    }

    public final long q() {
        return this.spanStyle.getLetterSpacing();
    }

    public final int r() {
        return this.paragraphStyle.getLineBreak();
    }

    public final long s() {
        return this.paragraphStyle.getLineHeight();
    }

    public final LineHeightStyle t() {
        return this.paragraphStyle.getLineHeightStyle();
    }

    public String toString() {
        return "TextStyle(color=" + ((Object) v4.r1.w(h())) + ", brush=" + g() + ", alpha=" + d() + ", fontSize=" + ((Object) l6.w.k(l())) + ", fontWeight=" + o() + ", fontStyle=" + m() + ", fontSynthesis=" + n() + ", fontFamily=" + j() + ", fontFeatureSettings=" + k() + ", letterSpacing=" + ((Object) l6.w.k(q())) + ", baselineShift=" + f() + ", textGeometricTransform=" + C() + ", localeList=" + u() + ", background=" + ((Object) v4.r1.w(e())) + ", textDecoration=" + A() + ", shadow=" + x() + ", drawStyle=" + i() + ", textAlign=" + ((Object) i6.j.m(z())) + ", textDirection=" + ((Object) i6.l.l(B())) + ", lineHeight=" + ((Object) l6.w.k(s())) + ", textIndent=" + D() + ", platformStyle=" + this.platformStyle + ", lineHeightStyle=" + t() + ", lineBreak=" + ((Object) i6.f.k(r())) + ", hyphens=" + ((Object) i6.e.i(p())) + ", textMotion=" + E() + ')';
    }

    public final LocaleList u() {
        return this.spanStyle.getLocaleList();
    }

    public final ParagraphStyle v() {
        return this.paragraphStyle;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final PlatformTextStyle getPlatformStyle() {
        return this.platformStyle;
    }

    public final Shadow x() {
        return this.spanStyle.getShadow();
    }

    public final SpanStyle y() {
        return this.spanStyle;
    }

    public final int z() {
        return this.paragraphStyle.getTextAlign();
    }

    public TextStyle(SpanStyle spanStyle, ParagraphStyle d0Var, PlatformTextStyle platformTextStyle) {
        this.spanStyle = spanStyle;
        this.paragraphStyle = d0Var;
        this.platformStyle = platformTextStyle;
    }

    public TextStyle(SpanStyle spanStyle, ParagraphStyle d0Var) {
        this(spanStyle, d0Var, c4.b(spanStyle.getPlatformStyle(), d0Var.getPlatformStyle()));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TextStyle(long j11, long j12, FontWeight fontWeight, b6.z zVar, b6.a0 a0Var, b6.m mVar, String str, long j13, i6.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j14, i6.k kVar, Shadow shadow, x4.g gVar, int i11, int i12, long j15, TextIndent textIndent, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, int i13, int i14, i6.u uVar, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        long jH = (i15 & 1) != 0 ? v4.r1.INSTANCE.h() : j11;
        long jA = (i15 & 2) != 0 ? l6.w.INSTANCE.a() : j12;
        FontWeight fontWeight2 = (i15 & 4) != 0 ? null : fontWeight;
        b6.z zVar2 = (i15 & 8) != 0 ? null : zVar;
        b6.a0 a0Var2 = (i15 & 16) != 0 ? null : a0Var;
        b6.m mVar2 = (i15 & 32) != 0 ? null : mVar;
        String str2 = (i15 & 64) != 0 ? null : str;
        long jA2 = (i15 & 128) != 0 ? l6.w.INSTANCE.a() : j13;
        i6.a aVar2 = (i15 & 256) != 0 ? null : aVar;
        TextGeometricTransform textGeometricTransform2 = (i15 & 512) != 0 ? null : textGeometricTransform;
        LocaleList localeList2 = (i15 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : localeList;
        long jH2 = (i15 & 2048) != 0 ? v4.r1.INSTANCE.h() : j14;
        i6.k kVar2 = (i15 & 4096) != 0 ? null : kVar;
        long j16 = jH;
        Shadow shadow2 = (i15 & 8192) != 0 ? null : shadow;
        x4.g gVar2 = (i15 & 16384) != 0 ? null : gVar;
        int iG = (i15 & 32768) != 0 ? i6.j.INSTANCE.g() : i11;
        int iF = (i15 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? i6.l.INSTANCE.f() : i12;
        long jA3 = (i15 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? l6.w.INSTANCE.a() : j15;
        TextIndent textIndent2 = (i15 & 262144) != 0 ? null : textIndent;
        PlatformTextStyle platformTextStyle2 = (i15 & 524288) != 0 ? null : platformTextStyle;
        LineHeightStyle lineHeightStyle2 = (i15 & 1048576) != 0 ? null : lineHeightStyle;
        int iB = (i15 & 2097152) != 0 ? i6.f.INSTANCE.b() : i13;
        int iC = (i15 & 4194304) != 0 ? i6.e.INSTANCE.c() : i14;
        long j17 = jA;
        FontWeight fontWeight3 = fontWeight2;
        i6.k kVar3 = kVar2;
        b6.z zVar3 = zVar2;
        b6.a0 a0Var3 = a0Var2;
        b6.m mVar3 = mVar2;
        String str3 = str2;
        long j18 = jA2;
        i6.a aVar3 = aVar2;
        TextGeometricTransform textGeometricTransform3 = textGeometricTransform2;
        LocaleList localeList3 = localeList2;
        long j19 = jH2;
        this(j16, j17, fontWeight3, zVar3, a0Var3, mVar3, str3, j18, aVar3, textGeometricTransform3, localeList3, j19, kVar3, shadow2, gVar2, iG, iF, jA3, textIndent2, platformTextStyle2, lineHeightStyle2, iB, iC, (i15 & 8388608) != 0 ? null : uVar, null);
    }

    private TextStyle(long j11, long j12, FontWeight fontWeight, b6.z zVar, b6.a0 a0Var, b6.m mVar, String str, long j13, i6.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j14, i6.k kVar, Shadow shadow, x4.g gVar, int i11, int i12, long j15, TextIndent textIndent, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, int i13, int i14, i6.u uVar) {
        this(new SpanStyle(j11, j12, fontWeight, zVar, a0Var, mVar, str, j13, aVar, textGeometricTransform, localeList, j14, kVar, shadow, platformTextStyle != null ? platformTextStyle.getSpanStyle() : null, gVar, (DefaultConstructorMarker) null), new ParagraphStyle(i11, i12, j15, textIndent, platformTextStyle != null ? platformTextStyle.getParagraphSyle() : null, lineHeightStyle, i13, i14, uVar, null), platformTextStyle);
    }
}
