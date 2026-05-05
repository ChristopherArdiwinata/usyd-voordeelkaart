package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class b8 extends db implements kc {
    private static final b8 zzj;
    private int zzb;
    private int zzd;
    private mb zze = db.z();
    private String zzf = "";
    private String zzg = "";
    private boolean zzh;
    private double zzi;

    static {
        b8 b8Var = new b8();
        zzj = b8Var;
        db.t(b8.class, b8Var);
    }

    private b8() {
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zzb", "zzd", z7.f15781a, "zze", b8.class, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i12 == 3) {
            return new b8();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new y7(bArr);
        }
        if (i12 == 5) {
            return zzj;
        }
        throw null;
    }

    public final List E() {
        return this.zze;
    }

    public final String F() {
        return this.zzf;
    }

    public final boolean G() {
        return (this.zzb & 4) != 0;
    }

    public final String H() {
        return this.zzg;
    }

    public final boolean I() {
        return (this.zzb & 8) != 0;
    }

    public final boolean J() {
        return this.zzh;
    }

    public final boolean K() {
        return (this.zzb & 16) != 0;
    }

    public final double L() {
        return this.zzi;
    }

    public final int N() {
        int iA = a8.a(this.zzd);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
