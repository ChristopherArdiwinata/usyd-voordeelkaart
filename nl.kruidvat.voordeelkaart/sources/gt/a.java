package gt;

/* JADX INFO: compiled from: Ints.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends b {
    public static int a(long j11) {
        if (j11 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j11 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j11;
    }
}
