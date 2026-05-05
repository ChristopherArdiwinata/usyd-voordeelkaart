package com.google.protobuf;

import com.google.protobuf.b0;
import com.google.protobuf.u;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: SchemaUtil.java */
/* JADX INFO: loaded from: classes4.dex */
final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f20443a = B();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final t1<?, ?> f20444b = C();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final t1<?, ?> f20445c = new v1();

    static <UT, UB> UB A(Object obj, int i11, List<Integer> list, b0.e eVar, UB ub2, t1<UT, UB> t1Var) {
        if (eVar == null) {
            return ub2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!eVar.isInRange(iIntValue)) {
                    ub2 = (UB) J(obj, i11, iIntValue, ub2, t1Var);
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
                ub2 = (UB) J(obj, i11, iIntValue2, ub2, t1Var);
            }
        }
        if (i12 != size) {
            list.subList(i12, size).clear();
        }
        return ub2;
    }

    private static Class<?> B() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static t1<?, ?> C() {
        try {
            Class<?> clsD = D();
            if (clsD == null) {
                return null;
            }
            return (t1) clsD.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> D() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static <T, FT extends u.b<FT>> void E(q<FT> qVar, T t11, T t12) {
        u<T> uVarC = qVar.c(t12);
        if (uVarC.n()) {
            return;
        }
        qVar.d(t11).v(uVarC);
    }

    static <T> void F(p0 p0Var, T t11, T t12, long j11) {
        x1.V(t11, j11, p0Var.mergeFrom(x1.G(t11, j11), x1.G(t12, j11)));
    }

    static <T, UT, UB> void G(t1<UT, UB> t1Var, T t11, T t12) {
        t1Var.p(t11, t1Var.k(t1Var.g(t11), t1Var.g(t12)));
    }

    public static void H(Class<?> cls) {
        Class<?> cls2;
        if (!y.class.isAssignableFrom(cls) && (cls2 = f20443a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
    }

    static boolean I(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static <UT, UB> UB J(Object obj, int i11, int i12, UB ub2, t1<UT, UB> t1Var) {
        if (ub2 == null) {
            ub2 = t1Var.f(obj);
        }
        t1Var.e(ub2, i11, i12);
        return ub2;
    }

    public static t1<?, ?> K() {
        return f20444b;
    }

    public static t1<?, ?> L() {
        return f20445c;
    }

    public static void M(int i11, List<Boolean> list, a2 a2Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        a2Var.writeBoolList(i11, list, z11);
    }

    public static void N(int i11, List<i> list, a2 a2Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        a2Var.writeBytesList(i11, list);
    }

    public static void O(int i11, List<Double> list, a2 a2Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        a2Var.writeDoubleList(i11, list, z11);
    }

    public static void P(int i11, List<Integer> list, a2 a2Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        a2Var.writeEnumList(i11, list, z11);
    }

    public static void Q(int i11, List<Integer> list, a2 a2Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        a2Var.writeFixed32List(i11, list, z11);
    }

    public static void R(int i11, List<Long> list, a2 a2Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        a2Var.writeFixed64List(i11, list, z11);
    }

    public static void S(int i11, List<Float> list, a2 a2Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        a2Var.writeFloatList(i11, list, z11);
    }

    public static void T(int i11, List<?> list, a2 a2Var, m1 m1Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        a2Var.d(i11, list, m1Var);
    }

    public static void U(int i11, List<Integer> list, a2 a2Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        a2Var.writeInt32List(i11, list, z11);
    }

    public static void V(int i11, List<Long> list, a2 a2Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        a2Var.writeInt64List(i11, list, z11);
    }

    public static void W(int i11, List<?> list, a2 a2Var, m1 m1Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        a2Var.a(i11, list, m1Var);
    }

    public static void X(int i11, List<Integer> list, a2 a2Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        a2Var.writeSFixed32List(i11, list, z11);
    }

    public static void Y(int i11, List<Long> list, a2 a2Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        a2Var.writeSFixed64List(i11, list, z11);
    }

    public static void Z(int i11, List<Integer> list, a2 a2Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        a2Var.writeSInt32List(i11, list, z11);
    }

    static int a(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z11 ? CodedOutputStream.V(i11) + CodedOutputStream.D(size) : size * CodedOutputStream.e(i11, true);
    }

    public static void a0(int i11, List<Long> list, a2 a2Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        a2Var.writeSInt64List(i11, list, z11);
    }

    static int b(List<?> list) {
        return list.size();
    }

    public static void b0(int i11, List<String> list, a2 a2Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        a2Var.writeStringList(i11, list);
    }

    static int c(int i11, List<i> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iV = size * CodedOutputStream.V(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            iV += CodedOutputStream.i(list.get(i12));
        }
        return iV;
    }

    public static void c0(int i11, List<Integer> list, a2 a2Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        a2Var.writeUInt32List(i11, list, z11);
    }

    static int d(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = e(list);
        return z11 ? CodedOutputStream.V(i11) + CodedOutputStream.D(iE) : iE + (size * CodedOutputStream.V(i11));
    }

    public static void d0(int i11, List<Long> list, a2 a2Var, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        a2Var.writeUInt64List(i11, list, z11);
    }

    static int e(List<Integer> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof a0)) {
            int iM = 0;
            while (i11 < size) {
                iM += CodedOutputStream.m(list.get(i11).intValue());
                i11++;
            }
            return iM;
        }
        a0 a0Var = (a0) list;
        int iM2 = 0;
        while (i11 < size) {
            iM2 += CodedOutputStream.m(a0Var.getInt(i11));
            i11++;
        }
        return iM2;
    }

    static int f(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z11 ? CodedOutputStream.V(i11) + CodedOutputStream.D(size * 4) : size * CodedOutputStream.n(i11, 0);
    }

    static int g(List<?> list) {
        return list.size() * 4;
    }

    static int h(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z11 ? CodedOutputStream.V(i11) + CodedOutputStream.D(size * 8) : size * CodedOutputStream.p(i11, 0L);
    }

    static int i(List<?> list) {
        return list.size() * 8;
    }

    static int j(int i11, List<u0> list, m1 m1Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = 0;
        for (int i12 = 0; i12 < size; i12++) {
            iT += CodedOutputStream.t(i11, list.get(i12), m1Var);
        }
        return iT;
    }

    static int k(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL = l(list);
        return z11 ? CodedOutputStream.V(i11) + CodedOutputStream.D(iL) : iL + (size * CodedOutputStream.V(i11));
    }

    static int l(List<Integer> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof a0)) {
            int iX = 0;
            while (i11 < size) {
                iX += CodedOutputStream.x(list.get(i11).intValue());
                i11++;
            }
            return iX;
        }
        a0 a0Var = (a0) list;
        int iX2 = 0;
        while (i11 < size) {
            iX2 += CodedOutputStream.x(a0Var.getInt(i11));
            i11++;
        }
        return iX2;
    }

    static int m(int i11, List<Long> list, boolean z11) {
        if (list.size() == 0) {
            return 0;
        }
        int iN = n(list);
        return z11 ? CodedOutputStream.V(i11) + CodedOutputStream.D(iN) : iN + (list.size() * CodedOutputStream.V(i11));
    }

    static int n(List<Long> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof l0)) {
            int iZ = 0;
            while (i11 < size) {
                iZ += CodedOutputStream.z(list.get(i11).longValue());
                i11++;
            }
            return iZ;
        }
        l0 l0Var = (l0) list;
        int iZ2 = 0;
        while (i11 < size) {
            iZ2 += CodedOutputStream.z(l0Var.getLong(i11));
            i11++;
        }
        return iZ2;
    }

    static int o(int i11, Object obj, m1 m1Var) {
        return obj instanceof h0 ? CodedOutputStream.B(i11, (h0) obj) : CodedOutputStream.G(i11, (u0) obj, m1Var);
    }

    static int p(int i11, List<?> list, m1 m1Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iV = CodedOutputStream.V(i11) * size;
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = list.get(i12);
            iV += obj instanceof h0 ? CodedOutputStream.C((h0) obj) : CodedOutputStream.I((u0) obj, m1Var);
        }
        return iV;
    }

    static int q(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iR = r(list);
        return z11 ? CodedOutputStream.V(i11) + CodedOutputStream.D(iR) : iR + (size * CodedOutputStream.V(i11));
    }

    static int r(List<Integer> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof a0)) {
            int iQ = 0;
            while (i11 < size) {
                iQ += CodedOutputStream.Q(list.get(i11).intValue());
                i11++;
            }
            return iQ;
        }
        a0 a0Var = (a0) list;
        int iQ2 = 0;
        while (i11 < size) {
            iQ2 += CodedOutputStream.Q(a0Var.getInt(i11));
            i11++;
        }
        return iQ2;
    }

    static int s(int i11, List<Long> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = t(list);
        return z11 ? CodedOutputStream.V(i11) + CodedOutputStream.D(iT) : iT + (size * CodedOutputStream.V(i11));
    }

    static int t(List<Long> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof l0)) {
            int iS = 0;
            while (i11 < size) {
                iS += CodedOutputStream.S(list.get(i11).longValue());
                i11++;
            }
            return iS;
        }
        l0 l0Var = (l0) list;
        int iS2 = 0;
        while (i11 < size) {
            iS2 += CodedOutputStream.S(l0Var.getLong(i11));
            i11++;
        }
        return iS2;
    }

    static int u(int i11, List<?> list) {
        int size = list.size();
        int i12 = 0;
        if (size == 0) {
            return 0;
        }
        int iV = CodedOutputStream.V(i11) * size;
        if (!(list instanceof j0)) {
            while (i12 < size) {
                Object obj = list.get(i12);
                iV += obj instanceof i ? CodedOutputStream.i((i) obj) : CodedOutputStream.U((String) obj);
                i12++;
            }
            return iV;
        }
        j0 j0Var = (j0) list;
        while (i12 < size) {
            Object raw = j0Var.getRaw(i12);
            iV += raw instanceof i ? CodedOutputStream.i((i) raw) : CodedOutputStream.U((String) raw);
            i12++;
        }
        return iV;
    }

    static int v(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iW = w(list);
        return z11 ? CodedOutputStream.V(i11) + CodedOutputStream.D(iW) : iW + (size * CodedOutputStream.V(i11));
    }

    static int w(List<Integer> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof a0)) {
            int iX = 0;
            while (i11 < size) {
                iX += CodedOutputStream.X(list.get(i11).intValue());
                i11++;
            }
            return iX;
        }
        a0 a0Var = (a0) list;
        int iX2 = 0;
        while (i11 < size) {
            iX2 += CodedOutputStream.X(a0Var.getInt(i11));
            i11++;
        }
        return iX2;
    }

    static int x(int i11, List<Long> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = y(list);
        return z11 ? CodedOutputStream.V(i11) + CodedOutputStream.D(iY) : iY + (size * CodedOutputStream.V(i11));
    }

    static int y(List<Long> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof l0)) {
            int iZ = 0;
            while (i11 < size) {
                iZ += CodedOutputStream.Z(list.get(i11).longValue());
                i11++;
            }
            return iZ;
        }
        l0 l0Var = (l0) list;
        int iZ2 = 0;
        while (i11 < size) {
            iZ2 += CodedOutputStream.Z(l0Var.getLong(i11));
            i11++;
        }
        return iZ2;
    }

    static <UT, UB> UB z(Object obj, int i11, List<Integer> list, b0.d<?> dVar, UB ub2, t1<UT, UB> t1Var) {
        if (dVar == null) {
            return ub2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (dVar.findValueByNumber(iIntValue) == null) {
                    ub2 = (UB) J(obj, i11, iIntValue, ub2, t1Var);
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
                ub2 = (UB) J(obj, i11, iIntValue2, ub2, t1Var);
            }
        }
        if (i12 != size) {
            list.subList(i12, size).clear();
        }
        return ub2;
    }
}
