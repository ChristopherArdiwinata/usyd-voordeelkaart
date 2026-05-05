package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class e7 extends db implements kc {
    private static final e7 zzg;
    private lb zzb = db.x();
    private lb zzd = db.x();
    private mb zze = db.z();
    private mb zzf = db.z();

    static {
        e7 e7Var = new e7();
        zzg = e7Var;
        db.t(e7.class, e7Var);
    }

    private e7() {
    }

    public static d7 M() {
        return (d7) zzg.p();
    }

    public static e7 N() {
        return zzg;
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzg, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzb", "zzd", "zze", l6.class, "zzf", g7.class});
        }
        if (i12 == 3) {
            return new e7();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new d7(bArr);
        }
        if (i12 == 5) {
            return zzg;
        }
        throw null;
    }

    public final List E() {
        return this.zzb;
    }

    public final int F() {
        return this.zzb.size();
    }

    public final List G() {
        return this.zzd;
    }

    public final int H() {
        return this.zzd.size();
    }

    public final List I() {
        return this.zze;
    }

    public final int J() {
        return this.zze.size();
    }

    public final List K() {
        return this.zzf;
    }

    public final int L() {
        return this.zzf.size();
    }

    final /* synthetic */ void O(Iterable iterable) {
        lb lbVar = this.zzb;
        if (!lbVar.zza()) {
            this.zzb = db.y(lbVar);
        }
        p9.h(iterable, this.zzb);
    }

    final /* synthetic */ void P() {
        this.zzb = db.x();
    }

    final /* synthetic */ void Q(Iterable iterable) {
        lb lbVar = this.zzd;
        if (!lbVar.zza()) {
            this.zzd = db.y(lbVar);
        }
        p9.h(iterable, this.zzd);
    }

    final /* synthetic */ void R() {
        this.zzd = db.x();
    }

    final /* synthetic */ void S(Iterable iterable) {
        mb mbVar = this.zze;
        if (!mbVar.zza()) {
            this.zze = db.A(mbVar);
        }
        p9.h(iterable, this.zze);
    }

    final /* synthetic */ void T() {
        this.zze = db.z();
    }

    final /* synthetic */ void U(Iterable iterable) {
        mb mbVar = this.zzf;
        if (!mbVar.zza()) {
            this.zzf = db.A(mbVar);
        }
        p9.h(iterable, this.zzf);
    }

    final /* synthetic */ void V() {
        this.zzf = db.z();
    }
}
