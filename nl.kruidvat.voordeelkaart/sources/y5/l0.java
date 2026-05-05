package y5;

import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextLayout.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\u0007*\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000f\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a5\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00022\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r*\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001b\u0010\u001d\u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\"&\u0010&\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\b\u0010!\u0012\u0004\b$\u0010%\u001a\u0004\b\"\u0010#\"\u0014\u0010)\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"", "textDirectionHeuristic", "Landroid/text/TextDirectionHeuristic;", "k", "(I)Landroid/text/TextDirectionHeuristic;", "topPadding", "bottomPadding", "Ly5/m0;", "a", "(II)J", "Ly5/j0;", "l", "(Ly5/j0;)J", "", "La6/h;", "h", "([La6/h;)J", "Landroid/text/TextPaint;", "textPaint", "frameworkTextDir", "lineHeightSpans", "Landroid/graphics/Paint$FontMetricsInt;", "g", "(Ly5/j0;Landroid/text/TextPaint;Landroid/text/TextDirectionHeuristic;[La6/h;)Landroid/graphics/Paint$FontMetricsInt;", "i", "(Ly5/j0;)[La6/h;", "Landroid/text/Layout;", "lineIndex", "", "m", "(Landroid/text/Layout;I)Z", "Ljava/lang/ThreadLocal;", "Ly5/i0;", "Ljava/lang/ThreadLocal;", "j", "()Ljava/lang/ThreadLocal;", "getSharedTextAndroidCanvas$annotations", "()V", "SharedTextAndroidCanvas", "b", "J", "ZeroVerticalPadding", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<i0> f89983a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f89984b = a(0, 0);

    public static final long a(int i11, int i12) {
        return m0.a((((long) i12) & 4294967295L) | (((long) i11) << 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Paint.FontMetricsInt g(j0 j0Var, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, a6.h[] hVarArr) {
        int iM = j0Var.m() - 1;
        if (j0Var.i().getLineStart(iM) != j0Var.i().getLineEnd(iM) || hVarArr == null || hVarArr.length == 0) {
            return null;
        }
        SpannableString spannableString = new SpannableString("\u200b");
        a6.h hVar = (a6.h) kotlin.collections.n.j0(hVarArr);
        spannableString.setSpan(hVar.b(0, spannableString.length(), (iM == 0 || !hVar.getTrimLastLineBottom()) ? hVar.getTrimLastLineBottom() : false), 0, spannableString.length(), 33);
        StaticLayout staticLayoutB = e0.b(e0.f89929a, spannableString, textPaint, Integer.MAX_VALUE, 0, spannableString.length(), textDirectionHeuristic, null, 0, null, 0, 0.0f, 0.0f, 0, j0Var.h(), j0Var.e(), 0, 0, 0, 0, null, null, 2072512, null);
        Paint.FontMetricsInt fontMetricsInt = new Paint.FontMetricsInt();
        fontMetricsInt.ascent = staticLayoutB.getLineAscent(0);
        fontMetricsInt.descent = staticLayoutB.getLineDescent(0);
        fontMetricsInt.top = staticLayoutB.getLineTop(0);
        fontMetricsInt.bottom = staticLayoutB.getLineBottom(0);
        return fontMetricsInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long h(a6.h[] hVarArr) {
        int iMax = 0;
        int iMax2 = 0;
        for (a6.h hVar : hVarArr) {
            if (hVar.getFirstAscentDiff() < 0) {
                iMax = Math.max(iMax, Math.abs(hVar.getFirstAscentDiff()));
            }
            if (hVar.getLastDescentDiff() < 0) {
                iMax2 = Math.max(iMax, Math.abs(hVar.getLastDescentDiff()));
            }
        }
        return (iMax == 0 && iMax2 == 0) ? f89984b : a(iMax, iMax2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a6.h[] i(j0 j0Var) {
        if (!(j0Var.G() instanceof Spanned)) {
            return null;
        }
        CharSequence charSequenceG = j0Var.G();
        kotlin.jvm.internal.s.g(charSequenceG, "null cannot be cast to non-null type android.text.Spanned");
        if (!x.a((Spanned) charSequenceG, a6.h.class) && j0Var.G().length() > 0) {
            return null;
        }
        CharSequence charSequenceG2 = j0Var.G();
        kotlin.jvm.internal.s.g(charSequenceG2, "null cannot be cast to non-null type android.text.Spanned");
        return (a6.h[]) ((Spanned) charSequenceG2).getSpans(0, j0Var.G().length(), a6.h.class);
    }

    public static final ThreadLocal<i0> j() {
        return f89983a;
    }

    public static final TextDirectionHeuristic k(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.LOCALE : TextDirectionHeuristics.ANYRTL_LTR : TextDirectionHeuristics.FIRSTSTRONG_RTL : TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long l(j0 j0Var) {
        if (j0Var.h() || j0Var.J()) {
            return f89984b;
        }
        TextPaint paint = j0Var.i().getPaint();
        CharSequence text = j0Var.i().getText();
        Rect rectC = w.c(paint, text, j0Var.i().getLineStart(0), j0Var.i().getLineEnd(0));
        int lineAscent = j0Var.i().getLineAscent(0);
        int i11 = rectC.top;
        int topPadding = i11 < lineAscent ? lineAscent - i11 : j0Var.i().getTopPadding();
        if (j0Var.m() != 1) {
            int iM = j0Var.m() - 1;
            rectC = w.c(paint, text, j0Var.i().getLineStart(iM), j0Var.i().getLineEnd(iM));
        }
        int lineDescent = j0Var.i().getLineDescent(j0Var.m() - 1);
        int i12 = rectC.bottom;
        int bottomPadding = i12 > lineDescent ? i12 - lineDescent : j0Var.i().getBottomPadding();
        return (topPadding == 0 && bottomPadding == 0) ? f89984b : a(topPadding, bottomPadding);
    }

    public static final boolean m(Layout layout, int i11) {
        return layout.getEllipsisCount(i11) > 0;
    }
}
