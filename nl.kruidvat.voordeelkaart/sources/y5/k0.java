package y5;

import android.graphics.RectF;
import android.text.Layout;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import y5.r;

/* JADX INFO: compiled from: TextLayoutGetRangeForRectExtensions.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\r\u001aO\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a]\u0010\u0013\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001am\u0010\u001e\u001a\u00020\u0007*\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001am\u0010 \u001a\u00020\u0007*\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b \u0010\u001f\u001a'\u0010\"\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010#\u001a'\u0010$\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b$\u0010#\u001a#\u0010'\u001a\u00020\n*\u00020\u00052\u0006\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0019H\u0002¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"Ly5/j0;", "Landroid/text/Layout;", "layout", "Ly5/r;", "layoutHelper", "Landroid/graphics/RectF;", "rect", "", "granularity", "Lkotlin/Function2;", "", "inclusionStrategy", "", "d", "(Ly5/j0;Landroid/text/Layout;Ly5/r;Landroid/graphics/RectF;ILz30/p;)[I", "lineIndex", "Lz5/e;", "segmentFinder", "getStart", "f", "(Ly5/j0;Landroid/text/Layout;Ly5/r;ILandroid/graphics/RectF;Lz5/e;Lz30/p;Z)I", "Ly5/r$a;", "lineStart", "lineTop", "lineBottom", "", "runLeft", "runRight", "", "horizontalBounds", "e", "(Ly5/r$a;Landroid/graphics/RectF;IIIFF[FLz5/e;Lz30/p;)I", "c", "offset", "a", "(II[F)F", "b", "left", "right", "g", "(Landroid/graphics/RectF;FF)Z", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k0 {
    private static final float a(int i11, int i12, float[] fArr) {
        return fArr[(i11 - i12) * 2];
    }

    private static final float b(int i11, int i12, float[] fArr) {
        return fArr[((i11 - i12) * 2) + 1];
    }

    private static final int c(r.BidiRun aVar, RectF rectF, int i11, int i12, int i13, float f11, float f12, float[] fArr, z5.e eVar, z30.p<? super RectF, ? super RectF, Boolean> pVar) {
        int iB;
        int iC;
        if (!g(rectF, f11, f12)) {
            return -1;
        }
        if ((aVar.getIsRtl() || rectF.right < f12) && (!aVar.getIsRtl() || rectF.left > f11)) {
            iB = aVar.getStart();
            int iA = aVar.getEnd();
            while (iA - iB > 1) {
                int i14 = (iA + iB) / 2;
                float fA = a(i14, i11, fArr);
                if ((aVar.getIsRtl() || fA <= rectF.right) && (!aVar.getIsRtl() || fA >= rectF.left)) {
                    iB = i14;
                } else {
                    iA = i14;
                }
            }
            if (aVar.getIsRtl()) {
                iB = iA;
            }
        } else {
            iB = aVar.getEnd() - 1;
        }
        int iB2 = eVar.b(iB + 1);
        if (iB2 == -1 || (iC = eVar.c(iB2)) <= aVar.getStart()) {
            return -1;
        }
        int iF = f40.k.f(iB2, aVar.getStart());
        int iJ = f40.k.j(iC, aVar.getEnd());
        RectF rectF2 = new RectF(0.0f, i12, 0.0f, i13);
        while (true) {
            rectF2.left = aVar.getIsRtl() ? a(iJ - 1, i11, fArr) : a(iF, i11, fArr);
            rectF2.right = aVar.getIsRtl() ? b(iF, i11, fArr) : b(iJ - 1, i11, fArr);
            if (pVar.invoke(rectF2, rectF).booleanValue()) {
                return iJ;
            }
            iJ = eVar.d(iJ);
            if (iJ == -1 || iJ <= aVar.getStart()) {
                break;
            }
            iF = f40.k.f(eVar.b(iJ), aVar.getStart());
        }
        return -1;
    }

    public static final int[] d(j0 j0Var, Layout layout, r rVar, RectF rectF, int i11, z30.p<? super RectF, ? super RectF, Boolean> pVar) {
        int i12;
        z5.e iVar = i11 == 1 ? new z5.i(j0Var.G(), j0Var.I()) : z5.f.a(j0Var.G(), j0Var.getTextPaint());
        int lineForVertical = layout.getLineForVertical((int) rectF.top);
        if (rectF.top > j0Var.l(lineForVertical) && (lineForVertical = lineForVertical + 1) >= j0Var.getLineCount()) {
            return null;
        }
        int i13 = lineForVertical;
        int lineForVertical2 = layout.getLineForVertical((int) rectF.bottom);
        if (lineForVertical2 == 0 && rectF.bottom < j0Var.w(0)) {
            return null;
        }
        int iF = f(j0Var, layout, rVar, i13, rectF, iVar, pVar, true);
        while (true) {
            i12 = i13;
            if (iF != -1 || i12 >= lineForVertical2) {
                break;
            }
            i13 = i12 + 1;
            iF = f(j0Var, layout, rVar, i13, rectF, iVar, pVar, true);
        }
        if (iF == -1) {
            return null;
        }
        int iF2 = f(j0Var, layout, rVar, lineForVertical2, rectF, iVar, pVar, false);
        while (iF2 == -1 && i12 < lineForVertical2) {
            int i14 = lineForVertical2 - 1;
            iF2 = f(j0Var, layout, rVar, i14, rectF, iVar, pVar, false);
            lineForVertical2 = i14;
        }
        if (iF2 == -1) {
            return null;
        }
        return new int[]{iVar.b(iF + 1), iVar.c(iF2 - 1)};
    }

    private static final int e(r.BidiRun aVar, RectF rectF, int i11, int i12, int i13, float f11, float f12, float[] fArr, z5.e eVar, z30.p<? super RectF, ? super RectF, Boolean> pVar) {
        int iB;
        int iB2;
        if (!g(rectF, f11, f12)) {
            return -1;
        }
        if ((aVar.getIsRtl() || rectF.left > f11) && (!aVar.getIsRtl() || rectF.right < f12)) {
            iB = aVar.getStart();
            int iA = aVar.getEnd();
            while (iA - iB > 1) {
                int i14 = (iA + iB) / 2;
                float fA = a(i14, i11, fArr);
                if ((aVar.getIsRtl() || fA <= rectF.left) && (!aVar.getIsRtl() || fA >= rectF.right)) {
                    iB = i14;
                } else {
                    iA = i14;
                }
            }
            if (aVar.getIsRtl()) {
                iB = iA;
            }
        } else {
            iB = aVar.getStart();
        }
        int iC = eVar.c(iB);
        if (iC == -1 || (iB2 = eVar.b(iC)) >= aVar.getEnd()) {
            return -1;
        }
        int iF = f40.k.f(iB2, aVar.getStart());
        int iJ = f40.k.j(iC, aVar.getEnd());
        RectF rectF2 = new RectF(0.0f, i12, 0.0f, i13);
        while (true) {
            rectF2.left = aVar.getIsRtl() ? a(iJ - 1, i11, fArr) : a(iF, i11, fArr);
            rectF2.right = aVar.getIsRtl() ? b(iF, i11, fArr) : b(iJ - 1, i11, fArr);
            if (pVar.invoke(rectF2, rectF).booleanValue()) {
                return iF;
            }
            iF = eVar.a(iF);
            if (iF == -1 || iF >= aVar.getEnd()) {
                break;
            }
            iJ = f40.k.j(eVar.c(iF), aVar.getEnd());
        }
        return -1;
    }

    private static final int f(j0 j0Var, Layout layout, r rVar, int i11, RectF rectF, z5.e eVar, z30.p<? super RectF, ? super RectF, Boolean> pVar, boolean z11) {
        int lineTop = layout.getLineTop(i11);
        int lineBottom = layout.getLineBottom(i11);
        int lineStart = layout.getLineStart(i11);
        int lineEnd = layout.getLineEnd(i11);
        if (lineStart == lineEnd) {
            return -1;
        }
        float[] fArr = new float[(lineEnd - lineStart) * 2];
        j0Var.b(i11, fArr);
        r.BidiRun[] aVarArrD = rVar.d(i11);
        f40.e eVarN0 = z11 ? kotlin.collections.n.n0(aVarArrD) : f40.k.t(kotlin.collections.n.r0(aVarArrD), 0);
        int first = eVarN0.getFirst();
        int last = eVarN0.getLast();
        int step = eVarN0.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            int i12 = first;
            while (true) {
                r.BidiRun aVar = aVarArrD[i12];
                float fA = aVar.getIsRtl() ? a(aVar.getEnd() - 1, lineStart, fArr) : a(aVar.getStart(), lineStart, fArr);
                float fB = aVar.getIsRtl() ? b(aVar.getStart(), lineStart, fArr) : b(aVar.getEnd() - 1, lineStart, fArr);
                int iE = z11 ? e(aVar, rectF, lineStart, lineTop, lineBottom, fA, fB, fArr, eVar, pVar) : c(aVar, rectF, lineStart, lineTop, lineBottom, fA, fB, fArr, eVar, pVar);
                if (iE < 0) {
                    if (i12 == last) {
                        break;
                    }
                    i12 += step;
                } else {
                    return iE;
                }
            }
        }
        return -1;
    }

    private static final boolean g(RectF rectF, float f11, float f12) {
        return f12 >= rectF.left && f11 <= rectF.right;
    }
}
