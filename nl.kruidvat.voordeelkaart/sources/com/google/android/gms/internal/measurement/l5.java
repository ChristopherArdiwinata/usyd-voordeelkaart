package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class l5 extends db implements kc {
    private static final l5 zzf;
    private int zzb;
    private String zzd = "";
    private String zze = "";

    static {
        l5 l5Var = new l5();
        zzf = l5Var;
        db.t(l5.class, l5Var);
    }

    private l5() {
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i12 == 3) {
            return new l5();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new k5(bArr);
        }
        if (i12 == 5) {
            return zzf;
        }
        throw null;
    }
}
