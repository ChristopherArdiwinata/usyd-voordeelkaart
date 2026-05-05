package h6;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import com.adyen.threeds2.R;
import f40.k;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.u;
import v4.e4;
import v4.j1;

/* JADX INFO: compiled from: BulletSpan.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0001\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016Jw\u0010'\u001a\u00020&2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00142\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010,R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010,R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00106\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00108\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00105¨\u00069"}, d2 = {"Lh6/c;", "Landroid/text/style/LeadingMarginSpan;", "Lv4/e4;", "shape", "", "bulletWidthPx", "bulletHeightPx", "gapWidthPx", "Lv4/j1;", "brush", "alpha", "Lx4/g;", "drawStyle", "Ll6/e;", "density", "textIndentPx", "<init>", "(Lv4/e4;FFFLv4/j1;FLx4/g;Ll6/e;F)V", "", "first", "", "getLeadingMargin", "(Z)I", "Landroid/graphics/Canvas;", "c", "Landroid/graphics/Paint;", "p", "x", "dir", "top", "baseline", "bottom", "", "text", "start", "end", "Landroid/text/Layout;", "layout", "Ll30/j0;", "drawLeadingMargin", "(Landroid/graphics/Canvas;Landroid/graphics/Paint;IIIIILjava/lang/CharSequence;IIZLandroid/text/Layout;)V", "a", "Lv4/e4;", "b", "F", "d", "Lv4/j1;", "e", "f", "Lx4/g;", "g", "Ll6/e;", "h", "I", "minimumRequiredIndent", "i", "diff", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c implements LeadingMarginSpan {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f34641j = x4.g.f85796a;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e4 shape;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float bulletWidthPx;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float bulletHeightPx;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final j1 brush;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float alpha;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final x4.g drawStyle;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final l6.e density;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final int minimumRequiredIndent;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final int diff;

    public c(e4 e4Var, float f11, float f12, float f13, j1 j1Var, float f14, x4.g gVar, l6.e eVar, float f15) {
        this.shape = e4Var;
        this.bulletWidthPx = f11;
        this.bulletHeightPx = f12;
        this.brush = j1Var;
        this.alpha = f14;
        this.drawStyle = gVar;
        this.density = eVar;
        int iE = b40.a.e(f11 + f13);
        this.minimumRequiredIndent = iE;
        this.diff = b40.a.e(f15) - iE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 b(c cVar, long j11, int i11, Canvas canvas, Paint paint, int i12, float f11) {
        a.d(cVar.shape.a(j11, i11 > 0 ? u.Ltr : u.Rtl, cVar.density), canvas, paint, i12, f11, i11);
        return j0.f45804a;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(final Canvas c11, final Paint p11, int x11, final int dir, int top, int baseline, int bottom, CharSequence text, int start, int end, boolean first, Layout layout) {
        if (c11 == null) {
            return;
        }
        final float f11 = (top + bottom) / 2.0f;
        final int iF = k.f(x11 - this.minimumRequiredIndent, 0);
        s.g(text, "null cannot be cast to non-null type android.text.Spanned");
        if (((Spanned) text).getSpanStart(this) != start || p11 == null) {
            return;
        }
        Paint.Style style = p11.getStyle();
        a.f(p11, this.drawStyle);
        float f12 = this.bulletWidthPx;
        final long jD = u4.k.d((((long) Float.floatToRawIntBits(this.bulletHeightPx)) & 4294967295L) | (Float.floatToRawIntBits(f12) << 32));
        a.e(p11, this.brush, this.alpha, jD, new z30.a() { // from class: h6.b
            @Override // z30.a
            public final Object invoke() {
                return c.b(this.f34634a, jD, dir, c11, p11, iF, f11);
            }
        });
        p11.setStyle(style);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean first) {
        int i11 = this.diff;
        if (i11 >= 0) {
            return 0;
        }
        return Math.abs(i11);
    }
}
