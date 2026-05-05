package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class j6 extends db implements kc {
    private static final j6 zzd;
    private mb zzb = db.z();

    static {
        j6 j6Var = new j6();
        zzd = j6Var;
        db.t(j6.class, j6Var);
    }

    private j6() {
    }

    public static c6 F() {
        return (c6) zzd.p();
    }

    public static j6 G() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", g6.class});
        }
        if (i12 == 3) {
            return new j6();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new c6(bArr);
        }
        if (i12 == 5) {
            return zzd;
        }
        throw null;
    }

    public final List E() {
        return this.zzb;
    }

    final /* synthetic */ void H(Iterable iterable) {
        mb mbVar = this.zzb;
        if (!mbVar.zza()) {
            this.zzb = db.A(mbVar);
        }
        p9.h(iterable, this.zzb);
    }
}
