package lh0;

/* JADX INFO: loaded from: classes6.dex */
class k {
    public static short a(short s11) {
        return (short) (s11 - ((short) (((short) ((((short) 20159) * s11) >> 26)) * 3329)));
    }

    public static short b(short s11) {
        short s12 = (short) (s11 - 3329);
        return (short) (s12 + ((s12 >> 15) & 3329));
    }

    public static short c(int i11) {
        return (short) ((i11 - (((short) (62209 * i11)) * 3329)) >> 16);
    }
}
