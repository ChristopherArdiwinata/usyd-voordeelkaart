package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class f5 extends db implements kc {
    private static final f5 zzu;
    private int zzb;
    private long zzd;
    private int zzf;
    private boolean zzk;
    private z4 zzp;
    private j5 zzq;
    private p5 zzr;
    private l5 zzs;
    private h5 zzt;
    private String zze = "";
    private mb zzg = db.z();
    private mb zzh = db.z();
    private mb zzi = db.z();
    private String zzj = "";
    private mb zzl = db.z();
    private mb zzm = db.z();
    private String zzn = "";
    private String zzo = "";

    static {
        f5 f5Var = new f5();
        zzu = f5Var;
        db.t(f5.class, f5Var);
    }

    private f5() {
    }

    public static e5 U() {
        return (e5) zzu.p();
    }

    public static f5 V() {
        return zzu;
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzu, "\u0004\u0011\u0000\u0001\u0001\u0013\u0011\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n\u0013ဉ\u000b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", n5.class, "zzh", d5.class, "zzi", w3.class, "zzj", "zzk", "zzl", x7.class, "zzm", b5.class, "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt"});
        }
        if (i12 == 3) {
            return new f5();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new e5(bArr);
        }
        if (i12 == 5) {
            return zzu;
        }
        throw null;
    }

    public final boolean E() {
        return (this.zzb & 1) != 0;
    }

    public final long F() {
        return this.zzd;
    }

    public final boolean G() {
        return (this.zzb & 2) != 0;
    }

    public final String H() {
        return this.zze;
    }

    public final List I() {
        return this.zzg;
    }

    public final int J() {
        return this.zzh.size();
    }

    public final d5 K(int i11) {
        return (d5) this.zzh.get(i11);
    }

    public final List L() {
        return this.zzi;
    }

    public final List M() {
        return this.zzl;
    }

    public final int N() {
        return this.zzl.size();
    }

    public final List O() {
        return this.zzm;
    }

    public final String P() {
        return this.zzn;
    }

    public final boolean Q() {
        return (this.zzb & 128) != 0;
    }

    public final z4 R() {
        z4 z4Var = this.zzp;
        return z4Var == null ? z4.K() : z4Var;
    }

    public final boolean S() {
        return (this.zzb & 512) != 0;
    }

    public final p5 T() {
        p5 p5Var = this.zzr;
        return p5Var == null ? p5.I() : p5Var;
    }

    final /* synthetic */ void W(int i11, d5 d5Var) {
        d5Var.getClass();
        mb mbVar = this.zzh;
        if (!mbVar.zza()) {
            this.zzh = db.A(mbVar);
        }
        this.zzh.set(i11, d5Var);
    }

    final /* synthetic */ void X() {
        this.zzi = db.z();
    }

    final /* synthetic */ void Y() {
        this.zzl = db.z();
    }
}
