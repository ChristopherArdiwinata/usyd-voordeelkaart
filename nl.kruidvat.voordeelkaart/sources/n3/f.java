package n3;

import b6.m;
import com.adyen.checkout.components.core.Address;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.c4;
import kotlin.f4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n3.d;
import x5.Placeholder;
import x5.TextLayoutInput;
import x5.TextLayoutResult;
import x5.TextStyle;
import x5.e;

/* JADX INFO: compiled from: MultiParagraphLayoutCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001:\u0001?Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001e\u0010\u001fJe\u0010!\u001a\u00020 2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0014\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b%\u0010$J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020 2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b-\u0010.J'\u00103\u001a\u0002022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010/\u001a\u00020\u00172\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u0002052\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\u0002002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b8\u00109J%\u0010:\u001a\u00020\n*\u0004\u0018\u0001022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020 H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020 H\u0002¢\u0006\u0004\b>\u0010=R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010ER\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010DR\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010DR$\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010HR\u0016\u0010L\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010KR.\u0010S\u001a\u0004\u0018\u00010M2\b\u0010N\u001a\u0004\u0018\u00010M8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b%\u0010O\u001a\u0004\b?\u0010P\"\u0004\bQ\u0010RR$\u0010\u0005\u001a\u00020\u00042\u0006\u0010N\u001a\u00020\u00048\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b:\u0010T\"\u0004\bU\u0010VR\u0018\u0010X\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010WR\u0018\u0010Z\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010YR\u0018\u0010\\\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010[R\u0016\u0010]\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010DR\u0016\u0010^\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010DR\u001c\u0010a\u001a\b\u0018\u00010_R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010`R(\u0010g\u001a\u00020b8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b-\u0010K\u0012\u0004\bf\u0010=\u001a\u0004\bc\u0010d\"\u0004\be\u0010,R\u0011\u0010i\u001a\u0002028F¢\u0006\u0006\u001a\u0004\bC\u0010hR\u0013\u0010j\u001a\u0004\u0018\u0001028F¢\u0006\u0006\u001a\u0004\bA\u0010h¨\u0006k"}, d2 = {"Ln3/f;", "", "Lx5/e;", "text", "Lx5/b4;", "style", "Lb6/m$b;", "fontFamilyResolver", "Li6/v;", "overflow", "", "softWrap", "", "maxLines", "minLines", "", "Lx5/e$d;", "Lx5/f0;", "placeholders", "Lc3/c4;", "autoSize", "<init>", "(Lx5/e;Lx5/b4;Lb6/m$b;IZIILjava/util/List;Lc3/c4;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll6/c;", "constraints", "Ll6/u;", "layoutDirection", "f", "(JLl6/u;)Z", OTUXParamsKeys.OT_UX_WIDTH, "d", "(ILl6/u;)I", "Ll30/j0;", "q", "(Lx5/e;Lx5/b4;Lb6/m$b;IZIILjava/util/List;Lc3/c4;)V", "i", "(Ll6/u;)I", "j", "", "toString", "()Ljava/lang/String;", "Ln3/b;", "op", "l", "(J)V", "r", "(JLl6/u;)J", "finalConstraints", "Lx5/p;", "multiParagraph", "Lx5/s3;", "p", "(Ll6/u;JLx5/p;)Lx5/s3;", "Lx5/s;", "n", "(Ll6/u;)Lx5/s;", "e", "(JLl6/u;)Lx5/p;", "k", "(Lx5/s3;JLl6/u;)Z", "g", "()V", "h", "a", "Lx5/e;", "b", "Lb6/m$b;", "c", "I", "Z", "Ljava/util/List;", "Ln3/d;", "Ln3/d;", "mMinLinesConstrainer", "Ln3/a;", "J", "lastDensity", "Ll6/e;", "value", "Ll6/e;", "()Ll6/e;", "m", "(Ll6/e;)V", "density", "Lx5/b4;", "o", "(Lx5/b4;)V", "Lx5/s;", "paragraphIntrinsics", "Ll6/u;", "intrinsicsLayoutDirection", "Lx5/s3;", "layoutCache", "cachedIntrinsicHeightInputWidth", "cachedIntrinsicHeight", "Ln3/f$a;", "Ln3/f$a;", "_textAutoSizeLayoutScope", "", "getHistoryFlag$foundation", "()J", "setHistoryFlag$foundation", "getHistoryFlag$foundation$annotations", "historyFlag", "()Lx5/s3;", "textLayoutResult", "layoutOrNull", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private x5.e text;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private m.b fontFamilyResolver;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int overflow;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean softWrap;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int maxLines;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int minLines;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private List<e.Range<Placeholder>> placeholders;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private d mMinLinesConstrainer;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private long lastDensity;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private l6.e density;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private TextStyle style;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private x5.s paragraphIntrinsics;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private l6.u intrinsicsLayoutDirection;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private TextLayoutResult layoutCache;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int cachedIntrinsicHeightInputWidth;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int cachedIntrinsicHeight;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private a _textAutoSizeLayoutScope;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long historyFlag;

    /* JADX INFO: compiled from: MultiParagraphLayoutCache.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Ln3/f$a;", "", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class a implements l6.e {
    }

    public /* synthetic */ f(x5.e eVar, TextStyle textStyle, m.b bVar, int i11, boolean z11, int i12, int i13, List list, c4 c4Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, textStyle, bVar, i11, z11, i12, i13, list, c4Var);
    }

    private final x5.p e(long constraints, l6.u layoutDirection) {
        x5.s sVarN = n(layoutDirection);
        return new x5.p(sVarN, c.a(constraints, this.softWrap, this.overflow, sVarN.a()), c.b(this.softWrap, this.overflow, this.maxLines), this.overflow, null);
    }

    private final void g() {
        this.paragraphIntrinsics = null;
        this.layoutCache = null;
        this.cachedIntrinsicHeight = -1;
        this.cachedIntrinsicHeightInputWidth = -1;
        this._textAutoSizeLayoutScope = null;
    }

    private final void h() {
        l(b.INSTANCE.d());
        this.paragraphIntrinsics = null;
        this.layoutCache = null;
        this.cachedIntrinsicHeight = -1;
        this.cachedIntrinsicHeightInputWidth = -1;
    }

    private final boolean k(TextLayoutResult textLayoutResult, long j11, l6.u uVar) {
        if (textLayoutResult == null || textLayoutResult.getMultiParagraph().getIntrinsics().b() || uVar != textLayoutResult.getLayoutInput().getLayoutDirection()) {
            return true;
        }
        if (l6.c.f(j11, textLayoutResult.getLayoutInput().getConstraints())) {
            return false;
        }
        return l6.c.l(j11) != l6.c.l(textLayoutResult.getLayoutInput().getConstraints()) || l6.c.n(j11) != l6.c.n(textLayoutResult.getLayoutInput().getConstraints()) || ((float) l6.c.k(j11)) < textLayoutResult.getMultiParagraph().getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() || textLayoutResult.getMultiParagraph().getDidExceedMaxLines();
    }

    private final void l(long op2) {
        this.historyFlag = op2 | (this.historyFlag << 2);
    }

    private final x5.s n(l6.u layoutDirection) {
        x5.s sVar = this.paragraphIntrinsics;
        if (sVar == null || layoutDirection != this.intrinsicsLayoutDirection || sVar.b()) {
            this.intrinsicsLayoutDirection = layoutDirection;
            x5.e eVar = this.text;
            TextStyle textStyleD = x5.c4.d(this.style, layoutDirection);
            l6.e eVar2 = this.density;
            kotlin.jvm.internal.s.f(eVar2);
            m.b bVar = this.fontFamilyResolver;
            List<e.Range<Placeholder>> listN = this.placeholders;
            if (listN == null) {
                listN = kotlin.collections.u.n();
            }
            sVar = new x5.s(eVar, textStyleD, listN, eVar2, bVar);
        }
        this.paragraphIntrinsics = sVar;
        return sVar;
    }

    private final void o(TextStyle textStyle) {
        boolean zG = textStyle.G(this.style);
        this.style = textStyle;
        if (zG) {
            return;
        }
        h();
    }

    private final TextLayoutResult p(l6.u layoutDirection, long finalConstraints, x5.p multiParagraph) {
        float fMin = Math.min(multiParagraph.getIntrinsics().a(), multiParagraph.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
        x5.e eVar = this.text;
        TextStyle textStyle = this.style;
        List<e.Range<Placeholder>> listN = this.placeholders;
        if (listN == null) {
            listN = kotlin.collections.u.n();
        }
        int i11 = this.maxLines;
        boolean z11 = this.softWrap;
        int i12 = this.overflow;
        l6.e eVar2 = this.density;
        kotlin.jvm.internal.s.f(eVar2);
        return new TextLayoutResult(new TextLayoutInput(eVar, textStyle, listN, i11, z11, i12, eVar2, layoutDirection, this.fontFamilyResolver, finalConstraints, (DefaultConstructorMarker) null), multiParagraph, l6.d.d(finalConstraints, l6.s.c((((long) f4.a(fMin)) << 32) | (((long) f4.a(multiParagraph.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String())) & 4294967295L))), null);
    }

    private final long r(long constraints, l6.u layoutDirection) {
        d.Companion companion = d.INSTANCE;
        d dVar = this.mMinLinesConstrainer;
        TextStyle textStyle = this.style;
        l6.e eVar = this.density;
        kotlin.jvm.internal.s.f(eVar);
        d dVarA = companion.a(dVar, layoutDirection, textStyle, eVar, this.fontFamilyResolver);
        this.mMinLinesConstrainer = dVarA;
        return dVarA.c(constraints, this.minLines);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final l6.e getDensity() {
        return this.density;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextLayoutResult getLayoutCache() {
        return this.layoutCache;
    }

    public final TextLayoutResult c() {
        TextLayoutResult textLayoutResult = this.layoutCache;
        if (textLayoutResult != null) {
            return textLayoutResult;
        }
        throw new IllegalStateException("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: " + this);
    }

    public final int d(int width, l6.u layoutDirection) {
        int i11 = this.cachedIntrinsicHeightInputWidth;
        int i12 = this.cachedIntrinsicHeight;
        if (width == i11 && i11 != -1) {
            return i12;
        }
        long jA = l6.d.a(0, width, 0, Integer.MAX_VALUE);
        if (this.minLines > 1) {
            jA = r(jA, layoutDirection);
        }
        int iF = f40.k.f(f4.a(e(jA, layoutDirection).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()), l6.c.m(jA));
        this.cachedIntrinsicHeightInputWidth = width;
        this.cachedIntrinsicHeight = iF;
        return iF;
    }

    public final boolean f(long constraints, l6.u layoutDirection) {
        l(b.INSTANCE.a());
        if (this.minLines > 1) {
            constraints = r(constraints, layoutDirection);
        }
        if (k(this.layoutCache, constraints, layoutDirection)) {
            this.layoutCache = p(layoutDirection, constraints, e(constraints, layoutDirection));
            return true;
        }
        TextLayoutResult textLayoutResult = this.layoutCache;
        kotlin.jvm.internal.s.f(textLayoutResult);
        if (l6.c.f(constraints, textLayoutResult.getLayoutInput().getConstraints())) {
            return false;
        }
        TextLayoutResult textLayoutResult2 = this.layoutCache;
        kotlin.jvm.internal.s.f(textLayoutResult2);
        this.layoutCache = p(layoutDirection, constraints, textLayoutResult2.getMultiParagraph());
        return true;
    }

    public final int i(l6.u layoutDirection) {
        return f4.a(n(layoutDirection).a());
    }

    public final int j(l6.u layoutDirection) {
        return f4.a(n(layoutDirection).d());
    }

    public final void m(l6.e eVar) {
        l6.e eVar2 = this.density;
        long jD = eVar != null ? n3.a.d(eVar) : n3.a.INSTANCE.a();
        if (eVar2 == null) {
            this.density = eVar;
            this.lastDensity = jD;
        } else if (eVar == null || !n3.a.e(this.lastDensity, jD)) {
            this.density = eVar;
            this.lastDensity = jD;
            l(b.INSTANCE.b());
            g();
        }
    }

    public final void q(x5.e text, TextStyle style, m.b fontFamilyResolver, int overflow, boolean softWrap, int maxLines, int minLines, List<e.Range<Placeholder>> placeholders, c4 autoSize) {
        this.text = text;
        o(style);
        this.fontFamilyResolver = fontFamilyResolver;
        this.overflow = overflow;
        this.softWrap = softWrap;
        this.maxLines = maxLines;
        this.minLines = minLines;
        this.placeholders = placeholders;
        l(b.INSTANCE.c());
        g();
    }

    public String toString() {
        TextLayoutInput layoutInput;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("MultiParagraphLayoutCache(textLayoutResult=");
        TextLayoutResult textLayoutResult = this.layoutCache;
        Object objA = Address.ADDRESS_NULL_PLACEHOLDER;
        sb2.append(textLayoutResult != null ? "<TextLayoutResult>" : Address.ADDRESS_NULL_PLACEHOLDER);
        sb2.append(", lastDensity=");
        sb2.append((Object) n3.a.h(this.lastDensity));
        sb2.append(", history=");
        sb2.append(this.historyFlag);
        sb2.append(", constraints=");
        TextLayoutResult textLayoutResult2 = this.layoutCache;
        if (textLayoutResult2 != null && (layoutInput = textLayoutResult2.getLayoutInput()) != null) {
            objA = l6.c.a(layoutInput.getConstraints());
        }
        sb2.append(objA);
        sb2.append(')');
        return sb2.toString();
    }

    private f(x5.e eVar, TextStyle textStyle, m.b bVar, int i11, boolean z11, int i12, int i13, List<e.Range<Placeholder>> list, c4 c4Var) {
        this.text = eVar;
        this.fontFamilyResolver = bVar;
        this.overflow = i11;
        this.softWrap = z11;
        this.maxLines = i12;
        this.minLines = i13;
        this.placeholders = list;
        this.lastDensity = n3.a.INSTANCE.a();
        this.style = textStyle;
        this.cachedIntrinsicHeightInputWidth = -1;
        this.cachedIntrinsicHeight = -1;
    }
}
