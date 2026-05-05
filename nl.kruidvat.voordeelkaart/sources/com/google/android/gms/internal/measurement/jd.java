package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class jd extends ld {
    jd(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.measurement.ld
    public final void a(Object obj, long j11, byte b11) {
        if (md.f15537h) {
            md.d(obj, j11, b11);
        } else {
            md.e(obj, j11, b11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.ld
    public final boolean b(Object obj, long j11) {
        return md.f15537h ? md.z(obj, j11) : md.A(obj, j11);
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.measurement.md.B(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.measurement.md.C(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z' boolean)' in method call: com.google.android.gms.internal.measurement.md.C(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 boolean)' in method call: com.google.android.gms.internal.measurement.md.B(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.measurement.ld
    public final void c(Object obj, long j11, boolean z11) {
        if (md.f15537h) {
            md.B(obj, j11, z11);
        } else {
            md.C(obj, j11, z11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.ld
    public final float d(Object obj, long j11) {
        return Float.intBitsToFloat(this.f15500a.getInt(obj, j11));
    }

    @Override // com.google.android.gms.internal.measurement.ld
    public final void e(Object obj, long j11, float f11) {
        this.f15500a.putInt(obj, j11, Float.floatToIntBits(f11));
    }

    @Override // com.google.android.gms.internal.measurement.ld
    public final double f(Object obj, long j11) {
        return Double.longBitsToDouble(this.f15500a.getLong(obj, j11));
    }

    @Override // com.google.android.gms.internal.measurement.ld
    public final void g(Object obj, long j11, double d11) {
        this.f15500a.putLong(obj, j11, Double.doubleToLongBits(d11));
    }
}
