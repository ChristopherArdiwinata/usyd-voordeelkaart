package androidx.glance.appwidget.protobuf;

import androidx.glance.appwidget.protobuf.a0;
import androidx.glance.appwidget.protobuf.p0;
import androidx.glance.appwidget.protobuf.p1;
import androidx.glance.appwidget.protobuf.s.b;
import androidx.glance.appwidget.protobuf.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: FieldSet.java */
/* JADX INFO: loaded from: classes3.dex */
final class s<T extends b<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final s<?> f7493d = new s<>(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h1<T, Object> f7494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f7495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7496c;

    /* JADX INFO: compiled from: FieldSet.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7497a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f7498b;

        static {
            int[] iArr = new int[p1.b.values().length];
            f7498b = iArr;
            try {
                iArr[p1.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7498b[p1.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7498b[p1.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7498b[p1.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7498b[p1.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7498b[p1.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7498b[p1.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7498b[p1.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7498b[p1.b.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7498b[p1.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f7498b[p1.b.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f7498b[p1.b.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f7498b[p1.b.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f7498b[p1.b.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f7498b[p1.b.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f7498b[p1.b.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f7498b[p1.b.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f7498b[p1.b.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[p1.c.values().length];
            f7497a = iArr2;
            try {
                iArr2[p1.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f7497a[p1.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f7497a[p1.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f7497a[p1.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f7497a[p1.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f7497a[p1.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f7497a[p1.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f7497a[p1.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f7497a[p1.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: compiled from: FieldSet.java */
    public interface b<T extends b<T>> extends Comparable<T> {
        p0.a a0(p0.a aVar, p0 p0Var);

        p1.c getLiteJavaType();

        p1.b getLiteType();

        int getNumber();

        boolean isPacked();

        boolean isRepeated();
    }

    private s() {
        this.f7494a = h1.s();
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

    static int d(p1.b bVar, int i11, Object obj) {
        int iU = CodedOutputStream.U(i11);
        if (bVar == p1.b.GROUP) {
            iU *= 2;
        }
        return iU + e(bVar, obj);
    }

    static int e(p1.b bVar, Object obj) {
        switch (a.f7498b[bVar.ordinal()]) {
            case 1:
                return CodedOutputStream.j(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.r(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.y(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.Y(((Long) obj).longValue());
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
                return obj instanceof a0 ? CodedOutputStream.B((a0) obj) : CodedOutputStream.G((p0) obj);
            case 11:
                return obj instanceof g ? CodedOutputStream.h((g) obj) : CodedOutputStream.T((String) obj);
            case 12:
                return obj instanceof g ? CodedOutputStream.h((g) obj) : CodedOutputStream.f((byte[]) obj);
            case 13:
                return CodedOutputStream.W(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.L(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.N(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.P(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.R(((Long) obj).longValue());
            case 18:
                return obj instanceof y.a ? CodedOutputStream.l(((y.a) obj).getNumber()) : CodedOutputStream.l(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int f(b<?> bVar, Object obj) {
        p1.b liteType = bVar.getLiteType();
        int number = bVar.getNumber();
        if (!bVar.isRepeated()) {
            return d(liteType, number, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i11 = 0;
        if (!bVar.isPacked()) {
            int iD = 0;
            while (i11 < size) {
                iD += d(liteType, number, list.get(i11));
                i11++;
            }
            return iD;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iE = 0;
        while (i11 < size) {
            iE += e(liteType, list.get(i11));
            i11++;
        }
        return CodedOutputStream.U(number) + iE + CodedOutputStream.W(iE);
    }

    public static <T extends b<T>> s<T> h() {
        return (s<T>) f7493d;
    }

    private int k(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        return (key.getLiteJavaType() != p1.c.MESSAGE || key.isRepeated() || key.isPacked()) ? f(key, value) : value instanceof a0 ? CodedOutputStream.z(entry.getKey().getNumber(), (a0) value) : CodedOutputStream.D(entry.getKey().getNumber(), (p0) value);
    }

    private static <T extends b<T>> boolean p(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.getLiteJavaType() != p1.c.MESSAGE) {
            return true;
        }
        if (!key.isRepeated()) {
            return q(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!q(list.get(i11))) {
                return false;
            }
        }
        return true;
    }

    private static boolean q(Object obj) {
        if (obj instanceof q0) {
            return ((q0) obj).isInitialized();
        }
        if (obj instanceof a0) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static boolean r(p1.b bVar, Object obj) {
        y.a(obj);
        switch (a.f7497a[bVar.a().ordinal()]) {
            case 7:
                if ((obj instanceof g) || (obj instanceof byte[])) {
                }
                break;
            case 8:
                if ((obj instanceof Integer) || (obj instanceof y.a)) {
                }
                break;
            case 9:
                if ((obj instanceof p0) || (obj instanceof a0)) {
                }
                break;
        }
        return false;
    }

    private void v(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        boolean z11 = value instanceof a0;
        if (key.isRepeated()) {
            if (z11) {
                throw new IllegalStateException("Lazy fields can not be repeated");
            }
            Object objI = i(key);
            if (objI == null) {
                objI = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objI).add(c(it.next()));
            }
            this.f7494a.t(key, objI);
            return;
        }
        if (key.getLiteJavaType() != p1.c.MESSAGE) {
            if (z11) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.f7494a.t(key, c(value));
            return;
        }
        Object objI2 = i(key);
        if (objI2 == null) {
            this.f7494a.t(key, c(value));
            if (z11) {
                this.f7496c = true;
                return;
            }
            return;
        }
        if (z11) {
            value = ((a0) value).f();
        }
        this.f7494a.t(key, key.a0(((p0) objI2).toBuilder(), (p0) value).build());
    }

    public static <T extends b<T>> s<T> w() {
        return new s<>();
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
            this.f7494a.t(t11, arrayList);
        } else {
            arrayList = (List) objI;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s<T> clone() {
        s<T> sVarW = w();
        int iM = this.f7494a.m();
        for (int i11 = 0; i11 < iM; i11++) {
            Map.Entry<K, Object> entryL = this.f7494a.l(i11);
            sVarW.x((b) entryL.getKey(), entryL.getValue());
        }
        Iterator it = this.f7494a.o().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sVarW.x((b) entry.getKey(), entry.getValue());
        }
        sVarW.f7496c = this.f7496c;
        return sVarW;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s) {
            return this.f7494a.equals(((s) obj).f7494a);
        }
        return false;
    }

    Iterator<Map.Entry<T, Object>> g() {
        return m() ? Collections.emptyIterator() : this.f7496c ? new a0.c(this.f7494a.j().iterator()) : this.f7494a.j().iterator();
    }

    public int hashCode() {
        return this.f7494a.hashCode();
    }

    public Object i(T t11) {
        Object obj = this.f7494a.get(t11);
        return obj instanceof a0 ? ((a0) obj).f() : obj;
    }

    public int j() {
        int iM = this.f7494a.m();
        int iK = 0;
        for (int i11 = 0; i11 < iM; i11++) {
            iK += k(this.f7494a.l(i11));
        }
        Iterator it = this.f7494a.o().iterator();
        while (it.hasNext()) {
            iK += k((Map.Entry) it.next());
        }
        return iK;
    }

    public int l() {
        int iM = this.f7494a.m();
        int iF = 0;
        for (int i11 = 0; i11 < iM; i11++) {
            Map.Entry<K, Object> entryL = this.f7494a.l(i11);
            iF += f((b) entryL.getKey(), entryL.getValue());
        }
        Iterator it = this.f7494a.o().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iF += f((b) entry.getKey(), entry.getValue());
        }
        return iF;
    }

    boolean m() {
        return this.f7494a.isEmpty();
    }

    public boolean n() {
        return this.f7495b;
    }

    public boolean o() {
        int iM = this.f7494a.m();
        for (int i11 = 0; i11 < iM; i11++) {
            if (!p(this.f7494a.l(i11))) {
                return false;
            }
        }
        Iterator it = this.f7494a.o().iterator();
        while (it.hasNext()) {
            if (!p((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator<Map.Entry<T, Object>> s() {
        return m() ? Collections.emptyIterator() : this.f7496c ? new a0.c(this.f7494a.entrySet().iterator()) : this.f7494a.entrySet().iterator();
    }

    public void t() {
        if (this.f7495b) {
            return;
        }
        int iM = this.f7494a.m();
        for (int i11 = 0; i11 < iM; i11++) {
            Map.Entry<K, Object> entryL = this.f7494a.l(i11);
            if (entryL.getValue() instanceof w) {
                ((w) entryL.getValue()).A();
            }
        }
        this.f7494a.r();
        this.f7495b = true;
    }

    public void u(s<T> sVar) {
        int iM = sVar.f7494a.m();
        for (int i11 = 0; i11 < iM; i11++) {
            v(sVar.f7494a.l(i11));
        }
        Iterator it = sVar.f7494a.o().iterator();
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
        if (obj instanceof a0) {
            this.f7496c = true;
        }
        this.f7494a.t(t11, obj);
    }

    private s(boolean z11) {
        this(h1.s());
        t();
    }

    private s(h1<T, Object> h1Var) {
        this.f7494a = h1Var;
        t();
    }
}
