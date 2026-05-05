package f6;

import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import b6.FontWeight;
import b6.a0;
import b6.i0;
import b6.m;
import b6.z;
import com.adyen.threeds2.R;
import i6.k;
import java.util.List;
import kotlin.Metadata;
import x5.SpanStyle;
import x5.UrlAnnotation;
import x5.d4;
import x5.e;
import x5.l;

/* JADX INFO: compiled from: AndroidAccessibilitySpannableString.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a;\u0010\u0010\u001a\u00020\u000f*\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0012*\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lx5/e;", "Ll6/e;", "density", "Lb6/m$b;", "fontFamilyResolver", "Lf6/w;", "urlSpanCache", "Landroid/text/SpannableString;", "b", "(Lx5/e;Ll6/e;Lb6/m$b;Lf6/w;)Landroid/text/SpannableString;", "Lx5/g3;", "spanStyle", "", "start", "end", "Ll30/j0;", "a", "(Landroid/text/SpannableString;Lx5/g3;IILl6/e;Lb6/m$b;)V", "Lx5/e$d;", "Lx5/l;", "Lx5/l$b;", "c", "(Lx5/e$d;)Lx5/e$d;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    private static final void a(SpannableString spannableString, SpanStyle spanStyle, int i11, int i12, l6.e eVar, m.b bVar) {
        g6.d.n(spannableString, spanStyle.g(), i11, i12);
        g6.d.s(spannableString, spanStyle.getFontSize(), eVar, i11, i12);
        if (spanStyle.getFontWeight() != null || spanStyle.getFontStyle() != null) {
            FontWeight fontWeight = spanStyle.getFontWeight();
            if (fontWeight == null) {
                fontWeight = FontWeight.INSTANCE.f();
            }
            z fontStyle = spanStyle.getFontStyle();
            spannableString.setSpan(new StyleSpan(b6.f.c(fontWeight, fontStyle != null ? fontStyle.getValue() : z.INSTANCE.b())), i11, i12, 33);
        }
        if (spanStyle.getFontFamily() != null) {
            if (spanStyle.getFontFamily() instanceof i0) {
                spannableString.setSpan(new TypefaceSpan(((i0) spanStyle.getFontFamily()).getName()), i11, i12, 33);
            } else if (Build.VERSION.SDK_INT >= 28) {
                b6.m fontFamily = spanStyle.getFontFamily();
                a0 fontSynthesis = spanStyle.getFontSynthesis();
                Object value = m.b.b(bVar, fontFamily, null, 0, fontSynthesis != null ? fontSynthesis.getValue() : a0.INSTANCE.a(), 6, null).getValue();
                kotlin.jvm.internal.s.g(value, "null cannot be cast to non-null type android.graphics.Typeface");
                spannableString.setSpan(m.f27416a.a((Typeface) value), i11, i12, 33);
            }
        }
        if (spanStyle.getTextDecoration() != null) {
            i6.k textDecoration = spanStyle.getTextDecoration();
            k.Companion companion = i6.k.INSTANCE;
            if (textDecoration.d(companion.d())) {
                spannableString.setSpan(new UnderlineSpan(), i11, i12, 33);
            }
            if (spanStyle.getTextDecoration().d(companion.b())) {
                spannableString.setSpan(new StrikethroughSpan(), i11, i12, 33);
            }
        }
        if (spanStyle.getTextGeometricTransform() != null) {
            spannableString.setSpan(new ScaleXSpan(spanStyle.getTextGeometricTransform().getScaleX()), i11, i12, 33);
        }
        g6.d.w(spannableString, spanStyle.getLocaleList(), i11, i12);
        g6.d.j(spannableString, spanStyle.getBackground(), i11, i12);
    }

    public static final SpannableString b(x5.e eVar, l6.e eVar2, m.b bVar, w wVar) {
        SpannableString spannableString = new SpannableString(eVar.getText());
        List<e.Range<SpanStyle>> listH = eVar.h();
        if (listH != null) {
            int size = listH.size();
            for (int i11 = 0; i11 < size; i11++) {
                e.Range<SpanStyle> range = listH.get(i11);
                a(spannableString, SpanStyle.b(range.a(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65503, null), range.getStart(), range.getEnd(), eVar2, bVar);
            }
        }
        List<e.Range<d4>> listK = eVar.k(0, eVar.length());
        int size2 = listK.size();
        for (int i12 = 0; i12 < size2; i12++) {
            e.Range<d4> range2 = listK.get(i12);
            spannableString.setSpan(g6.f.a(range2.a()), range2.getStart(), range2.getEnd(), 33);
        }
        List<e.Range<UrlAnnotation>> listL = eVar.l(0, eVar.length());
        int size3 = listL.size();
        for (int i13 = 0; i13 < size3; i13++) {
            e.Range<UrlAnnotation> range3 = listL.get(i13);
            spannableString.setSpan(wVar.c(range3.a()), range3.getStart(), range3.getEnd(), 33);
        }
        List<e.Range<x5.l>> listE = eVar.e(0, eVar.length());
        int size4 = listE.size();
        for (int i14 = 0; i14 < size4; i14++) {
            e.Range<x5.l> range4 = listE.get(i14);
            if (range4.h() != range4.f()) {
                x5.l lVarG = range4.g();
                if ((lVarG instanceof l.b) && ((l.b) lVarG).getLinkInteractionListener() == null) {
                    spannableString.setSpan(wVar.b(c(range4)), range4.h(), range4.f(), 33);
                } else {
                    spannableString.setSpan(wVar.a(range4), range4.h(), range4.f(), 33);
                }
            }
        }
        return spannableString;
    }

    private static final e.Range<l.b> c(e.Range<x5.l> range) {
        x5.l lVarG = range.g();
        kotlin.jvm.internal.s.g(lVarG, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
        return new e.Range<>((l.b) lVarG, range.h(), range.f());
    }
}
