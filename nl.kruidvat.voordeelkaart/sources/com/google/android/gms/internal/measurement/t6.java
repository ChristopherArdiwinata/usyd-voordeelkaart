package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class t6 extends db implements kc {
    private static final t6 zzg;
    private int zzb;
    private String zzd = "";
    private String zze = "";
    private x5 zzf;

    static {
        t6 t6Var = new t6();
        zzg = t6Var;
        db.t(t6.class, t6Var);
    }

    private t6() {
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i12 == 3) {
            return new t6();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new s6(bArr);
        }
        if (i12 == 5) {
            return zzg;
        }
        throw null;
    }
}
