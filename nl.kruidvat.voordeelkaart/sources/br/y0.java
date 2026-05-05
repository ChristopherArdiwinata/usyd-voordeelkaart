package br;

import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class y0 extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Object f11312j = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Object f11313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient int[] f11314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient Object[] f11315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    transient Object[] f11316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient int f11317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient int f11318f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient Set f11319g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private transient Set f11320h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private transient Collection f11321i;

    y0(int i11) {
        u(12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int C() {
        return (1 << (this.f11317e & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int D(Object obj) {
        if (x()) {
            return -1;
        }
        int iA = a1.a(obj);
        int iC = C();
        Object obj2 = this.f11313a;
        Objects.requireNonNull(obj2);
        int iC2 = z0.c(obj2, iA & iC);
        if (iC2 != 0) {
            int i11 = ~iC;
            int i12 = iA & i11;
            do {
                int i13 = iC2 - 1;
                int i14 = b()[i13];
                if ((i14 & i11) == i12 && r.a(obj, c()[i13])) {
                    return i13;
                }
                iC2 = i14 & iC;
            } while (iC2 != 0);
        }
        return -1;
    }

    private final int E(int i11, int i12, int i13, int i14) {
        int i15 = i12 - 1;
        Object objD = z0.d(i12);
        if (i14 != 0) {
            z0.e(objD, i13 & i15, i14 + 1);
        }
        Object obj = this.f11313a;
        Objects.requireNonNull(obj);
        int[] iArrB = b();
        for (int i16 = 0; i16 <= i11; i16++) {
            int iC = z0.c(obj, i16);
            while (iC != 0) {
                int i17 = iC - 1;
                int i18 = iArrB[i17];
                int i19 = ((~i11) & i18) | i16;
                int i21 = i19 & i15;
                int iC2 = z0.c(objD, i21);
                z0.e(objD, i21, iC);
                iArrB[i17] = ((~i15) & i19) | (iC2 & i15);
                iC = i18 & i11;
            }
        }
        this.f11313a = objD;
        G(i15);
        return i15;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object F(Object obj) {
        if (!x()) {
            int iC = C();
            Object obj2 = this.f11313a;
            Objects.requireNonNull(obj2);
            int iB = z0.b(obj, null, iC, obj2, b(), c(), null);
            if (iB != -1) {
                Object obj3 = d()[iB];
                v(iB, iC);
                this.f11318f--;
                t();
                return obj3;
            }
        }
        return f11312j;
    }

    private final void G(int i11) {
        this.f11317e = ((32 - Integer.numberOfLeadingZeros(i11)) & 31) | (this.f11317e & (-32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int[] b() {
        int[] iArr = this.f11314b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] c() {
        Object[] objArr = this.f11315c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] d() {
        Object[] objArr = this.f11316d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    static /* synthetic */ Object l(y0 y0Var, int i11) {
        return y0Var.c()[i11];
    }

    static /* synthetic */ Object n(y0 y0Var) {
        Object obj = y0Var.f11313a;
        Objects.requireNonNull(obj);
        return obj;
    }

    static /* synthetic */ Object o(y0 y0Var, int i11) {
        return y0Var.d()[i11];
    }

    static /* synthetic */ void s(y0 y0Var, int i11, Object obj) {
        y0Var.d()[i11] = obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (x()) {
            return;
        }
        t();
        Map mapQ = q();
        if (mapQ != null) {
            this.f11317e = i2.a(size(), 3, 1073741823);
            mapQ.clear();
            this.f11313a = null;
            this.f11318f = 0;
            return;
        }
        Arrays.fill(c(), 0, this.f11318f, (Object) null);
        Arrays.fill(d(), 0, this.f11318f, (Object) null);
        Object obj = this.f11313a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(b(), 0, this.f11318f, 0);
        this.f11318f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapQ = q();
        return mapQ != null ? mapQ.containsKey(obj) : D(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapQ = q();
        if (mapQ != null) {
            return mapQ.containsValue(obj);
        }
        for (int i11 = 0; i11 < this.f11318f; i11++) {
            if (r.a(obj, d()[i11])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.f11320h;
        if (set != null) {
            return set;
        }
        s0 s0Var = new s0(this);
        this.f11320h = s0Var;
        return s0Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapQ = q();
        if (mapQ != null) {
            return mapQ.get(obj);
        }
        int iD = D(obj);
        if (iD == -1) {
            return null;
        }
        return d()[iD];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    final int j() {
        return isEmpty() ? -1 : 0;
    }

    final int k(int i11) {
        int i12 = i11 + 1;
        if (i12 < this.f11318f) {
            return i12;
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.f11319g;
        if (set != null) {
            return set;
        }
        v0 v0Var = new v0(this);
        this.f11319g = v0Var;
        return v0Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i11;
        if (x()) {
            t.e(x(), "Arrays already allocated");
            int i12 = this.f11317e;
            int iMax = Math.max(i12 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = WXVideoFileObject.FILE_SIZE_LIMIT;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.f11313a = z0.d(iMax2);
            G(iMax2 - 1);
            this.f11314b = new int[i12];
            this.f11315c = new Object[i12];
            this.f11316d = new Object[i12];
        }
        Map mapQ = q();
        if (mapQ != null) {
            return mapQ.put(obj, obj2);
        }
        int[] iArrB = b();
        Object[] objArrC = c();
        Object[] objArrD = d();
        int i13 = this.f11318f;
        int i14 = i13 + 1;
        int iA = a1.a(obj);
        int iC = C();
        int i15 = iA & iC;
        Object obj3 = this.f11313a;
        Objects.requireNonNull(obj3);
        int iC2 = z0.c(obj3, i15);
        if (iC2 == 0) {
            if (i14 > iC) {
                iC = E(iC, z0.a(iC), iA, i13);
            } else {
                Object obj4 = this.f11313a;
                Objects.requireNonNull(obj4);
                z0.e(obj4, i15, i14);
            }
            i11 = 1;
        } else {
            int i16 = ~iC;
            int i17 = iA & i16;
            int i18 = 0;
            while (true) {
                int i19 = iC2 - 1;
                int i21 = iArrB[i19];
                i11 = 1;
                int i22 = i21 & i16;
                if (i22 == i17 && r.a(obj, objArrC[i19])) {
                    Object obj5 = objArrD[i19];
                    objArrD[i19] = obj2;
                    return obj5;
                }
                int i23 = i21 & iC;
                i18++;
                if (i23 != 0) {
                    iC2 = i23;
                } else {
                    if (i18 >= 9) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(C() + 1, 1.0f);
                        int iJ = j();
                        while (iJ >= 0) {
                            linkedHashMap.put(c()[iJ], d()[iJ]);
                            iJ = k(iJ);
                        }
                        this.f11313a = linkedHashMap;
                        this.f11314b = null;
                        this.f11315c = null;
                        this.f11316d = null;
                        t();
                        return linkedHashMap.put(obj, obj2);
                    }
                    if (i14 > iC) {
                        iC = E(iC, z0.a(iC), iA, i13);
                    } else {
                        iArrB[i19] = (i14 & iC) | i22;
                    }
                }
            }
        }
        int length = b().length;
        if (i14 > length) {
            int i24 = i11;
            int iMin = Math.min(1073741823, (Math.max(i24, length >>> 1) + length) | i24);
            if (iMin != length) {
                this.f11314b = Arrays.copyOf(b(), iMin);
                this.f11315c = Arrays.copyOf(c(), iMin);
                this.f11316d = Arrays.copyOf(d(), iMin);
            }
        }
        b()[i13] = (~iC) & iA;
        c()[i13] = obj;
        d()[i13] = obj2;
        this.f11318f = i14;
        t();
        return null;
    }

    final Map q() {
        Object obj = this.f11313a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapQ = q();
        if (mapQ != null) {
            return mapQ.remove(obj);
        }
        Object objF = F(obj);
        if (objF == f11312j) {
            return null;
        }
        return objF;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapQ = q();
        return mapQ != null ? mapQ.size() : this.f11318f;
    }

    final void t() {
        this.f11317e += 32;
    }

    final void u(int i11) {
        this.f11317e = i2.a(i11, 1, 1073741823);
    }

    final void v(int i11, int i12) {
        Object obj = this.f11313a;
        Objects.requireNonNull(obj);
        int[] iArrB = b();
        Object[] objArrC = c();
        Object[] objArrD = d();
        int size = size();
        int i13 = size - 1;
        if (i11 >= i13) {
            objArrC[i11] = null;
            objArrD[i11] = null;
            iArrB[i11] = 0;
            return;
        }
        int i14 = i11 + 1;
        Object obj2 = objArrC[i13];
        objArrC[i11] = obj2;
        objArrD[i11] = objArrD[i13];
        objArrC[i13] = null;
        objArrD[i13] = null;
        iArrB[i11] = iArrB[i13];
        iArrB[i13] = 0;
        int iA = a1.a(obj2) & i12;
        int iC = z0.c(obj, iA);
        if (iC == size) {
            z0.e(obj, iA, i14);
            return;
        }
        while (true) {
            int i15 = iC - 1;
            int i16 = iArrB[i15];
            int i17 = i16 & i12;
            if (i17 == size) {
                iArrB[i15] = (i16 & (~i12)) | (i12 & i14);
                return;
            }
            iC = i17;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.f11321i;
        if (collection != null) {
            return collection;
        }
        x0 x0Var = new x0(this);
        this.f11321i = x0Var;
        return x0Var;
    }

    final boolean x() {
        return this.f11313a == null;
    }
}
