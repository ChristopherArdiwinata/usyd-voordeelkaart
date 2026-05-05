package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class w3 extends db implements kc {
    private static final w3 zzi;
    private int zzb;
    private int zzd;
    private mb zze = db.z();
    private mb zzf = db.z();
    private boolean zzg;
    private boolean zzh;

    static {
        w3 w3Var = new w3();
        zzi = w3Var;
        db.t(w3.class, w3Var);
    }

    private w3() {
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzb", "zzd", "zze", g4.class, "zzf", y3.class, "zzg", "zzh"});
        }
        if (i12 == 3) {
            return new w3();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new v3(bArr);
        }
        if (i12 == 5) {
            return zzi;
        }
        throw null;
    }

    public final boolean E() {
        return (this.zzb & 1) != 0;
    }

    public final int F() {
        return this.zzd;
    }

    public final List G() {
        return this.zze;
    }

    public final int H() {
        return this.zze.size();
    }

    public final g4 I(int i11) {
        return (g4) this.zze.get(i11);
    }

    public final List J() {
        return this.zzf;
    }

    public final int K() {
        return this.zzf.size();
    }

    public final y3 L(int i11) {
        return (y3) this.zzf.get(i11);
    }

    final /* synthetic */ void M(int i11, g4 g4Var) {
        g4Var.getClass();
        mb mbVar = this.zze;
        if (!mbVar.zza()) {
            this.zze = db.A(mbVar);
        }
        this.zze.set(i11, g4Var);
    }

    final /* synthetic */ void N(int i11, y3 y3Var) {
        y3Var.getClass();
        mb mbVar = this.zzf;
        if (!mbVar.zza()) {
            this.zzf = db.A(mbVar);
        }
        this.zzf.set(i11, y3Var);
    }
}
