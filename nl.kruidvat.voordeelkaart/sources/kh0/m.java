package kh0;

/* JADX INFO: loaded from: classes6.dex */
class m {
    public static int[] a(int i11) {
        int i12 = (i11 + 4095) >> 13;
        return new int[]{i12, i11 - (i12 << 13)};
    }
}
