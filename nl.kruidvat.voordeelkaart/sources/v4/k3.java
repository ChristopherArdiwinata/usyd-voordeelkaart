package v4;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import u4.MutableRect;

/* JADX INFO: compiled from: Matrix.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00042\u00020\u0001:\u00015B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u000f\u0010\u001aJ+\u0010\u001e\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u00172\b\b\u0002\u0010\u001c\u001a\u00020\u00172\b\b\u0002\u0010\u001d\u001a\u00020\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010 \u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u00172\b\b\u0002\u0010\u001c\u001a\u00020\u00172\b\b\u0002\u0010\u001d\u001a\u00020\u0017¢\u0006\u0004\b \u0010\u001fJ{\u0010,\u001a\u00020\f2\b\b\u0002\u0010!\u001a\u00020\u00172\b\b\u0002\u0010\"\u001a\u00020\u00172\b\b\u0002\u0010#\u001a\u00020\u00172\b\b\u0002\u0010$\u001a\u00020\u00172\b\b\u0002\u0010%\u001a\u00020\u00172\b\b\u0002\u0010&\u001a\u00020\u00172\b\b\u0002\u0010'\u001a\u00020\u00172\b\b\u0002\u0010(\u001a\u00020\u00172\b\b\u0002\u0010)\u001a\u00020\u00172\b\b\u0002\u0010*\u001a\u00020\u00172\b\b\u0002\u0010+\u001a\u00020\u0017¢\u0006\u0004\b,\u0010-J\u0010\u0010/\u001a\u00020.HÖ\u0001¢\u0006\u0004\b/\u00100J\u001a\u00103\u001a\u0002022\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b3\u00104R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u00069"}, d2 = {"Lv4/k3;", "", "", "values", "b", "([F)[F", "Lu4/e;", "point", "g", "([FJ)J", "Lu4/c;", "rect", "Ll30/j0;", "h", "([FLu4/c;)V", "m", "o", "([F[F)V", "", "p", "([F)Ljava/lang/String;", "i", "([F)V", "", "degrees", "l", "([FF)V", "x", "y", "z", "n", "([FFFF)V", "q", "pivotX", "pivotY", "translationX", "translationY", "translationZ", "rotationX", "rotationY", "rotationZ", "scaleX", "scaleY", "scaleZ", "j", "([FFFFFFFFFFFF)V", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "[F", "getValues", "()[F", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@y30.b
public final class k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float[] values;

    private /* synthetic */ k3(float[] fArr) {
        this.values = fArr;
    }

    public static final /* synthetic */ k3 a(float[] fArr) {
        return new k3(fArr);
    }

    public static /* synthetic */ float[] c(float[] fArr, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i11 & 1) != 0) {
            fArr = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        }
        return b(fArr);
    }

    public static boolean d(float[] fArr, Object obj) {
        return (obj instanceof k3) && kotlin.jvm.internal.s.e(fArr, ((k3) obj).getValues());
    }

    public static final boolean e(float[] fArr, float[] fArr2) {
        return kotlin.jvm.internal.s.e(fArr, fArr2);
    }

    public static int f(float[] fArr) {
        return Arrays.hashCode(fArr);
    }

    public static final long g(float[] fArr, long j11) {
        if (fArr.length < 16) {
            return j11;
        }
        float f11 = fArr[0];
        float f12 = fArr[1];
        float f13 = fArr[3];
        float f14 = fArr[4];
        float f15 = fArr[5];
        float f16 = fArr[7];
        float f17 = fArr[12];
        float f18 = fArr[13];
        float f19 = fArr[15];
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j11 & 4294967295L));
        float f21 = 1 / (((f13 * fIntBitsToFloat) + (f16 * fIntBitsToFloat2)) + f19);
        if ((Float.floatToRawIntBits(f21) & Integer.MAX_VALUE) >= 2139095040) {
            f21 = 0.0f;
        }
        return u4.e.e((((long) Float.floatToRawIntBits((((f11 * fIntBitsToFloat) + (f14 * fIntBitsToFloat2)) + f17) * f21)) << 32) | (((long) Float.floatToRawIntBits(f21 * ((f12 * fIntBitsToFloat) + (f15 * fIntBitsToFloat2) + f18))) & 4294967295L));
    }

    public static final void h(float[] fArr, MutableRect mutableRect) {
        if (fArr.length < 16) {
            return;
        }
        float f11 = fArr[0];
        float f12 = fArr[1];
        float f13 = fArr[3];
        float f14 = fArr[4];
        float f15 = fArr[5];
        float f16 = fArr[7];
        float f17 = fArr[12];
        float f18 = fArr[13];
        float f19 = fArr[15];
        float left = mutableRect.getLeft();
        float top = mutableRect.getTop();
        float right = mutableRect.getRight();
        float bottom = mutableRect.getBottom();
        float f21 = f13 * left;
        float f22 = f16 * top;
        float f23 = 1.0f / ((f21 + f22) + f19);
        if ((Float.floatToRawIntBits(f23) & Integer.MAX_VALUE) >= 2139095040) {
            f23 = 0.0f;
        }
        float f24 = f11 * left;
        float f25 = f14 * top;
        float f26 = f23 * (f24 + f25 + f17);
        float f27 = left * f12;
        float f28 = top * f15;
        float f29 = f23 * (f27 + f28 + f18);
        float f31 = f16 * bottom;
        float f32 = 1.0f / ((f21 + f31) + f19);
        if ((Float.floatToRawIntBits(f32) & Integer.MAX_VALUE) >= 2139095040) {
            f32 = 0.0f;
        }
        float f33 = f14 * bottom;
        float f34 = (f24 + f33 + f17) * f32;
        float f35 = f15 * bottom;
        float f36 = f32 * (f27 + f35 + f18);
        float f37 = f13 * right;
        float f38 = 1.0f / ((f22 + f37) + f19);
        if ((Float.floatToRawIntBits(f38) & Integer.MAX_VALUE) >= 2139095040) {
            f38 = 0.0f;
        }
        float f39 = f11 * right;
        float f41 = f38 * (f39 + f25 + f17);
        float f42 = right * f12;
        float f43 = f38 * (f28 + f42 + f18);
        float f44 = 1.0f / ((f37 + f31) + f19);
        float f45 = (Float.floatToRawIntBits(f44) & Integer.MAX_VALUE) < 2139095040 ? f44 : 0.0f;
        float f46 = (f39 + f33 + f17) * f45;
        float f47 = f45 * (f42 + f35 + f18);
        mutableRect.i(Math.min(f26, Math.min(f34, Math.min(f41, f46))));
        mutableRect.k(Math.min(f29, Math.min(f36, Math.min(f43, f47))));
        mutableRect.j(Math.max(f26, Math.max(f34, Math.max(f41, f46))));
        mutableRect.h(Math.max(f29, Math.max(f36, Math.max(f43, f47))));
    }

    public static final void i(float[] fArr) {
        if (fArr.length < 16) {
            return;
        }
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 1.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = 0.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 1.0f;
    }

    public static final void j(float[] fArr, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22) {
        double d11 = ((double) f16) * 0.017453292519943295d;
        float fSin = (float) Math.sin(d11);
        float fCos = (float) Math.cos(d11);
        float f23 = -fSin;
        float f24 = (f14 * fCos) - (f15 * fSin);
        float f25 = (f14 * fSin) + (f15 * fCos);
        double d12 = ((double) f17) * 0.017453292519943295d;
        float fSin2 = (float) Math.sin(d12);
        float fCos2 = (float) Math.cos(d12);
        float f26 = -fSin2;
        float f27 = fSin * fSin2;
        float f28 = fSin * fCos2;
        float f29 = fCos * fSin2;
        float f31 = fCos * fCos2;
        float f32 = (f13 * fCos2) + (f25 * fSin2);
        float f33 = ((-f13) * fSin2) + (f25 * fCos2);
        double d13 = ((double) f18) * 0.017453292519943295d;
        float fSin3 = (float) Math.sin(d13);
        float fCos3 = (float) Math.cos(d13);
        float f34 = -fSin3;
        float f35 = (f34 * fCos2) + (fCos3 * f27);
        float f36 = fCos * fCos3;
        float f37 = (f34 * f26) + (fCos3 * f28);
        float f38 = ((fCos2 * fCos3) + (f27 * fSin3)) * f19;
        float f39 = fSin3 * fCos * f19;
        float f41 = ((fCos3 * f26) + (fSin3 * f28)) * f19;
        float f42 = f35 * f21;
        float f43 = f36 * f21;
        float f44 = f37 * f21;
        float f45 = f29 * f22;
        float f46 = f23 * f22;
        float f47 = f31 * f22;
        if (fArr.length < 16) {
            return;
        }
        fArr[0] = f38;
        fArr[1] = f39;
        fArr[2] = f41;
        fArr[3] = 0.0f;
        fArr[4] = f42;
        fArr[5] = f43;
        fArr[6] = f44;
        fArr[7] = 0.0f;
        fArr[8] = f45;
        fArr[9] = f46;
        fArr[10] = f47;
        fArr[11] = 0.0f;
        float f48 = -f11;
        fArr[12] = ((f38 * f48) - (f42 * f12)) + f32 + f11;
        fArr[13] = ((f39 * f48) - (f43 * f12)) + f24 + f12;
        fArr[14] = ((f48 * f41) - (f12 * f44)) + f33;
        fArr[15] = 1.0f;
    }

    public static /* synthetic */ void k(float[] fArr, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = 0.0f;
        }
        if ((i11 & 2) != 0) {
            f12 = 0.0f;
        }
        if ((i11 & 4) != 0) {
            f13 = 0.0f;
        }
        if ((i11 & 8) != 0) {
            f14 = 0.0f;
        }
        if ((i11 & 16) != 0) {
            f15 = 0.0f;
        }
        if ((i11 & 32) != 0) {
            f16 = 0.0f;
        }
        if ((i11 & 64) != 0) {
            f17 = 0.0f;
        }
        if ((i11 & 128) != 0) {
            f18 = 0.0f;
        }
        if ((i11 & 256) != 0) {
            f19 = 1.0f;
        }
        if ((i11 & 512) != 0) {
            f21 = 1.0f;
        }
        if ((i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
            f22 = 1.0f;
        }
        j(fArr, f11, f12, f13, f14, f15, f16, f17, f18, f19, f21, f22);
    }

    public static final void l(float[] fArr, float f11) {
        if (fArr.length < 16) {
            return;
        }
        double d11 = ((double) f11) * 0.017453292519943295d;
        float fSin = (float) Math.sin(d11);
        float fCos = (float) Math.cos(d11);
        float f12 = fArr[1];
        float f13 = fArr[2];
        float f14 = fArr[5];
        float f15 = fArr[6];
        float f16 = fArr[9];
        float f17 = fArr[10];
        float f18 = fArr[13];
        float f19 = fArr[14];
        fArr[1] = (f12 * fCos) - (f13 * fSin);
        fArr[2] = (f12 * fSin) + (f13 * fCos);
        fArr[5] = (f14 * fCos) - (f15 * fSin);
        fArr[6] = (f14 * fSin) + (f15 * fCos);
        fArr[9] = (f16 * fCos) - (f17 * fSin);
        fArr[10] = (f16 * fSin) + (f17 * fCos);
        fArr[13] = (f18 * fCos) - (f19 * fSin);
        fArr[14] = (f18 * fSin) + (f19 * fCos);
    }

    public static final void m(float[] fArr, float f11) {
        if (fArr.length < 16) {
            return;
        }
        double d11 = ((double) f11) * 0.017453292519943295d;
        float fSin = (float) Math.sin(d11);
        float fCos = (float) Math.cos(d11);
        float f12 = fArr[0];
        float f13 = fArr[4];
        float f14 = (fCos * f12) + (fSin * f13);
        float f15 = -fSin;
        float f16 = fArr[1];
        float f17 = fArr[5];
        float f18 = (fCos * f16) + (fSin * f17);
        float f19 = fArr[2];
        float f21 = fArr[6];
        float f22 = (fCos * f19) + (fSin * f21);
        float f23 = fArr[3];
        float f24 = fArr[7];
        fArr[0] = f14;
        fArr[1] = f18;
        fArr[2] = f22;
        fArr[3] = (fCos * f23) + (fSin * f24);
        fArr[4] = (f12 * f15) + (f13 * fCos);
        fArr[5] = (f16 * f15) + (f17 * fCos);
        fArr[6] = (f19 * f15) + (f21 * fCos);
        fArr[7] = (f15 * f23) + (fCos * f24);
    }

    public static final void n(float[] fArr, float f11, float f12, float f13) {
        if (fArr.length < 16) {
            return;
        }
        fArr[0] = fArr[0] * f11;
        fArr[1] = fArr[1] * f11;
        fArr[2] = fArr[2] * f11;
        fArr[3] = fArr[3] * f11;
        fArr[4] = fArr[4] * f12;
        fArr[5] = fArr[5] * f12;
        fArr[6] = fArr[6] * f12;
        fArr[7] = fArr[7] * f12;
        fArr[8] = fArr[8] * f13;
        fArr[9] = fArr[9] * f13;
        fArr[10] = fArr[10] * f13;
        fArr[11] = fArr[11] * f13;
    }

    public static final void o(float[] fArr, float[] fArr2) {
        if (fArr.length >= 16 && fArr2.length >= 16) {
            float f11 = fArr[0];
            float f12 = fArr2[0];
            float f13 = fArr[1];
            float f14 = fArr2[4];
            float f15 = fArr[2];
            float f16 = fArr2[8];
            float f17 = fArr[3];
            float f18 = fArr2[12];
            float f19 = (f11 * f12) + (f13 * f14) + (f15 * f16) + (f17 * f18);
            float f21 = fArr2[1];
            float f22 = fArr2[5];
            float f23 = fArr2[9];
            float f24 = fArr2[13];
            float f25 = (f11 * f21) + (f13 * f22) + (f15 * f23) + (f17 * f24);
            float f26 = fArr2[2];
            float f27 = fArr2[6];
            float f28 = fArr2[10];
            float f29 = fArr2[14];
            float f31 = (f11 * f26) + (f13 * f27) + (f15 * f28) + (f17 * f29);
            float f32 = fArr2[3];
            float f33 = fArr2[7];
            float f34 = fArr2[11];
            float f35 = fArr2[15];
            float f36 = (f11 * f32) + (f13 * f33) + (f15 * f34) + (f17 * f35);
            float f37 = fArr[4];
            float f38 = fArr[5];
            float f39 = fArr[6];
            float f41 = fArr[7];
            float f42 = (f37 * f12) + (f38 * f14) + (f39 * f16) + (f41 * f18);
            float f43 = (f37 * f21) + (f38 * f22) + (f39 * f23) + (f41 * f24);
            float f44 = (f37 * f26) + (f38 * f27) + (f39 * f28) + (f41 * f29);
            float f45 = (f37 * f32) + (f38 * f33) + (f39 * f34) + (f41 * f35);
            float f46 = fArr[8];
            float f47 = fArr[9];
            float f48 = fArr[10];
            float f49 = fArr[11];
            float f51 = (f46 * f12) + (f47 * f14) + (f48 * f16) + (f49 * f18);
            float f52 = (f46 * f21) + (f47 * f22) + (f48 * f23) + (f49 * f24);
            float f53 = (f46 * f26) + (f47 * f27) + (f48 * f28) + (f49 * f29);
            float f54 = (f46 * f32) + (f47 * f33) + (f48 * f34) + (f49 * f35);
            float f55 = fArr[12];
            float f56 = fArr[13];
            float f57 = (f12 * f55) + (f14 * f56);
            float f58 = fArr[14];
            float f59 = f57 + (f16 * f58);
            float f61 = fArr[15];
            fArr[0] = f19;
            fArr[1] = f25;
            fArr[2] = f31;
            fArr[3] = f36;
            fArr[4] = f42;
            fArr[5] = f43;
            fArr[6] = f44;
            fArr[7] = f45;
            fArr[8] = f51;
            fArr[9] = f52;
            fArr[10] = f53;
            fArr[11] = f54;
            fArr[12] = f59 + (f18 * f61);
            fArr[13] = (f21 * f55) + (f22 * f56) + (f23 * f58) + (f24 * f61);
            fArr[14] = (f26 * f55) + (f27 * f56) + (f28 * f58) + (f29 * f61);
            fArr[15] = (f55 * f32) + (f56 * f33) + (f58 * f34) + (f61 * f35);
        }
    }

    public static String p(float[] fArr) {
        return x60.r.n("\n            |" + fArr[0] + ' ' + fArr[1] + ' ' + fArr[2] + ' ' + fArr[3] + "|\n            |" + fArr[4] + ' ' + fArr[5] + ' ' + fArr[6] + ' ' + fArr[7] + "|\n            |" + fArr[8] + ' ' + fArr[9] + ' ' + fArr[10] + ' ' + fArr[11] + "|\n            |" + fArr[12] + ' ' + fArr[13] + ' ' + fArr[14] + ' ' + fArr[15] + "|\n        ");
    }

    public static final void q(float[] fArr, float f11, float f12, float f13) {
        if (fArr.length < 16) {
            return;
        }
        float f14 = (fArr[0] * f11) + (fArr[4] * f12) + (fArr[8] * f13) + fArr[12];
        float f15 = (fArr[1] * f11) + (fArr[5] * f12) + (fArr[9] * f13) + fArr[13];
        float f16 = (fArr[2] * f11) + (fArr[6] * f12) + (fArr[10] * f13) + fArr[14];
        float f17 = (fArr[3] * f11) + (fArr[7] * f12) + (fArr[11] * f13) + fArr[15];
        fArr[12] = f14;
        fArr[13] = f15;
        fArr[14] = f16;
        fArr[15] = f17;
    }

    public static /* synthetic */ void r(float[] fArr, float f11, float f12, float f13, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = 0.0f;
        }
        if ((i11 & 2) != 0) {
            f12 = 0.0f;
        }
        if ((i11 & 4) != 0) {
            f13 = 0.0f;
        }
        q(fArr, f11, f12, f13);
    }

    public boolean equals(Object other) {
        return d(this.values, other);
    }

    public int hashCode() {
        return f(this.values);
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final /* synthetic */ float[] getValues() {
        return this.values;
    }

    public String toString() {
        return p(this.values);
    }

    public static float[] b(float[] fArr) {
        return fArr;
    }
}
