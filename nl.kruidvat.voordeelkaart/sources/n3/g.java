package n3;

import b6.m;
import com.adyen.checkout.components.core.Address;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.f4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import n3.d;
import x5.TextLayoutInput;
import x5.TextLayoutResult;
import x5.TextStyle;
import x5.c4;

/* JADX INFO: compiled from: ParagraphLayoutCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0013H\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b#\u0010 J\u001d\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b%\u0010&JE\u0010'\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020)2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b1\u00100J\u000f\u00102\u001a\u00020\u0002H\u0016¢\u0006\u0004\b2\u00103R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010;R\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010;R\u0016\u0010@\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010?R.\u0010G\u001a\u0004\u0018\u00010A2\b\u0010B\u001a\u0004\u0018\u00010A8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010C\u001a\u0004\b4\u0010D\"\u0004\bE\u0010FR$\u0010L\u001a\u0004\u0018\u00010)8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b1\u0010H\u001a\u0004\b<\u0010I\"\u0004\bJ\u0010KR\"\u0010P\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u0010=\u001a\u0004\b6\u0010M\"\u0004\bN\u0010OR\"\u0010T\u001a\u00020Q8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010?\u001a\u0004\b8\u0010R\"\u0004\bS\u0010\u0015R\u0018\u0010W\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010VR\u0018\u0010Y\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010XR\u0018\u0010[\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010ZR\u0016\u0010\\\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010?R\u0016\u0010]\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010;R\u0016\u0010^\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010;R(\u0010d\u001a\u00020_8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b`\u0010?\u0012\u0004\bc\u0010\"\u001a\u0004\ba\u0010R\"\u0004\bb\u0010\u0015R\u0014\u0010f\u001a\u00020\u00138@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u0010e¨\u0006g"}, d2 = {"Ln3/g;", "", "", "text", "Lx5/b4;", "style", "Lb6/m$b;", "fontFamilyResolver", "Li6/v;", "overflow", "", "softWrap", "", "maxLines", "minLines", "<init>", "(Ljava/lang/String;Lx5/b4;Lb6/m$b;IZIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ln3/b;", "op", "Ll30/j0;", "m", "(J)V", "Ll6/c;", "constraints", "Ll6/u;", "layoutDirection", "r", "(JLl6/u;Lx5/b4;)J", "Lx5/a0;", "o", "(Ll6/u;)Lx5/a0;", "l", "(JLl6/u;)Z", "i", "()V", "h", OTUXParamsKeys.OT_UX_WIDTH, "f", "(ILl6/u;)I", "q", "(Ljava/lang/String;Lx5/b4;Lb6/m$b;IZII)V", "Lx5/x;", "g", "(JLl6/u;)Lx5/x;", "Lx5/s3;", "p", "(Lx5/b4;)Lx5/s3;", "k", "(Ll6/u;)I", "j", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "Lx5/b4;", "c", "Lb6/m$b;", "d", "I", "e", "Z", "Ln3/a;", "J", "lastDensity", "Ll6/e;", "value", "Ll6/e;", "()Ll6/e;", "n", "(Ll6/e;)V", "density", "Lx5/x;", "()Lx5/x;", "setParagraph$foundation", "(Lx5/x;)V", "paragraph", "()Z", "setDidOverflow$foundation", "(Z)V", "didOverflow", "Ll6/s;", "()J", "setLayoutSize-ozmzZPI$foundation", "layoutSize", "Ln3/d;", "Ln3/d;", "mMinLinesConstrainer", "Lx5/a0;", "paragraphIntrinsics", "Ll6/u;", "intrinsicsLayoutDirection", "prevConstraints", "cachedIntrinsicHeightInputWidth", "cachedIntrinsicHeight", "", "s", "getHistoryFlag$foundation", "setHistoryFlag$foundation", "getHistoryFlag$foundation$annotations", "historyFlag", "()Ll30/j0;", "observeFontChanges", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String text;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private TextStyle style;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private m.b fontFamilyResolver;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int overflow;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean softWrap;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int maxLines;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int minLines;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long lastDensity;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private l6.e density;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private x5.x paragraph;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean didOverflow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private long layoutSize;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private d mMinLinesConstrainer;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private x5.a0 paragraphIntrinsics;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private l6.u intrinsicsLayoutDirection;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private long prevConstraints;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int cachedIntrinsicHeightInputWidth;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int cachedIntrinsicHeight;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private long historyFlag;

    public /* synthetic */ g(String str, TextStyle textStyle, m.b bVar, int i11, boolean z11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, textStyle, bVar, i11, z11, i12, i13);
    }

    private final void i() {
        this.paragraph = null;
        this.paragraphIntrinsics = null;
        this.intrinsicsLayoutDirection = null;
        this.cachedIntrinsicHeightInputWidth = -1;
        this.cachedIntrinsicHeight = -1;
        this.prevConstraints = l6.c.INSTANCE.c(0, 0);
        long j11 = 0;
        this.layoutSize = l6.s.c((j11 & 4294967295L) | (j11 << 32));
        this.didOverflow = false;
    }

    private final boolean l(long constraints, l6.u layoutDirection) {
        x5.a0 a0Var;
        x5.x xVar = this.paragraph;
        if (xVar == null || (a0Var = this.paragraphIntrinsics) == null || a0Var.b() || layoutDirection != this.intrinsicsLayoutDirection) {
            return true;
        }
        if (l6.c.f(constraints, this.prevConstraints)) {
            return false;
        }
        return l6.c.l(constraints) != l6.c.l(this.prevConstraints) || l6.c.n(constraints) != l6.c.n(this.prevConstraints) || ((float) l6.c.k(constraints)) < xVar.b() || xVar.p();
    }

    private final void m(long op2) {
        this.historyFlag = op2 | (this.historyFlag << 2);
    }

    private final x5.a0 o(l6.u layoutDirection) {
        x5.a0 a0VarA = this.paragraphIntrinsics;
        if (a0VarA == null || layoutDirection != this.intrinsicsLayoutDirection || a0VarA.b()) {
            this.intrinsicsLayoutDirection = layoutDirection;
            String str = this.text;
            TextStyle textStyleD = c4.d(this.style, layoutDirection);
            List listN = kotlin.collections.u.n();
            l6.e eVar = this.density;
            kotlin.jvm.internal.s.f(eVar);
            a0VarA = x5.b0.a(str, textStyleD, listN, eVar, this.fontFamilyResolver, kotlin.collections.u.n());
        }
        this.paragraphIntrinsics = a0VarA;
        return a0VarA;
    }

    private final long r(long constraints, l6.u layoutDirection, TextStyle style) {
        d.Companion companion = d.INSTANCE;
        d dVar = this.mMinLinesConstrainer;
        l6.e eVar = this.density;
        kotlin.jvm.internal.s.f(eVar);
        d dVarA = companion.a(dVar, layoutDirection, style, eVar, this.fontFamilyResolver);
        this.mMinLinesConstrainer = dVarA;
        return dVarA.c(constraints, this.minLines);
    }

    static /* synthetic */ long s(g gVar, long j11, l6.u uVar, TextStyle textStyle, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            textStyle = gVar.style;
        }
        return gVar.r(j11, uVar, textStyle);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final l6.e getDensity() {
        return this.density;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getDidOverflow() {
        return this.didOverflow;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getLayoutSize() {
        return this.layoutSize;
    }

    public final j0 d() {
        x5.a0 a0Var = this.paragraphIntrinsics;
        if (a0Var != null) {
            a0Var.b();
        }
        return j0.f45804a;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final x5.x getParagraph() {
        return this.paragraph;
    }

    public final int f(int width, l6.u layoutDirection) {
        g gVar;
        l6.u uVar;
        int i11 = this.cachedIntrinsicHeightInputWidth;
        int i12 = this.cachedIntrinsicHeight;
        if (width == i11 && i11 != -1) {
            return i12;
        }
        long jA = l6.d.a(0, width, 0, Integer.MAX_VALUE);
        if (this.minLines > 1) {
            gVar = this;
            uVar = layoutDirection;
            jA = s(gVar, jA, uVar, null, 4, null);
        } else {
            gVar = this;
            uVar = layoutDirection;
        }
        int iF = f40.k.f(f4.a(g(jA, uVar).b()), l6.c.m(jA));
        gVar.cachedIntrinsicHeightInputWidth = width;
        gVar.cachedIntrinsicHeight = iF;
        return iF;
    }

    public final x5.x g(long constraints, l6.u layoutDirection) {
        x5.a0 a0VarO = o(layoutDirection);
        return x5.c0.c(a0VarO, c.a(constraints, this.softWrap, this.overflow, a0VarO.a()), c.b(this.softWrap, this.overflow, this.maxLines), this.overflow);
    }

    public final boolean h(long constraints, l6.u layoutDirection) {
        g gVar;
        l6.u uVar;
        m(b.INSTANCE.a());
        boolean z11 = true;
        if (this.minLines > 1) {
            gVar = this;
            uVar = layoutDirection;
            constraints = s(gVar, constraints, uVar, null, 4, null);
        } else {
            gVar = this;
            uVar = layoutDirection;
        }
        boolean z12 = false;
        if (l(constraints, uVar)) {
            x5.x xVarG = g(constraints, uVar);
            gVar.prevConstraints = constraints;
            gVar.layoutSize = l6.d.d(constraints, l6.s.c((((long) f4.a(xVarG.c())) << 32) | (((long) f4.a(xVarG.b())) & 4294967295L)));
            if (!i6.v.g(gVar.overflow, i6.v.INSTANCE.e()) && (((int) (r13 >> 32)) < xVarG.c() || ((int) (r13 & 4294967295L)) < xVarG.b())) {
                z12 = true;
            }
            gVar.didOverflow = z12;
            gVar.paragraph = xVarG;
            return true;
        }
        if (!l6.c.f(constraints, gVar.prevConstraints)) {
            x5.x xVar = gVar.paragraph;
            kotlin.jvm.internal.s.f(xVar);
            gVar.layoutSize = l6.d.d(constraints, l6.s.c((((long) f4.a(Math.min(xVar.a(), xVar.c()))) << 32) | (((long) f4.a(xVar.b())) & 4294967295L)));
            if (i6.v.g(gVar.overflow, i6.v.INSTANCE.e()) || (((int) (r7 >> 32)) >= xVar.c() && ((int) (4294967295L & r7)) >= xVar.b())) {
                z11 = false;
            }
            gVar.didOverflow = z11;
            gVar.prevConstraints = constraints;
        }
        return false;
    }

    public final int j(l6.u layoutDirection) {
        return f4.a(o(layoutDirection).a());
    }

    public final int k(l6.u layoutDirection) {
        return f4.a(o(layoutDirection).d());
    }

    public final void n(l6.e eVar) {
        l6.e eVar2 = this.density;
        long jD = eVar != null ? a.d(eVar) : a.INSTANCE.a();
        if (eVar2 == null) {
            this.density = eVar;
            this.lastDensity = jD;
        } else if (eVar == null || !a.e(this.lastDensity, jD)) {
            this.density = eVar;
            this.lastDensity = jD;
            m(b.INSTANCE.b());
            i();
        }
    }

    public final TextLayoutResult p(TextStyle style) {
        l6.e eVar;
        l6.u uVar = this.intrinsicsLayoutDirection;
        if (uVar == null || (eVar = this.density) == null) {
            return null;
        }
        x5.e eVar2 = new x5.e(this.text, null, 2, null);
        if (this.paragraph == null || this.paragraphIntrinsics == null) {
            return null;
        }
        long jB = l6.c.b(this.prevConstraints & (-8589934589L));
        return new TextLayoutResult(new TextLayoutInput(eVar2, style, kotlin.collections.u.n(), this.maxLines, this.softWrap, this.overflow, eVar, uVar, this.fontFamilyResolver, jB, (DefaultConstructorMarker) null), new x5.p(new x5.s(eVar2, style, kotlin.collections.u.n(), eVar, this.fontFamilyResolver), jB, this.maxLines, this.overflow, null), this.layoutSize, null);
    }

    public final void q(String text, TextStyle style, m.b fontFamilyResolver, int overflow, boolean softWrap, int maxLines, int minLines) {
        this.text = text;
        this.style = style;
        this.fontFamilyResolver = fontFamilyResolver;
        this.overflow = overflow;
        this.softWrap = softWrap;
        this.maxLines = maxLines;
        this.minLines = minLines;
        m(b.INSTANCE.c());
        i();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ParagraphLayoutCache(paragraph=");
        sb2.append(this.paragraph != null ? "<paragraph>" : Address.ADDRESS_NULL_PLACEHOLDER);
        sb2.append(", lastDensity=");
        sb2.append((Object) a.h(this.lastDensity));
        sb2.append(", history=");
        sb2.append(this.historyFlag);
        sb2.append(", constraints=$)");
        return sb2.toString();
    }

    private g(String str, TextStyle textStyle, m.b bVar, int i11, boolean z11, int i12, int i13) {
        this.text = str;
        this.style = textStyle;
        this.fontFamilyResolver = bVar;
        this.overflow = i11;
        this.softWrap = z11;
        this.maxLines = i12;
        this.minLines = i13;
        this.lastDensity = a.INSTANCE.a();
        long j11 = 0;
        this.layoutSize = l6.s.c((j11 & 4294967295L) | (j11 << 32));
        this.prevConstraints = l6.c.INSTANCE.c(0, 0);
        this.cachedIntrinsicHeightInputWidth = -1;
        this.cachedIntrinsicHeight = -1;
    }
}
