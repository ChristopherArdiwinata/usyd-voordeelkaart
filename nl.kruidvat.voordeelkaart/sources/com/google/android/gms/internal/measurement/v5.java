package com.google.android.gms.internal.measurement;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class v5 extends db implements kc {
    private static final v5 zzn;
    private int zzb;
    private long zzg;
    private long zzk;
    private dc zzl = dc.b();
    private dc zzm = dc.b();
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    static {
        v5 v5Var = new v5();
        zzn = v5Var;
        db.t(v5.class, v5Var);
    }

    private v5() {
    }

    public static r5 f0() {
        return (r5) zzn.p();
    }

    public static v5 g0() {
        return zzn;
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzn, "\u0004\n\u0000\u0001\u0001\n\n\u0002\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဂ\u0007\t2\n2", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", s5.f15653a, "zzm", t5.f15673a});
        }
        if (i12 == 3) {
            return new v5();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new r5(bArr);
        }
        if (i12 == 5) {
            return zzn;
        }
        throw null;
    }

    final /* synthetic */ void E(String str) {
        this.zzb |= 16;
        this.zzh = str;
    }

    final /* synthetic */ void F() {
        this.zzb &= -17;
        this.zzh = zzn.zzh;
    }

    final /* synthetic */ void G(String str) {
        this.zzb |= 32;
        this.zzi = str;
    }

    final /* synthetic */ void H() {
        this.zzb &= -33;
        this.zzi = zzn.zzi;
    }

    final /* synthetic */ void I(String str) {
        this.zzb |= 64;
        this.zzj = str;
    }

    final /* synthetic */ void J() {
        this.zzb &= -65;
        this.zzj = zzn.zzj;
    }

    final /* synthetic */ void K(long j11) {
        this.zzb |= 128;
        this.zzk = j11;
    }

    final /* synthetic */ Map L() {
        if (!this.zzl.j()) {
            this.zzl = this.zzl.d();
        }
        return this.zzl;
    }

    final /* synthetic */ Map M() {
        if (!this.zzm.j()) {
            this.zzm = this.zzm.d();
        }
        return this.zzm;
    }

    public final boolean O() {
        return (this.zzb & 1) != 0;
    }

    public final String P() {
        return this.zzd;
    }

    public final boolean Q() {
        return (this.zzb & 2) != 0;
    }

    public final String R() {
        return this.zze;
    }

    public final boolean S() {
        return (this.zzb & 4) != 0;
    }

    public final String T() {
        return this.zzf;
    }

    public final boolean U() {
        return (this.zzb & 8) != 0;
    }

    public final long V() {
        return this.zzg;
    }

    public final boolean W() {
        return (this.zzb & 16) != 0;
    }

    public final String X() {
        return this.zzh;
    }

    public final boolean Y() {
        return (this.zzb & 32) != 0;
    }

    public final String Z() {
        return this.zzi;
    }

    public final boolean a0() {
        return (this.zzb & 64) != 0;
    }

    public final String b0() {
        return this.zzj;
    }

    public final boolean c0() {
        return (this.zzb & 128) != 0;
    }

    public final long e0() {
        return this.zzk;
    }

    final /* synthetic */ void h0(String str) {
        this.zzb |= 1;
        this.zzd = str;
    }

    final /* synthetic */ void i0() {
        this.zzb &= -2;
        this.zzd = zzn.zzd;
    }

    final /* synthetic */ void j0(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    final /* synthetic */ void k0() {
        this.zzb &= -3;
        this.zze = zzn.zze;
    }

    final /* synthetic */ void l0(String str) {
        this.zzb |= 4;
        this.zzf = str;
    }

    final /* synthetic */ void m0() {
        this.zzb &= -5;
        this.zzf = zzn.zzf;
    }

    final /* synthetic */ void n0(long j11) {
        this.zzb |= 8;
        this.zzg = j11;
    }
}
