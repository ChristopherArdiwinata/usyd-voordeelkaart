package x10;

import android.util.Log;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: OS2WindowsMetricsTable.java */
/* JADX INFO: loaded from: classes5.dex */
public class t extends e0 {
    private long A;
    private String B;
    private int C;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private int I;
    private int J;
    private long K;
    private long L;
    private int M;
    private int N;
    private int O;
    private int P;
    private int Q;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f85266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private short f85267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f85268i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f85269j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private short f85270k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private short f85271l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private short f85272m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private short f85273n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private short f85274o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private short f85275p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private short f85276q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private short f85277r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private short f85278s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private short f85279t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private short f85280u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f85281v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte[] f85282w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f85283x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f85284y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f85285z;

    t(g0 g0Var) {
        super(g0Var);
        this.f85282w = new byte[10];
        this.B = "XXXX";
        this.K = 0L;
        this.L = 0L;
    }

    @Override // x10.e0
    void e(g0 g0Var, c0 c0Var) throws IOException {
        this.f85266g = c0Var.d0();
        this.f85267h = c0Var.A();
        this.f85268i = c0Var.d0();
        this.f85269j = c0Var.d0();
        this.f85270k = c0Var.A();
        this.f85271l = c0Var.A();
        this.f85272m = c0Var.A();
        this.f85273n = c0Var.A();
        this.f85274o = c0Var.A();
        this.f85275p = c0Var.A();
        this.f85276q = c0Var.A();
        this.f85277r = c0Var.A();
        this.f85278s = c0Var.A();
        this.f85279t = c0Var.A();
        this.f85280u = c0Var.A();
        this.f85281v = c0Var.A();
        this.f85282w = c0Var.g(10);
        this.f85283x = c0Var.b0();
        this.f85284y = c0Var.b0();
        this.f85285z = c0Var.b0();
        this.A = c0Var.b0();
        this.B = c0Var.E(4);
        this.C = c0Var.d0();
        this.D = c0Var.d0();
        this.E = c0Var.d0();
        try {
            this.F = c0Var.A();
            this.G = c0Var.A();
            this.H = c0Var.A();
            this.I = c0Var.d0();
            this.J = c0Var.d0();
            if (this.f85266g >= 1) {
                try {
                    this.K = c0Var.b0();
                    this.L = c0Var.b0();
                } catch (EOFException e11) {
                    this.f85266g = 0;
                    Log.w("PdfBox-Android", "Could not read all expected parts of version >= 1, setting version to 0", e11);
                    this.f85114e = true;
                    return;
                }
            }
            if (this.f85266g >= 2) {
                try {
                    this.M = c0Var.A();
                    this.N = c0Var.A();
                    this.O = c0Var.d0();
                    this.P = c0Var.d0();
                    this.Q = c0Var.d0();
                } catch (EOFException e12) {
                    this.f85266g = 1;
                    Log.w("PdfBox-Android", "Could not read all expected parts of version >= 2, setting version to 1", e12);
                    this.f85114e = true;
                    return;
                }
            }
            this.f85114e = true;
        } catch (EOFException unused) {
            Log.d("PdfBox-Android", "EOF, probably some legacy TrueType font");
            this.f85114e = true;
        }
    }

    public long j() {
        return this.K;
    }

    public long k() {
        return this.L;
    }

    public int l() {
        return this.f85281v;
    }

    public byte[] m() {
        return this.f85282w;
    }

    public int n() {
        return this.f85268i;
    }
}
