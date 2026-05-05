package la;

import java.util.Arrays;

/* JADX INFO: compiled from: VelocityTracker1D.java */
/* JADX INFO: loaded from: classes3.dex */
class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f47031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f47032b = new float[20];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f47033c = 0;

    a0() {
        long[] jArr = new long[20];
        this.f47031a = jArr;
        Arrays.fill(jArr, Long.MIN_VALUE);
    }

    private float c(float f11) {
        return (float) (((double) Math.signum(f11)) * Math.sqrt(Math.abs(f11) * 2.0f));
    }

    public void a(long j11, float f11) {
        int i11 = (this.f47033c + 1) % 20;
        this.f47033c = i11;
        this.f47031a[i11] = j11;
        this.f47032b[i11] = f11;
    }

    float b() {
        float fC;
        int i11 = this.f47033c;
        if (i11 == 0 && this.f47031a[i11] == Long.MIN_VALUE) {
            return 0.0f;
        }
        long j11 = this.f47031a[i11];
        int i12 = 0;
        long j12 = j11;
        while (true) {
            long j13 = this.f47031a[i11];
            if (j13 == Long.MIN_VALUE) {
                break;
            }
            float f11 = j11 - j13;
            float fAbs = Math.abs(j13 - j12);
            if (f11 > 100.0f || fAbs > 40.0f) {
                break;
            }
            if (i11 == 0) {
                i11 = 20;
            }
            i11--;
            i12++;
            if (i12 >= 20) {
                break;
            }
            j12 = j13;
        }
        if (i12 < 2) {
            return 0.0f;
        }
        if (i12 == 2) {
            int i13 = this.f47033c;
            int i14 = i13 == 0 ? 19 : i13 - 1;
            long[] jArr = this.f47031a;
            float f12 = jArr[i13] - jArr[i14];
            if (f12 == 0.0f) {
                return 0.0f;
            }
            float[] fArr = this.f47032b;
            fC = (fArr[i13] - fArr[i14]) / f12;
        } else {
            int i15 = this.f47033c;
            int i16 = ((i15 - i12) + 21) % 20;
            int i17 = (i15 + 21) % 20;
            long j14 = this.f47031a[i16];
            float f13 = this.f47032b[i16];
            int i18 = i16 + 1;
            float fC2 = 0.0f;
            for (int i19 = i18 % 20; i19 != i17; i19 = (i19 + 1) % 20) {
                long j15 = this.f47031a[i19];
                float f14 = j15 - j14;
                if (f14 != 0.0f) {
                    float f15 = this.f47032b[i19];
                    float f16 = (f15 - f13) / f14;
                    fC2 += (f16 - c(fC2)) * Math.abs(f16);
                    if (i19 == i18) {
                        fC2 *= 0.5f;
                    }
                    f13 = f15;
                    j14 = j15;
                }
            }
            fC = c(fC2);
        }
        return fC * 1000.0f;
    }
}
