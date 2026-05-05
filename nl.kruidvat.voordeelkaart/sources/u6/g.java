package u6;

import androidx.annotation.NonNull;
import t6.g;

/* JADX INFO: compiled from: GridReference.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends t6.e {
    private String A0;
    private String B0;
    private String C0;
    private String D0;
    private int E0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private v6.b f75282q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private int f75283r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f75284s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private int f75285t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f75286u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private int f75287v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int f75288w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f75289x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private float f75290y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private float f75291z0;

    public g(@NonNull t6.g gVar, @NonNull g.d dVar) {
        super(gVar, dVar);
        this.f75283r0 = 0;
        this.f75284s0 = 0;
        this.f75285t0 = 0;
        this.f75286u0 = 0;
        if (dVar == g.d.ROW) {
            this.f75288w0 = 1;
        } else if (dVar == g.d.COLUMN) {
            this.f75289x0 = 1;
        }
    }

    public void A0(float f11) {
        this.f75290y0 = f11;
    }

    public void B0(int i11) {
        this.f75287v0 = i11;
    }

    public void C0(int i11) {
        this.f75286u0 = i11;
    }

    public void D0(int i11) {
        this.f75284s0 = i11;
    }

    public void E0(int i11) {
        this.f75283r0 = i11;
    }

    public void F0(int i11) {
        this.f75285t0 = i11;
    }

    public void G0(@NonNull String str) {
        this.A0 = str;
    }

    public void H0(int i11) {
        if (super.v0() == g.d.COLUMN) {
            return;
        }
        this.f75288w0 = i11;
    }

    public void I0(@NonNull String str) {
        this.D0 = str;
    }

    public void J0(@NonNull String str) {
        this.C0 = str;
    }

    public void K0(float f11) {
        this.f75291z0 = f11;
    }

    @Override // t6.e, t6.a, t6.f
    public void apply() {
        u0();
        this.f75282q0.x2(this.f75287v0);
        int i11 = this.f75288w0;
        if (i11 != 0) {
            this.f75282q0.z2(i11);
        }
        int i12 = this.f75289x0;
        if (i12 != 0) {
            this.f75282q0.u2(i12);
        }
        float f11 = this.f75290y0;
        if (f11 != 0.0f) {
            this.f75282q0.w2(f11);
        }
        float f12 = this.f75291z0;
        if (f12 != 0.0f) {
            this.f75282q0.C2(f12);
        }
        String str = this.A0;
        if (str != null && !str.isEmpty()) {
            this.f75282q0.y2(this.A0);
        }
        String str2 = this.B0;
        if (str2 != null && !str2.isEmpty()) {
            this.f75282q0.t2(this.B0);
        }
        String str3 = this.C0;
        if (str3 != null && !str3.isEmpty()) {
            this.f75282q0.B2(this.C0);
        }
        String str4 = this.D0;
        if (str4 != null && !str4.isEmpty()) {
            this.f75282q0.A2(this.D0);
        }
        this.f75282q0.v2(this.E0);
        this.f75282q0.U1(this.f75283r0);
        this.f75282q0.R1(this.f75284s0);
        this.f75282q0.V1(this.f75285t0);
        this.f75282q0.Q1(this.f75286u0);
        t0();
    }

    @Override // t6.e
    @NonNull
    public w6.j u0() {
        if (this.f75282q0 == null) {
            this.f75282q0 = new v6.b();
        }
        return this.f75282q0;
    }

    public void w0(@NonNull String str) {
        this.B0 = str;
    }

    public void x0(int i11) {
        if (super.v0() == g.d.ROW) {
            return;
        }
        this.f75289x0 = i11;
    }

    public void y0(int i11) {
        this.E0 = i11;
    }

    public void z0(@NonNull String str) {
        if (str.isEmpty()) {
            return;
        }
        String[] strArrSplit = str.split("\\|");
        this.E0 = 0;
        for (String str2 : strArrSplit) {
            String lowerCase = str2.toLowerCase();
            lowerCase.getClass();
            if (lowerCase.equals("subgridbycolrow")) {
                this.E0 |= 1;
            } else if (lowerCase.equals("spansrespectwidgetorder")) {
                this.E0 |= 2;
            }
        }
    }
}
