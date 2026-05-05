package v4;

import android.graphics.ColorSpace;
import android.os.Build;
import com.adyen.threeds2.R;
import java.util.function.DoubleUnaryOperator;
import kotlin.Metadata;
import w4.TransferParameters;

/* JADX INFO: compiled from: AndroidColorSpace.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lv4/t2;", "", "<init>", "()V", "Lw4/c;", "Landroid/graphics/ColorSpace;", "c", "(Lw4/c;)Landroid/graphics/ColorSpace;", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t2 f80001a = new t2();

    private t2() {
    }

    public static final ColorSpace c(w4.c cVar) {
        ColorSpace.Rgb.TransferParameters transferParametersA;
        ColorSpace colorSpaceA;
        w4.k kVar = w4.k.f82934a;
        if (kotlin.jvm.internal.s.e(cVar, kVar.G())) {
            ColorSpace colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            o2.a(colorSpace);
            return colorSpace;
        }
        if (kotlin.jvm.internal.s.e(cVar, kVar.m())) {
            ColorSpace colorSpace2 = ColorSpace.get(ColorSpace.Named.ACES);
            o2.a(colorSpace2);
            return colorSpace2;
        }
        if (kotlin.jvm.internal.s.e(cVar, kVar.n())) {
            ColorSpace colorSpace3 = ColorSpace.get(ColorSpace.Named.ACESCG);
            o2.a(colorSpace3);
            return colorSpace3;
        }
        if (kotlin.jvm.internal.s.e(cVar, kVar.o())) {
            ColorSpace colorSpace4 = ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
            o2.a(colorSpace4);
            return colorSpace4;
        }
        if (kotlin.jvm.internal.s.e(cVar, kVar.p())) {
            ColorSpace colorSpace5 = ColorSpace.get(ColorSpace.Named.BT2020);
            o2.a(colorSpace5);
            return colorSpace5;
        }
        if (kotlin.jvm.internal.s.e(cVar, kVar.s())) {
            ColorSpace colorSpace6 = ColorSpace.get(ColorSpace.Named.BT709);
            o2.a(colorSpace6);
            return colorSpace6;
        }
        if (kotlin.jvm.internal.s.e(cVar, kVar.t())) {
            ColorSpace colorSpace7 = ColorSpace.get(ColorSpace.Named.CIE_LAB);
            o2.a(colorSpace7);
            return colorSpace7;
        }
        if (kotlin.jvm.internal.s.e(cVar, kVar.u())) {
            ColorSpace colorSpace8 = ColorSpace.get(ColorSpace.Named.CIE_XYZ);
            o2.a(colorSpace8);
            return colorSpace8;
        }
        if (kotlin.jvm.internal.s.e(cVar, kVar.w())) {
            ColorSpace colorSpace9 = ColorSpace.get(ColorSpace.Named.DCI_P3);
            o2.a(colorSpace9);
            return colorSpace9;
        }
        if (kotlin.jvm.internal.s.e(cVar, kVar.x())) {
            ColorSpace colorSpace10 = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
            o2.a(colorSpace10);
            return colorSpace10;
        }
        if (kotlin.jvm.internal.s.e(cVar, kVar.y())) {
            ColorSpace colorSpace11 = ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
            o2.a(colorSpace11);
            return colorSpace11;
        }
        if (kotlin.jvm.internal.s.e(cVar, kVar.z())) {
            ColorSpace colorSpace12 = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
            o2.a(colorSpace12);
            return colorSpace12;
        }
        if (kotlin.jvm.internal.s.e(cVar, kVar.A())) {
            ColorSpace colorSpace13 = ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
            o2.a(colorSpace13);
            return colorSpace13;
        }
        if (kotlin.jvm.internal.s.e(cVar, kVar.B())) {
            ColorSpace colorSpace14 = ColorSpace.get(ColorSpace.Named.NTSC_1953);
            o2.a(colorSpace14);
            return colorSpace14;
        }
        if (kotlin.jvm.internal.s.e(cVar, kVar.E())) {
            ColorSpace colorSpace15 = ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
            o2.a(colorSpace15);
            return colorSpace15;
        }
        if (kotlin.jvm.internal.s.e(cVar, kVar.F())) {
            ColorSpace colorSpace16 = ColorSpace.get(ColorSpace.Named.SMPTE_C);
            o2.a(colorSpace16);
            return colorSpace16;
        }
        if (Build.VERSION.SDK_INT >= 34 && (colorSpaceA = w2.a(cVar)) != null) {
            o2.a(colorSpaceA);
            return colorSpaceA;
        }
        if (!(cVar instanceof w4.f0)) {
            ColorSpace colorSpace17 = ColorSpace.get(ColorSpace.Named.SRGB);
            o2.a(colorSpace17);
            return colorSpace17;
        }
        w4.f0 f0Var = (w4.f0) cVar;
        float[] fArrC = f0Var.getWhitePoint().c();
        TransferParameters transferParameters = f0Var.getTransferParameters();
        if (transferParameters != null) {
            k2.a();
            transferParametersA = v1.a(transferParameters.getA(), transferParameters.getB(), transferParameters.getC(), transferParameters.getD(), transferParameters.getE(), transferParameters.getF(), transferParameters.getGamma());
        } else {
            transferParametersA = null;
        }
        if (transferParametersA != null) {
            l2.a();
            return o2.a(g2.a(cVar.getName(), f0Var.getPrimaries(), fArrC, transferParametersA));
        }
        l2.a();
        String name = cVar.getName();
        float[] primaries = f0Var.getPrimaries();
        final z30.l<Double, Double> lVarD = f0Var.D();
        DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: v4.r2
            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d11) {
                return t2.d(lVarD, d11);
            }
        };
        final z30.l<Double, Double> lVarZ = f0Var.z();
        return o2.a(j2.a(name, primaries, fArrC, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: v4.s2
            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d11) {
                return t2.e(lVarZ, d11);
            }
        }, f0Var.f(0), f0Var.e(0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double d(z30.l lVar, double d11) {
        return ((Number) lVar.invoke(Double.valueOf(d11))).doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double e(z30.l lVar, double d11) {
        return ((Number) lVar.invoke(Double.valueOf(d11))).doubleValue();
    }
}
