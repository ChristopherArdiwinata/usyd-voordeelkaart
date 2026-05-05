package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class z4 extends db implements kc {
    private static final z4 zzi;
    private int zzb;
    private boolean zzg;
    private mb zzd = db.z();
    private mb zze = db.z();
    private mb zzf = db.z();
    private mb zzh = db.z();

    static {
        z4 z4Var = new z4();
        zzi = z4Var;
        db.t(z4.class, z4Var);
    }

    private z4() {
    }

    public static z4 K() {
        return zzi;
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zzb", "zzd", n4.class, "zze", p4.class, "zzf", w4.class, "zzg", "zzh", n4.class});
        }
        if (i12 == 3) {
            return new z4();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new l4(bArr);
        }
        if (i12 == 5) {
            return zzi;
        }
        throw null;
    }

    public final List E() {
        return this.zzd;
    }

    public final List F() {
        return this.zze;
    }

    public final List G() {
        return this.zzf;
    }

    public final boolean H() {
        return (this.zzb & 1) != 0;
    }

    public final boolean I() {
        return this.zzg;
    }

    public final List J() {
        return this.zzh;
    }
}
