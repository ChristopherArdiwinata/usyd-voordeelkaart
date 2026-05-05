package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class p4 extends db implements kc {
    private static final p4 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        p4 p4Var = new p4();
        zzf = p4Var;
        db.t(p4.class, p4Var);
    }

    private p4() {
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            ib ibVar = s4.f15652a;
            return db.u(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", ibVar, "zze", ibVar});
        }
        if (i12 == 3) {
            return new p4();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new o4(bArr);
        }
        if (i12 == 5) {
            return zzf;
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
        int iA = u4.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
