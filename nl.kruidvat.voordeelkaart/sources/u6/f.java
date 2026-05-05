package u6;

import java.util.HashMap;
import t6.g;

/* JADX INFO: compiled from: FlowReference.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends t6.e {
    protected int A0;
    protected int B0;
    protected int C0;
    protected int D0;
    protected int E0;
    protected int F0;
    protected int G0;
    protected int H0;
    protected int I0;
    protected int J0;
    protected int K0;
    protected float L0;
    protected float M0;
    protected float N0;
    protected float O0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    protected w6.g f75272q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    protected HashMap<String, Float> f75273r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    protected HashMap<String, Float> f75274s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    protected HashMap<String, Float> f75275t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    protected int f75276u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    protected int f75277v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    protected int f75278w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    protected int f75279x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    protected int f75280y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    protected int f75281z0;

    public f(t6.g gVar, g.d dVar) {
        super(gVar, dVar);
        this.f75276u0 = 0;
        this.f75277v0 = -1;
        this.f75278w0 = -1;
        this.f75279x0 = -1;
        this.f75280y0 = -1;
        this.f75281z0 = -1;
        this.A0 = -1;
        this.B0 = 2;
        this.C0 = 2;
        this.D0 = 0;
        this.E0 = 0;
        this.F0 = 0;
        this.G0 = 0;
        this.H0 = 0;
        this.I0 = 0;
        this.J0 = -1;
        this.K0 = 0;
        this.L0 = 0.5f;
        this.M0 = 0.5f;
        this.N0 = 0.5f;
        this.O0 = 0.5f;
        if (dVar == g.d.VERTICAL_FLOW) {
            this.K0 = 1;
        }
    }

    public void A0(int i11) {
        this.f75278w0 = i11;
    }

    public void B0(int i11) {
        this.C0 = i11;
    }

    public void C0(int i11) {
        this.E0 = i11;
    }

    public void D0(int i11) {
        this.f75280y0 = i11;
    }

    public void E0(float f11) {
        this.O0 = f11;
    }

    public void F0(int i11) {
        this.A0 = i11;
    }

    public void G0(float f11) {
        this.M0 = f11;
    }

    public void H0(int i11) {
        this.f75279x0 = i11;
    }

    public void I0(int i11) {
        this.J0 = i11;
    }

    public void J0(int i11) {
        this.K0 = i11;
    }

    public void K0(int i11) {
        this.I0 = i11;
    }

    public void L0(int i11) {
        this.F0 = i11;
    }

    public void M0(int i11) {
        this.G0 = i11;
    }

    public void N0(int i11) {
        this.H0 = i11;
    }

    public void O0(int i11) {
        this.B0 = i11;
    }

    public void P0(int i11) {
        this.D0 = i11;
    }

    public void Q0(int i11) {
        this.f75277v0 = i11;
    }

    public void R0(int i11) {
        this.f75276u0 = i11;
    }

    @Override // t6.e, t6.a, t6.f
    public void apply() {
        u0();
        c(this.f75272q0);
        this.f75272q0.K2(this.K0);
        this.f75272q0.P2(this.f75276u0);
        int i11 = this.J0;
        if (i11 != -1) {
            this.f75272q0.J2(i11);
        }
        int i12 = this.F0;
        if (i12 != 0) {
            this.f75272q0.S1(i12);
        }
        int i13 = this.H0;
        if (i13 != 0) {
            this.f75272q0.V1(i13);
        }
        int i14 = this.G0;
        if (i14 != 0) {
            this.f75272q0.T1(i14);
        }
        int i15 = this.I0;
        if (i15 != 0) {
            this.f75272q0.Q1(i15);
        }
        int i16 = this.E0;
        if (i16 != 0) {
            this.f75272q0.D2(i16);
        }
        int i17 = this.D0;
        if (i17 != 0) {
            this.f75272q0.N2(i17);
        }
        float f11 = this.f71199i;
        if (f11 != 0.5f) {
            this.f75272q0.C2(f11);
        }
        float f12 = this.N0;
        if (f12 != 0.5f) {
            this.f75272q0.x2(f12);
        }
        float f13 = this.O0;
        if (f13 != 0.5f) {
            this.f75272q0.F2(f13);
        }
        float f14 = this.f71201j;
        if (f14 != 0.5f) {
            this.f75272q0.M2(f14);
        }
        float f15 = this.L0;
        if (f15 != 0.5f) {
            this.f75272q0.z2(f15);
        }
        float f16 = this.M0;
        if (f16 != 0.5f) {
            this.f75272q0.H2(f16);
        }
        int i18 = this.C0;
        if (i18 != 2) {
            this.f75272q0.B2(i18);
        }
        int i19 = this.B0;
        if (i19 != 2) {
            this.f75272q0.L2(i19);
        }
        int i21 = this.f75277v0;
        if (i21 != -1) {
            this.f75272q0.O2(i21);
        }
        int i22 = this.f75278w0;
        if (i22 != -1) {
            this.f75272q0.A2(i22);
        }
        int i23 = this.f75279x0;
        if (i23 != -1) {
            this.f75272q0.I2(i23);
        }
        int i24 = this.f75280y0;
        if (i24 != -1) {
            this.f75272q0.E2(i24);
        }
        int i25 = this.f75281z0;
        if (i25 != -1) {
            this.f75272q0.y2(i25);
        }
        int i26 = this.A0;
        if (i26 != -1) {
            this.f75272q0.G2(i26);
        }
        t0();
    }

    @Override // t6.e
    public w6.j u0() {
        if (this.f75272q0 == null) {
            this.f75272q0 = new w6.g();
        }
        return this.f75272q0;
    }

    public void w0(String str, float f11, float f12, float f13) {
        super.s0(str);
        if (!Float.isNaN(f11)) {
            if (this.f75273r0 == null) {
                this.f75273r0 = new HashMap<>();
            }
            this.f75273r0.put(str, Float.valueOf(f11));
        }
        if (!Float.isNaN(f12)) {
            if (this.f75274s0 == null) {
                this.f75274s0 = new HashMap<>();
            }
            this.f75274s0.put(str, Float.valueOf(f12));
        }
        if (Float.isNaN(f13)) {
            return;
        }
        if (this.f75275t0 == null) {
            this.f75275t0 = new HashMap<>();
        }
        this.f75275t0.put(str, Float.valueOf(f13));
    }

    public void x0(float f11) {
        this.N0 = f11;
    }

    public void y0(int i11) {
        this.f75281z0 = i11;
    }

    public void z0(float f11) {
        this.L0 = f11;
    }
}
