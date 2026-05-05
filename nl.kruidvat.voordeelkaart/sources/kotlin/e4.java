package kotlin;

import b6.m;
import com.adyen.threeds2.R;
import f40.k;
import i6.v;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l6.c;
import l6.d;
import l6.u;
import x5.Placeholder;
import x5.TextLayoutInput;
import x5.TextLayoutResult;
import x5.TextStyle;
import x5.c4;
import x5.e;
import x5.p;
import x5.s;

/* JADX INFO: compiled from: TextDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u0000 #2\u00020\u0001:\u0001%Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001f\u0010 J)\u0010#\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b/\u0010.\u001a\u0004\b1\u00100R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b5\u0010.\u001a\u0004\b6\u00100R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b%\u00108R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b)\u0010;R#\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00118\u0006¢\u0006\f\n\u0004\b3\u0010<\u001a\u0004\b9\u0010=R$\u0010D\u001a\u0004\u0018\u00010>8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010I\u001a\u0004\u0018\u00010\u00198\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010 R\u0014\u0010J\u001a\u00020>8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u0010AR\u0011\u0010K\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b-\u00100¨\u0006L"}, d2 = {"Lc3/e4;", "", "Lx5/e;", "text", "Lx5/b4;", "style", "", "maxLines", "minLines", "", "softWrap", "Li6/v;", "overflow", "Ll6/e;", "density", "Lb6/m$b;", "fontFamilyResolver", "", "Lx5/e$d;", "Lx5/f0;", "placeholders", "<init>", "(Lx5/e;Lx5/b4;IIZILl6/e;Lb6/m$b;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll6/c;", "constraints", "Ll6/u;", "layoutDirection", "Lx5/p;", "n", "(JLl6/u;)Lx5/p;", "Ll30/j0;", "m", "(Ll6/u;)V", "Lx5/s3;", "prevResult", "l", "(JLl6/u;Lx5/s3;)Lx5/s3;", "a", "Lx5/e;", "k", "()Lx5/e;", "b", "Lx5/b4;", "j", "()Lx5/b4;", "c", "I", "d", "()I", "e", "Z", "i", "()Z", "f", "g", "Ll6/e;", "()Ll6/e;", "h", "Lb6/m$b;", "()Lb6/m$b;", "Ljava/util/List;", "()Ljava/util/List;", "Lx5/s;", "Lx5/s;", "getParagraphIntrinsics$foundation", "()Lx5/s;", "setParagraphIntrinsics$foundation", "(Lx5/s;)V", "paragraphIntrinsics", "Ll6/u;", "getIntrinsicsLayoutDirection$foundation", "()Ll6/u;", "setIntrinsicsLayoutDirection$foundation", "intrinsicsLayoutDirection", "nonNullIntrinsics", "maxIntrinsicWidth", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e text;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TextStyle style;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int maxLines;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int minLines;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean softWrap;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int overflow;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final l6.e density;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final m.b fontFamilyResolver;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final List<e.Range<Placeholder>> placeholders;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private s paragraphIntrinsics;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private u intrinsicsLayoutDirection;

    public /* synthetic */ e4(e eVar, TextStyle textStyle, int i11, int i12, boolean z11, int i13, l6.e eVar2, m.b bVar, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, textStyle, i11, i12, z11, i13, eVar2, bVar, list);
    }

    private final s f() {
        s sVar = this.paragraphIntrinsics;
        if (sVar != null) {
            return sVar;
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }

    private final p n(long constraints, u layoutDirection) {
        m(layoutDirection);
        int iN = c.n(constraints);
        int iL = ((this.softWrap || v.g(this.overflow, v.INSTANCE.b())) && c.h(constraints)) ? c.l(constraints) : Integer.MAX_VALUE;
        int i11 = (this.softWrap || !v.g(this.overflow, v.INSTANCE.b())) ? this.maxLines : 1;
        if (iN != iL) {
            iL = k.n(c(), iN, iL);
        }
        return new p(f(), c.INSTANCE.b(0, iL, 0, c.k(constraints)), i11, this.overflow, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final l6.e getDensity() {
        return this.density;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final m.b getFontFamilyResolver() {
        return this.fontFamilyResolver;
    }

    public final int c() {
        return f4.a(f().a());
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getMaxLines() {
        return this.maxLines;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getMinLines() {
        return this.minLines;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getOverflow() {
        return this.overflow;
    }

    public final List<e.Range<Placeholder>> h() {
        return this.placeholders;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getSoftWrap() {
        return this.softWrap;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final TextStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final e getText() {
        return this.text;
    }

    public final TextLayoutResult l(long constraints, u layoutDirection, TextLayoutResult prevResult) {
        if (prevResult != null && x5.a(prevResult, this.text, this.style, this.placeholders, this.maxLines, this.softWrap, this.overflow, this.density, layoutDirection, this.fontFamilyResolver, constraints)) {
            return prevResult.a(new TextLayoutInput(prevResult.getLayoutInput().getText(), this.style, prevResult.getLayoutInput().g(), prevResult.getLayoutInput().getMaxLines(), prevResult.getLayoutInput().getSoftWrap(), prevResult.getLayoutInput().getOverflow(), prevResult.getLayoutInput().getDensity(), prevResult.getLayoutInput().getLayoutDirection(), prevResult.getLayoutInput().getFontFamilyResolver(), constraints, (DefaultConstructorMarker) null), d.d(constraints, l6.s.c((((long) f4.a(prevResult.getMultiParagraph().getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String())) & 4294967295L) | (((long) f4.a(prevResult.getMultiParagraph().getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String())) << 32))));
        }
        p pVarN = n(constraints, layoutDirection);
        return new TextLayoutResult(new TextLayoutInput(this.text, this.style, this.placeholders, this.maxLines, this.softWrap, this.overflow, this.density, layoutDirection, this.fontFamilyResolver, constraints, (DefaultConstructorMarker) null), pVarN, d.d(constraints, l6.s.c((((long) f4.a(pVarN.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String())) & 4294967295L) | (((long) f4.a(pVarN.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String())) << 32))), null);
    }

    public final void m(u layoutDirection) {
        s sVar = this.paragraphIntrinsics;
        if (sVar == null || layoutDirection != this.intrinsicsLayoutDirection || sVar.b()) {
            this.intrinsicsLayoutDirection = layoutDirection;
            sVar = new s(this.text, c4.d(this.style, layoutDirection), this.placeholders, this.density, this.fontFamilyResolver);
        }
        this.paragraphIntrinsics = sVar;
    }

    private e4(e eVar, TextStyle textStyle, int i11, int i12, boolean z11, int i13, l6.e eVar2, m.b bVar, List<e.Range<Placeholder>> list) {
        this.text = eVar;
        this.style = textStyle;
        this.maxLines = i11;
        this.minLines = i12;
        this.softWrap = z11;
        this.overflow = i13;
        this.density = eVar2;
        this.fontFamilyResolver = bVar;
        this.placeholders = list;
        if (!(i11 > 0)) {
            s2.e.a("no maxLines");
        }
        if (!(i12 > 0)) {
            s2.e.a("no minLines");
        }
        if (i12 <= i11) {
            return;
        }
        s2.e.a("minLines greater than maxLines");
    }

    public /* synthetic */ e4(e eVar, TextStyle textStyle, int i11, int i12, boolean z11, int i13, l6.e eVar2, m.b bVar, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, textStyle, (i14 & 4) != 0 ? Integer.MAX_VALUE : i11, (i14 & 8) != 0 ? 1 : i12, (i14 & 16) != 0 ? true : z11, (i14 & 32) != 0 ? v.INSTANCE.a() : i13, eVar2, bVar, (i14 & 256) != 0 ? kotlin.collections.u.n() : list, null);
    }
}
