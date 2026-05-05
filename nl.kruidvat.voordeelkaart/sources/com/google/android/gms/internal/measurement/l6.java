package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class l6 extends db implements kc {
    private static final l6 zzf;
    private int zzb;
    private int zzd;
    private long zze;

    static {
        l6 l6Var = new l6();
        zzf = l6Var;
        db.t(l6.class, l6Var);
    }

    private l6() {
    }

    public static k6 I() {
        return (k6) zzf.p();
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i12 == 3) {
            return new l6();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new k6(bArr);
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

    public final boolean G() {
        return (this.zzb & 2) != 0;
    }

    public final long H() {
        return this.zze;
    }

    final /* synthetic */ void J(int i11) {
        this.zzb |= 1;
        this.zzd = i11;
    }

    final /* synthetic */ void K(long j11) {
        this.zzb |= 2;
        this.zze = j11;
    }
}
