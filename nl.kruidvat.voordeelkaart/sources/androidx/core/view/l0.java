package androidx.core.view;

import android.view.MotionEvent;

/* JADX INFO: compiled from: VelocityTrackerFallback.java */
/* JADX INFO: loaded from: classes.dex */
class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f6650a = new float[20];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f6651b = new long[20];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f6652c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6653d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6654e = 0;

    l0() {
    }

    private void b() {
        this.f6653d = 0;
        this.f6652c = 0.0f;
    }

    private float e() {
        long[] jArr;
        long j11;
        int i11 = this.f6653d;
        if (i11 < 2) {
            return 0.0f;
        }
        int i12 = this.f6654e;
        int i13 = ((i12 + 20) - (i11 - 1)) % 20;
        long j12 = this.f6651b[i12];
        while (true) {
            jArr = this.f6651b;
            j11 = jArr[i13];
            if (j12 - j11 <= 100) {
                break;
            }
            this.f6653d--;
            i13 = (i13 + 1) % 20;
        }
        int i14 = this.f6653d;
        if (i14 < 2) {
            return 0.0f;
        }
        if (i14 == 2) {
            int i15 = (i13 + 1) % 20;
            if (j11 == jArr[i15]) {
                return 0.0f;
            }
            return this.f6650a[i15] / (r2 - j11);
        }
        float fAbs = 0.0f;
        int i16 = 0;
        for (int i17 = 0; i17 < this.f6653d - 1; i17++) {
            int i18 = i17 + i13;
            long[] jArr2 = this.f6651b;
            long j13 = jArr2[i18 % 20];
            int i19 = (i18 + 1) % 20;
            if (jArr2[i19] != j13) {
                i16++;
                float f11 = f(fAbs);
                float f12 = this.f6650a[i19] / (this.f6651b[i19] - j13);
                fAbs += (f12 - f11) * Math.abs(f12);
                if (i16 == 1) {
                    fAbs *= 0.5f;
                }
            }
        }
        return f(fAbs);
    }

    private static float f(float f11) {
        return (f11 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f11) * 2.0f));
    }

    void a(MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime();
        if (this.f6653d != 0 && eventTime - this.f6651b[this.f6654e] > 40) {
            b();
        }
        int i11 = (this.f6654e + 1) % 20;
        this.f6654e = i11;
        int i12 = this.f6653d;
        if (i12 != 20) {
            this.f6653d = i12 + 1;
        }
        this.f6650a[i11] = motionEvent.getAxisValue(26);
        this.f6651b[this.f6654e] = eventTime;
    }

    void c(int i11, float f11) {
        float fE = e() * i11;
        this.f6652c = fE;
        if (fE < (-Math.abs(f11))) {
            this.f6652c = -Math.abs(f11);
        } else if (this.f6652c > Math.abs(f11)) {
            this.f6652c = Math.abs(f11);
        }
    }

    float d(int i11) {
        if (i11 != 26) {
            return 0.0f;
        }
        return this.f6652c;
    }
}
