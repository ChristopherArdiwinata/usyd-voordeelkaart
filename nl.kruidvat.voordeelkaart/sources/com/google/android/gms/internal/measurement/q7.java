package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class q7 extends db implements kc {
    private static final q7 zzj;
    private int zzb;
    private long zzd;
    private String zze = "";
    private String zzf = "";
    private long zzg;
    private float zzh;
    private double zzi;

    static {
        q7 q7Var = new q7();
        zzj = q7Var;
        db.t(q7.class, q7Var);
    }

    private q7() {
    }

    public static p7 P() {
        return (p7) zzj.p();
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i12 == 3) {
            return new q7();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new p7(bArr);
        }
        if (i12 == 5) {
            return zzj;
        }
        throw null;
    }

    public final boolean E() {
        return (this.zzb & 1) != 0;
    }

    public final long F() {
        return this.zzd;
    }

    public final String G() {
        return this.zze;
    }

    public final boolean H() {
        return (this.zzb & 4) != 0;
    }

    public final String I() {
        return this.zzf;
    }

    public final boolean J() {
        return (this.zzb & 8) != 0;
    }

    public final long K() {
        return this.zzg;
    }

    public final boolean L() {
        return (this.zzb & 16) != 0;
    }

    public final float M() {
        return this.zzh;
    }

    public final boolean N() {
        return (this.zzb & 32) != 0;
    }

    public final double O() {
        return this.zzi;
    }

    final /* synthetic */ void Q(long j11) {
        this.zzb |= 1;
        this.zzd = j11;
    }

    final /* synthetic */ void R(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zze = str;
    }

    final /* synthetic */ void S(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzf = str;
    }

    final /* synthetic */ void T() {
        this.zzb &= -5;
        this.zzf = zzj.zzf;
    }

    final /* synthetic */ void U(long j11) {
        this.zzb |= 8;
        this.zzg = j11;
    }

    final /* synthetic */ void V() {
        this.zzb &= -9;
        this.zzg = 0L;
    }

    final /* synthetic */ void W(double d11) {
        this.zzb |= 32;
        this.zzi = d11;
    }

    final /* synthetic */ void X() {
        this.zzb &= -33;
        this.zzi = 0.0d;
    }
}
