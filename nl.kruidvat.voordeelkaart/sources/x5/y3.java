package x5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import v4.Shadow;

/* JADX INFO: compiled from: TextPainter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ae\u0010\u0012\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0015\u001a\u00020\u0011*\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lx4/f;", "Lx5/s3;", "textLayoutResult", "Lv4/r1;", "color", "Lu4/e;", "topLeft", "", "alpha", "Lv4/c4;", "shadow", "Li6/k;", "textDecoration", "Lx4/g;", "drawStyle", "Lv4/c1;", "blendMode", "Ll30/j0;", "b", "(Lx4/f;Lx5/s3;JJFLv4/c4;Li6/k;Lx4/g;I)V", "Lx4/h;", "a", "(Lx4/h;Lx5/s3;)V", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y3 {
    private static final void a(x4.h hVar, TextLayoutResult textLayoutResult) {
        if (!textLayoutResult.i() || i6.v.g(textLayoutResult.getLayoutInput().getOverflow(), i6.v.INSTANCE.e())) {
            return;
        }
        x4.h.f(hVar, 0.0f, 0.0f, (int) (textLayoutResult.getSize() >> 32), (int) (textLayoutResult.getSize() & 4294967295L), 0, 16, null);
    }

    public static final void b(x4.f fVar, TextLayoutResult textLayoutResult, long j11, long j12, float f11, Shadow shadow, i6.k kVar, x4.g gVar, int i11) {
        float fD;
        int i12;
        Shadow shadow2;
        i6.k kVar2;
        x4.g gVar2;
        v4.l1 l1Var;
        p pVar;
        Shadow shadowX = shadow == null ? textLayoutResult.getLayoutInput().getStyle().x() : shadow;
        i6.k kVarA = kVar == null ? textLayoutResult.getLayoutInput().getStyle().A() : kVar;
        x4.g gVarI = gVar == null ? textLayoutResult.getLayoutInput().getStyle().i() : gVar;
        x4.d drawContext = fVar.getDrawContext();
        long jA = drawContext.a();
        drawContext.e().q();
        try {
            x4.h transform = drawContext.getTransform();
            transform.d(Float.intBitsToFloat((int) (j12 >> 32)), Float.intBitsToFloat((int) (4294967295L & j12)));
            a(transform, textLayoutResult);
            v4.j1 j1VarG = textLayoutResult.getLayoutInput().getStyle().g();
            if (j1VarG == null || j11 != 16) {
                p multiParagraph = textLayoutResult.getMultiParagraph();
                v4.l1 l1VarE = fVar.getDrawContext().e();
                if (j11 == 16) {
                    j11 = textLayoutResult.getLayoutInput().getStyle().h();
                }
                multiParagraph.J(l1VarE, i6.m.c(j11, f11), shadowX, kVarA, gVarI, i11);
            } else {
                p multiParagraph2 = textLayoutResult.getMultiParagraph();
                v4.l1 l1VarE2 = fVar.getDrawContext().e();
                if (Float.isNaN(f11)) {
                    fD = textLayoutResult.getLayoutInput().getStyle().d();
                    i12 = i11;
                    shadow2 = shadowX;
                    kVar2 = kVarA;
                    gVar2 = gVarI;
                    l1Var = l1VarE2;
                    pVar = multiParagraph2;
                } else {
                    fD = f11;
                    l1Var = l1VarE2;
                    pVar = multiParagraph2;
                    i12 = i11;
                    shadow2 = shadowX;
                    kVar2 = kVarA;
                    gVar2 = gVarI;
                }
                pVar.L(l1Var, j1VarG, fD, shadow2, kVar2, gVar2, i12);
            }
            drawContext.e().n();
            drawContext.g(jA);
        } catch (Throwable th2) {
            drawContext.e().n();
            drawContext.g(jA);
            throw th2;
        }
    }
}
