package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.b0;
import com.google.crypto.tink.shaded.protobuf.p0;
import com.google.crypto.tink.shaded.protobuf.q1;
import com.google.crypto.tink.shaded.protobuf.t.b;
import com.google.crypto.tink.shaded.protobuf.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: FieldSet.java */
/* JADX INFO: loaded from: classes4.dex */
final class t<T extends b<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final t f18905d = new t(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h1<T, Object> f18906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f18907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f18908c;

    /* JADX INFO: compiled from: FieldSet.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f18910b;

        static {
            int[] iArr = new int[q1.b.values().length];
            f18910b = iArr;
            try {
                iArr[q1.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18910b[q1.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18910b[q1.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18910b[q1.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18910b[q1.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18910b[q1.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f18910b[q1.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f18910b[q1.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f18910b[q1.b.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f18910b[q1.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f18910b[q1.b.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f18910b[q1.b.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f18910b[q1.b.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f18910b[q1.b.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f18910b[q1.b.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f18910b[q1.b.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f18910b[q1.b.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f18910b[q1.b.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[q1.c.values().length];
            f18909a = iArr2;
            try {
                iArr2[q1.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f18909a[q1.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f18909a[q1.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f18909a[q1.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f18909a[q1.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f18909a[q1.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f18909a[q1.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f18909a[q1.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f18909a[q1.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: compiled from: FieldSet.java */
    public interface b<T extends b<T>> extends Comparable<T> {
        p0.a I(p0.a aVar, p0 p0Var);

        q1.c getLiteJavaType();

        q1.b getLiteType();

        int getNumber();

        boolean isPacked();

        boolean isRepeated();
    }

    private t() {
        this.f18906a = h1.s(16);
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

    static int d(q1.b bVar, int i11, Object obj) {
        int iT = CodedOutputStream.T(i11);
        if (bVar == q1.b.GROUP) {
            iT *= 2;
        }
        return iT + e(bVar, obj);
    }

    static int e(q1.b bVar, Object obj) {
        switch (a.f18910b[bVar.ordinal()]) {
            case 1:
                return CodedOutputStream.j(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.r(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.y(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.X(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.w(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.p(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.n(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.e(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.t((p0) obj);
            case 10:
                return obj instanceof b0 ? CodedOutputStream.B((b0) obj) : CodedOutputStream.G((p0) obj);
            case 11:
                return obj instanceof h ? CodedOutputStream.h((h) obj) : CodedOutputStream.S((String) obj);
            case 12:
                return obj instanceof h ? CodedOutputStream.h((h) obj) : CodedOutputStream.f((byte[]) obj);
            case 13:
                return CodedOutputStream.V(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.K(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.M(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.O(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.Q(((Long) obj).longValue());
            case 18:
                return obj instanceof z.c ? CodedOutputStream.l(((z.c) obj).getNumber()) : CodedOutputStream.l(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int f(b<?> bVar, Object obj) {
        q1.b liteType = bVar.getLiteType();
        int number = bVar.getNumber();
        if (!bVar.isRepeated()) {
            return d(liteType, number, obj);
        }
        int iD = 0;
        if (bVar.isPacked()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iD += e(liteType, it.next());
            }
            return CodedOutputStream.T(number) + iD + CodedOutputStream.V(iD);
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            iD += d(liteType, number, it2.next());
        }
        return iD;
    }

    public static <T extends b<T>> t<T> h() {
        return f18905d;
    }

    private int k(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        return (key.getLiteJavaType() != q1.c.MESSAGE || key.isRepeated() || key.isPacked()) ? f(key, value) : value instanceof b0 ? CodedOutputStream.z(entry.getKey().getNumber(), (b0) value) : CodedOutputStream.D(entry.getKey().getNumber(), (p0) value);
    }

    private static <T extends b<T>> boolean p(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.getLiteJavaType() != q1.c.MESSAGE) {
            return true;
        }
        if (!key.isRepeated()) {
            return q(entry.getValue());
        }
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            if (!q(it.next())) {
                return false;
            }
        }
        return true;
    }

    private static boolean q(Object obj) {
        if (obj instanceof q0) {
            return ((q0) obj).isInitialized();
        }
        if (obj instanceof b0) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static boolean r(q1.b bVar, Object obj) {
        z.a(obj);
        switch (a.f18909a[bVar.a().ordinal()]) {
            case 7:
                if ((obj instanceof h) || (obj instanceof byte[])) {
                }
                break;
            case 8:
                if ((obj instanceof Integer) || (obj instanceof z.c)) {
                }
                break;
            case 9:
                if ((obj instanceof p0) || (obj instanceof b0)) {
                }
                break;
        }
        return false;
    }

    private void v(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof b0) {
            value = ((b0) value).f();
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
            this.f18906a.t(key, objI);
            return;
        }
        if (key.getLiteJavaType() != q1.c.MESSAGE) {
            this.f18906a.t(key, c(value));
            return;
        }
        Object objI2 = i(key);
        if (objI2 == null) {
            this.f18906a.t(key, c(value));
        } else {
            this.f18906a.t(key, key.I(((p0) objI2).toBuilder(), (p0) value).build());
        }
    }

    public static <T extends b<T>> t<T> w() {
        return new t<>();
    }

    private void y(T t11, Object obj) {
        if (!r(t11.getLiteType(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t11.getNumber()), t11.getLiteType().a(), obj.getClass().getName()));
        }
    }

    public void a(T t11, Object obj) {
        List arrayList;
        if (!t11.isRepeated()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        y(t11, obj);
        Object objI = i(t11);
        if (objI == null) {
            arrayList = new ArrayList();
            this.f18906a.t(t11, arrayList);
        } else {
            arrayList = (List) objI;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t<T> clone() {
        t<T> tVarW = w();
        for (int i11 = 0; i11 < this.f18906a.m(); i11++) {
            Map.Entry<K, Object> entryL = this.f18906a.l(i11);
            tVarW.x((b) entryL.getKey(), entryL.getValue());
        }
        Iterator it = this.f18906a.o().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            tVarW.x((b) entry.getKey(), entry.getValue());
        }
        tVarW.f18908c = this.f18908c;
        return tVarW;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            return this.f18906a.equals(((t) obj).f18906a);
        }
        return false;
    }

    Iterator<Map.Entry<T, Object>> g() {
        return this.f18908c ? new b0.c(this.f18906a.j().iterator()) : this.f18906a.j().iterator();
    }

    public int hashCode() {
        return this.f18906a.hashCode();
    }

    public Object i(T t11) {
        Object obj = this.f18906a.get(t11);
        return obj instanceof b0 ? ((b0) obj).f() : obj;
    }

    public int j() {
        int iK = 0;
        for (int i11 = 0; i11 < this.f18906a.m(); i11++) {
            iK += k(this.f18906a.l(i11));
        }
        Iterator it = this.f18906a.o().iterator();
        while (it.hasNext()) {
            iK += k((Map.Entry) it.next());
        }
        return iK;
    }

    public int l() {
        int iF = 0;
        for (int i11 = 0; i11 < this.f18906a.m(); i11++) {
            Map.Entry<K, Object> entryL = this.f18906a.l(i11);
            iF += f((b) entryL.getKey(), entryL.getValue());
        }
        Iterator it = this.f18906a.o().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iF += f((b) entry.getKey(), entry.getValue());
        }
        return iF;
    }

    boolean m() {
        return this.f18906a.isEmpty();
    }

    public boolean n() {
        return this.f18907b;
    }

    public boolean o() {
        for (int i11 = 0; i11 < this.f18906a.m(); i11++) {
            if (!p(this.f18906a.l(i11))) {
                return false;
            }
        }
        Iterator it = this.f18906a.o().iterator();
        while (it.hasNext()) {
            if (!p((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator<Map.Entry<T, Object>> s() {
        return this.f18908c ? new b0.c(this.f18906a.entrySet().iterator()) : this.f18906a.entrySet().iterator();
    }

    public void t() {
        if (this.f18907b) {
            return;
        }
        for (int i11 = 0; i11 < this.f18906a.m(); i11++) {
            Map.Entry<K, Object> entryL = this.f18906a.l(i11);
            if (entryL.getValue() instanceof x) {
                ((x) entryL.getValue()).y();
            }
        }
        this.f18906a.r();
        this.f18907b = true;
    }

    public void u(t<T> tVar) {
        for (int i11 = 0; i11 < tVar.f18906a.m(); i11++) {
            v(tVar.f18906a.l(i11));
        }
        Iterator it = tVar.f18906a.o().iterator();
        while (it.hasNext()) {
            v((Map.Entry) it.next());
        }
    }

    public void x(T t11, Object obj) {
        if (!t11.isRepeated()) {
            y(t11, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                y(t11, it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof b0) {
            this.f18908c = true;
        }
        this.f18906a.t(t11, obj);
    }

    private t(boolean z11) {
        this(h1.s(0));
        t();
    }

    private t(h1<T, Object> h1Var) {
        this.f18906a = h1Var;
        t();
    }
}
