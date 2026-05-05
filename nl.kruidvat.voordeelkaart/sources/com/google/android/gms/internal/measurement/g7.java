package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class g7 extends db implements kc {
    private static final g7 zzf;
    private int zzb;
    private int zzd;
    private lb zze = db.x();

    static {
        g7 g7Var = new g7();
        zzf = g7Var;
        db.t(g7.class, g7Var);
    }

    private g7() {
    }

    public static f7 J() {
        return (f7) zzf.p();
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i12 == 3) {
            return new g7();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new f7(bArr);
        }
        if (i12 == 5) {
            return zzf;
        }
        throw null;
    }

    public final boolean E() {
        return (this.zzb & 1) != 0;
    }

    public final int F() {
        return this.zzd;
    }

    public final List G() {
        return this.zze;
    }

    public final int H() {
        return this.zze.size();
    }

    public final long I(int i11) {
        return this.zze.S(i11);
    }

    final /* synthetic */ void K(int i11) {
        this.zzb |= 1;
        this.zzd = i11;
    }

    final /* synthetic */ void L(Iterable iterable) {
        lb lbVar = this.zze;
        if (!lbVar.zza()) {
            this.zze = db.y(lbVar);
        }
        p9.h(iterable, this.zze);
    }
}
