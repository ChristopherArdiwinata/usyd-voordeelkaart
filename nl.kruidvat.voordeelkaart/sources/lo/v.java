package lo;

/* JADX INFO: compiled from: JavaDoubleBitsFromCharSequence.java */
/* JADX INFO: loaded from: classes.dex */
final class v extends d {
    @Override // lo.d
    long c() {
        return Double.doubleToRawLongBits(Double.NaN);
    }

    @Override // lo.d
    long d() {
        return Double.doubleToRawLongBits(Double.NEGATIVE_INFINITY);
    }

    @Override // lo.d
    long i() {
        return Double.doubleToRawLongBits(Double.POSITIVE_INFINITY);
    }

    @Override // lo.d
    long k(CharSequence charSequence, int i11, int i12, boolean z11, long j11, int i13, boolean z12, int i14) {
        double dA = g.a(z11, j11, i13, z12, i14);
        if (Double.isNaN(dA)) {
            dA = Double.parseDouble(charSequence.subSequence(i11, i12).toString());
        }
        return Double.doubleToRawLongBits(dA);
    }

    @Override // lo.d
    long l(CharSequence charSequence, int i11, int i12, boolean z11, long j11, int i13, boolean z12, int i14) {
        double dC = g.c(z11, j11, i13, z12, i14);
        if (Double.isNaN(dC)) {
            dC = Double.parseDouble(charSequence.subSequence(i11, i12).toString());
        }
        return Double.doubleToRawLongBits(dC);
    }
}
