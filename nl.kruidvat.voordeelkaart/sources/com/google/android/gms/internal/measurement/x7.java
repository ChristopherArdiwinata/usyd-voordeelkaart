package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class x7 extends db implements kc {
    private static final x7 zzf;
    private int zzb;
    private mb zzd = db.z();
    private s7 zze;

    static {
        x7 x7Var = new x7();
        zzf = x7Var;
        db.t(x7.class, x7Var);
    }

    private x7() {
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzb", "zzd", b8.class, "zze"});
        }
        if (i12 == 3) {
            return new x7();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new v7(bArr);
        }
        if (i12 == 5) {
            return zzf;
        }
        throw null;
    }

    public final List E() {
        return this.zzd;
    }

    public final s7 F() {
        s7 s7Var = this.zze;
        return s7Var == null ? s7.G() : s7Var;
    }
}
