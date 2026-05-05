package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class g4 extends db implements kc {
    private static final g4 zzj;
    private int zzb;
    private int zzd;
    private String zze = "";
    private a4 zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    static {
        g4 g4Var = new g4();
        zzj = g4Var;
        db.t(g4.class, g4Var);
    }

    private g4() {
    }

    public static f4 M() {
        return (f4) zzj.p();
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i12 == 3) {
            return new g4();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new f4(bArr);
        }
        if (i12 == 5) {
            return zzj;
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

    public final a4 H() {
        a4 a4Var = this.zzf;
        return a4Var == null ? a4.M() : a4Var;
    }

    public final boolean I() {
        return this.zzg;
    }

    public final boolean J() {
        return this.zzh;
    }

    public final boolean K() {
        return (this.zzb & 32) != 0;
    }

    public final boolean L() {
        return this.zzi;
    }

    final /* synthetic */ void N(String str) {
        this.zzb |= 2;
        this.zze = str;
    }
}
