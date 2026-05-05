package x5;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.Spanned;
import android.text.TextUtils;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import v4.Shadow;

/* JADX INFO: compiled from: AndroidParagraph.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r*\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u0014*\u00020\u00112\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ[\u0010&\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00042\b\b\u0002\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J'\u00107\u001a\u0002062\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u0002002\u0006\u00109\u001a\u00020\u0004H\u0016¢\u0006\u0004\b:\u0010;J)\u0010@\u001a\u00020\u00192\u0006\u0010<\u001a\u0002062\u0006\u0010>\u001a\u00020=2\b\b\u0001\u0010?\u001a\u00020\u0004H\u0016¢\u0006\u0004\b@\u0010AJ\u001f\u0010E\u001a\u00020D2\u0006\u0010B\u001a\u00020\u00042\u0006\u0010C\u001a\u00020\u0004H\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u0002002\u0006\u00109\u001a\u00020\u0004H\u0016¢\u0006\u0004\bG\u0010;J\u0017\u0010H\u001a\u0002062\u0006\u00109\u001a\u00020\u0004H\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020(2\u0006\u0010J\u001a\u00020\u0004H\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020(2\u0006\u0010J\u001a\u00020\u0004H\u0016¢\u0006\u0004\bM\u0010LJ\u0017\u0010N\u001a\u00020(2\u0006\u0010J\u001a\u00020\u0004H\u0016¢\u0006\u0004\bN\u0010LJ\u0017\u0010O\u001a\u00020(2\u0006\u0010J\u001a\u00020\u0004H\u0016¢\u0006\u0004\bO\u0010LJ\u0017\u0010P\u001a\u00020(2\u0006\u0010J\u001a\u00020\u0004H\u0016¢\u0006\u0004\bP\u0010LJ\u0017\u0010Q\u001a\u00020(2\u0006\u0010J\u001a\u00020\u0004H\u0016¢\u0006\u0004\bQ\u0010LJ\u0017\u0010R\u001a\u00020\u00042\u0006\u0010J\u001a\u00020\u0004H\u0016¢\u0006\u0004\bR\u0010SJ\u001f\u0010U\u001a\u00020\u00042\u0006\u0010J\u001a\u00020\u00042\u0006\u0010T\u001a\u00020\u0014H\u0016¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u0004H\u0016¢\u0006\u0004\bW\u0010SJ\u001f\u0010Y\u001a\u00020(2\u0006\u00109\u001a\u00020\u00042\u0006\u0010X\u001a\u00020\u0014H\u0016¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020[2\u0006\u00109\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\\\u0010]J\u0017\u0010^\u001a\u00020[2\u0006\u00109\u001a\u00020\u0004H\u0016¢\u0006\u0004\b^\u0010]JE\u0010i\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010`\u001a\u00020_2\b\u0010b\u001a\u0004\u0018\u00010a2\b\u0010d\u001a\u0004\u0018\u00010c2\b\u0010f\u001a\u0004\u0018\u00010e2\u0006\u0010h\u001a\u00020gH\u0016¢\u0006\u0004\bi\u0010jJM\u0010n\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010l\u001a\u00020k2\u0006\u0010m\u001a\u00020(2\b\u0010b\u001a\u0004\u0018\u00010a2\b\u0010d\u001a\u0004\u0018\u00010c2\b\u0010f\u001a\u0004\u0018\u00010e2\u0006\u0010h\u001a\u00020gH\u0016¢\u0006\u0004\bn\u0010oR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bx\u0010u\u001a\u0004\by\u0010wR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bz\u0010O\u001a\u0004\b{\u0010|R\u0014\u0010~\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010}R$\u0010%\u001a\u00020$8\u0000X\u0081\u0004¢\u0006\u0016\n\u0004\bN\u0010\u007f\u0012\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R'\u0010\u0088\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001000\u0084\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bG\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0016\u0010\u008a\u0001\u001a\u00020(8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bx\u0010\u0089\u0001R\u0016\u0010\u008b\u0001\u001a\u00020(8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bt\u0010\u0089\u0001R\u0016\u0010\u008c\u0001\u001a\u00020(8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bp\u0010\u0089\u0001R\u0016\u0010\u008d\u0001\u001a\u00020(8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bz\u0010\u0089\u0001R\u0017\u0010\u008f\u0001\u001a\u00020(8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008e\u0001\u0010\u0089\u0001R\u0017\u0010\u0091\u0001\u001a\u00020(8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0090\u0001\u0010\u0089\u0001R\u0017\u0010\u0094\u0001\u001a\u00020\u00148VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0016\u0010\u0096\u0001\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0095\u0001\u0010wR \u0010\u009b\u0001\u001a\u00030\u0097\u00018@X\u0081\u0004¢\u0006\u0010\u0012\u0006\b\u009a\u0001\u0010\u0083\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001¨\u0006\u009c\u0001"}, d2 = {"Lx5/b;", "Lx5/x;", "Lf6/e;", "paragraphIntrinsics", "", "maxLines", "Li6/v;", "overflow", "Ll6/c;", "constraints", "<init>", "(Lf6/e;IIJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ly5/j0;", "", "Lh6/g;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Ly5/j0;)[Lh6/g;", "Landroid/text/Spanned;", "Ljava/lang/Class;", "clazz", "", "N", "(Landroid/text/Spanned;Ljava/lang/Class;)Z", "Lv4/l1;", "canvas", "Ll30/j0;", "O", "(Lv4/l1;)V", "alignment", "justificationMode", "Landroid/text/TextUtils$TruncateAt;", "ellipsize", "hyphens", "breakStrategy", "lineBreakStyle", "lineBreakWordStyle", "", "charSequence", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(IILandroid/text/TextUtils$TruncateAt;IIIIILjava/lang/CharSequence;)Ly5/j0;", "", "vertical", "q", "(F)I", "Lu4/e;", "position", "j", "(J)I", "Lu4/g;", "rect", "Lx5/l3;", "granularity", "Lx5/p3;", "inclusionStrategy", "Lx5/z3;", "r", "(Lu4/g;ILx5/p3;)J", "offset", m20.a.f49006c, "(I)Lu4/g;", "range", "", "array", "arrayStart", "x", "(J[FI)V", "start", "end", "Lv4/q3;", "t", "(II)Lv4/q3;", "g", "h", "(I)J", "lineIndex", "w", "(I)F", "n", "f", "J", "B", "o", "k", "(I)I", "visibleEnd", "l", "(IZ)I", "z", "usePrimaryDirection", "v", "(IZ)F", "Li6/i;", "e", "(I)Li6/i;", "A", "Lv4/r1;", "color", "Lv4/c4;", "shadow", "Li6/k;", "textDecoration", "Lx4/g;", "drawStyle", "Lv4/c1;", "blendMode", "F", "(Lv4/l1;JLv4/c4;Li6/k;Lx4/g;I)V", "Lv4/j1;", "brush", "alpha", "s", "(Lv4/l1;Lv4/j1;FLv4/c4;Li6/k;Lx4/g;I)V", "a", "Lf6/e;", "getParagraphIntrinsics", "()Lf6/e;", "b", "I", "getMaxLines", "()I", "c", "getOverflow-gIe3tQ8", "d", "getConstraints-msEJaDk", "()J", "Ly5/j0;", "layout", "Ljava/lang/CharSequence;", "getCharSequence$ui_text", "()Ljava/lang/CharSequence;", "getCharSequence$ui_text$annotations", "()V", "", "Ljava/util/List;", "E", "()Ljava/util/List;", "placeholderRects", "()F", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "maxIntrinsicWidth", "minIntrinsicWidth", "i", "firstBaseline", "y", "lastBaseline", "p", "()Z", "didExceedMaxLines", "m", "lineCount", "Lf6/i;", "M", "()Lf6/i;", "getTextPaint$ui_text$annotations", "textPaint", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f6.e paragraphIntrinsics;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int maxLines;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int overflow;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long constraints;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final y5.j0 layout;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final CharSequence charSequence;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final List<u4.g> placeholderRects;

    /* JADX INFO: compiled from: AndroidParagraph.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f85817a;

        static {
            int[] iArr = new int[i6.i.values().length];
            try {
                iArr[i6.i.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i6.i.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f85817a = iArr;
        }
    }

    public /* synthetic */ b(f6.e eVar, int i11, int i12, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, i11, i12, j11);
    }

    private final y5.j0 H(int alignment, int justificationMode, TextUtils.TruncateAt ellipsize, int maxLines, int hyphens, int breakStrategy, int lineBreakStyle, int lineBreakWordStyle, CharSequence charSequence) {
        return new y5.j0(charSequence, c(), M(), alignment, ellipsize, this.paragraphIntrinsics.getTextDirectionHeuristic(), 1.0f, 0.0f, f6.c.b(this.paragraphIntrinsics.getStyle()), true, maxLines, breakStrategy, lineBreakStyle, lineBreakWordStyle, hyphens, justificationMode, null, null, this.paragraphIntrinsics.getLayoutIntrinsics(), 196736, null);
    }

    static /* synthetic */ y5.j0 I(b bVar, int i11, int i12, TextUtils.TruncateAt truncateAt, int i13, int i14, int i15, int i16, int i17, CharSequence charSequence, int i18, Object obj) {
        return bVar.H(i11, i12, truncateAt, i13, i14, i15, i16, i17, (i18 & 256) != 0 ? bVar.charSequence : charSequence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean K(p3 p3Var, RectF rectF, RectF rectF2) {
        return p3Var.a(v4.w3.f(rectF), v4.w3.f(rectF2));
    }

    private final h6.g[] L(y5.j0 j0Var) {
        if (!(j0Var.G() instanceof Spanned)) {
            return null;
        }
        CharSequence charSequenceG = j0Var.G();
        kotlin.jvm.internal.s.g(charSequenceG, "null cannot be cast to non-null type android.text.Spanned");
        if (!N((Spanned) charSequenceG, h6.g.class)) {
            return null;
        }
        CharSequence charSequenceG2 = j0Var.G();
        kotlin.jvm.internal.s.g(charSequenceG2, "null cannot be cast to non-null type android.text.Spanned");
        return (h6.g[]) ((Spanned) charSequenceG2).getSpans(0, j0Var.G().length(), h6.g.class);
    }

    private final boolean N(Spanned spanned, Class<?> cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    private final void O(v4.l1 canvas) {
        Canvas canvasD = v4.f0.d(canvas);
        if (p()) {
            canvasD.save();
            canvasD.clipRect(0.0f, 0.0f, c(), b());
        }
        this.layout.L(canvasD);
        if (p()) {
            canvasD.restore();
        }
    }

    @Override // x5.x
    public i6.i A(int offset) {
        return this.layout.K(offset) ? i6.i.Rtl : i6.i.Ltr;
    }

    @Override // x5.x
    public float B(int lineIndex) {
        return this.layout.l(lineIndex);
    }

    @Override // x5.x
    public u4.g D(int offset) {
        boolean z11 = false;
        if (offset >= 0 && offset < this.charSequence.length()) {
            z11 = true;
        }
        if (!z11) {
            d6.a.a("offset(" + offset + ") is out of bounds [0," + this.charSequence.length() + ')');
        }
        RectF rectFC = this.layout.c(offset);
        return new u4.g(rectFC.left, rectFC.top, rectFC.right, rectFC.bottom);
    }

    @Override // x5.x
    public List<u4.g> E() {
        return this.placeholderRects;
    }

    @Override // x5.x
    public void F(v4.l1 canvas, long color, Shadow shadow, i6.k textDecoration, x4.g drawStyle, int blendMode) {
        int backingBlendMode = M().getBackingBlendMode();
        f6.i iVarM = M();
        iVarM.h(color);
        iVarM.j(shadow);
        iVarM.k(textDecoration);
        iVarM.i(drawStyle);
        iVarM.e(blendMode);
        O(canvas);
        M().e(backingBlendMode);
    }

    public float J(int lineIndex) {
        return this.layout.k(lineIndex);
    }

    public final f6.i M() {
        return this.paragraphIntrinsics.getTextPaint();
    }

    @Override // x5.x
    public float a() {
        return this.paragraphIntrinsics.a();
    }

    @Override // x5.x
    public float b() {
        return this.layout.f();
    }

    @Override // x5.x
    public float c() {
        return l6.c.l(this.constraints);
    }

    @Override // x5.x
    public float d() {
        return this.paragraphIntrinsics.d();
    }

    @Override // x5.x
    public i6.i e(int offset) {
        return this.layout.z(this.layout.q(offset)) == 1 ? i6.i.Ltr : i6.i.Rtl;
    }

    @Override // x5.x
    public float f(int lineIndex) {
        return this.layout.w(lineIndex);
    }

    @Override // x5.x
    public u4.g g(int offset) {
        if (!(offset >= 0 && offset <= this.charSequence.length())) {
            d6.a.a("offset(" + offset + ") is out of bounds [0," + this.charSequence.length() + ']');
        }
        float fB = y5.j0.B(this.layout, offset, false, 2, null);
        int iQ = this.layout.q(offset);
        return new u4.g(fB, this.layout.w(iQ), fB, this.layout.l(iQ));
    }

    @Override // x5.x
    public long h(int offset) {
        z5.h hVarI = this.layout.I();
        return a4.b(z5.g.b(hVarI, offset), z5.g.a(hVarI, offset));
    }

    @Override // x5.x
    public float i() {
        return J(0);
    }

    @Override // x5.x
    public int j(long position) {
        return this.layout.y(this.layout.r((int) Float.intBitsToFloat((int) (4294967295L & position))), Float.intBitsToFloat((int) (position >> 32)));
    }

    @Override // x5.x
    public int k(int lineIndex) {
        return this.layout.v(lineIndex);
    }

    @Override // x5.x
    public int l(int lineIndex, boolean visibleEnd) {
        return visibleEnd ? this.layout.x(lineIndex) : this.layout.p(lineIndex);
    }

    @Override // x5.x
    public int m() {
        return this.layout.getLineCount();
    }

    @Override // x5.x
    public float n(int lineIndex) {
        return this.layout.u(lineIndex);
    }

    @Override // x5.x
    public float o(int lineIndex) {
        return this.layout.s(lineIndex);
    }

    @Override // x5.x
    public boolean p() {
        return this.layout.getDidExceedMaxLines();
    }

    @Override // x5.x
    public int q(float vertical) {
        return this.layout.r((int) vertical);
    }

    @Override // x5.x
    public long r(u4.g rect, int granularity, final p3 inclusionStrategy) {
        int[] iArrC = this.layout.C(v4.w3.c(rect), c.r(granularity), new z30.p() { // from class: x5.a
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(b.K(inclusionStrategy, (RectF) obj, (RectF) obj2));
            }
        });
        return iArrC == null ? z3.INSTANCE.a() : a4.b(iArrC[0], iArrC[1]);
    }

    @Override // x5.x
    public void s(v4.l1 canvas, v4.j1 brush, float alpha, Shadow shadow, i6.k textDecoration, x4.g drawStyle, int blendMode) {
        int backingBlendMode = M().getBackingBlendMode();
        f6.i iVarM = M();
        float fC = c();
        iVarM.f(brush, u4.k.d((((long) Float.floatToRawIntBits(b())) & 4294967295L) | (Float.floatToRawIntBits(fC) << 32)), alpha);
        iVarM.j(shadow);
        iVarM.k(textDecoration);
        iVarM.i(drawStyle);
        iVarM.e(blendMode);
        O(canvas);
        M().e(backingBlendMode);
    }

    @Override // x5.x
    public v4.q3 t(int start, int end) {
        if (!(start >= 0 && start <= end && end <= this.charSequence.length())) {
            d6.a.a("start(" + start + ") or end(" + end + ") is out of range [0.." + this.charSequence.length() + "], or start > end!");
        }
        Path path = new Path();
        this.layout.F(start, end, path);
        return v4.x0.c(path);
    }

    @Override // x5.x
    public float v(int offset, boolean usePrimaryDirection) {
        return usePrimaryDirection ? y5.j0.B(this.layout, offset, false, 2, null) : y5.j0.E(this.layout, offset, false, 2, null);
    }

    @Override // x5.x
    public float w(int lineIndex) {
        return this.layout.t(lineIndex);
    }

    @Override // x5.x
    public void x(long range, float[] array, int arrayStart) {
        this.layout.a(z3.l(range), z3.k(range), array, arrayStart);
    }

    @Override // x5.x
    public float y() {
        return J(m() - 1);
    }

    @Override // x5.x
    public int z(int offset) {
        return this.layout.q(offset);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f6  */
    /* JADX WARN: Type inference failed for: r0v10, types: [x5.b] */
    /* JADX WARN: Type inference failed for: r0v12, types: [x5.b] */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v4, types: [x5.b] */
    /* JADX WARN: Type inference failed for: r0v5, types: [x5.b] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v42 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r22v0, types: [x5.b] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private b(f6.e r23, int r24, int r25, long r26) {
        /*
            Method dump skipped, instruction units count: 796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x5.b.<init>(f6.e, int, int, long):void");
    }
}
