package ip;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CompactStringObjectMap.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final i f39931d = new i(1, 0, new Object[4]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f39933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f39934c;

    private i(int i11, int i12, Object[] objArr) {
        this.f39932a = i11;
        this.f39933b = i12;
        this.f39934c = objArr;
    }

    private final Object a(String str, int i11, Object obj) {
        if (obj == null) {
            return null;
        }
        int i12 = this.f39932a + 1;
        int i13 = ((i11 >> 1) + i12) << 1;
        Object obj2 = this.f39934c[i13];
        if (str.equals(obj2)) {
            return this.f39934c[i13 + 1];
        }
        if (obj2 != null) {
            int i14 = (i12 + (i12 >> 1)) << 1;
            int i15 = this.f39933b + i14;
            while (i14 < i15) {
                Object obj3 = this.f39934c[i14];
                if (obj3 == str || str.equals(obj3)) {
                    return this.f39934c[i14 + 1];
                }
                i14 += 2;
            }
        }
        return null;
    }

    public static <T> i b(Map<String, T> map) {
        if (map.isEmpty()) {
            return f39931d;
        }
        int iE = e(map.size());
        int i11 = iE - 1;
        int i12 = (iE >> 1) + iE;
        Object[] objArrCopyOf = new Object[i12 * 2];
        int i13 = 0;
        for (Map.Entry<String, T> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                int iHashCode = key.hashCode() & i11;
                int i14 = iHashCode + iHashCode;
                if (objArrCopyOf[i14] != null) {
                    i14 = ((iHashCode >> 1) + iE) << 1;
                    if (objArrCopyOf[i14] != null) {
                        i14 = (i12 << 1) + i13;
                        i13 += 2;
                        if (i14 >= objArrCopyOf.length) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length + 4);
                        }
                    }
                }
                objArrCopyOf[i14] = key;
                objArrCopyOf[i14 + 1] = entry.getValue();
            }
        }
        return new i(i11, i13, objArrCopyOf);
    }

    private static final int e(int i11) {
        if (i11 <= 5) {
            return 8;
        }
        if (i11 <= 12) {
            return 16;
        }
        int i12 = 32;
        while (i12 < i11 + (i11 >> 2)) {
            i12 += i12;
        }
        return i12;
    }

    public Object c(String str) {
        int iHashCode = str.hashCode() & this.f39932a;
        int i11 = iHashCode << 1;
        Object obj = this.f39934c[i11];
        return (obj == str || str.equals(obj)) ? this.f39934c[i11 + 1] : a(str, iHashCode, obj);
    }

    public Object d(String str) {
        int length = this.f39934c.length;
        for (int i11 = 0; i11 < length; i11 += 2) {
            Object obj = this.f39934c[i11];
            if (obj != null && ((String) obj).equalsIgnoreCase(str)) {
                return this.f39934c[i11 + 1];
            }
        }
        return null;
    }

    public List<String> f() {
        int length = this.f39934c.length;
        ArrayList arrayList = new ArrayList(length >> 2);
        for (int i11 = 0; i11 < length; i11 += 2) {
            Object obj = this.f39934c[i11];
            if (obj != null) {
                arrayList.add((String) obj);
            }
        }
        return arrayList;
    }
}
