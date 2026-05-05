package g6;

import a6.h;
import a6.l;
import a6.n;
import a6.o;
import android.graphics.Typeface;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ScaleXSpan;
import b6.FontWeight;
import b6.a0;
import b6.m;
import b6.z;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import e6.LocaleList;
import i6.LineHeightStyle;
import i6.TextGeometricTransform;
import i6.TextIndent;
import i6.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.w;
import l6.x;
import l6.y;
import v4.Shadow;
import v4.SolidColor;
import v4.a4;
import v4.j1;
import v4.t1;
import x5.SpanStyle;
import x5.TextStyle;
import x5.e;
import x5.g;
import z30.q;
import z30.r;

/* JADX INFO: compiled from: SpannableExtensions.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u001a+\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\u000f\u001a\u00020\u0006*\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001aC\u0010\u0015\u001a\u00020\u0006*\u00020\u00002\u0014\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u00120\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a3\u0010\u001e\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a+\u0010 \u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b \u0010!\u001a'\u0010\"\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010\u001a\u001a\u0017\u0010$\u001a\u00020#2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010%\u001aa\u0010/\u001a\u00020\u0006*\u00020\u00002\u0006\u0010'\u001a\u00020&2\u0014\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u00120\u00112\u0006\u0010\u000e\u001a\u00020\r2&\u0010.\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010)\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0(H\u0000¢\u0006\u0004\b/\u00100\u001a3\u00103\u001a\u00020\u0006*\u00020\u00002\u0006\u00102\u001a\u0002012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b3\u00104\u001aY\u00105\u001a\u00020\u0006*\u00020\u00002\u0006\u0010'\u001a\u00020&2\u0014\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u00120\u00112&\u0010.\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010)\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0(H\u0002¢\u0006\u0004\b5\u00106\u001aM\u0010;\u001a\u00020\u00062\b\u00107\u001a\u0004\u0018\u0001012\u0012\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\u00120\u00112\u001e\u0010:\u001a\u001a\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000609H\u0000¢\u0006\u0004\b;\u0010<\u001a!\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010=\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b?\u0010@\u001a-\u0010C\u001a\u00020\u0006*\u00020\u00002\b\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bC\u0010D\u001a-\u0010G\u001a\u00020\u0006*\u00020\u00002\b\u0010F\u001a\u0004\u0018\u00010E2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bG\u0010H\u001a+\u0010K\u001a\u00020\u0006*\u00020\u00002\u0006\u0010J\u001a\u00020I2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\bK\u0010L\u001a-\u0010O\u001a\u00020\u0006*\u00020\u00002\b\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\bO\u0010P\u001a-\u0010S\u001a\u00020\u0006*\u00020\u00002\b\u0010R\u001a\u0004\u0018\u00010Q2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bS\u0010T\u001a-\u0010W\u001a\u00020\u0006*\u00020\u00002\b\u0010V\u001a\u0004\u0018\u00010U2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bW\u0010X\u001a3\u0010Z\u001a\u00020\u0006*\u00020\u00002\u0006\u0010Y\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\bZ\u0010[\u001a-\u0010^\u001a\u00020\u0006*\u00020\u00002\b\u0010]\u001a\u0004\u0018\u00010\\2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b^\u0010_\u001a+\u0010`\u001a\u00020\u0006*\u00020\u00002\u0006\u0010J\u001a\u00020I2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b`\u0010L\u001a-\u0010c\u001a\u00020\u0006*\u00020\u00002\b\u0010b\u001a\u0004\u0018\u00010a2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bc\u0010d\u001a5\u0010h\u001a\u00020\u0006*\u00020\u00002\b\u0010f\u001a\u0004\u0018\u00010e2\u0006\u0010g\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bh\u0010i\u001a\u0013\u0010j\u001a\u00020#*\u00020&H\u0002¢\u0006\u0004\bj\u0010k\u001a\u001d\u0010m\u001a\u000201*\u0004\u0018\u0001012\u0006\u0010l\u001a\u000201H\u0002¢\u0006\u0004\bm\u0010n\"\u0018\u0010q\u001a\u00020#*\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bo\u0010p¨\u0006r"}, d2 = {"Landroid/text/Spannable;", "", "span", "", "start", "end", "Ll30/j0;", "y", "(Landroid/text/Spannable;Ljava/lang/Object;II)V", "Li6/s;", "textIndent", "", "contextFontSize", "Ll6/e;", "density", "C", "(Landroid/text/Spannable;Li6/s;FLl6/e;)V", "", "Lx5/e$d;", "Lx5/e$a;", "annotations", "m", "(Landroid/text/Spannable;Ljava/util/List;FLl6/e;Li6/s;)V", "Ll6/w;", "size", "h", "(JFLl6/e;)F", "lineHeight", "Li6/h;", "lineHeightStyle", "u", "(Landroid/text/Spannable;JFLl6/e;Li6/h;)V", "v", "(Landroid/text/Spannable;JFLl6/e;)V", "i", "", "f", "(Ll6/e;)Z", "Lx5/b4;", "contextTextStyle", "Lkotlin/Function4;", "Lb6/m;", "Lb6/e0;", "Lb6/z;", "Lb6/a0;", "Landroid/graphics/Typeface;", "resolveTypeface", "A", "(Landroid/text/Spannable;Lx5/b4;Ljava/util/List;Ll6/e;Lz30/r;)V", "Lx5/g3;", "style", "z", "(Landroid/text/Spannable;Lx5/g3;IILl6/e;)V", "p", "(Landroid/text/Spannable;Lx5/b4;Ljava/util/List;Lz30/r;)V", "contextFontSpanStyle", "spanStyles", "Lkotlin/Function3;", "block", "c", "(Lx5/g3;Ljava/util/List;Lz30/q;)V", "letterSpacing", "Landroid/text/style/MetricAffectingSpan;", "b", "(JLl6/e;)Landroid/text/style/MetricAffectingSpan;", "Lv4/c4;", "shadow", "x", "(Landroid/text/Spannable;Lv4/c4;II)V", "Lx4/g;", "drawStyle", "o", "(Landroid/text/Spannable;Lx4/g;II)V", "Lv4/r1;", "color", "j", "(Landroid/text/Spannable;JII)V", "Le6/e;", "localeList", "w", "(Landroid/text/Spannable;Le6/e;II)V", "Li6/q;", "textGeometricTransform", "t", "(Landroid/text/Spannable;Li6/q;II)V", "", "fontFeatureSettings", "r", "(Landroid/text/Spannable;Ljava/lang/String;II)V", OTUXParamsKeys.OT_UX_FONT_SIZE, "s", "(Landroid/text/Spannable;JLl6/e;II)V", "Li6/k;", "textDecoration", "B", "(Landroid/text/Spannable;Li6/k;II)V", "n", "Li6/a;", "baselineShift", "k", "(Landroid/text/Spannable;Li6/a;II)V", "Lv4/j1;", "brush", "alpha", "l", "(Landroid/text/Spannable;Lv4/j1;FII)V", "e", "(Lx5/b4;)Z", "spanStyle", "g", "(Lx5/g3;Lx5/g3;)Lx5/g3;", "d", "(Lx5/g3;)Z", "needsLetterSpacingSpan", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    public static final void A(Spannable spannable, TextStyle textStyle, List<? extends e.Range<? extends e.a>> list, l6.e eVar, r<? super m, ? super FontWeight, ? super z, ? super a0, ? extends Typeface> rVar) {
        MetricAffectingSpan metricAffectingSpanB;
        p(spannable, textStyle, list, rVar);
        int size = list.size();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            e.Range<? extends e.a> range = list.get(i11);
            if (range.g() instanceof SpanStyle) {
                int iH = range.h();
                int iF = range.f();
                if (iH >= 0 && iH < spannable.length() && iF > iH && iF <= spannable.length()) {
                    z(spannable, (SpanStyle) range.g(), iH, iF, eVar);
                    if (d((SpanStyle) range.g())) {
                        z11 = true;
                    }
                }
            }
        }
        if (z11) {
            int size2 = list.size();
            for (int i12 = 0; i12 < size2; i12++) {
                e.Range<? extends e.a> range2 = list.get(i12);
                e.a aVarG = range2.g();
                if (aVarG instanceof SpanStyle) {
                    int iH2 = range2.h();
                    int iF2 = range2.f();
                    if (iH2 >= 0 && iH2 < spannable.length() && iF2 > iH2 && iF2 <= spannable.length() && (metricAffectingSpanB = b(((SpanStyle) aVarG).getLetterSpacing(), eVar)) != null) {
                        y(spannable, metricAffectingSpanB, iH2, iF2);
                    }
                }
            }
        }
    }

    public static final void B(Spannable spannable, k kVar, int i11, int i12) {
        if (kVar != null) {
            k.Companion companion = k.INSTANCE;
            y(spannable, new n(kVar.d(companion.d()), kVar.d(companion.b())), i11, i12);
        }
    }

    public static final void C(Spannable spannable, TextIndent textIndent, float f11, l6.e eVar) {
        if (textIndent != null) {
            if ((w.e(textIndent.getFirstLine(), x.g(0)) && w.e(textIndent.getRestLine(), x.g(0))) || w.f(textIndent.getFirstLine()) == 0 || w.f(textIndent.getRestLine()) == 0) {
                return;
            }
            long jG = w.g(textIndent.getFirstLine());
            y.Companion companion = y.INSTANCE;
            float fH = 0.0f;
            float fX0 = y.g(jG, companion.b()) ? eVar.X0(textIndent.getFirstLine()) : y.g(jG, companion.a()) ? w.h(textIndent.getFirstLine()) * f11 : 0.0f;
            long jG2 = w.g(textIndent.getRestLine());
            if (y.g(jG2, companion.b())) {
                fH = eVar.X0(textIndent.getRestLine());
            } else if (y.g(jG2, companion.a())) {
                fH = w.h(textIndent.getRestLine()) * f11;
            }
            y(spannable, new LeadingMarginSpan.Standard((int) Math.ceil(fX0), (int) Math.ceil(fH)), 0, spannable.length());
        }
    }

    private static final MetricAffectingSpan b(long j11, l6.e eVar) {
        long jG = w.g(j11);
        y.Companion companion = y.INSTANCE;
        if (y.g(jG, companion.b())) {
            return new a6.f(eVar.X0(j11));
        }
        if (y.g(jG, companion.a())) {
            return new a6.e(w.h(j11));
        }
        return null;
    }

    public static final void c(SpanStyle spanStyle, List<e.Range<SpanStyle>> list, q<? super SpanStyle, ? super Integer, ? super Integer, j0> qVar) {
        if (list.size() <= 1) {
            if (list.isEmpty()) {
                return;
            }
            qVar.invoke(g(spanStyle, list.get(0).g()), Integer.valueOf(list.get(0).h()), Integer.valueOf(list.get(0).f()));
            return;
        }
        int size = list.size();
        int i11 = size * 2;
        int[] iArr = new int[i11];
        int size2 = list.size();
        for (int i12 = 0; i12 < size2; i12++) {
            e.Range<SpanStyle> range = list.get(i12);
            iArr[i12] = range.h();
            iArr[i12 + size] = range.f();
        }
        kotlin.collections.n.M(iArr);
        int iI0 = kotlin.collections.n.i0(iArr);
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = iArr[i13];
            if (i14 != iI0) {
                int size3 = list.size();
                SpanStyle spanStyleG = spanStyle;
                for (int i15 = 0; i15 < size3; i15++) {
                    e.Range<SpanStyle> range2 = list.get(i15);
                    if (range2.h() != range2.f() && g.j(iI0, i14, range2.h(), range2.f())) {
                        spanStyleG = g(spanStyleG, range2.g());
                    }
                }
                if (spanStyleG != null) {
                    qVar.invoke(spanStyleG, Integer.valueOf(iI0), Integer.valueOf(i14));
                }
                iI0 = i14;
            }
        }
    }

    private static final boolean d(SpanStyle spanStyle) {
        long jG = w.g(spanStyle.getLetterSpacing());
        y.Companion companion = y.INSTANCE;
        return y.g(jG, companion.b()) || y.g(w.g(spanStyle.getLetterSpacing()), companion.a());
    }

    private static final boolean e(TextStyle textStyle) {
        return e.d(textStyle.getSpanStyle()) || textStyle.n() != null;
    }

    private static final boolean f(l6.e eVar) {
        return ((double) eVar.getFontScale()) > 1.05d;
    }

    private static final SpanStyle g(SpanStyle spanStyle, SpanStyle spanStyle2) {
        return spanStyle == null ? spanStyle2 : spanStyle.y(spanStyle2);
    }

    private static final float h(long j11, float f11, l6.e eVar) {
        if (w.e(j11, w.INSTANCE.a())) {
            return f11;
        }
        long jG = w.g(j11);
        y.Companion companion = y.INSTANCE;
        if (y.g(jG, companion.b())) {
            return eVar.X0(j11);
        }
        if (y.g(jG, companion.a())) {
            return w.h(j11) * f11;
        }
        return Float.NaN;
    }

    private static final float i(long j11, float f11, l6.e eVar) {
        float fH;
        long jG = w.g(j11);
        y.Companion companion = y.INSTANCE;
        if (y.g(jG, companion.b())) {
            if (!f(eVar)) {
                return eVar.X0(j11);
            }
            fH = w.h(j11) / w.h(eVar.p0(f11));
        } else {
            if (!y.g(jG, companion.a())) {
                return Float.NaN;
            }
            fH = w.h(j11);
        }
        return fH * f11;
    }

    public static final void j(Spannable spannable, long j11, int i11, int i12) {
        if (j11 != 16) {
            y(spannable, new BackgroundColorSpan(t1.j(j11)), i11, i12);
        }
    }

    private static final void k(Spannable spannable, i6.a aVar, int i11, int i12) {
        if (aVar != null) {
            y(spannable, new a6.a(aVar.getMultiplier()), i11, i12);
        }
    }

    private static final void l(Spannable spannable, j1 j1Var, float f11, int i11, int i12) {
        if (j1Var != null) {
            if (j1Var instanceof SolidColor) {
                n(spannable, ((SolidColor) j1Var).getValue(), i11, i12);
            } else {
                if (!(j1Var instanceof a4)) {
                    throw new NoWhenBranchMatchedException();
                }
                y(spannable, new h6.g((a4) j1Var, f11), i11, i12);
            }
        }
    }

    public static final void m(Spannable spannable, List<? extends e.Range<? extends e.a>> list, float f11, l6.e eVar, TextIndent textIndent) {
        if (textIndent != null) {
            long jG = w.g(textIndent.getFirstLine());
            y.Companion companion = y.INSTANCE;
            if (y.g(jG, companion.b())) {
                eVar.X0(textIndent.getFirstLine());
            } else if (y.g(jG, companion.a())) {
                w.h(textIndent.getFirstLine());
            }
        }
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            list.get(i11).g();
        }
    }

    public static final void n(Spannable spannable, long j11, int i11, int i12) {
        if (j11 != 16) {
            y(spannable, new ForegroundColorSpan(t1.j(j11)), i11, i12);
        }
    }

    private static final void o(Spannable spannable, x4.g gVar, int i11, int i12) {
        if (gVar != null) {
            y(spannable, new h6.d(gVar), i11, i12);
        }
    }

    private static final void p(final Spannable spannable, TextStyle textStyle, List<? extends e.Range<? extends e.a>> list, final r<? super m, ? super FontWeight, ? super z, ? super a0, ? extends Typeface> rVar) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            e.Range<? extends e.a> range = list.get(i11);
            if ((range.g() instanceof SpanStyle) && (e.d((SpanStyle) range.g()) || ((SpanStyle) range.g()).getFontSynthesis() != null)) {
                s.g(range, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>");
                arrayList.add(range);
            }
        }
        c(e(textStyle) ? new SpanStyle(0L, 0L, textStyle.o(), textStyle.m(), textStyle.n(), textStyle.j(), null, 0L, null, null, null, 0L, null, null, null, null, 65475, null) : null, arrayList, new q() { // from class: g6.c
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return d.q(spannable, rVar, (SpanStyle) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(Spannable spannable, r rVar, SpanStyle spanStyle, int i11, int i12) {
        m fontFamily = spanStyle.getFontFamily();
        FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight == null) {
            fontWeight = FontWeight.INSTANCE.f();
        }
        z fontStyle = spanStyle.getFontStyle();
        z zVarC = z.c(fontStyle != null ? fontStyle.getValue() : z.INSTANCE.b());
        a0 fontSynthesis = spanStyle.getFontSynthesis();
        spannable.setSpan(new o((Typeface) rVar.f(fontFamily, fontWeight, zVarC, a0.e(fontSynthesis != null ? fontSynthesis.getValue() : a0.INSTANCE.a()))), i11, i12, 33);
        return j0.f45804a;
    }

    private static final void r(Spannable spannable, String str, int i11, int i12) {
        if (str != null) {
            y(spannable, new a6.b(str), i11, i12);
        }
    }

    public static final void s(Spannable spannable, long j11, l6.e eVar, int i11, int i12) {
        long jG = w.g(j11);
        y.Companion companion = y.INSTANCE;
        if (y.g(jG, companion.b())) {
            y(spannable, new AbsoluteSizeSpan(b40.a.e(eVar.X0(j11)), false), i11, i12);
        } else if (y.g(jG, companion.a())) {
            y(spannable, new RelativeSizeSpan(w.h(j11)), i11, i12);
        }
    }

    private static final void t(Spannable spannable, TextGeometricTransform textGeometricTransform, int i11, int i12) {
        if (textGeometricTransform != null) {
            y(spannable, new ScaleXSpan(textGeometricTransform.getScaleX()), i11, i12);
            y(spannable, new a6.m(textGeometricTransform.getSkewX()), i11, i12);
        }
    }

    public static final void u(Spannable spannable, long j11, float f11, l6.e eVar, LineHeightStyle lineHeightStyle) {
        float fI = i(j11, f11, eVar);
        if (Float.isNaN(fI)) {
            return;
        }
        y(spannable, new h(fI, 0, (spannable.length() == 0 || x60.r.p1(spannable) == '\n') ? spannable.length() + 1 : spannable.length(), LineHeightStyle.d.h(lineHeightStyle.getTrim()), LineHeightStyle.d.i(lineHeightStyle.getTrim()), lineHeightStyle.getAlignment(), lineHeightStyle.getMode(), null), 0, spannable.length());
    }

    public static final void v(Spannable spannable, long j11, float f11, l6.e eVar) {
        float fI = i(j11, f11, eVar);
        if (Float.isNaN(fI)) {
            return;
        }
        y(spannable, new a6.g(fI), 0, spannable.length());
    }

    public static final void w(Spannable spannable, LocaleList localeList, int i11, int i12) {
        if (localeList != null) {
            y(spannable, a.f31308a.a(localeList), i11, i12);
        }
    }

    private static final void x(Spannable spannable, Shadow shadow, int i11, int i12) {
        if (shadow != null) {
            y(spannable, new l(t1.j(shadow.getColor()), Float.intBitsToFloat((int) (shadow.getOffset() >> 32)), Float.intBitsToFloat((int) (shadow.getOffset() & 4294967295L)), e.b(shadow.getBlurRadius())), i11, i12);
        }
    }

    public static final void y(Spannable spannable, Object obj, int i11, int i12) {
        spannable.setSpan(obj, i11, i12, 33);
    }

    private static final void z(Spannable spannable, SpanStyle spanStyle, int i11, int i12, l6.e eVar) {
        k(spannable, spanStyle.getBaselineShift(), i11, i12);
        n(spannable, spanStyle.g(), i11, i12);
        l(spannable, spanStyle.f(), spanStyle.c(), i11, i12);
        B(spannable, spanStyle.getTextDecoration(), i11, i12);
        s(spannable, spanStyle.getFontSize(), eVar, i11, i12);
        r(spannable, spanStyle.getFontFeatureSettings(), i11, i12);
        t(spannable, spanStyle.getTextGeometricTransform(), i11, i12);
        w(spannable, spanStyle.getLocaleList(), i11, i12);
        j(spannable, spanStyle.getBackground(), i11, i12);
        x(spannable, spanStyle.getShadow(), i11, i12);
        o(spannable, spanStyle.getDrawStyle(), i11, i12);
    }
}
