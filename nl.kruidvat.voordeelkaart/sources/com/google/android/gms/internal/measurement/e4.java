package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class e4 extends db implements kc {
    private static final e4 zzi;
    private int zzb;
    private int zzd;
    private boolean zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";

    static {
        e4 e4Var = new e4();
        zzi = e4Var;
        db.t(e4.class, e4Var);
    }

    private e4() {
    }

    public static e4 N() {
        return zzi;
    }

    @Override // com.google.android.gms.internal.measurement.db
    protected final Object D(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return db.u(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zzb", "zzd", c4.f15254a, "zze", "zzf", "zzg", "zzh"});
        }
        if (i12 == 3) {
            return new e4();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new b4(bArr);
        }
        if (i12 == 5) {
            return zzi;
        }
        throw null;
    }

    public final boolean E() {
        return (this.zzb & 1) != 0;
    }

    public final boolean F() {
        return (this.zzb & 2) != 0;
    }

    public final boolean G() {
        return this.zze;
    }

    public final boolean H() {
        return (this.zzb & 4) != 0;
    }

    public final String I() {
        return this.zzf;
    }

    public final boolean J() {
        return (this.zzb & 8) != 0;
    }

    public final String K() {
        return this.zzg;
    }

    public final boolean L() {
        return (this.zzb & 16) != 0;
    }

    public final String M() {
        return this.zzh;
    }

    public final int P() {
        int iA = d4.a(this.zzd);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
