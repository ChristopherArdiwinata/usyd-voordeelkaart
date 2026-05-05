package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class z5 extends db implements kc {
    private static final z5 zzk;
    private int zzb;
    private boolean zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        z5 z5Var = new z5();
        zzk = z5Var;
        db.t(z5.class, z5Var);
    }

    private z5() {
    }

    public static y5 L() {
        return (y5) zzk.p();
    }

    public static z5 M() {
        return zzk;
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzk, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i12 == 3) {
            return new z5();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new y5(bArr);
        }
        if (i12 == 5) {
            return zzk;
        }
        throw null;
    }

    public final boolean E() {
        return this.zzd;
    }

    public final boolean F() {
        return this.zze;
    }

    public final boolean G() {
        return this.zzf;
    }

    public final boolean H() {
        return this.zzg;
    }

    public final boolean I() {
        return this.zzh;
    }

    public final boolean J() {
        return this.zzi;
    }

    public final boolean K() {
        return this.zzj;
    }

    final /* synthetic */ void N(boolean z11) {
        this.zzb |= 1;
        this.zzd = z11;
    }

    final /* synthetic */ void O(boolean z11) {
        this.zzb |= 2;
        this.zze = z11;
    }

    final /* synthetic */ void P(boolean z11) {
        this.zzb |= 4;
        this.zzf = z11;
    }

    final /* synthetic */ void Q(boolean z11) {
        this.zzb |= 8;
        this.zzg = z11;
    }

    final /* synthetic */ void R(boolean z11) {
        this.zzb |= 16;
        this.zzh = z11;
    }

    final /* synthetic */ void S(boolean z11) {
        this.zzb |= 32;
        this.zzi = z11;
    }

    final /* synthetic */ void T(boolean z11) {
        this.zzb |= 64;
        this.zzj = z11;
    }
}
