package dt;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.Spliterators;

/* JADX INFO: compiled from: ImmutableCollection.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j<E> extends AbstractCollection<E> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object[] f24461a = new Object[0];

    /* JADX INFO: compiled from: ImmutableCollection.java */
    static abstract class a<E> extends b<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object[] f24462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f24463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f24464c;

        a(int i11) {
            d.b(i11, "initialCapacity");
            this.f24462a = new Object[i11];
            this.f24463b = 0;
        }

        private void g(int i11) {
            Object[] objArr = this.f24462a;
            int iC = b.c(objArr.length, this.f24463b + i11);
            if (iC > objArr.length || this.f24464c) {
                this.f24462a = Arrays.copyOf(this.f24462a, iC);
                this.f24464c = false;
            }
        }

        @Override // dt.j.b
        public b<E> b(Iterable<? extends E> iterable) {
            if (iterable instanceof Collection) {
                Collection collection = (Collection) iterable;
                g(collection.size());
                if (collection instanceof j) {
                    this.f24463b = ((j) collection).b(this.f24462a, this.f24463b);
                    return this;
                }
            }
            super.b(iterable);
            return this;
        }

        public a<E> d(E e11) {
            ct.o.n(e11);
            g(1);
            Object[] objArr = this.f24462a;
            int i11 = this.f24463b;
            this.f24463b = i11 + 1;
            objArr[i11] = e11;
            return this;
        }

        public b<E> e(E... eArr) {
            f(eArr, eArr.length);
            return this;
        }

        final void f(Object[] objArr, int i11) {
            u.c(objArr, i11);
            g(i11);
            System.arraycopy(objArr, 0, this.f24462a, this.f24463b, i11);
            this.f24463b += i11;
        }
    }

    /* JADX INFO: compiled from: ImmutableCollection.java */
    public static abstract class b<E> {
        b() {
        }

        static int c(int i11, int i12) {
            if (i12 < 0) {
                throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
            }
            if (i12 <= i11) {
                return i11;
            }
            int iHighestOneBit = i11 + (i11 >> 1) + 1;
            if (iHighestOneBit < i12) {
                iHighestOneBit = Integer.highestOneBit(i12 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        public abstract b<E> a(E e11);

        public b<E> b(Iterable<? extends E> iterable) {
            Iterator<? extends E> it = iterable.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            return this;
        }
    }

    j() {
    }

    public k<E> a() {
        return isEmpty() ? k.q() : k.i(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean add(E e11) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    int b(Object[] objArr, int i11) {
        d0<E> it = iterator();
        while (it.hasNext()) {
            objArr[i11] = it.next();
            i11++;
        }
        return i11;
    }

    Object[] c() {
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(Object obj);

    int d() {
        throw new UnsupportedOperationException();
    }

    int f() {
        throw new UnsupportedOperationException();
    }

    abstract boolean g();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public abstract d0<E> iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator<E> spliterator() {
        return Spliterators.spliterator(this, 1296);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f24461a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        ct.o.n(tArr);
        int size = size();
        if (tArr.length < size) {
            Object[] objArrC = c();
            if (objArrC != null) {
                return (T[]) w.a(objArrC, f(), d(), tArr);
            }
            tArr = (T[]) u.d(tArr, size);
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        b(tArr, 0);
        return tArr;
    }
}
