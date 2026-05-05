package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class p5 extends db implements kc {
    private static final p5 zzi;
    private int zzb;
    private int zzg;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzh = "";

    static {
        p5 p5Var = new p5();
        zzi = p5Var;
        db.t(p5.class, p5Var);
    }

    private p5() {
    }

    public static p5 I() {
        return zzi;
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003\u0005ဈ\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i12 == 3) {
            return new p5();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new o5(bArr);
        }
        if (i12 == 5) {
            return zzi;
        }
        throw null;
    }

    public final String E() {
        return this.zzd;
    }

    public final String F() {
        return this.zze;
    }

    public final int G() {
        return this.zzg;
    }

    public final String H() {
        return this.zzh;
    }
}
