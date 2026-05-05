package x5;

import com.adyen.threeds2.R;
import i6.LineHeightStyle;
import i6.TextIndent;
import i6.e;
import i6.f;
import i6.j;
import kotlin.Metadata;

/* JADX INFO: compiled from: ParagraphStyle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00072\b\u0010\u0002\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\r\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001ac\u0010 \u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0000¢\u0006\u0004\b \u0010!\u001a\u001f\u0010#\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b#\u0010$\"\u0014\u0010&\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010%¨\u0006'"}, d2 = {"Lx5/d0;", "start", "stop", "", "fraction", "b", "(Lx5/d0;Lx5/d0;F)Lx5/d0;", "Lx5/h0;", "c", "(Lx5/h0;Lx5/h0;F)Lx5/h0;", "style", "Ll6/u;", "direction", "e", "(Lx5/d0;Ll6/u;)Lx5/d0;", "Li6/j;", "textAlign", "Li6/l;", "textDirection", "Ll6/w;", "lineHeight", "Li6/s;", "textIndent", "platformStyle", "Li6/h;", "lineHeightStyle", "Li6/f;", "lineBreak", "Li6/e;", "hyphens", "Li6/u;", "textMotion", "a", "(Lx5/d0;IIJLi6/s;Lx5/h0;Li6/h;IILi6/u;)Lx5/d0;", "other", "d", "(Lx5/d0;Lx5/h0;)Lx5/h0;", "J", "DefaultLineHeight", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f85854a = l6.w.INSTANCE.a();

    public static final ParagraphStyle a(ParagraphStyle paragraphStyle, int i11, int i12, long j11, TextIndent textIndent, PlatformParagraphStyle platformParagraphStyle, LineHeightStyle lineHeightStyle, int i13, int i14, i6.u uVar) {
        long j12;
        long j13;
        int textAlign = i11;
        TextIndent textIndent2 = textIndent;
        j.Companion companion = i6.j.INSTANCE;
        if (i6.j.k(textAlign, companion.g()) || i6.j.k(textAlign, paragraphStyle.getTextAlign())) {
            if (l6.w.f(j11) == 0) {
                j12 = 0;
                j13 = j11;
            } else {
                j12 = 0;
                j13 = j11;
                if (l6.w.e(j13, paragraphStyle.getLineHeight())) {
                }
            }
            if ((textIndent2 == null || kotlin.jvm.internal.s.e(textIndent2, paragraphStyle.getTextIndent())) && ((i6.l.j(i12, i6.l.INSTANCE.f()) || i6.l.j(i12, paragraphStyle.getTextDirection())) && ((platformParagraphStyle == null || kotlin.jvm.internal.s.e(platformParagraphStyle, paragraphStyle.getPlatformStyle())) && ((lineHeightStyle == null || kotlin.jvm.internal.s.e(lineHeightStyle, paragraphStyle.getLineHeightStyle())) && ((i6.f.f(i13, i6.f.INSTANCE.b()) || i6.f.f(i13, paragraphStyle.getLineBreak())) && ((i6.e.g(i14, i6.e.INSTANCE.c()) || i6.e.g(i14, paragraphStyle.getHyphens())) && (uVar == null || kotlin.jvm.internal.s.e(uVar, paragraphStyle.getTextMotion())))))))) {
                return paragraphStyle;
            }
        } else {
            j12 = 0;
            j13 = j11;
        }
        long lineHeight = l6.w.f(j13) == j12 ? paragraphStyle.getLineHeight() : j13;
        if (textIndent2 == null) {
            textIndent2 = paragraphStyle.getTextIndent();
        }
        TextIndent textIndent3 = textIndent2;
        if (i6.j.k(textAlign, companion.g())) {
            textAlign = paragraphStyle.getTextAlign();
        }
        return new ParagraphStyle(textAlign, !i6.l.j(i12, i6.l.INSTANCE.f()) ? i12 : paragraphStyle.getTextDirection(), lineHeight, textIndent3, d(paragraphStyle, platformParagraphStyle), lineHeightStyle == null ? paragraphStyle.getLineHeightStyle() : lineHeightStyle, !i6.f.f(i13, i6.f.INSTANCE.b()) ? i13 : paragraphStyle.getLineBreak(), !i6.e.g(i14, i6.e.INSTANCE.c()) ? i14 : paragraphStyle.getHyphens(), uVar == null ? paragraphStyle.getTextMotion() : uVar, null);
    }

    public static final ParagraphStyle b(ParagraphStyle paragraphStyle, ParagraphStyle paragraphStyle2, float f11) {
        int value = ((i6.j) i3.d(i6.j.h(paragraphStyle.getTextAlign()), i6.j.h(paragraphStyle2.getTextAlign()), f11)).getValue();
        int value2 = ((i6.l) i3.d(i6.l.g(paragraphStyle.getTextDirection()), i6.l.g(paragraphStyle2.getTextDirection()), f11)).getValue();
        long jF = i3.f(paragraphStyle.getLineHeight(), paragraphStyle2.getLineHeight(), f11);
        TextIndent textIndent = paragraphStyle.getTextIndent();
        if (textIndent == null) {
            textIndent = TextIndent.INSTANCE.a();
        }
        TextIndent textIndent2 = paragraphStyle2.getTextIndent();
        if (textIndent2 == null) {
            textIndent2 = TextIndent.INSTANCE.a();
        }
        return new ParagraphStyle(value, value2, jF, i6.t.a(textIndent, textIndent2, f11), c(paragraphStyle.getPlatformStyle(), paragraphStyle2.getPlatformStyle(), f11), (LineHeightStyle) i3.d(paragraphStyle.getLineHeightStyle(), paragraphStyle2.getLineHeightStyle(), f11), ((i6.f) i3.d(i6.f.c(paragraphStyle.getLineBreak()), i6.f.c(paragraphStyle2.getLineBreak()), f11)).getMask(), ((i6.e) i3.d(i6.e.d(paragraphStyle.getHyphens()), i6.e.d(paragraphStyle2.getHyphens()), f11)).getValue(), (i6.u) i3.d(paragraphStyle.getTextMotion(), paragraphStyle2.getTextMotion(), f11), null);
    }

    private static final PlatformParagraphStyle c(PlatformParagraphStyle platformParagraphStyle, PlatformParagraphStyle platformParagraphStyle2, float f11) {
        if (platformParagraphStyle == null && platformParagraphStyle2 == null) {
            return null;
        }
        if (platformParagraphStyle == null) {
            platformParagraphStyle = PlatformParagraphStyle.INSTANCE.a();
        }
        if (platformParagraphStyle2 == null) {
            platformParagraphStyle2 = PlatformParagraphStyle.INSTANCE.a();
        }
        return d.b(platformParagraphStyle, platformParagraphStyle2, f11);
    }

    private static final PlatformParagraphStyle d(ParagraphStyle paragraphStyle, PlatformParagraphStyle platformParagraphStyle) {
        return paragraphStyle.getPlatformStyle() == null ? platformParagraphStyle : platformParagraphStyle == null ? paragraphStyle.getPlatformStyle() : paragraphStyle.getPlatformStyle().d(platformParagraphStyle);
    }

    public static final ParagraphStyle e(ParagraphStyle paragraphStyle, l6.u uVar) {
        int textAlign = paragraphStyle.getTextAlign();
        j.Companion companion = i6.j.INSTANCE;
        int iF = i6.j.k(textAlign, companion.g()) ? companion.f() : paragraphStyle.getTextAlign();
        int iE = c4.e(uVar, paragraphStyle.getTextDirection());
        long lineHeight = l6.w.f(paragraphStyle.getLineHeight()) == 0 ? f85854a : paragraphStyle.getLineHeight();
        TextIndent textIndent = paragraphStyle.getTextIndent();
        if (textIndent == null) {
            textIndent = TextIndent.INSTANCE.a();
        }
        TextIndent textIndent2 = textIndent;
        PlatformParagraphStyle platformStyle = paragraphStyle.getPlatformStyle();
        LineHeightStyle lineHeightStyle = paragraphStyle.getLineHeightStyle();
        int lineBreak = paragraphStyle.getLineBreak();
        f.Companion companion2 = i6.f.INSTANCE;
        int iA = i6.f.f(lineBreak, companion2.b()) ? companion2.a() : paragraphStyle.getLineBreak();
        int hyphens = paragraphStyle.getHyphens();
        e.Companion companion3 = i6.e.INSTANCE;
        int iB = i6.e.g(hyphens, companion3.c()) ? companion3.b() : paragraphStyle.getHyphens();
        i6.u textMotion = paragraphStyle.getTextMotion();
        if (textMotion == null) {
            textMotion = i6.u.INSTANCE.a();
        }
        return new ParagraphStyle(iF, iE, lineHeight, textIndent2, platformStyle, lineHeightStyle, iA, iB, textMotion, null);
    }
}
