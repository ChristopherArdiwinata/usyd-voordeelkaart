package x5;

import b6.m;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import x5.e;

/* JADX INFO: compiled from: TextMeasurer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001#B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0087\u0001\u0010 \u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\b2\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u0012H\u0007¢\u0006\u0004\b \u0010!Jq\u0010#\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\"2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u0012H\u0007¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u0004\u0018\u00010+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u00060"}, d2 = {"Lx5/u3;", "", "Lb6/m$b;", "defaultFontFamilyResolver", "Ll6/e;", "defaultDensity", "Ll6/u;", "defaultLayoutDirection", "", "cacheSize", "<init>", "(Lb6/m$b;Ll6/e;Ll6/u;I)V", "Lx5/e;", "text", "Lx5/b4;", "style", "Li6/v;", "overflow", "", "softWrap", "maxLines", "", "Lx5/e$d;", "Lx5/f0;", "placeholders", "Ll6/c;", "constraints", "layoutDirection", "density", "fontFamilyResolver", "skipCache", "Lx5/s3;", "c", "(Lx5/e;Lx5/b4;IZILjava/util/List;JLl6/u;Ll6/e;Lb6/m$b;Z)Lx5/s3;", "", "a", "(Ljava/lang/String;Lx5/b4;IZIJLl6/u;Ll6/e;Lb6/m$b;Z)Lx5/s3;", "Lb6/m$b;", "b", "Ll6/e;", "Ll6/u;", "d", "I", "Lx5/q3;", "e", "Lx5/q3;", "textLayoutCache", "f", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final m.b defaultFontFamilyResolver;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l6.e defaultDensity;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final l6.u defaultLayoutDirection;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int cacheSize;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final q3 textLayoutCache;

    /* JADX INFO: renamed from: x5.u3$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TextMeasurer.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lx5/u3$a;", "", "<init>", "()V", "Lx5/r3;", "textLayoutInput", "Lx5/s3;", "b", "(Lx5/r3;)Lx5/s3;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final TextLayoutResult b(TextLayoutInput textLayoutInput) {
            s sVar = new s(textLayoutInput.getText(), c4.d(textLayoutInput.getStyle(), textLayoutInput.getLayoutDirection()), textLayoutInput.g(), textLayoutInput.getDensity(), textLayoutInput.getFontFamilyResolver());
            int iN = l6.c.n(textLayoutInput.getConstraints());
            int iL = ((textLayoutInput.getSoftWrap() || w3.b(textLayoutInput.getOverflow())) && l6.c.h(textLayoutInput.getConstraints())) ? l6.c.l(textLayoutInput.getConstraints()) : Integer.MAX_VALUE;
            int maxLines = (textLayoutInput.getSoftWrap() || !w3.b(textLayoutInput.getOverflow())) ? textLayoutInput.getMaxLines() : 1;
            if (iN != iL) {
                iL = f40.k.n(c0.d(sVar.a()), iN, iL);
            }
            return new TextLayoutResult(textLayoutInput, new p(sVar, l6.c.INSTANCE.b(0, iL, 0, l6.c.k(textLayoutInput.getConstraints())), maxLines, textLayoutInput.getOverflow(), null), l6.d.d(textLayoutInput.getConstraints(), l6.s.c((((long) ((int) Math.ceil(r5.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()))) << 32) | (((long) ((int) Math.ceil(r5.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()))) & 4294967295L))), null);
        }

        private Companion() {
        }
    }

    public u3(m.b bVar, l6.e eVar, l6.u uVar, int i11) {
        this.defaultFontFamilyResolver = bVar;
        this.defaultDensity = eVar;
        this.defaultLayoutDirection = uVar;
        this.cacheSize = i11;
        this.textLayoutCache = i11 > 0 ? new q3(i11) : null;
    }

    public static /* synthetic */ TextLayoutResult b(u3 u3Var, String str, TextStyle textStyle, int i11, boolean z11, int i12, long j11, l6.u uVar, l6.e eVar, m.b bVar, boolean z12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            textStyle = TextStyle.INSTANCE.a();
        }
        TextStyle textStyle2 = textStyle;
        if ((i13 & 4) != 0) {
            i11 = i6.v.INSTANCE.a();
        }
        return u3Var.a(str, textStyle2, i11, (i13 & 8) != 0 ? true : z11, (i13 & 16) != 0 ? Integer.MAX_VALUE : i12, (i13 & 32) != 0 ? l6.d.b(0, 0, 0, 0, 15, null) : j11, (i13 & 64) != 0 ? u3Var.defaultLayoutDirection : uVar, (i13 & 128) != 0 ? u3Var.defaultDensity : eVar, (i13 & 256) != 0 ? u3Var.defaultFontFamilyResolver : bVar, (i13 & 512) != 0 ? false : z12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TextLayoutResult d(u3 u3Var, e eVar, TextStyle textStyle, int i11, boolean z11, int i12, List list, long j11, l6.u uVar, l6.e eVar2, m.b bVar, boolean z12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            textStyle = TextStyle.INSTANCE.a();
        }
        return u3Var.c(eVar, textStyle, (i13 & 4) != 0 ? i6.v.INSTANCE.a() : i11, (i13 & 8) != 0 ? true : z11, (i13 & 16) != 0 ? Integer.MAX_VALUE : i12, (i13 & 32) != 0 ? kotlin.collections.u.n() : list, (i13 & 64) != 0 ? l6.d.b(0, 0, 0, 0, 15, null) : j11, (i13 & 128) != 0 ? u3Var.defaultLayoutDirection : uVar, (i13 & 256) != 0 ? u3Var.defaultDensity : eVar2, (i13 & 512) != 0 ? u3Var.defaultFontFamilyResolver : bVar, (i13 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? false : z12);
    }

    public final TextLayoutResult a(String text, TextStyle style, int overflow, boolean softWrap, int maxLines, long constraints, l6.u layoutDirection, l6.e density, m.b fontFamilyResolver, boolean skipCache) {
        return d(this, new e(text, null, 2, null), style, overflow, softWrap, maxLines, null, constraints, layoutDirection, density, fontFamilyResolver, skipCache, 32, null);
    }

    public final TextLayoutResult c(e text, TextStyle style, int overflow, boolean softWrap, int maxLines, List<e.Range<Placeholder>> placeholders, long constraints, l6.u layoutDirection, l6.e density, m.b fontFamilyResolver, boolean skipCache) {
        q3 q3Var;
        TextLayoutInput textLayoutInput = new TextLayoutInput(text, style, placeholders, maxLines, softWrap, overflow, density, layoutDirection, fontFamilyResolver, constraints, (DefaultConstructorMarker) null);
        TextLayoutResult textLayoutResultA = (skipCache || (q3Var = this.textLayoutCache) == null) ? null : q3Var.a(textLayoutInput);
        if (textLayoutResultA != null) {
            return textLayoutResultA.a(textLayoutInput, l6.d.d(constraints, l6.s.c((((long) c0.d(textLayoutResultA.getMultiParagraph().getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String())) << 32) | (((long) c0.d(textLayoutResultA.getMultiParagraph().getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String())) & 4294967295L))));
        }
        TextLayoutResult textLayoutResultB = INSTANCE.b(textLayoutInput);
        q3 q3Var2 = this.textLayoutCache;
        if (q3Var2 != null) {
            q3Var2.b(textLayoutInput, textLayoutResultB);
        }
        return textLayoutResultB;
    }
}
