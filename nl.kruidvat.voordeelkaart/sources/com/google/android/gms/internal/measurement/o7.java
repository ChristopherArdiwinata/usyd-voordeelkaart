package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class o7 extends db implements kc {
    private static final o7 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        o7 o7Var = new o7();
        zzg = o7Var;
        db.t(o7.class, o7Var);
    }

    private o7() {
    }

    public static h7 F() {
        return (h7) zzg.p();
    }

    public static o7 G() {
        return zzg;
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", m7.f15513a, "zze", i7.f15427a, "zzf", k7.f15476a});
        }
        if (i12 == 3) {
            return new o7();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new h7(bArr);
        }
        if (i12 == 5) {
            return zzg;
        }
        throw null;
    }

    public final j7 E() {
        j7 j7VarA = j7.a(this.zze);
        return j7VarA == null ? j7.CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN : j7VarA;
    }

    final /* synthetic */ void H(j7 j7Var) {
        this.zze = j7Var.zza();
        this.zzb |= 2;
    }

    public final int J() {
        int iA = n7.a(this.zzd);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    public final int K() {
        int iA = l7.a(this.zzf);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    final /* synthetic */ void L(int i11) {
        this.zzd = i11 - 1;
        this.zzb |= 1;
    }

    final /* synthetic */ void M(int i11) {
        this.zzf = i11 - 1;
        this.zzb |= 4;
    }
}
