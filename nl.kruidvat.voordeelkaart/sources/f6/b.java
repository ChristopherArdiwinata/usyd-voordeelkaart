package f6;

import android.graphics.Matrix;
import android.graphics.Shader;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import v4.Shadow;
import v4.SolidColor;
import v4.a4;
import v4.j1;
import v4.k1;
import v4.l1;
import x5.ParagraphInfo;

/* JADX INFO: compiled from: AndroidMultiParagraphDraw.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a[\u0010\u0010\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001aQ\u0010\u0012\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lx5/p;", "Lv4/l1;", "canvas", "Lv4/j1;", "brush", "", "alpha", "Lv4/c4;", "shadow", "Li6/k;", "decoration", "Lx4/g;", "drawStyle", "Lv4/c1;", "blendMode", "Ll30/j0;", "a", "(Lx5/p;Lv4/l1;Lv4/j1;FLv4/c4;Li6/k;Lx4/g;I)V", "b", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final void a(x5.p pVar, l1 l1Var, j1 j1Var, float f11, Shadow shadow, i6.k kVar, x4.g gVar, int i11) {
        l1Var.q();
        if (pVar.C().size() <= 1 || (j1Var instanceof SolidColor)) {
            b(pVar, l1Var, j1Var, f11, shadow, kVar, gVar, i11);
        } else {
            if (!(j1Var instanceof a4)) {
                throw new NoWhenBranchMatchedException();
            }
            List<ParagraphInfo> listC = pVar.C();
            int size = listC.size();
            float fMax = 0.0f;
            float fB = 0.0f;
            for (int i12 = 0; i12 < size; i12++) {
                ParagraphInfo paragraphInfo = listC.get(i12);
                fB += paragraphInfo.getParagraph().b();
                fMax = Math.max(fMax, paragraphInfo.getParagraph().c());
            }
            Shader shaderB = ((a4) j1Var).b(u4.k.d((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L)));
            Matrix matrix = new Matrix();
            shaderB.getLocalMatrix(matrix);
            List<ParagraphInfo> listC2 = pVar.C();
            int size2 = listC2.size();
            for (int i13 = 0; i13 < size2; i13++) {
                ParagraphInfo paragraphInfo2 = listC2.get(i13);
                paragraphInfo2.getParagraph().s(l1Var, k1.a(shaderB), f11, shadow, kVar, gVar, i11);
                l1Var.d(0.0f, paragraphInfo2.getParagraph().b());
                matrix.setTranslate(0.0f, -paragraphInfo2.getParagraph().b());
                shaderB.setLocalMatrix(matrix);
            }
        }
        l1Var.n();
    }

    private static final void b(x5.p pVar, l1 l1Var, j1 j1Var, float f11, Shadow shadow, i6.k kVar, x4.g gVar, int i11) {
        List<ParagraphInfo> listC = pVar.C();
        int size = listC.size();
        for (int i12 = 0; i12 < size; i12++) {
            ParagraphInfo paragraphInfo = listC.get(i12);
            paragraphInfo.getParagraph().s(l1Var, j1Var, f11, shadow, kVar, gVar, i11);
            l1Var.d(0.0f, paragraphInfo.getParagraph().b());
        }
    }
}
