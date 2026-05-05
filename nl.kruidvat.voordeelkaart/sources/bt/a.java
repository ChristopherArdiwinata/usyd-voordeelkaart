package bt;

/* JADX INFO: compiled from: NumberComparisonHelper.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static int a(double d11, long j11) {
        if (Double.isNaN(d11) || d11 < -9.223372036854776E18d) {
            return -1;
        }
        if (d11 >= 9.223372036854776E18d) {
            return 1;
        }
        int iCompare = Long.compare((long) d11, j11);
        return iCompare != 0 ? iCompare : b(d11, j11);
    }

    public static int b(double d11, double d12) {
        if (d11 < d12) {
            return -1;
        }
        if (d11 > d12) {
            return 1;
        }
        if (d11 == d12) {
            return 0;
        }
        if (Double.isNaN(d12)) {
            return !Double.isNaN(d11) ? 1 : 0;
        }
        return -1;
    }
}
