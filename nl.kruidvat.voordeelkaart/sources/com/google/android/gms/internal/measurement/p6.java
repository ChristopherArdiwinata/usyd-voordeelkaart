package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class p6 extends db implements kc {
    private static final p6 zzf;
    private int zzb;
    private String zzd = "";
    private long zze;

    static {
        p6 p6Var = new p6();
        zzf = p6Var;
        db.t(p6.class, p6Var);
    }

    private p6() {
    }

    public static o6 E() {
        return (o6) zzf.p();
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i12 == 3) {
            return new p6();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new o6(bArr);
        }
        if (i12 == 5) {
            return zzf;
        }
        throw null;
    }

    final /* synthetic */ void F(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzd = str;
    }

    final /* synthetic */ void G(long j11) {
        this.zzb |= 2;
        this.zze = j11;
    }
}
