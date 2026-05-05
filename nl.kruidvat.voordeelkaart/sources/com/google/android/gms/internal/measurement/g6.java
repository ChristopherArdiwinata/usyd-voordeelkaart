package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class g6 extends db implements kc {
    private static final g6 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        g6 g6Var = new g6();
        zzf = g6Var;
        db.t(g6.class, g6Var);
    }

    private g6() {
    }

    public static f6 E() {
        return (f6) zzf.p();
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", d6.f15323a, "zze", h6.f15403a});
        }
        if (i12 == 3) {
            return new g6();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new f6(bArr);
        }
        if (i12 == 5) {
            return zzf;
        }
        throw null;
    }

    public final int G() {
        int iA = e6.a(this.zzd);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    public final int H() {
        int iA = i6.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    final /* synthetic */ void I(int i11) {
        this.zzd = i11 - 1;
        this.zzb |= 1;
    }

    final /* synthetic */ void J(int i11) {
        this.zze = i11 - 1;
        this.zzb |= 2;
    }
}
