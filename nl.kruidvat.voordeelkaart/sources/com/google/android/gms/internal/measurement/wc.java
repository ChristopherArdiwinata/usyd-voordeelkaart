package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class wc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final fd f15745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f15746b = 0;

    static {
        int i11 = rc.f15629d;
        f15745a = new hd();
    }

    static int A(List list) {
        return list.size() * 4;
    }

    static int B(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (ja.G(i11 << 3) + 4);
    }

    static int C(List list) {
        return list.size() * 8;
    }

    static int D(int i11, List list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (ja.G(i11 << 3) + 8);
    }

    static int E(int i11, Object obj, uc ucVar) {
        int i12 = i11 << 3;
        if (!(obj instanceof sb)) {
            return ja.G(i12) + ja.d((jc) obj, ucVar);
        }
        int iG = ja.G(i12);
        int iB = ((sb) obj).b();
        return iG + ja.G(iB) + iB;
    }

    public static fd a() {
        return f15745a;
    }

    static boolean b(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static void c(pa paVar, Object obj, Object obj2) {
        if (((ab) obj2).zzb.f15682a.isEmpty()) {
            return;
        }
        throw null;
    }

    static void d(fd fdVar, Object obj, Object obj2) {
        db dbVar = (db) obj;
        gd gdVarC = dbVar.zzc;
        gd gdVar = ((db) obj2).zzc;
        if (!gd.a().equals(gdVar)) {
            if (gd.a().equals(gdVarC)) {
                gdVarC = gd.c(gdVarC, gdVar);
            } else {
                gdVarC.l(gdVar);
            }
        }
        dbVar.zzc = gdVarC;
    }

    static Object e(Object obj, int i11, int i12, Object obj2, fd fdVar) {
        if (obj2 == null) {
            obj2 = fdVar.a(obj);
        }
        ((gd) obj2).k(i11 << 3, Long.valueOf(i12));
        return obj2;
    }

    public static void f(int i11, List list, sd sdVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        sdVar.A(i11, list, z11);
    }

    public static void g(int i11, List list, sd sdVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        sdVar.C(i11, list, z11);
    }

    public static void h(int i11, List list, sd sdVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        sdVar.t(i11, list, z11);
    }

    public static void i(int i11, List list, sd sdVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        sdVar.s(i11, list, z11);
    }

    public static void j(int i11, List list, sd sdVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        sdVar.k(i11, list, z11);
    }

    public static void k(int i11, List list, sd sdVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        sdVar.f(i11, list, z11);
    }

    public static void l(int i11, List list, sd sdVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        sdVar.w(i11, list, z11);
    }

    public static void m(int i11, List list, sd sdVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        sdVar.L(i11, list, z11);
    }

    public static void n(int i11, List list, sd sdVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        sdVar.z(i11, list, z11);
    }

    public static void o(int i11, List list, sd sdVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        sdVar.l(i11, list, z11);
    }

    public static void p(int i11, List list, sd sdVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        sdVar.H(i11, list, z11);
    }

    public static void q(int i11, List list, sd sdVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        sdVar.v(i11, list, z11);
    }

    public static void r(int i11, List list, sd sdVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        sdVar.K(i11, list, z11);
    }

    public static void s(int i11, List list, sd sdVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        sdVar.G(i11, list, z11);
    }

    static int t(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof xb)) {
            int iA = 0;
            while (i11 < size) {
                iA += ja.a(((Long) list.get(i11)).longValue());
                i11++;
            }
            return iA;
        }
        xb xbVar = (xb) list;
        int iA2 = 0;
        while (i11 < size) {
            iA2 += ja.a(xbVar.S(i11));
            i11++;
        }
        return iA2;
    }

    static int u(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof xb)) {
            int iA = 0;
            while (i11 < size) {
                iA += ja.a(((Long) list.get(i11)).longValue());
                i11++;
            }
            return iA;
        }
        xb xbVar = (xb) list;
        int iA2 = 0;
        while (i11 < size) {
            iA2 += ja.a(xbVar.S(i11));
            i11++;
        }
        return iA2;
    }

    static int v(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof xb)) {
            int iA = 0;
            while (i11 < size) {
                long jLongValue = ((Long) list.get(i11)).longValue();
                iA += ja.a((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i11++;
            }
            return iA;
        }
        xb xbVar = (xb) list;
        int iA2 = 0;
        while (i11 < size) {
            long jS = xbVar.S(i11);
            iA2 += ja.a((jS >> 63) ^ (jS + jS));
            i11++;
        }
        return iA2;
    }

    static int w(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof eb)) {
            int iA = 0;
            while (i11 < size) {
                iA += ja.a(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iA;
        }
        eb ebVar = (eb) list;
        int iA2 = 0;
        while (i11 < size) {
            iA2 += ja.a(ebVar.c(i11));
            i11++;
        }
        return iA2;
    }

    static int x(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof eb)) {
            int iA = 0;
            while (i11 < size) {
                iA += ja.a(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iA;
        }
        eb ebVar = (eb) list;
        int iA2 = 0;
        while (i11 < size) {
            iA2 += ja.a(ebVar.c(i11));
            i11++;
        }
        return iA2;
    }

    static int y(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof eb)) {
            int iG = 0;
            while (i11 < size) {
                iG += ja.G(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iG;
        }
        eb ebVar = (eb) list;
        int iG2 = 0;
        while (i11 < size) {
            iG2 += ja.G(ebVar.c(i11));
            i11++;
        }
        return iG2;
    }

    static int z(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof eb)) {
            int iG = 0;
            while (i11 < size) {
                int iIntValue = ((Integer) list.get(i11)).intValue();
                iG += ja.G((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i11++;
            }
            return iG;
        }
        eb ebVar = (eb) list;
        int iG2 = 0;
        while (i11 < size) {
            int iC = ebVar.c(i11);
            iG2 += ja.G((iC >> 31) ^ (iC + iC));
            i11++;
        }
        return iG2;
    }
}
