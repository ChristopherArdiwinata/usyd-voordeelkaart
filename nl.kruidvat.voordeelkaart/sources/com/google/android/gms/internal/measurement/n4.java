package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class n4 extends db implements kc {
    private static final n4 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        n4 n4Var = new n4();
        zzg = n4Var;
        db.t(n4.class, n4Var);
    }

    private n4() {
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", s4.f15652a, "zze", q4.f15615a, "zzf", x4.f15755a});
        }
        if (i12 == 3) {
            return new n4();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new m4(bArr);
        }
        if (i12 == 5) {
            return zzg;
        }
        throw null;
    }

    public final int F() {
        int iA = u4.a(this.zzd);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    public final int G() {
        int iA = r4.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    public final int H() {
        int iA = y4.a(this.zzf);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
