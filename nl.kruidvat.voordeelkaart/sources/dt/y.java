package dt;

import dt.l;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: RegularImmutableMap.java */
/* JADX INFO: loaded from: classes4.dex */
final class y<K, V> extends l<K, V> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final l<Object, Object> f24545h = new y(null, new Object[0], 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient Object f24546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final transient Object[] f24547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient int f24548g;

    /* JADX INFO: compiled from: RegularImmutableMap.java */
    static final class a<K, V> extends m<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final transient l<K, V> f24549c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final transient Object[] f24550d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final transient int f24551e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final transient int f24552f;

        /* JADX INFO: renamed from: dt.y$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RegularImmutableMap.java */
        class C0347a extends k<Map.Entry<K, V>> {
            C0347a() {
            }

            @Override // java.util.List
            /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> get(int i11) {
                ct.o.l(i11, a.this.f24552f);
                int i12 = i11 * 2;
                Object obj = a.this.f24550d[a.this.f24551e + i12];
                Objects.requireNonNull(obj);
                Object obj2 = a.this.f24550d[i12 + (a.this.f24551e ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // dt.j
            public boolean g() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return a.this.f24552f;
            }
        }

        a(l<K, V> lVar, Object[] objArr, int i11, int i12) {
            this.f24549c = lVar;
            this.f24550d = objArr;
            this.f24551e = i11;
            this.f24552f = i12;
        }

        @Override // dt.j
        int b(Object[] objArr, int i11) {
            return a().b(objArr, i11);
        }

        @Override // dt.j, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && value.equals(this.f24549c.get(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // dt.j
        boolean g() {
            return true;
        }

        @Override // dt.m, dt.j, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: h */
        public d0<Map.Entry<K, V>> iterator() {
            return a().iterator();
        }

        @Override // dt.m
        k<Map.Entry<K, V>> m() {
            return new C0347a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f24552f;
        }
    }

    /* JADX INFO: compiled from: RegularImmutableMap.java */
    static final class b<K> extends m<K> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final transient l<K, ?> f24554c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final transient k<K> f24555d;

        b(l<K, ?> lVar, k<K> kVar) {
            this.f24554c = lVar;
            this.f24555d = kVar;
        }

        @Override // dt.m, dt.j
        public k<K> a() {
            return this.f24555d;
        }

        @Override // dt.j
        int b(Object[] objArr, int i11) {
            return a().b(objArr, i11);
        }

        @Override // dt.j, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f24554c.get(obj) != null;
        }

        @Override // dt.j
        boolean g() {
            return true;
        }

        @Override // dt.m, dt.j, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: h */
        public d0<K> iterator() {
            return a().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f24554c.size();
        }
    }

    /* JADX INFO: compiled from: RegularImmutableMap.java */
    static final class c extends k<Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final transient Object[] f24556c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final transient int f24557d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final transient int f24558e;

        c(Object[] objArr, int i11, int i12) {
            this.f24556c = objArr;
            this.f24557d = i11;
            this.f24558e = i12;
        }

        @Override // dt.j
        boolean g() {
            return true;
        }

        @Override // java.util.List
        public Object get(int i11) {
            ct.o.l(i11, this.f24558e);
            Object obj = this.f24556c[(i11 * 2) + this.f24557d];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f24558e;
        }
    }

    private y(Object obj, Object[] objArr, int i11) {
        this.f24546e = obj;
        this.f24547f = objArr;
        this.f24548g = i11;
    }

    static <K, V> y<K, V> q(int i11, Object[] objArr) {
        return r(i11, objArr, null);
    }

    static <K, V> y<K, V> r(int i11, Object[] objArr, l.a<K, V> aVar) {
        if (i11 == 0) {
            return (y) f24545h;
        }
        if (i11 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[1];
            Objects.requireNonNull(obj2);
            d.a(obj, obj2);
            return new y<>(null, objArr, 1);
        }
        ct.o.q(i11, objArr.length >> 1);
        Object objS = s(objArr, i11, m.i(i11), 0);
        if (objS instanceof Object[]) {
            Object[] objArr2 = (Object[]) objS;
            l.a.C0344a c0344a = (l.a.C0344a) objArr2[2];
            if (aVar == null) {
                throw c0344a.a();
            }
            aVar.f24478e = c0344a;
            Object obj3 = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objS = obj3;
            i11 = iIntValue;
        }
        return new y<>(objS, objArr, i11);
    }

    private static Object s(Object[] objArr, int i11, int i12, int i13) {
        int i14;
        l.a.C0344a c0344a = null;
        int i15 = 1;
        if (i11 == 1) {
            Object obj = objArr[i13];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[i13 ^ 1];
            Objects.requireNonNull(obj2);
            d.a(obj, obj2);
            return null;
        }
        int i16 = i12 - 1;
        if (i12 <= 128) {
            byte[] bArr = new byte[i12];
            Arrays.fill(bArr, (byte) -1);
            int i17 = 0;
            for (int i18 = 0; i18 < i11; i18++) {
                int i19 = (i18 * 2) + i13;
                int i21 = (i17 * 2) + i13;
                Object obj3 = objArr[i19];
                Objects.requireNonNull(obj3);
                Object obj4 = objArr[i19 ^ 1];
                Objects.requireNonNull(obj4);
                d.a(obj3, obj4);
                int iA = i.a(obj3.hashCode());
                while (true) {
                    int i22 = iA & i16;
                    int i23 = bArr[i22] & 255;
                    if (i23 == 255) {
                        bArr[i22] = (byte) i21;
                        if (i17 < i18) {
                            objArr[i21] = obj3;
                            objArr[i21 ^ 1] = obj4;
                        }
                        i17++;
                    } else {
                        if (obj3.equals(objArr[i23])) {
                            int i24 = i23 ^ 1;
                            Object obj5 = objArr[i24];
                            Objects.requireNonNull(obj5);
                            c0344a = new l.a.C0344a(obj3, obj4, obj5);
                            objArr[i24] = obj4;
                            break;
                        }
                        iA = i22 + 1;
                    }
                }
            }
            return i17 == i11 ? bArr : new Object[]{bArr, Integer.valueOf(i17), c0344a};
        }
        if (i12 <= 32768) {
            short[] sArr = new short[i12];
            Arrays.fill(sArr, (short) -1);
            int i25 = 0;
            for (int i26 = 0; i26 < i11; i26++) {
                int i27 = (i26 * 2) + i13;
                int i28 = (i25 * 2) + i13;
                Object obj6 = objArr[i27];
                Objects.requireNonNull(obj6);
                Object obj7 = objArr[i27 ^ 1];
                Objects.requireNonNull(obj7);
                d.a(obj6, obj7);
                int iA2 = i.a(obj6.hashCode());
                while (true) {
                    int i29 = iA2 & i16;
                    int i31 = sArr[i29] & 65535;
                    if (i31 == 65535) {
                        sArr[i29] = (short) i28;
                        if (i25 < i26) {
                            objArr[i28] = obj6;
                            objArr[i28 ^ 1] = obj7;
                        }
                        i25++;
                    } else {
                        if (obj6.equals(objArr[i31])) {
                            int i32 = i31 ^ 1;
                            Object obj8 = objArr[i32];
                            Objects.requireNonNull(obj8);
                            c0344a = new l.a.C0344a(obj6, obj7, obj8);
                            objArr[i32] = obj7;
                            break;
                        }
                        iA2 = i29 + 1;
                    }
                }
            }
            return i25 == i11 ? sArr : new Object[]{sArr, Integer.valueOf(i25), c0344a};
        }
        int[] iArr = new int[i12];
        Arrays.fill(iArr, -1);
        int i33 = 0;
        int i34 = 0;
        while (i33 < i11) {
            int i35 = (i33 * 2) + i13;
            int i36 = (i34 * 2) + i13;
            Object obj9 = objArr[i35];
            Objects.requireNonNull(obj9);
            Object obj10 = objArr[i35 ^ i15];
            Objects.requireNonNull(obj10);
            d.a(obj9, obj10);
            int iA3 = i.a(obj9.hashCode());
            while (true) {
                int i37 = iA3 & i16;
                int i38 = iArr[i37];
                if (i38 == -1) {
                    iArr[i37] = i36;
                    if (i34 < i33) {
                        objArr[i36] = obj9;
                        objArr[i36 ^ 1] = obj10;
                    }
                    i34++;
                    i14 = i15;
                } else {
                    i14 = i15;
                    if (obj9.equals(objArr[i38])) {
                        int i39 = i38 ^ 1;
                        Object obj11 = objArr[i39];
                        Objects.requireNonNull(obj11);
                        c0344a = new l.a.C0344a(obj9, obj10, obj11);
                        objArr[i39] = obj10;
                        break;
                    }
                    iA3 = i37 + 1;
                    i15 = i14;
                }
            }
            i33++;
            i15 = i14;
        }
        int i41 = i15;
        if (i34 == i11) {
            return iArr;
        }
        Object[] objArr2 = new Object[3];
        objArr2[0] = iArr;
        objArr2[i41] = Integer.valueOf(i34);
        objArr2[2] = c0344a;
        return objArr2;
    }

    static Object t(Object obj, Object[] objArr, int i11, int i12, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i11 == 1) {
            Object obj3 = objArr[i12];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i12 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iA = i.a(obj2.hashCode());
            while (true) {
                int i13 = iA & length;
                int i14 = bArr[i13] & 255;
                if (i14 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i14])) {
                    return objArr[i14 ^ 1];
                }
                iA = i13 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iA2 = i.a(obj2.hashCode());
            while (true) {
                int i15 = iA2 & length2;
                int i16 = sArr[i15] & 65535;
                if (i16 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i16])) {
                    return objArr[i16 ^ 1];
                }
                iA2 = i15 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iA3 = i.a(obj2.hashCode());
            while (true) {
                int i17 = iA3 & length3;
                int i18 = iArr[i17];
                if (i18 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i18])) {
                    return objArr[i18 ^ 1];
                }
                iA3 = i17 + 1;
            }
        }
    }

    @Override // dt.l
    m<Map.Entry<K, V>> e() {
        return new a(this, this.f24547f, 0, this.f24548g);
    }

    @Override // dt.l
    m<K> f() {
        return new b(this, new c(this.f24547f, 0, this.f24548g));
    }

    @Override // dt.l
    j<V> g() {
        return new c(this.f24547f, 1, this.f24548g);
    }

    @Override // dt.l, java.util.Map
    public V get(Object obj) {
        V v11 = (V) t(this.f24546e, this.f24547f, this.f24548g, 0, obj);
        if (v11 == null) {
            return null;
        }
        return v11;
    }

    @Override // dt.l
    boolean j() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.f24548g;
    }
}
