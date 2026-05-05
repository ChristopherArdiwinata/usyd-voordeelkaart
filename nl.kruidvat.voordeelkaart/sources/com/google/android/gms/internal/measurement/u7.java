package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class u7 extends db implements kc {
    private static final u7 zzf;
    private int zzb;
    private String zzd = "";
    private mb zze = db.z();

    static {
        u7 u7Var = new u7();
        zzf = u7Var;
        db.t(u7.class, u7Var);
    }

    private u7() {
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzb", "zzd", "zze", b8.class});
        }
        if (i12 == 3) {
            return new u7();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new t7(bArr);
        }
        if (i12 == 5) {
            return zzf;
        }
        throw null;
    }

    public final String E() {
        return this.zzd;
    }

    public final List F() {
        return this.zze;
    }
}
