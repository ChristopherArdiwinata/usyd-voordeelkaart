package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class s7 extends db implements kc {
    private static final s7 zzd;
    private mb zzb = db.z();

    static {
        s7 s7Var = new s7();
        zzd = s7Var;
        db.t(s7.class, s7Var);
    }

    private s7() {
    }

    public static s7 G() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", u7.class});
        }
        if (i12 == 3) {
            return new s7();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new r7(bArr);
        }
        if (i12 == 5) {
            return zzd;
        }
        throw null;
    }

    public final List E() {
        return this.zzb;
    }

    public final int F() {
        return this.zzb.size();
    }
}
