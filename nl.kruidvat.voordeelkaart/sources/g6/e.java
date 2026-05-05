package g6;

import android.graphics.Typeface;
import b6.FontWeight;
import b6.a0;
import b6.m;
import b6.z;
import com.adyen.threeds2.R;
import e6.LocaleList;
import f6.i;
import i6.TextGeometricTransform;
import i6.u;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l6.w;
import l6.y;
import u4.k;
import v4.r1;
import x5.SpanStyle;
import z30.r;

/* JADX INFO: compiled from: TextPaintExtensions.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\u001aW\u0010\u000e\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012&\u0010\t\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a3\u0010\u0016\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001d\u0010\u001b\u001a\u00020\u001a*\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001d\u001a\u00020\f*\u00020\u0001H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0000¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lf6/i;", "Lx5/g3;", "style", "Lkotlin/Function4;", "Lb6/m;", "Lb6/e0;", "Lb6/z;", "Lb6/a0;", "Landroid/graphics/Typeface;", "resolveTypeface", "Ll6/e;", "density", "", "requiresLetterSpacing", "a", "(Lf6/i;Lx5/g3;Lz30/r;Ll6/e;Z)Lx5/g3;", "Ll6/w;", "letterSpacing", "Lv4/r1;", "background", "Li6/a;", "baselineShift", "c", "(JZJLi6/a;)Lx5/g3;", "Li6/u;", "textMotion", "Ll30/j0;", "e", "(Lf6/i;Li6/u;)V", "d", "(Lx5/g3;)Z", "", "blurRadius", "b", "(F)F", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    public static final SpanStyle a(i iVar, SpanStyle spanStyle, r<? super m, ? super FontWeight, ? super z, ? super a0, ? extends Typeface> rVar, l6.e eVar, boolean z11) {
        long jG = w.g(spanStyle.getFontSize());
        y.Companion companion = y.INSTANCE;
        if (y.g(jG, companion.b())) {
            iVar.setTextSize(eVar.X0(spanStyle.getFontSize()));
        } else if (y.g(jG, companion.a())) {
            iVar.setTextSize(iVar.getTextSize() * w.h(spanStyle.getFontSize()));
        }
        if (d(spanStyle)) {
            m fontFamily = spanStyle.getFontFamily();
            FontWeight fontWeight = spanStyle.getFontWeight();
            if (fontWeight == null) {
                fontWeight = FontWeight.INSTANCE.f();
            }
            z fontStyle = spanStyle.getFontStyle();
            z zVarC = z.c(fontStyle != null ? fontStyle.getValue() : z.INSTANCE.b());
            a0 fontSynthesis = spanStyle.getFontSynthesis();
            iVar.setTypeface(rVar.f(fontFamily, fontWeight, zVarC, a0.e(fontSynthesis != null ? fontSynthesis.getValue() : a0.INSTANCE.a())));
        }
        if (spanStyle.getLocaleList() != null && !s.e(spanStyle.getLocaleList(), LocaleList.INSTANCE.a())) {
            a.f31308a.b(iVar, spanStyle.getLocaleList());
        }
        if (spanStyle.getFontFeatureSettings() != null && !s.e(spanStyle.getFontFeatureSettings(), "")) {
            iVar.setFontFeatureSettings(spanStyle.getFontFeatureSettings());
        }
        if (spanStyle.getTextGeometricTransform() != null && !s.e(spanStyle.getTextGeometricTransform(), TextGeometricTransform.INSTANCE.a())) {
            iVar.setTextScaleX(iVar.getTextScaleX() * spanStyle.getTextGeometricTransform().getScaleX());
            iVar.setTextSkewX(iVar.getTextSkewX() + spanStyle.getTextGeometricTransform().getSkewX());
        }
        iVar.h(spanStyle.g());
        iVar.f(spanStyle.f(), k.INSTANCE.a(), spanStyle.c());
        iVar.j(spanStyle.getShadow());
        iVar.k(spanStyle.getTextDecoration());
        iVar.i(spanStyle.getDrawStyle());
        if (y.g(w.g(spanStyle.getLetterSpacing()), companion.b()) && w.h(spanStyle.getLetterSpacing()) != 0.0f) {
            float textSize = iVar.getTextSize() * iVar.getTextScaleX();
            float fX0 = eVar.X0(spanStyle.getLetterSpacing());
            if (textSize != 0.0f) {
                iVar.setLetterSpacing(fX0 / textSize);
            }
        } else if (y.g(w.g(spanStyle.getLetterSpacing()), companion.a())) {
            iVar.setLetterSpacing(w.h(spanStyle.getLetterSpacing()));
        }
        return c(spanStyle.getLetterSpacing(), z11, spanStyle.getBackground(), spanStyle.getBaselineShift());
    }

    public static final float b(float f11) {
        if (f11 == 0.0f) {
            return Float.MIN_VALUE;
        }
        return f11;
    }

    private static final SpanStyle c(long j11, boolean z11, long j12, i6.a aVar) {
        long jH = j12;
        boolean z12 = false;
        boolean z13 = z11 && y.g(w.g(j11), y.INSTANCE.b()) && w.h(j11) != 0.0f;
        r1.Companion companion = r1.INSTANCE;
        boolean z14 = (r1.p(jH, companion.h()) || r1.p(jH, companion.g())) ? false : true;
        if (aVar != null) {
            if (!i6.a.f(aVar.getMultiplier(), i6.a.INSTANCE.a())) {
                z12 = true;
            }
        }
        if (!z13 && !z14 && !z12) {
            return null;
        }
        long jA = z13 ? j11 : w.INSTANCE.a();
        if (!z14) {
            jH = companion.h();
        }
        return new SpanStyle(0L, 0L, null, null, null, null, null, jA, z12 ? aVar : null, null, null, jH, null, null, null, null, 63103, null);
    }

    public static final boolean d(SpanStyle spanStyle) {
        return (spanStyle.getFontFamily() == null && spanStyle.getFontStyle() == null && spanStyle.getFontWeight() == null) ? false : true;
    }

    public static final void e(i iVar, u uVar) {
        if (uVar == null) {
            uVar = u.INSTANCE.a();
        }
        iVar.setFlags(uVar.getSubpixelTextPositioning() ? iVar.getFlags() | 128 : iVar.getFlags() & (-129));
        int linearity = uVar.getLinearity();
        u.b.Companion companion = u.b.INSTANCE;
        if (u.b.g(linearity, companion.b())) {
            iVar.setFlags(iVar.getFlags() | 64);
            iVar.setHinting(0);
        } else if (u.b.g(linearity, companion.a())) {
            iVar.getFlags();
            iVar.setHinting(1);
        } else if (!u.b.g(linearity, companion.c())) {
            iVar.getFlags();
        } else {
            iVar.getFlags();
            iVar.setHinting(0);
        }
    }
}
