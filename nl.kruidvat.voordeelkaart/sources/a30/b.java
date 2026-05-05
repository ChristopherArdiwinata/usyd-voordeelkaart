package a30;

import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: IterativeMergeSort.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    private static <T> void a(T[] tArr, Comparator<? super T> comparator) {
        Object[] objArr = (Object[]) tArr.clone();
        for (int i11 = 1; i11 < tArr.length; i11 <<= 1) {
            int i12 = 0;
            while (i12 < tArr.length) {
                int i13 = i12 + (i11 << 1);
                b(tArr, objArr, i12, i12 + i11, i13, comparator);
                i12 = i13;
            }
        }
    }

    private static <T> void b(T[] tArr, T[] tArr2, int i11, int i12, int i13, Comparator<? super T> comparator) {
        int i14;
        if (i12 >= tArr.length) {
            return;
        }
        if (i13 > tArr.length) {
            i13 = tArr.length;
        }
        int i15 = i11;
        int i16 = i15;
        int i17 = i12;
        while (i15 < i13) {
            if (i16 == i12) {
                i14 = i17 + 1;
                tArr2[i15] = tArr[i17];
            } else if (i17 != i13 && comparator.compare(tArr[i17], tArr[i16]) < 0) {
                i14 = i17 + 1;
                tArr2[i15] = tArr[i17];
            } else {
                int i18 = i16 + 1;
                tArr2[i15] = tArr[i16];
                i16 = i18;
                i15++;
            }
            i17 = i14;
            i15++;
        }
        System.arraycopy(tArr2, i11, tArr, i11, i13 - i11);
    }

    public static <T> void c(List<T> list, Comparator<? super T> comparator) {
        if (list.size() < 2) {
            return;
        }
        Object[] array = list.toArray();
        a(array, comparator);
        ListIterator<T> listIterator = list.listIterator();
        for (Object obj : array) {
            listIterator.next();
            listIterator.set(obj);
        }
    }
}
