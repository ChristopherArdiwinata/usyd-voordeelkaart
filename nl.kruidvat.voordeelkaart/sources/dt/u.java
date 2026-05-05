package dt;

/* JADX INFO: compiled from: ObjectArrays.java */
/* JADX INFO: loaded from: classes4.dex */
public final class u {
    static Object a(Object obj, int i11) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("at index " + i11);
    }

    static Object[] b(Object... objArr) {
        c(objArr, objArr.length);
        return objArr;
    }

    static Object[] c(Object[] objArr, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            a(objArr[i12], i12);
        }
        return objArr;
    }

    public static <T> T[] d(T[] tArr, int i11) {
        return (T[]) w.b(tArr, i11);
    }
}
