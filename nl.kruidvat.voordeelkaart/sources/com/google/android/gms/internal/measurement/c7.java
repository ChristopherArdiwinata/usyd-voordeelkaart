package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class c7 extends db implements kc {
    private static final c7 zzf;
    private int zzb;
    private int zzd = 1;
    private mb zze = db.z();

    static {
        c7 c7Var = new c7();
        zzf = c7Var;
        db.t(c7.class, c7Var);
    }

    private c7() {
    }

    public static a7 E() {
        return (a7) zzf.p();
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zzb", "zzd", b7.f15232a, "zze", p6.class});
        }
        if (i12 == 3) {
            return new c7();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new a7(bArr);
        }
        if (i12 == 5) {
            return zzf;
        }
        throw null;
    }

    final /* synthetic */ void F(p6 p6Var) {
        p6Var.getClass();
        mb mbVar = this.zze;
        if (!mbVar.zza()) {
            this.zze = db.A(mbVar);
        }
        this.zze.add(p6Var);
    }
}
