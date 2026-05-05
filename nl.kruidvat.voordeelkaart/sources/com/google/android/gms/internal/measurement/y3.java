package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class y3 extends db implements kc {
    private static final y3 zzl;
    private int zzb;
    private int zzd;
    private String zze = "";
    private mb zzf = db.z();
    private boolean zzg;
    private e4 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        y3 y3Var = new y3();
        zzl = y3Var;
        db.t(y3.class, y3Var);
    }

    private y3() {
    }

    public static x3 Q() {
        return (x3) zzl.p();
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzl, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", a4.class, "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i12 == 3) {
            return new y3();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new x3(bArr);
        }
        if (i12 == 5) {
            return zzl;
        }
        throw null;
    }

    public final boolean E() {
        return (this.zzb & 1) != 0;
    }

    public final int F() {
        return this.zzd;
    }

    public final String G() {
        return this.zze;
    }

    public final List H() {
        return this.zzf;
    }

    public final int I() {
        return this.zzf.size();
    }

    public final a4 J(int i11) {
        return (a4) this.zzf.get(i11);
    }

    public final boolean K() {
        return (this.zzb & 8) != 0;
    }

    public final e4 L() {
        e4 e4Var = this.zzh;
        return e4Var == null ? e4.N() : e4Var;
    }

    public final boolean M() {
        return this.zzi;
    }

    public final boolean N() {
        return this.zzj;
    }

    public final boolean O() {
        return (this.zzb & 64) != 0;
    }

    public final boolean P() {
        return this.zzk;
    }

    final /* synthetic */ void R(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    final /* synthetic */ void S(int i11, a4 a4Var) {
        a4Var.getClass();
        mb mbVar = this.zzf;
        if (!mbVar.zza()) {
            this.zzf = db.A(mbVar);
        }
        this.zzf.set(i11, a4Var);
    }
}
