package i5;

import com.adyen.threeds2.R;
import h5.PointerInputChange;
import kotlin.Metadata;
import kotlin.collections.n;

/* JADX INFO: compiled from: VelocityTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0011\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a3\u0010\u0012\u001a\u00020\u0003*\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a9\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\b\b\u0002\u0010\u0019\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a/\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u001b\u0010\"\u001a\u00020\u0010*\u00020\u00142\u0006\u0010!\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\"\u0010#\"(\u0010+\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b!\u0010$\u0012\u0004\b)\u0010*\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(*\f\b\u0002\u0010,\"\u00020\u00142\u00020\u0014*\u0018\b\u0002\u0010-\"\b\u0012\u0004\u0012\u00020\u00140\n2\b\u0012\u0004\u0012\u00020\u00140\n¨\u0006."}, d2 = {"Li5/g;", "Lh5/z;", "event", "Ll30/j0;", "c", "(Li5/g;Lh5/z;)V", "Lu4/e;", "offset", "d", "(Li5/g;Lh5/z;J)V", "", "Li5/a;", "", "index", "", "time", "", "dataPoint", "i", "([Li5/a;IJF)V", "", "x", "y", "sampleCount", "degree", "coefficients", "h", "([F[FII[F)[F", "dataPoints", "", "isDataDifferential", "e", "([F[FIZ)F", "a", "f", "([F[F)F", "Z", "g", "()Z", "setVelocityTrackerAddPointsFix", "(Z)V", "getVelocityTrackerAddPointsFix$annotations", "()V", "VelocityTrackerAddPointsFix", "Vector", "Matrix", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f36575a = true;

    public static final void c(g gVar, PointerInputChange pointerInputChange) {
        d(gVar, pointerInputChange, u4.e.INSTANCE.c());
    }

    public static final void d(g gVar, PointerInputChange pointerInputChange, long j11) {
        gVar.getPlatformVelocityTracker().b(pointerInputChange, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float e(float[] fArr, float[] fArr2, int i11, boolean z11) {
        int i12 = i11 - 1;
        float f11 = fArr2[i12];
        float fSignum = 0.0f;
        int i13 = i12;
        while (i13 > 0) {
            int i14 = i13 - 1;
            float f12 = fArr2[i14];
            if (f11 != f12) {
                float f13 = (z11 ? -fArr[i14] : fArr[i13] - fArr[i14]) / (f11 - f12);
                fSignum += (f13 - (Math.signum(fSignum) * ((float) Math.sqrt(2 * Math.abs(fSignum))))) * Math.abs(f13);
                if (i13 == i12) {
                    fSignum *= 0.5f;
                }
            }
            i13--;
            f11 = f12;
        }
        return Math.signum(fSignum) * ((float) Math.sqrt(2 * Math.abs(fSignum)));
    }

    private static final float f(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f11 = 0.0f;
        for (int i11 = 0; i11 < length; i11++) {
            f11 += fArr[i11] * fArr2[i11];
        }
        return f11;
    }

    public static final boolean g() {
        return f36575a;
    }

    public static final float[] h(float[] fArr, float[] fArr2, int i11, int i12, float[] fArr3) {
        int i13 = i12;
        if (i13 < 1) {
            k5.a.a("The degree must be at positive integer");
        }
        if (i11 == 0) {
            k5.a.a("At least one point must be provided");
        }
        if (i13 >= i11) {
            i13 = i11 - 1;
        }
        int i14 = i13 + 1;
        float[][] fArr4 = new float[i14][];
        for (int i15 = 0; i15 < i14; i15++) {
            fArr4[i15] = new float[i11];
        }
        for (int i16 = 0; i16 < i11; i16++) {
            fArr4[0][i16] = 1.0f;
            for (int i17 = 1; i17 < i14; i17++) {
                fArr4[i17][i16] = fArr4[i17 - 1][i16] * fArr[i16];
            }
        }
        float[][] fArr5 = new float[i14][];
        for (int i18 = 0; i18 < i14; i18++) {
            fArr5[i18] = new float[i11];
        }
        float[][] fArr6 = new float[i14][];
        for (int i19 = 0; i19 < i14; i19++) {
            fArr6[i19] = new float[i14];
        }
        int i21 = 0;
        while (i21 < i14) {
            float[] fArr7 = fArr5[i21];
            n.k(fArr4[i21], fArr7, 0, 0, i11);
            for (int i22 = 0; i22 < i21; i22++) {
                float[] fArr8 = fArr5[i22];
                float f11 = f(fArr7, fArr8);
                for (int i23 = 0; i23 < i11; i23++) {
                    fArr7[i23] = fArr7[i23] - (fArr8[i23] * f11);
                }
            }
            float fSqrt = (float) Math.sqrt(f(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f12 = 1.0f / fSqrt;
            for (int i24 = 0; i24 < i11; i24++) {
                fArr7[i24] = fArr7[i24] * f12;
            }
            float[] fArr9 = fArr6[i21];
            int i25 = 0;
            while (i25 < i14) {
                fArr9[i25] = i25 < i21 ? 0.0f : f(fArr7, fArr4[i25]);
                i25++;
            }
            i21++;
        }
        for (int i26 = i13; -1 < i26; i26--) {
            float f13 = f(fArr5[i26], fArr2);
            float[] fArr10 = fArr6[i26];
            int i27 = i26 + 1;
            if (i27 <= i13) {
                int i28 = i13;
                while (true) {
                    f13 -= fArr10[i28] * fArr3[i28];
                    if (i28 != i27) {
                        i28--;
                    }
                }
            }
            fArr3[i26] = f13 / fArr10[i26];
        }
        return fArr3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(DataPointAtTime[] dataPointAtTimeArr, int i11, long j11, float f11) {
        DataPointAtTime dataPointAtTime = dataPointAtTimeArr[i11];
        if (dataPointAtTime == null) {
            dataPointAtTimeArr[i11] = new DataPointAtTime(j11, f11);
        } else {
            dataPointAtTime.d(j11);
            dataPointAtTime.c(f11);
        }
    }
}
