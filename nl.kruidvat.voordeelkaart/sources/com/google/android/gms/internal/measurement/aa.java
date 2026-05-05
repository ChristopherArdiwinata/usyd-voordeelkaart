package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class aa extends ea {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15216d;

    aa(byte[] bArr, int i11, int i12) {
        super(bArr);
        fa.j(0, i12, bArr.length);
        this.f15216d = i12;
    }

    @Override // com.google.android.gms.internal.measurement.ea, com.google.android.gms.internal.measurement.fa
    public final byte a(int i11) {
        int i12 = this.f15216d;
        if (((i12 - (i11 + 1)) | i11) >= 0) {
            return this.f15343c[i11];
        }
        if (i11 < 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 11);
            sb2.append("Index < 0: ");
            sb2.append(i11);
            throw new ArrayIndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(i11).length() + 18 + String.valueOf(i12).length());
        sb3.append("Index > length: ");
        sb3.append(i11);
        sb3.append(", ");
        sb3.append(i12);
        throw new ArrayIndexOutOfBoundsException(sb3.toString());
    }

    @Override // com.google.android.gms.internal.measurement.ea, com.google.android.gms.internal.measurement.fa
    final byte b(int i11) {
        return this.f15343c[i11];
    }

    @Override // com.google.android.gms.internal.measurement.ea, com.google.android.gms.internal.measurement.fa
    public final int c() {
        return this.f15216d;
    }

    @Override // com.google.android.gms.internal.measurement.ea
    protected final int l() {
        return 0;
    }
}
