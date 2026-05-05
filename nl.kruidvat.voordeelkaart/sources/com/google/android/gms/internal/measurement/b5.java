package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class b5 extends db implements kc {
    private static final b5 zzg;
    private int zzb;
    private String zzd = "";
    private mb zze = db.z();
    private boolean zzf;

    static {
        b5 b5Var = new b5();
        zzg = b5Var;
        db.t(b5.class, b5Var);
    }

    private b5() {
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zzb", "zzd", "zze", l5.class, "zzf"});
        }
        if (i12 == 3) {
            return new b5();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new a5(bArr);
        }
        if (i12 == 5) {
            return zzg;
        }
        throw null;
    }

    public final String E() {
        return this.zzd;
    }
}
