package com.google.protobuf;

import com.google.protobuf.b0;
import com.google.protobuf.g0;
import com.google.protobuf.u.b;
import com.google.protobuf.u0;
import com.google.protobuf.z1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: FieldSet.java */
/* JADX INFO: loaded from: classes4.dex */
final class u<T extends b<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final u f20486d = new u(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p1<T, Object> f20487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f20488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f20489c;

    /* JADX INFO: compiled from: FieldSet.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f20491b;

        static {
            int[] iArr = new int[z1.b.values().length];
            f20491b = iArr;
            try {
                iArr[z1.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20491b[z1.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20491b[z1.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20491b[z1.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20491b[z1.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20491b[z1.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20491b[z1.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20491b[z1.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f20491b[z1.b.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f20491b[z1.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f20491b[z1.b.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f20491b[z1.b.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f20491b[z1.b.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f20491b[z1.b.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f20491b[z1.b.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f20491b[z1.b.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f20491b[z1.b.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f20491b[z1.b.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[z1.c.values().length];
            f20490a = iArr2;
            try {
                iArr2[z1.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f20490a[z1.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f20490a[z1.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f20490a[z1.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f20490a[z1.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f20490a[z1.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f20490a[z1.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f20490a[z1.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f20490a[z1.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: compiled from: FieldSet.java */
    public interface b<T extends b<T>> extends Comparable<T> {
        u0.a A(u0.a aVar, u0 u0Var);

        z1.c getLiteJavaType();

        z1.b getLiteType();

        int getNumber();

        boolean isPacked();

        boolean isRepeated();
    }

    private u() {
        this.f20487a = p1.s(16);
    }

    static void A(CodedOutputStream codedOutputStream, z1.b bVar, int i11, Object obj) throws IOException {
        if (bVar == z1.b.GROUP) {
            codedOutputStream.A0(i11, (u0) obj);
        } else {
            codedOutputStream.W0(i11, m(bVar, false));
            B(codedOutputStream, bVar, obj);
        }
    }

    static void B(CodedOutputStream codedOutputStream, z1.b bVar, Object obj) throws IOException {
        switch (a.f20491b[bVar.ordinal()]) {
            case 1:
                codedOutputStream.r0(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.z0(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.H0(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.a1(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.F0(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.x0(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.v0(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.l0(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.C0((u0) obj);
                break;
            case 10:
                codedOutputStream.J0((u0) obj);
                break;
            case 11:
                if (!(obj instanceof i)) {
                    codedOutputStream.V0((String) obj);
                } else {
                    codedOutputStream.p0((i) obj);
                }
                break;
            case 12:
                if (!(obj instanceof i)) {
                    codedOutputStream.m0((byte[]) obj);
                } else {
                    codedOutputStream.p0((i) obj);
                }
                break;
            case 13:
                codedOutputStream.Y0(((Integer) obj).intValue());
                break;
            case 14:
                codedOutputStream.N0(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.P0(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.R0(((Integer) obj).intValue());
                break;
            case 17:
                codedOutputStream.T0(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof b0.c)) {
                    codedOutputStream.t0(((Integer) obj).intValue());
                } else {
                    codedOutputStream.t0(((b0.c) obj).getNumber());
                }
                break;
        }
    }

    private static Object c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    static int d(z1.b bVar, int i11, Object obj) {
        int iV = CodedOutputStream.V(i11);
        if (bVar == z1.b.GROUP) {
            iV *= 2;
        }
        return iV + e(bVar, obj);
    }

    static int e(z1.b bVar, Object obj) {
        switch (a.f20491b[bVar.ordinal()]) {
            case 1:
                return CodedOutputStream.k(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.s(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.z(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.Z(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.x(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.q(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.o(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.f(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.u((u0) obj);
            case 10:
                return obj instanceof g0 ? CodedOutputStream.C((g0) obj) : CodedOutputStream.H((u0) obj);
            case 11:
                return obj instanceof i ? CodedOutputStream.i((i) obj) : CodedOutputStream.U((String) obj);
            case 12:
                return obj instanceof i ? CodedOutputStream.i((i) obj) : CodedOutputStream.g((byte[]) obj);
            case 13:
                return CodedOutputStream.X(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.M(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.O(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.Q(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.S(((Long) obj).longValue());
            case 18:
                return obj instanceof b0.c ? CodedOutputStream.m(((b0.c) obj).getNumber()) : CodedOutputStream.m(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int f(b<?> bVar, Object obj) {
        z1.b liteType = bVar.getLiteType();
        int number = bVar.getNumber();
        if (!bVar.isRepeated()) {
            return d(liteType, number, obj);
        }
        List list = (List) obj;
        int iD = 0;
        if (!bVar.isPacked()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iD += d(liteType, number, it.next());
            }
            return iD;
        }
        if (list.isEmpty()) {
            return 0;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            iD += e(liteType, it2.next());
        }
        return CodedOutputStream.V(number) + iD + CodedOutputStream.X(iD);
    }

    public static <T extends b<T>> u<T> h() {
        return f20486d;
    }

    private int k(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        return (key.getLiteJavaType() != z1.c.MESSAGE || key.isRepeated() || key.isPacked()) ? f(key, value) : value instanceof g0 ? CodedOutputStream.A(entry.getKey().getNumber(), (g0) value) : CodedOutputStream.E(entry.getKey().getNumber(), (u0) value);
    }

    static int m(z1.b bVar, boolean z11) {
        if (z11) {
            return 2;
        }
        return bVar.b();
    }

    private static <T extends b<T>> boolean q(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.getLiteJavaType() != z1.c.MESSAGE) {
            return true;
        }
        if (!key.isRepeated()) {
            return r(entry.getValue());
        }
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            if (!r(it.next())) {
                return false;
            }
        }
        return true;
    }

    private static boolean r(Object obj) {
        if (obj instanceof v0) {
            return ((v0) obj).isInitialized();
        }
        if (obj instanceof g0) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static boolean s(z1.b bVar, Object obj) {
        b0.a(obj);
        switch (a.f20490a[bVar.a().ordinal()]) {
            case 7:
                if ((obj instanceof i) || (obj instanceof byte[])) {
                }
                break;
            case 8:
                if ((obj instanceof Integer) || (obj instanceof b0.c)) {
                }
                break;
            case 9:
                if ((obj instanceof u0) || (obj instanceof g0)) {
                }
                break;
        }
        return false;
    }

    private void w(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof g0) {
            value = ((g0) value).f();
        }
        if (key.isRepeated()) {
            Object objI = i(key);
            if (objI == null) {
                objI = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objI).add(c(it.next()));
            }
            this.f20487a.t(key, objI);
            return;
        }
        if (key.getLiteJavaType() != z1.c.MESSAGE) {
            this.f20487a.t(key, c(value));
            return;
        }
        Object objI2 = i(key);
        if (objI2 == null) {
            this.f20487a.t(key, c(value));
        } else {
            this.f20487a.t(key, key.A(((u0) objI2).toBuilder(), (u0) value).build());
        }
    }

    public static <T extends b<T>> u<T> x() {
        return new u<>();
    }

    private void z(T t11, Object obj) {
        if (!s(t11.getLiteType(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t11.getNumber()), t11.getLiteType().a(), obj.getClass().getName()));
        }
    }

    public void a(T t11, Object obj) {
        List arrayList;
        if (!t11.isRepeated()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        z(t11, obj);
        Object objI = i(t11);
        if (objI == null) {
            arrayList = new ArrayList();
            this.f20487a.t(t11, arrayList);
        } else {
            arrayList = (List) objI;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u<T> clone() {
        u<T> uVarX = x();
        for (int i11 = 0; i11 < this.f20487a.m(); i11++) {
            Map.Entry<K, Object> entryL = this.f20487a.l(i11);
            uVarX.y((b) entryL.getKey(), entryL.getValue());
        }
        Iterator it = this.f20487a.o().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            uVarX.y((b) entry.getKey(), entry.getValue());
        }
        uVarX.f20489c = this.f20489c;
        return uVarX;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u) {
            return this.f20487a.equals(((u) obj).f20487a);
        }
        return false;
    }

    Iterator<Map.Entry<T, Object>> g() {
        return this.f20489c ? new g0.c(this.f20487a.j().iterator()) : this.f20487a.j().iterator();
    }

    public int hashCode() {
        return this.f20487a.hashCode();
    }

    public Object i(T t11) {
        Object obj = this.f20487a.get(t11);
        return obj instanceof g0 ? ((g0) obj).f() : obj;
    }

    public int j() {
        int iK = 0;
        for (int i11 = 0; i11 < this.f20487a.m(); i11++) {
            iK += k(this.f20487a.l(i11));
        }
        Iterator it = this.f20487a.o().iterator();
        while (it.hasNext()) {
            iK += k((Map.Entry) it.next());
        }
        return iK;
    }

    public int l() {
        int iF = 0;
        for (int i11 = 0; i11 < this.f20487a.m(); i11++) {
            Map.Entry<K, Object> entryL = this.f20487a.l(i11);
            iF += f((b) entryL.getKey(), entryL.getValue());
        }
        Iterator it = this.f20487a.o().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iF += f((b) entry.getKey(), entry.getValue());
        }
        return iF;
    }

    boolean n() {
        return this.f20487a.isEmpty();
    }

    public boolean o() {
        return this.f20488b;
    }

    public boolean p() {
        for (int i11 = 0; i11 < this.f20487a.m(); i11++) {
            if (!q(this.f20487a.l(i11))) {
                return false;
            }
        }
        Iterator it = this.f20487a.o().iterator();
        while (it.hasNext()) {
            if (!q((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator<Map.Entry<T, Object>> t() {
        return this.f20489c ? new g0.c(this.f20487a.entrySet().iterator()) : this.f20487a.entrySet().iterator();
    }

    public void u() {
        if (this.f20488b) {
            return;
        }
        for (int i11 = 0; i11 < this.f20487a.m(); i11++) {
            Map.Entry<K, Object> entryL = this.f20487a.l(i11);
            if (entryL.getValue() instanceof y) {
                ((y) entryL.getValue()).H();
            }
        }
        this.f20487a.r();
        this.f20488b = true;
    }

    public void v(u<T> uVar) {
        for (int i11 = 0; i11 < uVar.f20487a.m(); i11++) {
            w(uVar.f20487a.l(i11));
        }
        Iterator it = uVar.f20487a.o().iterator();
        while (it.hasNext()) {
            w((Map.Entry) it.next());
        }
    }

    public void y(T t11, Object obj) {
        if (!t11.isRepeated()) {
            z(t11, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                z(t11, it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof g0) {
            this.f20489c = true;
        }
        this.f20487a.t(t11, obj);
    }

    private u(boolean z11) {
        this(p1.s(0));
        u();
    }

    private u(p1<T, Object> p1Var) {
        this.f20487a = p1Var;
        u();
    }
}
