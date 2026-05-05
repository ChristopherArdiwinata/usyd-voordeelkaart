package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class n6 extends db implements kc {
    private static final n6 zzj;
    private int zzb;
    private mb zzd = db.z();
    private String zze = "";
    private long zzf;
    private long zzg;
    private int zzh;
    private long zzi;

    static {
        n6 n6Var = new n6();
        zzj = n6Var;
        db.t(n6.class, n6Var);
    }

    private n6() {
    }

    public static m6 O() {
        return (m6) zzj.p();
    }

    private final void Z() {
        mb mbVar = this.zzd;
        if (mbVar.zza()) {
            return;
        }
        this.zzd = db.A(mbVar);
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003\u0006ဂ\u0004", new Object[]{"zzb", "zzd", r6.class, "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i12 == 3) {
            return new n6();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new m6(bArr);
        }
        if (i12 == 5) {
            return zzj;
        }
        throw null;
    }

    public final List E() {
        return this.zzd;
    }

    public final int F() {
        return this.zzd.size();
    }

    public final r6 G(int i11) {
        return (r6) this.zzd.get(i11);
    }

    public final String H() {
        return this.zze;
    }

    public final boolean I() {
        return (this.zzb & 2) != 0;
    }

    public final long J() {
        return this.zzf;
    }

    public final boolean K() {
        return (this.zzb & 4) != 0;
    }

    public final long L() {
        return this.zzg;
    }

    public final boolean M() {
        return (this.zzb & 8) != 0;
    }

    public final int N() {
        return this.zzh;
    }

    final /* synthetic */ void P(int i11, r6 r6Var) {
        r6Var.getClass();
        Z();
        this.zzd.set(i11, r6Var);
    }

    final /* synthetic */ void Q(r6 r6Var) {
        r6Var.getClass();
        Z();
        this.zzd.add(r6Var);
    }

    final /* synthetic */ void R(Iterable iterable) {
        Z();
        p9.h(iterable, this.zzd);
    }

    final /* synthetic */ void S() {
        this.zzd = db.z();
    }

    final /* synthetic */ void T(int i11) {
        Z();
        this.zzd.remove(i11);
    }

    final /* synthetic */ void U(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    final /* synthetic */ void V(long j11) {
        this.zzb |= 2;
        this.zzf = j11;
    }

    final /* synthetic */ void W(long j11) {
        this.zzb |= 4;
        this.zzg = j11;
    }

    final /* synthetic */ void X(long j11) {
        this.zzb |= 16;
        this.zzi = j11;
    }
}
