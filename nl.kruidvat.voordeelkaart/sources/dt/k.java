package dt;

import dt.j;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: ImmutableList.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k<E> extends j<E> implements List<E>, RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e0<Object> f24465b = new b(x.f24542e, 0);

    /* JADX INFO: compiled from: ImmutableList.java */
    public static final class a<E> extends j.a<E> {
        public a() {
            this(4);
        }

        @Override // dt.j.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a<E> a(E e11) {
            super.d(e11);
            return this;
        }

        public a<E> i(E... eArr) {
            super.e(eArr);
            return this;
        }

        public a<E> j(Iterable<? extends E> iterable) {
            super.b(iterable);
            return this;
        }

        public k<E> k() {
            this.f24464c = true;
            return k.j(this.f24462a, this.f24463b);
        }

        a(int i11) {
            super(i11);
        }
    }

    /* JADX INFO: compiled from: ImmutableList.java */
    private static final class b<E> extends dt.a<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final k<E> f24466c;

        b(k<E> kVar, int i11) {
            super(kVar.size(), i11);
            this.f24466c = kVar;
        }

        @Override // dt.a
        protected E a(int i11) {
            return this.f24466c.get(i11);
        }
    }

    /* JADX INFO: compiled from: ImmutableList.java */
    private final class c extends k<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final transient int f24467c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final transient int f24468d;

        c(int i11, int i12) {
            this.f24467c = i11;
            this.f24468d = i12;
        }

        @Override // dt.k, java.util.List
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public k<E> subList(int i11, int i12) {
            ct.o.s(i11, i12, this.f24468d);
            k kVar = k.this;
            int i13 = this.f24467c;
            return kVar.subList(i11 + i13, i12 + i13);
        }

        @Override // dt.j
        Object[] c() {
            return k.this.c();
        }

        @Override // dt.j
        int d() {
            return k.this.f() + this.f24467c + this.f24468d;
        }

        @Override // dt.j
        int f() {
            return k.this.f() + this.f24467c;
        }

        @Override // dt.j
        boolean g() {
            return true;
        }

        @Override // java.util.List
        public E get(int i11) {
            ct.o.l(i11, this.f24468d);
            return k.this.get(i11 + this.f24467c);
        }

        @Override // dt.k, dt.j, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // dt.k, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f24468d;
        }

        @Override // dt.k, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i11) {
            return super.listIterator(i11);
        }
    }

    k() {
    }

    static <E> k<E> i(Object[] objArr) {
        return j(objArr, objArr.length);
    }

    static <E> k<E> j(Object[] objArr, int i11) {
        return i11 == 0 ? q() : new x(objArr, i11);
    }

    public static <E> a<E> l() {
        return new a<>();
    }

    private static <E> k<E> m(Object... objArr) {
        return i(u.b(objArr));
    }

    public static <E> k<E> n(Collection<? extends E> collection) {
        if (!(collection instanceof j)) {
            return m(collection.toArray());
        }
        k<E> kVarA = ((j) collection).a();
        return kVarA.g() ? i(kVarA.toArray()) : kVarA;
    }

    public static <E> k<E> q() {
        return (k<E>) x.f24542e;
    }

    public static <E> k<E> r(E e11) {
        return m(e11);
    }

    public static <E> k<E> t(E e11, E e12) {
        return m(e11, e12);
    }

    public static <E> k<E> v(E e11, E e12, E e13) {
        return m(e11, e12, e13);
    }

    public static <E> k<E> x(E e11, E e12, E e13, E e14, E e15, E e16, E e17) {
        return m(e11, e12, e13, e14, e15, e16, e17);
    }

    @SafeVarargs
    public static <E> k<E> y(E e11, E e12, E e13, E e14, E e15, E e16, E e17, E e18, E e19, E e21, E e22, E e23, E... eArr) {
        ct.o.e(eArr.length <= 2147483635, "the total number of elements must fit in an int");
        Object[] objArr = new Object[eArr.length + 12];
        objArr[0] = e11;
        objArr[1] = e12;
        objArr[2] = e13;
        objArr[3] = e14;
        objArr[4] = e15;
        objArr[5] = e16;
        objArr[6] = e17;
        objArr[7] = e18;
        objArr[8] = e19;
        objArr[9] = e21;
        objArr[10] = e22;
        objArr[11] = e23;
        System.arraycopy(eArr, 0, objArr, 12, eArr.length);
        return m(objArr);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: A */
    public k<E> subList(int i11, int i12) {
        ct.o.s(i11, i12, size());
        int i13 = i12 - i11;
        return i13 == size() ? this : i13 == 0 ? q() : B(i11, i12);
    }

    k<E> B(int i11, int i12) {
        return new c(i11, i12 - i11);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i11, E e11) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i11, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // dt.j
    int b(Object[] objArr, int i11) {
        int size = size();
        for (int i12 = 0; i12 < size; i12++) {
            objArr[i11 + i12] = get(i12);
        }
        return i11 + size;
    }

    @Override // dt.j, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return o.b(this, obj);
    }

    @Override // dt.j, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: h */
    public d0<E> iterator() {
        return listIterator();
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i11 = 1;
        for (int i12 = 0; i12 < size; i12++) {
            i11 = ~(~((i11 * 31) + get(i12).hashCode()));
        }
        return i11;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return o.c(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return o.e(this, obj);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public e0<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public e0<E> listIterator(int i11) {
        ct.o.q(i11, size());
        return isEmpty() ? (e0<E>) f24465b : new b(this, i11);
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i11, E e11) {
        throw new UnsupportedOperationException();
    }

    @Override // dt.j
    @Deprecated
    public final k<E> a() {
        return this;
    }
}
