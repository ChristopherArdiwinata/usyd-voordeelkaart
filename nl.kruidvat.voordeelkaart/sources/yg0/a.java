package yg0;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static int a(int i11) {
        int i12 = i11 & 65535;
        int i13 = (i12 | (i12 << 8)) & 16711935;
        int i14 = (i13 | (i13 << 4)) & 252645135;
        int i15 = (i14 | (i14 << 2)) & 858993459;
        return (i15 | (i15 << 1)) & 1431655765;
    }
}
