package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class k4 extends db implements kc {
    private static final k4 zzh;
    private int zzb;
    private int zzd;
    private boolean zzf;
    private String zze = "";
    private mb zzg = db.z();

    static {
        k4 k4Var = new k4();
        zzh = k4Var;
        db.t(k4.class, k4Var);
    }

    private k4() {
    }

    public static k4 L() {
        return zzh;
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zzb", "zzd", i4.f15426a, "zze", "zzf", "zzg"});
        }
        if (i12 == 3) {
            return new k4();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new h4(bArr);
        }
        if (i12 == 5) {
            return zzh;
        }
        throw null;
    }

    public final boolean E() {
        return (this.zzb & 1) != 0;
    }

    public final boolean F() {
        return (this.zzb & 2) != 0;
    }

    public final String G() {
        return this.zze;
    }

    public final boolean H() {
        return (this.zzb & 4) != 0;
    }

    public final boolean I() {
        return this.zzf;
    }

    public final List J() {
        return this.zzg;
    }

    public final int K() {
        return this.zzg.size();
    }

    public final int N() {
        int iA = j4.a(this.zzd);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
