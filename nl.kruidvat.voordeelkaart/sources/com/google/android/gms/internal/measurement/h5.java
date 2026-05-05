package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class h5 extends db implements kc {
    private static final h5 zzd;
    private mb zzb = db.z();

    static {
        h5 h5Var = new h5();
        zzd = h5Var;
        db.t(h5.class, h5Var);
    }

    private h5() {
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzb"});
        }
        if (i12 == 3) {
            return new h5();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new g5(bArr);
        }
        if (i12 == 5) {
            return zzd;
        }
        throw null;
    }
}
