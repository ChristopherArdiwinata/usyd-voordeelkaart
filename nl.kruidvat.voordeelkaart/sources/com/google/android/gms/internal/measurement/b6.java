package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class b6 extends db implements kc {
    private static final b6 zzh;
    private int zzb;
    private int zzd;
    private e7 zze;
    private e7 zzf;
    private boolean zzg;

    static {
        b6 b6Var = new b6();
        zzh = b6Var;
        db.t(b6.class, b6Var);
    }

    private b6() {
    }

    public static a6 L() {
        return (a6) zzh.p();
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i12 == 3) {
            return new b6();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new a6(bArr);
        }
        if (i12 == 5) {
            return zzh;
        }
        throw null;
    }

    public final boolean E() {
        return (this.zzb & 1) != 0;
    }

    public final int F() {
        return this.zzd;
    }

    public final e7 G() {
        e7 e7Var = this.zze;
        return e7Var == null ? e7.N() : e7Var;
    }

    public final boolean H() {
        return (this.zzb & 4) != 0;
    }

    public final e7 I() {
        e7 e7Var = this.zzf;
        return e7Var == null ? e7.N() : e7Var;
    }

    public final boolean J() {
        return (this.zzb & 8) != 0;
    }

    public final boolean K() {
        return this.zzg;
    }

    final /* synthetic */ void M(int i11) {
        this.zzb |= 1;
        this.zzd = i11;
    }

    final /* synthetic */ void N(e7 e7Var) {
        e7Var.getClass();
        this.zze = e7Var;
        this.zzb |= 2;
    }

    final /* synthetic */ void O(e7 e7Var) {
        this.zzf = e7Var;
        this.zzb |= 4;
    }

    final /* synthetic */ void P(boolean z11) {
        this.zzb |= 8;
        this.zzg = z11;
    }
}
