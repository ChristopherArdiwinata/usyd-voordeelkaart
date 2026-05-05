package x7;

import android.util.AndroidRuntimeException;
import x7.e;

/* JADX INFO: compiled from: SpringAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends e<i> {
    private j B;
    private float C;
    private boolean D;

    public i(g gVar) {
        super(gVar);
        this.B = null;
        this.C = Float.MAX_VALUE;
        this.D = false;
    }

    private void w() {
        j jVar = this.B;
        if (jVar == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double dB = jVar.b();
        if (dB > this.f86201g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (dB < this.f86202h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    @Override // x7.e
    public void q() {
        w();
        this.B.i(g());
        super.q();
    }

    @Override // x7.e
    boolean s(long j11) {
        if (this.D) {
            float f11 = this.C;
            if (f11 != Float.MAX_VALUE) {
                this.B.g(f11);
                this.C = Float.MAX_VALUE;
            }
            this.f86196b = this.B.b();
            this.f86195a = 0.0f;
            this.D = false;
            return true;
        }
        if (this.C != Float.MAX_VALUE) {
            long j12 = j11 / 2;
            e.p pVarJ = this.B.j(this.f86196b, this.f86195a, j12);
            this.B.g(this.C);
            this.C = Float.MAX_VALUE;
            e.p pVarJ2 = this.B.j(pVarJ.f86210a, pVarJ.f86211b, j12);
            this.f86196b = pVarJ2.f86210a;
            this.f86195a = pVarJ2.f86211b;
        } else {
            e.p pVarJ3 = this.B.j(this.f86196b, this.f86195a, j11);
            this.f86196b = pVarJ3.f86210a;
            this.f86195a = pVarJ3.f86211b;
        }
        float fMax = Math.max(this.f86196b, this.f86202h);
        this.f86196b = fMax;
        float fMin = Math.min(fMax, this.f86201g);
        this.f86196b = fMin;
        if (!v(fMin, this.f86195a)) {
            return false;
        }
        this.f86196b = this.B.b();
        this.f86195a = 0.0f;
        return true;
    }

    public void t(float f11) {
        if (h()) {
            this.C = f11;
            return;
        }
        if (this.B == null) {
            this.B = new j(f11);
        }
        this.B.g(f11);
        q();
    }

    public boolean u() {
        return this.B.f86215b > 0.0d;
    }

    boolean v(float f11, float f12) {
        return this.B.e(f11, f12);
    }

    public i x(j jVar) {
        this.B = jVar;
        return this;
    }

    public void y() {
        if (!u()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (!e().j()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        if (this.f86200f) {
            this.D = true;
        }
    }

    public <K> i(K k11, f<K> fVar) {
        super(k11, fVar);
        this.B = null;
        this.C = Float.MAX_VALUE;
        this.D = false;
    }

    @Override // x7.e
    void p(float f11) {
    }
}
