package com.google.android.gms.internal.measurement;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class z6 extends db implements kc {
    private static final z6 zzat;
    private int zzA;
    private boolean zzD;
    private int zzG;
    private int zzH;
    private int zzI;
    private long zzK;
    private long zzL;
    private int zzO;
    private c7 zzQ;
    private long zzS;
    private long zzT;
    private int zzW;
    private boolean zzX;
    private boolean zzZ;
    private t6 zzaa;
    private long zzae;
    private boolean zzaf;
    private boolean zzah;
    private int zzaj;
    private z5 zzal;
    private int zzam;
    private v5 zzan;
    private o7 zzap;
    private long zzaq;
    private j6 zzas;
    private int zzb;
    private int zzd;
    private int zze;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private int zzq;
    private long zzu;
    private long zzv;
    private boolean zzx;
    private long zzz;
    private mb zzf = db.z();
    private mb zzg = db.z();
    private String zzm = "";
    private String zzn = "";
    private String zzo = "";
    private String zzp = "";
    private String zzr = "";
    private String zzs = "";
    private String zzt = "";
    private String zzw = "";
    private String zzy = "";
    private String zzB = "";
    private String zzC = "";
    private mb zzE = db.z();
    private String zzF = "";
    private String zzJ = "";
    private String zzM = "";
    private String zzN = "";
    private String zzP = "";
    private kb zzR = db.w();
    private String zzU = "";
    private String zzV = "";
    private String zzY = "";
    private String zzab = "";
    private mb zzac = db.z();
    private String zzad = "";
    private String zzag = "";
    private String zzai = "";
    private String zzak = "";
    private String zzao = "";
    private String zzar = "";

    static {
        z6 z6Var = new z6();
        zzat = z6Var;
        db.t(z6.class, z6Var);
    }

    private z6() {
    }

    public static y6 k0() {
        return (y6) zzat.p();
    }

    public static y6 l0(z6 z6Var) {
        za zaVarP = zzat.p();
        zaVarP.t(z6Var);
        return (y6) zaVarP;
    }

    private final void l2() {
        mb mbVar = this.zzf;
        if (mbVar.zza()) {
            return;
        }
        this.zzf = db.A(mbVar);
    }

    private final void m2() {
        mb mbVar = this.zzg;
        if (mbVar.zza()) {
            return;
        }
        this.zzg = db.A(mbVar);
    }

    final /* synthetic */ void A0(long j11) {
        this.zzb |= 16;
        this.zzk = j11;
    }

    final /* synthetic */ void A1(String str) {
        str.getClass();
        this.zzd |= 524288;
        this.zzai = str;
    }

    public final boolean A2() {
        return (this.zzb & 32) != 0;
    }

    final /* synthetic */ void B0() {
        this.zzb &= -17;
        this.zzk = 0L;
    }

    final /* synthetic */ void B1(int i11) {
        this.zzd |= 1048576;
        this.zzaj = i11;
    }

    public final long B2() {
        return this.zzl;
    }

    final /* synthetic */ void C0(long j11) {
        this.zzb |= 32;
        this.zzl = j11;
    }

    final /* synthetic */ void C1(z5 z5Var) {
        z5Var.getClass();
        this.zzal = z5Var;
        this.zzd |= 4194304;
    }

    public final String C2() {
        return this.zzm;
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzat, "\u0004C\u0000\u0002\u0001VC\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5᠌(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.Cဂ/Dဇ0Gဈ1Hဇ2Iဈ3Jင4Kဈ5Lဉ6Mင7Oဉ8Pဈ9Qဉ:Rဂ;Sဈ<Vဉ=", new Object[]{"zzb", "zzd", "zze", "zzf", n6.class, "zzg", q7.class, "zzh", "zzi", "zzj", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzk", "zzD", "zzE", b6.class, "zzF", "zzG", "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", q5.f15616a, "zzX", "zzY", "zzZ", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag", "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas"});
        }
        if (i12 == 3) {
            return new z6();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new y6(bArr);
        }
        if (i12 == 5) {
            return zzat;
        }
        throw null;
    }

    final /* synthetic */ void D1(int i11) {
        this.zzd |= 8388608;
        this.zzam = i11;
    }

    public final String D2() {
        return this.zzn;
    }

    public final String E() {
        return this.zzs;
    }

    final /* synthetic */ void E0() {
        this.zzb &= -33;
        this.zzl = 0L;
    }

    final /* synthetic */ void E1(v5 v5Var) {
        v5Var.getClass();
        this.zzan = v5Var;
        this.zzd |= 16777216;
    }

    public final String E2() {
        return this.zzo;
    }

    public final String F() {
        return this.zzt;
    }

    final /* synthetic */ void F0(String str) {
        this.zzb |= 64;
        this.zzm = "android";
    }

    final /* synthetic */ void F1(o7 o7Var) {
        this.zzap = o7Var;
        this.zzd |= 67108864;
    }

    public final String F2() {
        return this.zzp;
    }

    public final boolean G() {
        return (this.zzb & 16384) != 0;
    }

    final /* synthetic */ void G0(String str) {
        str.getClass();
        this.zzb |= 128;
        this.zzn = str;
    }

    final /* synthetic */ void G1(long j11) {
        this.zzd |= 134217728;
        this.zzaq = j11;
    }

    public final boolean G2() {
        return (this.zzb & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0;
    }

    public final long H() {
        return this.zzu;
    }

    public final boolean H0() {
        return (this.zzd & 2) != 0;
    }

    final /* synthetic */ void H1(String str) {
        this.zzd |= 268435456;
        this.zzar = "";
    }

    public final int H2() {
        return this.zzq;
    }

    public final boolean I() {
        return (this.zzb & 32768) != 0;
    }

    public final int I0() {
        return this.zzO;
    }

    final /* synthetic */ void I1(j6 j6Var) {
        j6Var.getClass();
        this.zzas = j6Var;
        this.zzd |= 536870912;
    }

    public final String I2() {
        return this.zzr;
    }

    public final long J() {
        return this.zzv;
    }

    public final boolean J0() {
        return (this.zzd & 16) != 0;
    }

    final /* synthetic */ void J1(String str) {
        str.getClass();
        this.zzb |= 256;
        this.zzo = str;
    }

    public final String K() {
        return this.zzw;
    }

    public final long K0() {
        return this.zzS;
    }

    final /* synthetic */ void K1() {
        this.zzb &= -257;
        this.zzo = zzat.zzo;
    }

    public final boolean L() {
        return (this.zzb & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0;
    }

    public final boolean L0() {
        return (this.zzd & 128) != 0;
    }

    final /* synthetic */ void L1(String str) {
        str.getClass();
        this.zzb |= 512;
        this.zzp = str;
    }

    public final boolean M() {
        return this.zzx;
    }

    public final String M0() {
        return this.zzV;
    }

    final /* synthetic */ void M1(int i11) {
        this.zzb |= WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        this.zzq = i11;
    }

    public final String N() {
        return this.zzy;
    }

    public final boolean N0() {
        return (this.zzd & 8192) != 0;
    }

    final /* synthetic */ void N1(String str) {
        str.getClass();
        this.zzb |= 2048;
        this.zzr = str;
    }

    public final boolean O() {
        return (this.zzb & 524288) != 0;
    }

    public final String O0() {
        return this.zzab;
    }

    final /* synthetic */ void O1(String str) {
        str.getClass();
        this.zzb |= 4096;
        this.zzs = str;
    }

    public final long P() {
        return this.zzz;
    }

    final /* synthetic */ void P1(String str) {
        str.getClass();
        this.zzb |= 8192;
        this.zzt = str;
    }

    public final boolean Q() {
        return (this.zzb & 1048576) != 0;
    }

    public final boolean Q0() {
        return (this.zzd & 32768) != 0;
    }

    final /* synthetic */ void Q1(long j11) {
        this.zzb |= 16384;
        this.zzu = j11;
    }

    public final int R() {
        return this.zzA;
    }

    public final long R0() {
        return this.zzae;
    }

    final /* synthetic */ void R1(long j11) {
        this.zzb |= 32768;
        this.zzv = 133005L;
    }

    public final String S() {
        return this.zzB;
    }

    public final boolean S0() {
        return this.zzaf;
    }

    final /* synthetic */ void S1(String str) {
        str.getClass();
        this.zzb |= WXMediaMessage.THUMB_LENGTH_LIMIT;
        this.zzw = str;
    }

    public final String T() {
        return this.zzC;
    }

    public final boolean T0() {
        return (this.zzd & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0;
    }

    final /* synthetic */ void T1() {
        this.zzb &= -65537;
        this.zzw = zzat.zzw;
    }

    public final boolean U() {
        return (this.zzb & 8388608) != 0;
    }

    public final String U0() {
        return this.zzag;
    }

    final /* synthetic */ void U1(boolean z11) {
        this.zzb |= WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT;
        this.zzx = z11;
    }

    public final boolean V() {
        return this.zzD;
    }

    public final boolean V0() {
        return (this.zzd & 262144) != 0;
    }

    final /* synthetic */ void V1() {
        this.zzb &= -131073;
        this.zzx = false;
    }

    public final List W() {
        return this.zzE;
    }

    public final boolean W0() {
        return this.zzah;
    }

    final /* synthetic */ void W1(String str) {
        str.getClass();
        this.zzb |= 262144;
        this.zzy = str;
    }

    public final String X() {
        return this.zzF;
    }

    public final boolean X0() {
        return (this.zzd & 524288) != 0;
    }

    final /* synthetic */ void X1() {
        this.zzb &= -262145;
        this.zzy = zzat.zzy;
    }

    public final boolean Y() {
        return (this.zzb & 33554432) != 0;
    }

    public final String Y0() {
        return this.zzai;
    }

    final /* synthetic */ void Y1(long j11) {
        this.zzb |= 524288;
        this.zzz = j11;
    }

    public final int Z() {
        return this.zzG;
    }

    public final int Z0() {
        return this.zzaj;
    }

    final /* synthetic */ void Z1(int i11) {
        this.zzb |= 1048576;
        this.zzA = i11;
    }

    public final boolean a0() {
        return (this.zzb & 536870912) != 0;
    }

    public final boolean a1() {
        return (this.zzd & 4194304) != 0;
    }

    final /* synthetic */ void a2(String str) {
        this.zzb |= 2097152;
        this.zzB = str;
    }

    public final long b0() {
        return this.zzK;
    }

    public final z5 b1() {
        z5 z5Var = this.zzal;
        return z5Var == null ? z5.M() : z5Var;
    }

    final /* synthetic */ void b2() {
        this.zzb &= -2097153;
        this.zzB = zzat.zzB;
    }

    public final boolean c0() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    public final boolean c1() {
        return (this.zzd & 8388608) != 0;
    }

    final /* synthetic */ void c2(String str) {
        str.getClass();
        this.zzb |= 4194304;
        this.zzC = str;
    }

    public final int d1() {
        return this.zzam;
    }

    final /* synthetic */ void d2(boolean z11) {
        this.zzb |= 8388608;
        this.zzD = z11;
    }

    public final String e0() {
        return this.zzM;
    }

    public final boolean e1() {
        return (this.zzd & 16777216) != 0;
    }

    final /* synthetic */ void e2(Iterable iterable) {
        mb mbVar = this.zzE;
        if (!mbVar.zza()) {
            this.zzE = db.A(mbVar);
        }
        p9.h(iterable, this.zzE);
    }

    public final boolean f0() {
        return (this.zzb & 1) != 0;
    }

    public final v5 f1() {
        v5 v5Var = this.zzan;
        return v5Var == null ? v5.g0() : v5Var;
    }

    final /* synthetic */ void f2() {
        this.zzE = db.z();
    }

    public final boolean g0() {
        return (this.zzd & 134217728) != 0;
    }

    public final boolean g1() {
        return (this.zzd & 67108864) != 0;
    }

    final /* synthetic */ void g2(String str) {
        str.getClass();
        this.zzb |= 16777216;
        this.zzF = str;
    }

    public final long h0() {
        return this.zzaq;
    }

    public final o7 h1() {
        o7 o7Var = this.zzap;
        return o7Var == null ? o7.G() : o7Var;
    }

    final /* synthetic */ void h2(int i11) {
        this.zzb |= 33554432;
        this.zzG = i11;
    }

    public final boolean i0() {
        return (this.zzd & 536870912) != 0;
    }

    public final int i1() {
        return this.zze;
    }

    final /* synthetic */ void i2() {
        this.zzb &= -268435457;
        this.zzJ = zzat.zzJ;
    }

    public final j6 j0() {
        j6 j6Var = this.zzas;
        return j6Var == null ? j6.G() : j6Var;
    }

    final /* synthetic */ void j1(long j11) {
        this.zzb |= 536870912;
        this.zzK = j11;
    }

    public final List j2() {
        return this.zzf;
    }

    final /* synthetic */ void k1(String str) {
        str.getClass();
        this.zzb |= Integer.MIN_VALUE;
        this.zzM = str;
    }

    final /* synthetic */ void l1() {
        this.zzb &= Integer.MAX_VALUE;
        this.zzM = zzat.zzM;
    }

    final /* synthetic */ void m0(int i11) {
        this.zzb |= 1;
        this.zze = 1;
    }

    final /* synthetic */ void m1(int i11) {
        this.zzd |= 2;
        this.zzO = i11;
    }

    final /* synthetic */ void n0(int i11, n6 n6Var) {
        n6Var.getClass();
        l2();
        this.zzf.set(i11, n6Var);
    }

    final /* synthetic */ void n1(c7 c7Var) {
        c7Var.getClass();
        this.zzQ = c7Var;
        this.zzd |= 8;
    }

    public final int n2() {
        return this.zzf.size();
    }

    final /* synthetic */ void o0(n6 n6Var) {
        n6Var.getClass();
        l2();
        this.zzf.add(n6Var);
    }

    final /* synthetic */ void o1(Iterable iterable) {
        kb kbVar = this.zzR;
        if (!kbVar.zza()) {
            int size = kbVar.size();
            this.zzR = kbVar.i0(size + size);
        }
        p9.h(iterable, this.zzR);
    }

    public final n6 o2(int i11) {
        return (n6) this.zzf.get(i11);
    }

    final /* synthetic */ void p0(Iterable iterable) {
        l2();
        p9.h(iterable, this.zzf);
    }

    final /* synthetic */ void p1(long j11) {
        this.zzd |= 16;
        this.zzS = j11;
    }

    public final List p2() {
        return this.zzg;
    }

    final /* synthetic */ void q0() {
        this.zzf = db.z();
    }

    final /* synthetic */ void q1(long j11) {
        this.zzd |= 32;
        this.zzT = j11;
    }

    public final int q2() {
        return this.zzg.size();
    }

    final /* synthetic */ void r0(int i11) {
        l2();
        this.zzf.remove(i11);
    }

    final /* synthetic */ void r1(String str) {
        this.zzd |= 128;
        this.zzV = str;
    }

    public final q7 r2(int i11) {
        return (q7) this.zzg.get(i11);
    }

    final /* synthetic */ void s0(int i11, q7 q7Var) {
        q7Var.getClass();
        m2();
        this.zzg.set(i11, q7Var);
    }

    final /* synthetic */ void s1(String str) {
        str.getClass();
        this.zzd |= 8192;
        this.zzab = str;
    }

    public final boolean s2() {
        return (this.zzb & 2) != 0;
    }

    final /* synthetic */ void t0(q7 q7Var) {
        q7Var.getClass();
        m2();
        this.zzg.add(q7Var);
    }

    final /* synthetic */ void t1() {
        this.zzd &= -8193;
        this.zzab = zzat.zzab;
    }

    public final long t2() {
        return this.zzh;
    }

    final /* synthetic */ void u0(Iterable iterable) {
        m2();
        p9.h(iterable, this.zzg);
    }

    final /* synthetic */ void u1(Iterable iterable) {
        mb mbVar = this.zzac;
        if (!mbVar.zza()) {
            this.zzac = db.A(mbVar);
        }
        p9.h(iterable, this.zzac);
    }

    public final boolean u2() {
        return (this.zzb & 4) != 0;
    }

    final /* synthetic */ void v0(int i11) {
        m2();
        this.zzg.remove(i11);
    }

    final /* synthetic */ void v1(String str) {
        str.getClass();
        this.zzd |= 16384;
        this.zzad = str;
    }

    public final long v2() {
        return this.zzi;
    }

    final /* synthetic */ void w0(long j11) {
        this.zzb |= 2;
        this.zzh = j11;
    }

    final /* synthetic */ void w1(long j11) {
        this.zzd |= 32768;
        this.zzae = j11;
    }

    public final boolean w2() {
        return (this.zzb & 8) != 0;
    }

    final /* synthetic */ void x0() {
        this.zzb &= -3;
        this.zzh = 0L;
    }

    final /* synthetic */ void x1(boolean z11) {
        this.zzd |= WXMediaMessage.THUMB_LENGTH_LIMIT;
        this.zzaf = z11;
    }

    public final long x2() {
        return this.zzj;
    }

    final /* synthetic */ void y0(long j11) {
        this.zzb |= 4;
        this.zzi = j11;
    }

    final /* synthetic */ void y1(String str) {
        this.zzd |= WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT;
        this.zzag = str;
    }

    public final boolean y2() {
        return (this.zzb & 16) != 0;
    }

    final /* synthetic */ void z0(long j11) {
        this.zzb |= 8;
        this.zzj = j11;
    }

    final /* synthetic */ void z1(boolean z11) {
        this.zzd |= 262144;
        this.zzah = z11;
    }

    public final long z2() {
        return this.zzk;
    }
}
