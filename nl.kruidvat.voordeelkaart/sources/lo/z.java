package lo;

/* JADX INFO: compiled from: JavaFloatBitsFromCharSequence.java */
/* JADX INFO: loaded from: classes.dex */
final class z extends d {
    @Override // lo.d
    long c() {
        return Float.floatToRawIntBits(Float.NaN);
    }

    @Override // lo.d
    long d() {
        return Float.floatToRawIntBits(Float.NEGATIVE_INFINITY);
    }

    @Override // lo.d
    long i() {
        return Float.floatToRawIntBits(Float.POSITIVE_INFINITY);
    }

    @Override // lo.d
    long k(CharSequence charSequence, int i11, int i12, boolean z11, long j11, int i13, boolean z12, int i14) {
        float fA = i.a(z11, j11, i13, z12, i14);
        if (Float.isNaN(fA)) {
            fA = Float.parseFloat(charSequence.subSequence(i11, i12).toString());
        }
        return Float.floatToRawIntBits(fA);
    }

    @Override // lo.d
    long l(CharSequence charSequence, int i11, int i12, boolean z11, long j11, int i13, boolean z12, int i14) {
        float fB = i.b(z11, j11, i13, z12, i14);
        if (Float.isNaN(fB)) {
            fB = Float.parseFloat(charSequence.subSequence(i11, i12).toString());
        }
        return Float.floatToRawIntBits(fB);
    }
}
