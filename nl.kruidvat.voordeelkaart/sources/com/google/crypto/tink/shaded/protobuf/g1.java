package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.t;
import com.google.crypto.tink.shaded.protobuf.z;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: SchemaUtil.java */
/* JADX INFO: loaded from: classes4.dex */
final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f18752a = B();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k1<?, ?> f18753b = C(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final k1<?, ?> f18754c = C(true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final k1<?, ?> f18755d = new m1();

    static <UT, UB> UB A(Object obj, int i11, List<Integer> list, z.e eVar, UB ub2, k1<UT, UB> k1Var) {
        if (eVar == null) {
            return ub2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!eVar.isInRange(iIntValue)) {
                    ub2 = (UB) L(obj, i11, iIntValue, ub2, k1Var);
                    it.remove();
                }
            }
            return ub2;
        }
        int size = list.size();
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            Integer num = list.get(i13);
            int iIntValue2 = num.intValue();
            if (eVar.isInRange(iIntValue2)) {
                if (i13 != i12) {
                    list.set(i12, num);
                }
                i12++;
            } else {
                ub2 = (UB) L(obj, i11, iIntValue2, ub2, k1Var);
            }
        }
        if (i12 != size) {
            list.subList(i12, size).clear();
        }
        return ub2;
    }

    private static Class<?> B() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static k1<?, ?> C(boolean z11) {
        try {
            Class<?> clsD = D();
            if (clsD == null) {
                return null;
            }
            return (k1) clsD.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z11));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> D() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static <T, FT extends t.b<FT>> void E(p<FT> pVar, T t11, T t12) {
        t<T> tVarC = pVar.c(t12);
        if (tVarC.m()) {
            return;
        }
        pVar.d(t11).u(tVarC);
    }

    static <T> void F(k0 k0Var, T t11, T t12, long j11) {
        o1.R(t11, j11, k0Var.mergeFrom(o1.C(t11, j11), o1.C(t12, j11)));
    }

    static <T, UT, UB> void G(k1<UT, UB> k1Var, T t11, T t12) {
        k1Var.p(t11, k1Var.k(k1Var.g(t11), k1Var.g(t12)));
    }

    public static k1<?, ?> H() {
        return f18753b;
    }

    public static k1<?, ?> I() {
        return f18754c;
    }

    public static void J(Class<?> cls) {
        Class<?> cls2;
        if (!x.class.isAssignableFrom(cls) && (cls2 = f18752a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
    }

    static boolean K(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static <UT, UB> UB L(Object obj, int i11, int i12, UB ub2, k1<UT, UB> k1Var) {
        if (ub2 == null) {
            ub2 = k1Var.f(obj);
        }
        k1Var.e(ub2, i11, i12);
        return ub2;
    }

    public static k1<?, ?> M() {
        return f18755d;
    }

    public static void N(int i11, List<Boolean> list, r1 r1Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r1Var.writeBoolList(i11, list, z11);
    }

    public static void O(int i11, List<h> list, r1 r1Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r1Var.writeBytesList(i11, list);
    }

    public static void P(int i11, List<Double> list, r1 r1Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r1Var.writeDoubleList(i11, list, z11);
    }

    public static void Q(int i11, List<Integer> list, r1 r1Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r1Var.writeEnumList(i11, list, z11);
    }

    public static void R(int i11, List<Integer> list, r1 r1Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r1Var.writeFixed32List(i11, list, z11);
    }

    public static void S(int i11, List<Long> list, r1 r1Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r1Var.writeFixed64List(i11, list, z11);
    }

    public static void T(int i11, List<Float> list, r1 r1Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r1Var.writeFloatList(i11, list, z11);
    }

    public static void U(int i11, List<?> list, r1 r1Var, e1 e1Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r1Var.f(i11, list, e1Var);
    }

    public static void V(int i11, List<Integer> list, r1 r1Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r1Var.writeInt32List(i11, list, z11);
    }

    public static void W(int i11, List<Long> list, r1 r1Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r1Var.writeInt64List(i11, list, z11);
    }

    public static void X(int i11, List<?> list, r1 r1Var, e1 e1Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r1Var.c(i11, list, e1Var);
    }

    public static void Y(int i11, List<Integer> list, r1 r1Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r1Var.writeSFixed32List(i11, list, z11);
    }

    public static void Z(int i11, List<Long> list, r1 r1Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r1Var.writeSFixed64List(i11, list, z11);
    }

    static int a(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z11 ? CodedOutputStream.T(i11) + CodedOutputStream.C(size) : size * CodedOutputStream.d(i11, true);
    }

    public static void a0(int i11, List<Integer> list, r1 r1Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r1Var.writeSInt32List(i11, list, z11);
    }

    static int b(List<?> list) {
        return list.size();
    }

    public static void b0(int i11, List<Long> list, r1 r1Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r1Var.writeSInt64List(i11, list, z11);
    }

    static int c(int i11, List<h> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = size * CodedOutputStream.T(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            iT += CodedOutputStream.h(list.get(i12));
        }
        return iT;
    }

    public static void c0(int i11, List<String> list, r1 r1Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r1Var.writeStringList(i11, list);
    }

    static int d(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = e(list);
        return z11 ? CodedOutputStream.T(i11) + CodedOutputStream.C(iE) : iE + (size * CodedOutputStream.T(i11));
    }

    public static void d0(int i11, List<Integer> list, r1 r1Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r1Var.writeUInt32List(i11, list, z11);
    }

    static int e(List<Integer> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof y)) {
            int iL = 0;
            while (i11 < size) {
                iL += CodedOutputStream.l(list.get(i11).intValue());
                i11++;
            }
            return iL;
        }
        y yVar = (y) list;
        int iL2 = 0;
        while (i11 < size) {
            iL2 += CodedOutputStream.l(yVar.getInt(i11));
            i11++;
        }
        return iL2;
    }

    public static void e0(int i11, List<Long> list, r1 r1Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        r1Var.writeUInt64List(i11, list, z11);
    }

    static int f(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z11 ? CodedOutputStream.T(i11) + CodedOutputStream.C(size * 4) : size * CodedOutputStream.m(i11, 0);
    }

    static int g(List<?> list) {
        return list.size() * 4;
    }

    static int h(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z11 ? CodedOutputStream.T(i11) + CodedOutputStream.C(size * 8) : size * CodedOutputStream.o(i11, 0L);
    }

    static int i(List<?> list) {
        return list.size() * 8;
    }

    static int j(int i11, List<p0> list, e1 e1Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iS = 0;
        for (int i12 = 0; i12 < size; i12++) {
            iS += CodedOutputStream.s(i11, list.get(i12), e1Var);
        }
        return iS;
    }

    static int k(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL = l(list);
        return z11 ? CodedOutputStream.T(i11) + CodedOutputStream.C(iL) : iL + (size * CodedOutputStream.T(i11));
    }

    static int l(List<Integer> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof y)) {
            int iW = 0;
            while (i11 < size) {
                iW += CodedOutputStream.w(list.get(i11).intValue());
                i11++;
            }
            return iW;
        }
        y yVar = (y) list;
        int iW2 = 0;
        while (i11 < size) {
            iW2 += CodedOutputStream.w(yVar.getInt(i11));
            i11++;
        }
        return iW2;
    }

    static int m(int i11, List<Long> list, boolean z11) {
        if (list.size() == 0) {
            return 0;
        }
        int iN = n(list);
        return z11 ? CodedOutputStream.T(i11) + CodedOutputStream.C(iN) : iN + (list.size() * CodedOutputStream.T(i11));
    }

    static int n(List<Long> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof g0)) {
            int iY = 0;
            while (i11 < size) {
                iY += CodedOutputStream.y(list.get(i11).longValue());
                i11++;
            }
            return iY;
        }
        g0 g0Var = (g0) list;
        int iY2 = 0;
        while (i11 < size) {
            iY2 += CodedOutputStream.y(g0Var.getLong(i11));
            i11++;
        }
        return iY2;
    }

    static int o(int i11, Object obj, e1 e1Var) {
        return obj instanceof c0 ? CodedOutputStream.A(i11, (c0) obj) : CodedOutputStream.F(i11, (p0) obj, e1Var);
    }

    static int p(int i11, List<?> list, e1 e1Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = CodedOutputStream.T(i11) * size;
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = list.get(i12);
            iT += obj instanceof c0 ? CodedOutputStream.B((c0) obj) : CodedOutputStream.H((p0) obj, e1Var);
        }
        return iT;
    }

    static int q(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iR = r(list);
        return z11 ? CodedOutputStream.T(i11) + CodedOutputStream.C(iR) : iR + (size * CodedOutputStream.T(i11));
    }

    static int r(List<Integer> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof y)) {
            int iO = 0;
            while (i11 < size) {
                iO += CodedOutputStream.O(list.get(i11).intValue());
                i11++;
            }
            return iO;
        }
        y yVar = (y) list;
        int iO2 = 0;
        while (i11 < size) {
            iO2 += CodedOutputStream.O(yVar.getInt(i11));
            i11++;
        }
        return iO2;
    }

    static int s(int i11, List<Long> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = t(list);
        return z11 ? CodedOutputStream.T(i11) + CodedOutputStream.C(iT) : iT + (size * CodedOutputStream.T(i11));
    }

    static int t(List<Long> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof g0)) {
            int iQ = 0;
            while (i11 < size) {
                iQ += CodedOutputStream.Q(list.get(i11).longValue());
                i11++;
            }
            return iQ;
        }
        g0 g0Var = (g0) list;
        int iQ2 = 0;
        while (i11 < size) {
            iQ2 += CodedOutputStream.Q(g0Var.getLong(i11));
            i11++;
        }
        return iQ2;
    }

    static int u(int i11, List<?> list) {
        int size = list.size();
        int i12 = 0;
        if (size == 0) {
            return 0;
        }
        int iT = CodedOutputStream.T(i11) * size;
        if (!(list instanceof e0)) {
            while (i12 < size) {
                Object obj = list.get(i12);
                iT += obj instanceof h ? CodedOutputStream.h((h) obj) : CodedOutputStream.S((String) obj);
                i12++;
            }
            return iT;
        }
        e0 e0Var = (e0) list;
        while (i12 < size) {
            Object raw = e0Var.getRaw(i12);
            iT += raw instanceof h ? CodedOutputStream.h((h) raw) : CodedOutputStream.S((String) raw);
            i12++;
        }
        return iT;
    }

    static int v(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iW = w(list);
        return z11 ? CodedOutputStream.T(i11) + CodedOutputStream.C(iW) : iW + (size * CodedOutputStream.T(i11));
    }

    static int w(List<Integer> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof y)) {
            int iV = 0;
            while (i11 < size) {
                iV += CodedOutputStream.V(list.get(i11).intValue());
                i11++;
            }
            return iV;
        }
        y yVar = (y) list;
        int iV2 = 0;
        while (i11 < size) {
            iV2 += CodedOutputStream.V(yVar.getInt(i11));
            i11++;
        }
        return iV2;
    }

    static int x(int i11, List<Long> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = y(list);
        return z11 ? CodedOutputStream.T(i11) + CodedOutputStream.C(iY) : iY + (size * CodedOutputStream.T(i11));
    }

    static int y(List<Long> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof g0)) {
            int iX = 0;
            while (i11 < size) {
                iX += CodedOutputStream.X(list.get(i11).longValue());
                i11++;
            }
            return iX;
        }
        g0 g0Var = (g0) list;
        int iX2 = 0;
        while (i11 < size) {
            iX2 += CodedOutputStream.X(g0Var.getLong(i11));
            i11++;
        }
        return iX2;
    }

    static <UT, UB> UB z(Object obj, int i11, List<Integer> list, z.d<?> dVar, UB ub2, k1<UT, UB> k1Var) {
        if (dVar == null) {
            return ub2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (dVar.findValueByNumber(iIntValue) == null) {
                    ub2 = (UB) L(obj, i11, iIntValue, ub2, k1Var);
                    it.remove();
                }
            }
            return ub2;
        }
        int size = list.size();
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            Integer num = list.get(i13);
            int iIntValue2 = num.intValue();
            if (dVar.findValueByNumber(iIntValue2) != null) {
                if (i13 != i12) {
                    list.set(i12, num);
                }
                i12++;
            } else {
                ub2 = (UB) L(obj, i11, iIntValue2, ub2, k1Var);
            }
        }
        if (i12 != size) {
            list.subList(i12, size).clear();
        }
        return ub2;
    }
}
