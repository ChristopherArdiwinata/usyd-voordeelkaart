package dt;

import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: ImmutableSet.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class m<E> extends j<E> implements Set<E> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient k<E> f24482b;

    m() {
    }

    static int i(int i11) {
        int iMax = Math.max(i11, 2);
        if (iMax >= 751619276) {
            ct.o.e(iMax < 1073741824, "collection too large");
            return WXVideoFileObject.FILE_SIZE_LIMIT;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    private static <E> m<E> j(int i11, Object... objArr) {
        if (i11 == 0) {
            return o();
        }
        if (i11 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return p(obj);
        }
        int i12 = i(i11);
        Object[] objArr2 = new Object[i12];
        int i13 = i12 - 1;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < i11; i16++) {
            Object objA = u.a(objArr[i16], i16);
            int iHashCode = objA.hashCode();
            int iA = i.a(iHashCode);
            while (true) {
                int i17 = iA & i13;
                Object obj2 = objArr2[i17];
                if (obj2 == null) {
                    objArr[i15] = objA;
                    objArr2[i17] = objA;
                    i14 += iHashCode;
                    i15++;
                    break;
                }
                if (obj2.equals(objA)) {
                    break;
                }
                iA++;
            }
        }
        Arrays.fill(objArr, i15, i11, (Object) null);
        if (i15 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new b0(obj3);
        }
        if (i(i15) < i12 / 2) {
            return j(i15, objArr);
        }
        if (t(i15, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i15);
        }
        return new z(objArr, i14, objArr2, i13, i15);
    }

    public static <E> m<E> l(Collection<? extends E> collection) {
        if ((collection instanceof m) && !(collection instanceof SortedSet)) {
            m<E> mVar = (m) collection;
            if (!mVar.g()) {
                return mVar;
            }
        }
        Object[] array = collection.toArray();
        return j(array.length, array);
    }

    public static <E> m<E> o() {
        return z.f24560i;
    }

    public static <E> m<E> p(E e11) {
        return new b0(e11);
    }

    public static <E> m<E> q(E e11, E e12, E e13) {
        return j(3, e11, e12, e13);
    }

    @SafeVarargs
    public static <E> m<E> r(E e11, E e12, E e13, E e14, E e15, E e16, E... eArr) {
        ct.o.e(eArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = eArr.length + 6;
        Object[] objArr = new Object[length];
        objArr[0] = e11;
        objArr[1] = e12;
        objArr[2] = e13;
        objArr[3] = e14;
        objArr[4] = e15;
        objArr[5] = e16;
        System.arraycopy(eArr, 0, objArr, 6, eArr.length);
        return j(length, objArr);
    }

    private static boolean t(int i11, int i12) {
        return i11 < (i12 >> 1) + (i12 >> 2);
    }

    @Override // dt.j
    public k<E> a() {
        k<E> kVar = this.f24482b;
        if (kVar != null) {
            return kVar;
        }
        k<E> kVarM = m();
        this.f24482b = kVarM;
        return kVarM;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof m) && n() && ((m) obj).n() && hashCode() != obj.hashCode()) {
            return false;
        }
        return a0.a(this, obj);
    }

    @Override // dt.j, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: h */
    public abstract d0<E> iterator();

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return a0.b(this);
    }

    k<E> m() {
        return k.i(toArray());
    }

    boolean n() {
        return false;
    }
}
