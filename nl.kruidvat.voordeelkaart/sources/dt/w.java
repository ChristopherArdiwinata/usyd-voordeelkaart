package dt;

import java.util.Arrays;

/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: classes4.dex */
final class w {
    static <T> T[] a(Object[] objArr, int i11, int i12, T[] tArr) {
        return (T[]) Arrays.copyOfRange(objArr, i11, i12, tArr.getClass());
    }

    static <T> T[] b(T[] tArr, int i11) {
        if (tArr.length != 0) {
            tArr = (T[]) Arrays.copyOf(tArr, 0);
        }
        return (T[]) Arrays.copyOf(tArr, i11);
    }
}
