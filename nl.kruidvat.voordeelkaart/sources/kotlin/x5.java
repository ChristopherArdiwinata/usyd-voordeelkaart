package kotlin;

import b6.m;
import com.adyen.threeds2.R;
import i6.v;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l6.c;
import l6.u;
import x5.Placeholder;
import x5.TextLayoutInput;
import x5.TextLayoutResult;
import x5.TextStyle;
import x5.e;
import x5.p;

/* JADX INFO: compiled from: TextLayoutHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\u001ao\u0010\u0017\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001b\u0010\u001b\u001a\u00020\u001a*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lx5/s3;", "Lx5/e;", "text", "Lx5/b4;", "style", "", "Lx5/e$d;", "Lx5/f0;", "placeholders", "", "maxLines", "", "softWrap", "Li6/v;", "overflow", "Ll6/e;", "density", "Ll6/u;", "layoutDirection", "Lb6/m$b;", "fontFamilyResolver", "Ll6/c;", "constraints", "a", "(Lx5/s3;Lx5/e;Lx5/b4;Ljava/util/List;IZILl6/e;Ll6/u;Lb6/m$b;J)Z", "offset", "", "b", "(Lx5/s3;I)F", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x5 {
    public static final boolean a(TextLayoutResult textLayoutResult, e eVar, TextStyle textStyle, List<e.Range<Placeholder>> list, int i11, boolean z11, int i12, l6.e eVar2, u uVar, m.b bVar, long j11) {
        TextLayoutInput layoutInput = textLayoutResult.getLayoutInput();
        if (textLayoutResult.getMultiParagraph().getIntrinsics().b() || !s.e(layoutInput.getText(), eVar) || !layoutInput.getStyle().G(textStyle) || !s.e(layoutInput.g(), list) || layoutInput.getMaxLines() != i11 || layoutInput.getSoftWrap() != z11 || !v.g(layoutInput.getOverflow(), i12) || !s.e(layoutInput.getDensity(), eVar2) || layoutInput.getLayoutDirection() != uVar || !s.e(layoutInput.getFontFamilyResolver(), bVar) || c.n(j11) != c.n(layoutInput.getConstraints())) {
            return false;
        }
        if (z11 || v.g(i12, v.INSTANCE.b())) {
            return c.l(j11) == c.l(layoutInput.getConstraints()) && c.k(j11) == c.k(layoutInput.getConstraints());
        }
        return true;
    }

    public static final float b(TextLayoutResult textLayoutResult, int i11) {
        if (i11 < 0 || textLayoutResult.getLayoutInput().getText().length() == 0) {
            return 0.0f;
        }
        int iMin = Math.min(textLayoutResult.getMultiParagraph().s(i11), Math.min(textLayoutResult.getMultiParagraph().getMaxLines() - 1, textLayoutResult.getMultiParagraph().getLineCount() - 1));
        if (i11 > p.r(textLayoutResult.getMultiParagraph(), iMin, false, 2, null)) {
            return 0.0f;
        }
        return textLayoutResult.getMultiParagraph().u(iMin);
    }
}
