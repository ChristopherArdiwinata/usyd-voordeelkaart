package a5;

import a5.h;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import v4.q3;

/* JADX INFO: compiled from: PathParser.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0014\n\u0002\b\u0005\u001a!\u0010\u0004\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a_\u0010\r\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\r\u0010\u0013\u001a_\u0010\f\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u001a\"\u001a\u0010\u001f\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"", "La5/h;", "Lv4/q3;", "target", "c", "(Ljava/util/List;Lv4/q3;)Lv4/q3;", "p", "", "x0", "y0", "x1", "y1", "a", "b", "theta", "", "isMoreThanHalf", "isPositiveArc", "Ll30/j0;", "(Lv4/q3;DDDDDDDZZ)V", "cx", "cy", "e1x", "e1y", "start", "sweep", "(Lv4/q3;DDDDDDDDD)V", "", "[F", "getEmptyArray", "()[F", "EmptyArray", "ui-graphics"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float[] f798a = new float[0];

    private static final void a(q3 q3Var, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18, double d19) {
        double d21 = 4;
        int iCeil = (int) Math.ceil(Math.abs((d19 * d21) / 3.141592653589793d));
        double dCos = Math.cos(d17);
        double dSin = Math.sin(d17);
        double dCos2 = Math.cos(d18);
        double dSin2 = Math.sin(d18);
        double d22 = -d13;
        double d23 = d22 * dCos;
        double d24 = d14 * dSin;
        double d25 = (d23 * dSin2) - (d24 * dCos2);
        double d26 = d22 * dSin;
        double d27 = d14 * dCos;
        double d28 = (dSin2 * d26) + (dCos2 * d27);
        double d29 = d19 / ((double) iCeil);
        double d31 = d28;
        double d32 = d25;
        int i11 = 0;
        double d33 = d15;
        double d34 = d16;
        double d35 = d18;
        while (i11 < iCeil) {
            double d36 = d35 + d29;
            double dSin3 = Math.sin(d36);
            double dCos3 = Math.cos(d36);
            int i12 = i11;
            double d37 = (d11 + ((d13 * dCos) * dCos3)) - (d24 * dSin3);
            double d38 = d21;
            double d39 = d12 + (d13 * dSin * dCos3) + (d27 * dSin3);
            double d41 = (d23 * dSin3) - (d24 * dCos3);
            double d42 = (dSin3 * d26) + (dCos3 * d27);
            double d43 = d36 - d35;
            int i13 = iCeil;
            double dTan = Math.tan(d43 / ((double) 2));
            double dSin4 = (Math.sin(d43) * (Math.sqrt(d38 + ((3.0d * dTan) * dTan)) - ((double) 1))) / ((double) 3);
            q3Var.c((float) (d33 + (d32 * dSin4)), (float) (d34 + (d31 * dSin4)), (float) (d37 - (dSin4 * d41)), (float) (d39 - (dSin4 * d42)), (float) d37, (float) d39);
            dSin = dSin;
            d29 = d29;
            d33 = d37;
            d34 = d39;
            i11 = i12 + 1;
            d35 = d36;
            d31 = d42;
            iCeil = i13;
            d32 = d41;
            dCos = dCos;
            d21 = d38;
        }
    }

    private static final void b(q3 q3Var, double d11, double d12, double d13, double d14, double d15, double d16, double d17, boolean z11, boolean z12) {
        double d18;
        double d19;
        double d21 = (d17 / ((double) 180)) * 3.141592653589793d;
        double dCos = Math.cos(d21);
        double dSin = Math.sin(d21);
        double d22 = ((d11 * dCos) + (d12 * dSin)) / d15;
        double d23 = (((-d11) * dSin) + (d12 * dCos)) / d16;
        double d24 = ((d13 * dCos) + (d14 * dSin)) / d15;
        double d25 = (((-d13) * dSin) + (d14 * dCos)) / d16;
        double d26 = d22 - d24;
        double d27 = d23 - d25;
        double d28 = 2;
        double d29 = (d22 + d24) / d28;
        double d31 = (d23 + d25) / d28;
        double d32 = (d26 * d26) + (d27 * d27);
        if (d32 == 0.0d) {
            return;
        }
        double d33 = (1.0d / d32) - 0.25d;
        if (d33 < 0.0d) {
            double dSqrt = (float) (Math.sqrt(d32) / 1.99999d);
            b(q3Var, d11, d12, d13, d14, d15 * dSqrt, d16 * dSqrt, d17, z11, z12);
            return;
        }
        double dSqrt2 = Math.sqrt(d33);
        double d34 = d26 * dSqrt2;
        double d35 = dSqrt2 * d27;
        if (z11 == z12) {
            d18 = d29 - d35;
            d19 = d31 + d34;
        } else {
            d18 = d29 + d35;
            d19 = d31 - d34;
        }
        double dAtan2 = Math.atan2(d23 - d19, d22 - d18);
        double dAtan22 = Math.atan2(d25 - d19, d24 - d18) - dAtan2;
        if (z12 != (dAtan22 >= 0.0d)) {
            dAtan22 = dAtan22 > 0.0d ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
        }
        double d36 = d18 * d15;
        double d37 = d19 * d16;
        a(q3Var, (d36 * dCos) - (d37 * dSin), (d36 * dSin) + (d37 * dCos), d15, d16, d11, d12, d21, dAtan2, dAtan22);
    }

    public static final q3 c(List<? extends h> list, q3 q3Var) {
        int i11;
        float f11;
        int i12;
        h hVar;
        float f12;
        float f13;
        float x12;
        float x22;
        float y22;
        float dy2;
        float f14;
        float f15;
        float dx1;
        float dy1;
        float dy22;
        List<? extends h> list2 = list;
        q3 q3Var2 = q3Var;
        int iV = q3Var2.v();
        q3Var2.n();
        q3Var2.j(iV);
        h hVar2 = list2.isEmpty() ? h.b.f745c : list2.get(0);
        int size = list2.size();
        float f16 = 0.0f;
        int i13 = 0;
        float arcStartX = 0.0f;
        float arcStartY = 0.0f;
        float x11 = 0.0f;
        float y11 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        while (i13 < size) {
            h hVar3 = list2.get(i13);
            if (hVar3 instanceof h.b) {
                q3Var2.close();
                i11 = size;
                f11 = f16;
                i12 = i13;
                hVar = hVar3;
                arcStartX = f17;
                x11 = arcStartX;
                arcStartY = f18;
            } else {
                if (hVar3 instanceof h.RelativeMoveTo) {
                    h.RelativeMoveTo relativeMoveTo = (h.RelativeMoveTo) hVar3;
                    x11 += relativeMoveTo.getDx();
                    y11 += relativeMoveTo.getDy();
                    q3Var2.f(relativeMoveTo.getDx(), relativeMoveTo.getDy());
                    i11 = size;
                    f11 = f16;
                    i12 = i13;
                    f17 = x11;
                    f18 = y11;
                } else {
                    if (hVar3 instanceof h.MoveTo) {
                        h.MoveTo moveTo = (h.MoveTo) hVar3;
                        float x13 = moveTo.getX();
                        float y12 = moveTo.getY();
                        q3Var2.a(moveTo.getX(), moveTo.getY());
                        x11 = x13;
                        f17 = x11;
                        y11 = y12;
                        f18 = y11;
                    } else {
                        if (hVar3 instanceof h.RelativeLineTo) {
                            h.RelativeLineTo relativeLineTo = (h.RelativeLineTo) hVar3;
                            q3Var2.y(relativeLineTo.getDx(), relativeLineTo.getDy());
                            x11 += relativeLineTo.getDx();
                            dy2 = relativeLineTo.getDy();
                        } else {
                            if (hVar3 instanceof h.LineTo) {
                                h.LineTo lineTo = (h.LineTo) hVar3;
                                q3Var2.d(lineTo.getX(), lineTo.getY());
                                x22 = lineTo.getX();
                                y22 = lineTo.getY();
                            } else if (hVar3 instanceof h.RelativeHorizontalTo) {
                                h.RelativeHorizontalTo relativeHorizontalTo = (h.RelativeHorizontalTo) hVar3;
                                q3Var2.y(relativeHorizontalTo.getDx(), f16);
                                x11 += relativeHorizontalTo.getDx();
                            } else if (hVar3 instanceof h.HorizontalTo) {
                                h.HorizontalTo horizontalTo = (h.HorizontalTo) hVar3;
                                q3Var2.d(horizontalTo.getX(), y11);
                                x11 = horizontalTo.getX();
                            } else if (hVar3 instanceof h.RelativeVerticalTo) {
                                h.RelativeVerticalTo relativeVerticalTo = (h.RelativeVerticalTo) hVar3;
                                q3Var2.y(f16, relativeVerticalTo.getDy());
                                dy2 = relativeVerticalTo.getDy();
                            } else if (hVar3 instanceof h.VerticalTo) {
                                h.VerticalTo verticalTo = (h.VerticalTo) hVar3;
                                q3Var2.d(x11, verticalTo.getY());
                                y11 = verticalTo.getY();
                            } else {
                                if (hVar3 instanceof h.RelativeCurveTo) {
                                    h.RelativeCurveTo relativeCurveTo = (h.RelativeCurveTo) hVar3;
                                    q3Var2.g(relativeCurveTo.getDx1(), relativeCurveTo.getDy1(), relativeCurveTo.getDx2(), relativeCurveTo.getDy2(), relativeCurveTo.getDx3(), relativeCurveTo.getDy3());
                                    dx1 = relativeCurveTo.getDx2() + x11;
                                    dy1 = relativeCurveTo.getDy2() + y11;
                                    x11 += relativeCurveTo.getDx3();
                                    dy22 = relativeCurveTo.getDy3();
                                } else {
                                    if (hVar3 instanceof h.CurveTo) {
                                        h.CurveTo curveTo = (h.CurveTo) hVar3;
                                        q3Var.c(curveTo.getX1(), curveTo.getY1(), curveTo.getX2(), curveTo.getY2(), curveTo.getX3(), curveTo.getY3());
                                        float x23 = curveTo.getX2();
                                        float y23 = curveTo.getY2();
                                        float x32 = curveTo.getX3();
                                        float y32 = curveTo.getY3();
                                        x11 = x32;
                                        y11 = y32;
                                        i11 = size;
                                        f11 = f16;
                                        i12 = i13;
                                        hVar = hVar3;
                                        arcStartX = x23;
                                        arcStartY = y23;
                                    } else if (hVar3 instanceof h.RelativeReflectiveCurveTo) {
                                        if (hVar2.getIsCurve()) {
                                            float f19 = x11 - arcStartX;
                                            f15 = y11 - arcStartY;
                                            f14 = f19;
                                        } else {
                                            f14 = f16;
                                            f15 = f14;
                                        }
                                        h.RelativeReflectiveCurveTo relativeReflectiveCurveTo = (h.RelativeReflectiveCurveTo) hVar3;
                                        q3Var.g(f14, f15, relativeReflectiveCurveTo.getDx1(), relativeReflectiveCurveTo.getDy1(), relativeReflectiveCurveTo.getDx2(), relativeReflectiveCurveTo.getDy2());
                                        dx1 = relativeReflectiveCurveTo.getDx1() + x11;
                                        dy1 = relativeReflectiveCurveTo.getDy1() + y11;
                                        x11 += relativeReflectiveCurveTo.getDx2();
                                        dy22 = relativeReflectiveCurveTo.getDy2();
                                    } else {
                                        if (hVar3 instanceof h.ReflectiveCurveTo) {
                                            if (hVar2.getIsCurve()) {
                                                float f21 = 2;
                                                x11 = (x11 * f21) - arcStartX;
                                                y11 = (f21 * y11) - arcStartY;
                                            }
                                            h.ReflectiveCurveTo reflectiveCurveTo = (h.ReflectiveCurveTo) hVar3;
                                            q3Var.c(x11, y11, reflectiveCurveTo.getX1(), reflectiveCurveTo.getY1(), reflectiveCurveTo.getX2(), reflectiveCurveTo.getY2());
                                            x12 = reflectiveCurveTo.getX1();
                                            float y13 = reflectiveCurveTo.getY1();
                                            float x24 = reflectiveCurveTo.getX2();
                                            float y24 = reflectiveCurveTo.getY2();
                                            x11 = x24;
                                            y11 = y24;
                                            i11 = size;
                                            f11 = f16;
                                            i12 = i13;
                                            hVar = hVar3;
                                            arcStartY = y13;
                                        } else if (hVar3 instanceof h.RelativeQuadTo) {
                                            h.RelativeQuadTo relativeQuadTo = (h.RelativeQuadTo) hVar3;
                                            q3Var.r(relativeQuadTo.getDx1(), relativeQuadTo.getDy1(), relativeQuadTo.getDx2(), relativeQuadTo.getDy2());
                                            arcStartX = relativeQuadTo.getDx1() + x11;
                                            arcStartY = relativeQuadTo.getDy1() + y11;
                                            x11 += relativeQuadTo.getDx2();
                                            dy2 = relativeQuadTo.getDy2();
                                        } else if (hVar3 instanceof h.QuadTo) {
                                            h.QuadTo quadTo = (h.QuadTo) hVar3;
                                            q3Var.l(quadTo.getX1(), quadTo.getY1(), quadTo.getX2(), quadTo.getY2());
                                            arcStartX = quadTo.getX1();
                                            arcStartY = quadTo.getY1();
                                            x22 = quadTo.getX2();
                                            y22 = quadTo.getY2();
                                        } else if (hVar3 instanceof h.RelativeReflectiveQuadTo) {
                                            if (hVar2.getIsQuad()) {
                                                f12 = x11 - arcStartX;
                                                f13 = y11 - arcStartY;
                                            } else {
                                                f12 = f16;
                                                f13 = f12;
                                            }
                                            h.RelativeReflectiveQuadTo relativeReflectiveQuadTo = (h.RelativeReflectiveQuadTo) hVar3;
                                            q3Var.r(f12, f13, relativeReflectiveQuadTo.getDx(), relativeReflectiveQuadTo.getDy());
                                            x12 = f12 + x11;
                                            float f22 = f13 + y11;
                                            x11 += relativeReflectiveQuadTo.getDx();
                                            y11 += relativeReflectiveQuadTo.getDy();
                                            arcStartY = f22;
                                            i11 = size;
                                            f11 = f16;
                                            i12 = i13;
                                            hVar = hVar3;
                                        } else if (hVar3 instanceof h.ReflectiveQuadTo) {
                                            if (hVar2.getIsQuad()) {
                                                float f23 = 2;
                                                x11 = (x11 * f23) - arcStartX;
                                                y11 = (f23 * y11) - arcStartY;
                                            }
                                            h.ReflectiveQuadTo reflectiveQuadTo = (h.ReflectiveQuadTo) hVar3;
                                            q3Var.l(x11, y11, reflectiveQuadTo.getX(), reflectiveQuadTo.getY());
                                            float f24 = x11;
                                            x11 = reflectiveQuadTo.getX();
                                            arcStartX = f24;
                                            i11 = size;
                                            f11 = f16;
                                            i12 = i13;
                                            arcStartY = y11;
                                            hVar = hVar3;
                                            y11 = reflectiveQuadTo.getY();
                                        } else if (hVar3 instanceof h.RelativeArcTo) {
                                            h.RelativeArcTo relativeArcTo = (h.RelativeArcTo) hVar3;
                                            float arcStartDx = relativeArcTo.getArcStartDx() + x11;
                                            float arcStartDy = relativeArcTo.getArcStartDy() + y11;
                                            f11 = f16;
                                            hVar = hVar3;
                                            i11 = size;
                                            i12 = i13;
                                            b(q3Var, x11, y11, arcStartDx, arcStartDy, relativeArcTo.getHorizontalEllipseRadius(), relativeArcTo.getVerticalEllipseRadius(), relativeArcTo.getTheta(), relativeArcTo.getIsMoreThanHalf(), relativeArcTo.getIsPositiveArc());
                                            arcStartX = arcStartDx;
                                            x11 = arcStartX;
                                            arcStartY = arcStartDy;
                                        } else {
                                            i11 = size;
                                            f11 = f16;
                                            i12 = i13;
                                            hVar = hVar3;
                                            if (!(hVar instanceof h.ArcTo)) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            h.ArcTo arcTo = (h.ArcTo) hVar;
                                            b(q3Var, x11, y11, arcTo.getArcStartX(), arcTo.getArcStartY(), arcTo.getHorizontalEllipseRadius(), arcTo.getVerticalEllipseRadius(), arcTo.getTheta(), arcTo.getIsMoreThanHalf(), arcTo.getIsPositiveArc());
                                            arcStartX = arcTo.getArcStartX();
                                            x11 = arcStartX;
                                            arcStartY = arcTo.getArcStartY();
                                        }
                                        arcStartX = x12;
                                    }
                                    i13 = i12 + 1;
                                    q3Var2 = q3Var;
                                    hVar2 = hVar;
                                    size = i11;
                                    f16 = f11;
                                    list2 = list;
                                }
                                y11 += dy22;
                                arcStartX = dx1;
                                arcStartY = dy1;
                            }
                            y11 = y22;
                            x11 = x22;
                        }
                        y11 += dy2;
                    }
                    i11 = size;
                    f11 = f16;
                    i12 = i13;
                }
                hVar = hVar3;
                i13 = i12 + 1;
                q3Var2 = q3Var;
                hVar2 = hVar;
                size = i11;
                f16 = f11;
                list2 = list;
            }
            y11 = arcStartY;
            i13 = i12 + 1;
            q3Var2 = q3Var;
            hVar2 = hVar;
            size = i11;
            f16 = f11;
            list2 = list;
        }
        return q3Var;
    }
}
