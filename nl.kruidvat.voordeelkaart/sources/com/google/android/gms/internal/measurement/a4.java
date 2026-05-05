package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class a4 extends db implements kc {
    private static final a4 zzh;
    private int zzb;
    private k4 zzd;
    private e4 zze;
    private boolean zzf;
    private String zzg = "";

    static {
        a4 a4Var = new a4();
        zzh = a4Var;
        db.t(a4.class, a4Var);
    }

    private a4() {
    }

    public static a4 M() {
        return zzh;
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i12 == 3) {
            return new a4();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new z3(bArr);
        }
        if (i12 == 5) {
            return zzh;
        }
        throw null;
    }

    public final boolean E() {
        return (this.zzb & 1) != 0;
    }

    public final k4 F() {
        k4 k4Var = this.zzd;
        return k4Var == null ? k4.L() : k4Var;
    }

    public final boolean G() {
        return (this.zzb & 2) != 0;
    }

    public final e4 H() {
        e4 e4Var = this.zze;
        return e4Var == null ? e4.N() : e4Var;
    }

    public final boolean I() {
        return (this.zzb & 4) != 0;
    }

    public final boolean J() {
        return this.zzf;
    }

    public final boolean K() {
        return (this.zzb & 8) != 0;
    }

    public final String L() {
        return this.zzg;
    }

    final /* synthetic */ void N(String str) {
        this.zzb |= 8;
        this.zzg = str;
    }
}
