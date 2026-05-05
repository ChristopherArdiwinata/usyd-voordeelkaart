package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class x6 extends db implements kc {
    private static final x6 zzh;
    private int zzb;
    private mb zzd = db.z();
    private String zze = "";
    private String zzf = "";
    private int zzg;

    static {
        x6 x6Var = new x6();
        zzh = x6Var;
        db.t(x6.class, x6Var);
    }

    private x6() {
    }

    public static u6 L() {
        return (u6) zzh.p();
    }

    public static u6 M(x6 x6Var) {
        za zaVarP = zzh.p();
        zaVarP.t(x6Var);
        return (u6) zaVarP;
    }

    private final void U() {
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
            return db.u(zzh, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zzb", "zzd", z6.class, "zze", "zzf", "zzg", w6.f15742a});
        }
        if (i12 == 3) {
            return new x6();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new u6(bArr);
        }
        if (i12 == 5) {
            return zzh;
        }
        throw null;
    }

    public final List E() {
        return this.zzd;
    }

    public final int F() {
        return this.zzd.size();
    }

    public final z6 G(int i11) {
        return (z6) this.zzd.get(i11);
    }

    public final boolean H() {
        return (this.zzb & 1) != 0;
    }

    public final String I() {
        return this.zze;
    }

    public final boolean J() {
        return (this.zzb & 2) != 0;
    }

    public final String K() {
        return this.zzf;
    }

    final /* synthetic */ void N(int i11, z6 z6Var) {
        z6Var.getClass();
        U();
        this.zzd.set(i11, z6Var);
    }

    final /* synthetic */ void O(z6 z6Var) {
        z6Var.getClass();
        U();
        this.zzd.add(z6Var);
    }

    final /* synthetic */ void P(Iterable iterable) {
        U();
        p9.h(iterable, this.zzd);
    }

    final /* synthetic */ void Q() {
        this.zzd = db.z();
    }

    final /* synthetic */ void R(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    final /* synthetic */ void S(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }
}
