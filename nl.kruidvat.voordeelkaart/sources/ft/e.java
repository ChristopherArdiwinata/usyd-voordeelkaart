package ft;

/* JADX INFO: compiled from: MathPreconditions.java */
/* JADX INFO: loaded from: classes4.dex */
final class e {
    static int a(String str, int i11) {
        if (i11 > 0) {
            return i11;
        }
        throw new IllegalArgumentException(str + " (" + i11 + ") must be > 0");
    }

    static void b(boolean z11) {
        if (!z11) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }
}
