package ch0;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f13048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f13049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f13050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Integer, Integer> f13051d;

    f(int i11) {
        HashMap map = new HashMap();
        this.f13051d = map;
        if (((-65535) & i11) != 1) {
            throw new IllegalArgumentException();
        }
        this.f13048a = i11;
        int i12 = (i11 + 63) >>> 6;
        this.f13049b = i12;
        this.f13050c = i12 * 2;
        b(map, i11);
    }

    private static int a(int i11, int i12, int i13) {
        int i14 = 1;
        while (i13 >= 32) {
            i14 = (int) ((((4294967295L & ((long) (i12 * i14))) * ((long) i11)) + ((long) i14)) >>> 32);
            i13 -= 32;
        }
        if (i13 <= 0) {
            return i14;
        }
        return (int) ((((4294967295L & ((long) ((i12 * i14) & ((-1) >>> (-i13))))) * ((long) i11)) + ((long) i14)) >>> i13);
    }

    private static void b(Map<Integer, Integer> map, int i11) {
        int i12;
        int i13 = i11 - 2;
        int iA = 32 - ti0.e.a(i13);
        int iK = yg0.b.k(-i11);
        for (int i14 = 1; i14 < iA; i14++) {
            int i15 = 1 << (i14 - 1);
            if (i15 >= 64 && !map.containsKey(ti0.e.c(i15))) {
                map.put(ti0.e.c(i15), ti0.e.c(a(i11, iK, i15)));
            }
            int i16 = 1 << i14;
            if ((i13 & i16) != 0 && (i12 = (i16 - 1) & i13) >= 64 && !map.containsKey(ti0.e.c(i12))) {
                map.put(ti0.e.c(i12), ti0.e.c(a(i11, iK, i12)));
            }
        }
    }
}
