package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class v5 {
    private Long A;
    private long B;
    private String C;
    private int D;
    private int E;
    private long F;
    private String G;
    private byte[] H;
    private int I;
    private long J;
    private long K;
    private long L;
    private long M;
    private long N;
    private long O;
    private String P;
    private boolean Q;
    private long R;
    private long S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w6 f16736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f16737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f16739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f16740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f16741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f16742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f16743h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f16744i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f16745j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f16746k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f16747l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f16748m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f16749n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f16750o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f16751p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Boolean f16752q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f16753r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private List f16754s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f16755t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f16756u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f16757v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f16758w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f16759x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f16760y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Long f16761z;

    v5(w6 w6Var, String str) {
        kq.q.l(w6Var);
        kq.q.f(str);
        this.f16736a = w6Var;
        this.f16737b = str;
        w6Var.b().h();
    }

    public final boolean A() {
        this.f16736a.b().h();
        return this.Q;
    }

    public final void A0(long j11) {
        this.f16736a.b().h();
        this.Q |= this.f16743h != j11;
        this.f16743h = j11;
    }

    public final int B() {
        this.f16736a.b().h();
        return this.D;
    }

    public final long B0() {
        this.f16736a.b().h();
        return this.f16744i;
    }

    public final void C(int i11) {
        this.f16736a.b().h();
        this.Q |= this.D != i11;
        this.D = i11;
    }

    public final void C0(long j11) {
        this.f16736a.b().h();
        this.Q |= this.f16744i != j11;
        this.f16744i = j11;
    }

    public final int D() {
        this.f16736a.b().h();
        return this.E;
    }

    public final String D0() {
        this.f16736a.b().h();
        return this.f16745j;
    }

    public final void E(int i11) {
        this.f16736a.b().h();
        this.Q |= this.E != i11;
        this.E = i11;
    }

    public final void E0(String str) {
        this.f16736a.b().h();
        this.Q |= !Objects.equals(this.f16745j, str);
        this.f16745j = str;
    }

    public final void F(long j11) {
        this.f16736a.b().h();
        this.Q |= this.F != j11;
        this.F = j11;
    }

    public final long F0() {
        this.f16736a.b().h();
        return this.f16746k;
    }

    public final long G() {
        this.f16736a.b().h();
        return this.F;
    }

    public final void G0(long j11) {
        this.f16736a.b().h();
        this.Q |= this.f16746k != j11;
        this.f16746k = j11;
    }

    public final void H(String str) {
        this.f16736a.b().h();
        this.Q |= this.G != str;
        this.G = str;
    }

    public final String H0() {
        this.f16736a.b().h();
        return this.f16747l;
    }

    public final String I() {
        this.f16736a.b().h();
        return this.G;
    }

    public final void I0(String str) {
        this.f16736a.b().h();
        this.Q |= !Objects.equals(this.f16747l, str);
        this.f16747l = str;
    }

    public final void J(byte[] bArr) {
        this.f16736a.b().h();
        this.Q |= this.H != bArr;
        this.H = bArr;
    }

    public final long J0() {
        this.f16736a.b().h();
        return this.f16748m;
    }

    public final byte[] K() {
        this.f16736a.b().h();
        return this.H;
    }

    public final void K0(long j11) {
        this.f16736a.b().h();
        this.Q |= this.f16748m != j11;
        this.f16748m = j11;
    }

    public final void L(int i11) {
        this.f16736a.b().h();
        this.Q |= this.I != i11;
        this.I = i11;
    }

    public final long L0() {
        this.f16736a.b().h();
        return this.f16749n;
    }

    public final int M() {
        this.f16736a.b().h();
        return this.I;
    }

    public final String N() {
        this.f16736a.b().h();
        String str = this.P;
        O(null);
        return str;
    }

    public final void O(String str) {
        this.f16736a.b().h();
        this.Q |= !Objects.equals(this.P, str);
        this.P = str;
    }

    public final boolean P() {
        this.f16736a.b().h();
        return this.f16751p;
    }

    public final void Q(boolean z11) {
        this.f16736a.b().h();
        this.Q |= this.f16751p != z11;
        this.f16751p = z11;
    }

    public final Boolean R() {
        this.f16736a.b().h();
        return this.f16752q;
    }

    public final void S(Boolean bool) {
        this.f16736a.b().h();
        this.Q |= !Objects.equals(this.f16752q, bool);
        this.f16752q = bool;
    }

    public final List T() {
        this.f16736a.b().h();
        return this.f16754s;
    }

    public final void U(List list) {
        this.f16736a.b().h();
        if (Objects.equals(this.f16754s, list)) {
            return;
        }
        this.Q = true;
        this.f16754s = list != null ? new ArrayList(list) : null;
    }

    public final boolean V() {
        this.f16736a.b().h();
        return this.f16756u;
    }

    public final void W(boolean z11) {
        this.f16736a.b().h();
        this.Q |= this.f16756u != z11;
        this.f16756u = z11;
    }

    public final long X() {
        this.f16736a.b().h();
        return this.f16757v;
    }

    public final void Y(long j11) {
        this.f16736a.b().h();
        this.Q |= this.f16757v != j11;
        this.f16757v = j11;
    }

    public final long Z() {
        this.f16736a.b().h();
        return this.f16758w;
    }

    public final void a(long j11) {
        this.f16736a.b().h();
        this.Q |= this.f16749n != j11;
        this.f16749n = j11;
    }

    public final void a0(long j11) {
        this.f16736a.b().h();
        this.Q |= this.f16758w != j11;
        this.f16758w = j11;
    }

    public final long b() {
        this.f16736a.b().h();
        return this.f16753r;
    }

    public final int b0() {
        this.f16736a.b().h();
        return this.f16759x;
    }

    public final void c(long j11) {
        this.f16736a.b().h();
        this.Q |= this.f16753r != j11;
        this.f16753r = j11;
    }

    public final void c0(int i11) {
        this.f16736a.b().h();
        this.Q |= this.f16759x != i11;
        this.f16759x = i11;
    }

    public final boolean d() {
        this.f16736a.b().h();
        return this.f16750o;
    }

    public final boolean d0() {
        this.f16736a.b().h();
        return this.f16760y;
    }

    public final void e(boolean z11) {
        this.f16736a.b().h();
        this.Q |= this.f16750o != z11;
        this.f16750o = z11;
    }

    public final void e0(boolean z11) {
        this.f16736a.b().h();
        this.Q |= this.f16760y != z11;
        this.f16760y = z11;
    }

    public final void f(long j11) {
        kq.q.a(j11 >= 0);
        this.f16736a.b().h();
        this.Q |= this.f16742g != j11;
        this.f16742g = j11;
    }

    public final Long f0() {
        this.f16736a.b().h();
        return this.f16761z;
    }

    public final long g() {
        this.f16736a.b().h();
        return this.f16742g;
    }

    public final void g0(Long l11) {
        this.f16736a.b().h();
        this.Q |= !Objects.equals(this.f16761z, l11);
        this.f16761z = l11;
    }

    public final long h() {
        this.f16736a.b().h();
        return this.R;
    }

    public final Long h0() {
        this.f16736a.b().h();
        return this.A;
    }

    public final void i(long j11) {
        this.f16736a.b().h();
        this.Q |= this.R != j11;
        this.R = j11;
    }

    public final void i0(Long l11) {
        this.f16736a.b().h();
        this.Q |= !Objects.equals(this.A, l11);
        this.A = l11;
    }

    public final long j() {
        this.f16736a.b().h();
        return this.S;
    }

    public final long j0() {
        this.f16736a.b().h();
        return this.B;
    }

    public final void k(long j11) {
        this.f16736a.b().h();
        this.Q |= this.S != j11;
        this.S = j11;
    }

    public final void k0(long j11) {
        this.f16736a.b().h();
        this.Q |= this.B != j11;
        this.B = j11;
    }

    public final void l() {
        w6 w6Var = this.f16736a;
        w6Var.b().h();
        long j11 = this.f16742g + 1;
        if (j11 > 2147483647L) {
            w6Var.a().r().b("Bundle index overflow. appId", p5.x(this.f16737b));
            j11 = 0;
        }
        this.Q = true;
        this.f16742g = j11;
    }

    public final String l0() {
        this.f16736a.b().h();
        return this.C;
    }

    public final void m(long j11) {
        w6 w6Var = this.f16736a;
        w6Var.b().h();
        long j12 = this.f16742g + j11;
        if (j12 > 2147483647L) {
            w6Var.a().r().b("Bundle index overflow. appId", p5.x(this.f16737b));
            j12 = (-1) + j11;
        }
        long j13 = this.F + 1;
        if (j13 > 2147483647L) {
            w6Var.a().r().b("Delivery index overflow. appId", p5.x(this.f16737b));
            j13 = 0;
        }
        this.Q = true;
        this.f16742g = j12;
        this.F = j13;
    }

    public final void m0(String str) {
        this.f16736a.b().h();
        this.Q |= this.C != str;
        this.C = str;
    }

    public final long n() {
        this.f16736a.b().h();
        return this.J;
    }

    public final void n0() {
        this.f16736a.b().h();
        this.Q = false;
    }

    public final void o(long j11) {
        this.f16736a.b().h();
        this.Q |= this.J != j11;
        this.J = j11;
    }

    public final String o0() {
        this.f16736a.b().h();
        return this.f16737b;
    }

    public final long p() {
        this.f16736a.b().h();
        return this.K;
    }

    public final String p0() {
        this.f16736a.b().h();
        return this.f16738c;
    }

    public final void q(long j11) {
        this.f16736a.b().h();
        this.Q |= this.K != j11;
        this.K = j11;
    }

    public final void q0(String str) {
        this.f16736a.b().h();
        this.Q |= !Objects.equals(this.f16738c, str);
        this.f16738c = str;
    }

    public final long r() {
        this.f16736a.b().h();
        return this.L;
    }

    public final String r0() {
        this.f16736a.b().h();
        return this.f16739d;
    }

    public final void s(long j11) {
        this.f16736a.b().h();
        this.Q |= this.L != j11;
        this.L = j11;
    }

    public final void s0(String str) {
        this.f16736a.b().h();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.Q |= true ^ Objects.equals(this.f16739d, str);
        this.f16739d = str;
    }

    public final long t() {
        this.f16736a.b().h();
        return this.M;
    }

    public final String t0() {
        this.f16736a.b().h();
        return this.f16755t;
    }

    public final void u(long j11) {
        this.f16736a.b().h();
        this.Q |= this.M != j11;
        this.M = j11;
    }

    public final void u0(String str) {
        this.f16736a.b().h();
        this.Q |= !Objects.equals(this.f16755t, str);
        this.f16755t = str;
    }

    public final long v() {
        this.f16736a.b().h();
        return this.O;
    }

    public final String v0() {
        this.f16736a.b().h();
        return this.f16740e;
    }

    public final void w(long j11) {
        this.f16736a.b().h();
        this.Q |= this.O != j11;
        this.O = j11;
    }

    public final void w0(String str) {
        this.f16736a.b().h();
        this.Q |= !Objects.equals(this.f16740e, str);
        this.f16740e = str;
    }

    public final long x() {
        this.f16736a.b().h();
        return this.N;
    }

    public final String x0() {
        this.f16736a.b().h();
        return this.f16741f;
    }

    public final void y(long j11) {
        this.f16736a.b().h();
        this.Q |= this.N != j11;
        this.N = j11;
    }

    public final void y0(String str) {
        this.f16736a.b().h();
        this.Q |= !Objects.equals(this.f16741f, str);
        this.f16741f = str;
    }

    public final String z() {
        this.f16736a.b().h();
        return this.P;
    }

    public final long z0() {
        this.f16736a.b().h();
        return this.f16743h;
    }
}
