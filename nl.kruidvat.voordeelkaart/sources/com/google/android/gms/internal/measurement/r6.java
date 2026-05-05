package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class r6 extends db implements kc {
    private static final r6 zzj;
    private int zzb;
    private long zzf;
    private float zzg;
    private double zzh;
    private String zzd = "";
    private String zze = "";
    private mb zzi = db.z();

    static {
        r6 r6Var = new r6();
        zzj = r6Var;
        db.t(r6.class, r6Var);
    }

    private r6() {
    }

    public static q6 Q() {
        return (q6) zzj.p();
    }

    private final void c0() {
        mb mbVar = this.zzi;
        if (mbVar.zza()) {
            return;
        }
        this.zzi = db.A(mbVar);
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", r6.class});
        }
        if (i12 == 3) {
            return new r6();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new q6(bArr);
        }
        if (i12 == 5) {
            return zzj;
        }
        throw null;
    }

    public final boolean E() {
        return (this.zzb & 1) != 0;
    }

    public final String F() {
        return this.zzd;
    }

    public final boolean G() {
        return (this.zzb & 2) != 0;
    }

    public final String H() {
        return this.zze;
    }

    public final boolean I() {
        return (this.zzb & 4) != 0;
    }

    public final long J() {
        return this.zzf;
    }

    public final boolean K() {
        return (this.zzb & 8) != 0;
    }

    public final float L() {
        return this.zzg;
    }

    public final boolean M() {
        return (this.zzb & 16) != 0;
    }

    public final double N() {
        return this.zzh;
    }

    public final List O() {
        return this.zzi;
    }

    public final int P() {
        return this.zzi.size();
    }

    final /* synthetic */ void R(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzd = str;
    }

    final /* synthetic */ void S(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zze = str;
    }

    final /* synthetic */ void T() {
        this.zzb &= -3;
        this.zze = zzj.zze;
    }

    final /* synthetic */ void U(long j11) {
        this.zzb |= 4;
        this.zzf = j11;
    }

    final /* synthetic */ void V() {
        this.zzb &= -5;
        this.zzf = 0L;
    }

    final /* synthetic */ void W(double d11) {
        this.zzb |= 16;
        this.zzh = d11;
    }

    final /* synthetic */ void X() {
        this.zzb &= -17;
        this.zzh = 0.0d;
    }

    final /* synthetic */ void Y(r6 r6Var) {
        r6Var.getClass();
        c0();
        this.zzi.add(r6Var);
    }

    final /* synthetic */ void Z(Iterable iterable) {
        c0();
        p9.h(iterable, this.zzi);
    }

    final /* synthetic */ void a0() {
        this.zzi = db.z();
    }
}
