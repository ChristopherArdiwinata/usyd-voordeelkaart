package i2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: SpringSimulation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0005R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R*\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\r\u0010\u0010\"\u0004\b\u0017\u0010\u0005R$\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0019\u0010\u0005¨\u0006\u001b"}, d2 = {"Li2/l1;", "", "", "finalPosition", "<init>", "(F)V", "lastDisplacement", "lastVelocity", "", "timeElapsed", "Li2/z0;", "f", "(FFJ)J", "a", "F", "getFinalPosition", "()F", "d", "", "b", m20.a.f49006c, "naturalFreq", "value", "c", "dampingRatio", "e", "stiffness", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private float finalPosition;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private double naturalFreq = Math.sqrt(50.0d);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float dampingRatio = 1.0f;

    public l1(float f11) {
        this.finalPosition = f11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getDampingRatio() {
        return this.dampingRatio;
    }

    public final float b() {
        double d11 = this.naturalFreq;
        return (float) (d11 * d11);
    }

    public final void c(float f11) {
        if (f11 < 0.0f) {
            d1.a("Damping ratio must be non-negative");
        }
        this.dampingRatio = f11;
    }

    public final void d(float f11) {
        this.finalPosition = f11;
    }

    public final void e(float f11) {
        if (b() <= 0.0f) {
            d1.a("Spring stiffness constant must be positive.");
        }
        this.naturalFreq = Math.sqrt(f11);
    }

    public final long f(float lastDisplacement, float lastVelocity, long timeElapsed) {
        double dExp;
        double dExp2;
        float f11 = lastDisplacement - this.finalPosition;
        double d11 = timeElapsed / 1000.0d;
        float f12 = this.dampingRatio;
        double d12 = ((double) f12) * ((double) f12);
        double d13 = this.naturalFreq;
        double d14 = ((double) (-f12)) * d13;
        if (f12 > 1.0f) {
            double dSqrt = d13 * Math.sqrt(d12 - ((double) 1));
            double d15 = d14 + dSqrt;
            double d16 = d14 - dSqrt;
            double d17 = f11;
            double d18 = ((d16 * d17) - ((double) lastVelocity)) / (d16 - d15);
            double d19 = d17 - d18;
            double d21 = d16 * d11;
            double d22 = d11 * d15;
            dExp2 = (Math.exp(d21) * d19) + (Math.exp(d22) * d18);
            dExp = (d19 * d16 * Math.exp(d21)) + (d18 * d15 * Math.exp(d22));
        } else if (f12 == 1.0f) {
            double d23 = f11;
            double d24 = ((double) lastVelocity) + (d13 * d23);
            double d25 = (-d13) * d11;
            double d26 = d23 + (d11 * d24);
            dExp2 = d26 * Math.exp(d25);
            dExp = (d26 * Math.exp(d25) * (-this.naturalFreq)) + (d24 * Math.exp(d25));
        } else {
            double d27 = 1;
            double dSqrt2 = d13 * Math.sqrt(d27 - d12);
            double d28 = f11;
            double d29 = (d27 / dSqrt2) * (((-d14) * d28) + ((double) lastVelocity));
            double d31 = dSqrt2 * d11;
            double d32 = d11 * d14;
            double dExp3 = Math.exp(d32) * ((Math.cos(d31) * d28) + (Math.sin(d31) * d29));
            dExp = (d14 * dExp3) + (Math.exp(d32) * (((-dSqrt2) * d28 * Math.sin(d31)) + (dSqrt2 * d29 * Math.cos(d31))));
            dExp2 = dExp3;
        }
        return z0.a((((long) Float.floatToRawIntBits((float) dExp)) & 4294967295L) | (Float.floatToRawIntBits((float) (dExp2 + ((double) this.finalPosition))) << 32));
    }
}
