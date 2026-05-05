package dt;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: Sets.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 {

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: Sets.java */
    class a<E> extends b<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Set f24448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Set f24449b;

        /* JADX INFO: renamed from: dt.a0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Sets.java */
        class C0343a extends dt.b<E> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final Iterator<? extends E> f24450c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final Iterator<? extends E> f24451d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Set f24452e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ Set f24453f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ a f24454g;

            C0343a(a aVar, Set set, Set set2) {
                this.f24452e = set;
                this.f24453f = set2;
                this.f24454g = aVar;
                this.f24450c = set.iterator();
                this.f24451d = set2.iterator();
            }

            @Override // dt.b
            protected E a() {
                if (this.f24450c.hasNext()) {
                    return this.f24450c.next();
                }
                while (this.f24451d.hasNext()) {
                    E next = this.f24451d.next();
                    if (!this.f24452e.contains(next)) {
                        return next;
                    }
                }
                return b();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Set set, Set set2) {
            super(null);
            this.f24448a = set;
            this.f24449b = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d0<E> iterator() {
            return new C0343a(this, this.f24448a, this.f24449b);
        }

        @Override // dt.a0.b
        int b() {
            return ft.c.e(b.c(this.f24448a), b.c(this.f24449b));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f24448a.contains(obj) || this.f24449b.contains(obj);
        }

        @Override // dt.a0.b
        int d() {
            return Math.max(b.f(this.f24448a), b.f(this.f24449b));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f24448a.isEmpty() && this.f24449b.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            int size = this.f24448a.size();
            Iterator<E> it = this.f24449b.iterator();
            while (it.hasNext()) {
                if (!this.f24448a.contains(it.next())) {
                    size++;
                }
            }
            return size;
        }
    }

    /* JADX INFO: compiled from: Sets.java */
    public static abstract class b<E> extends AbstractSet<E> {
        /* synthetic */ b(a aVar) {
            this();
        }

        static int c(Set<?> set) {
            return set instanceof b ? ((b) set).b() : set.size();
        }

        static int f(Set<?> set) {
            return set instanceof b ? ((b) set).d() : set.size();
        }

        /* JADX INFO: renamed from: a */
        public abstract d0<E> iterator();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean add(E e11) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean addAll(Collection<? extends E> collection) {
            throw new UnsupportedOperationException();
        }

        abstract int b();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        abstract int d();

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            Set set;
            int iC;
            int iF;
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Set) || d() > (iC = c((set = (Set) obj))) || b() < (iF = f(set))) {
                return false;
            }
            d0<E> it = iterator();
            int i11 = 0;
            while (it.hasNext()) {
                try {
                    if (!set.contains(it.next())) {
                        return false;
                    }
                    i11++;
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            if (i11 == iC) {
                return true;
            }
            if (i11 < iF) {
                return false;
            }
            Iterator<E> it2 = set.iterator();
            int i12 = 0;
            while (it2.hasNext()) {
                it2.next();
                i12++;
                if (i12 > i11) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        private b() {
        }
    }

    static boolean a(Set<?> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    static int b(Set<?> set) {
        Iterator<?> it = set.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i11 = ~(~(i11 + (next != null ? next.hashCode() : 0)));
        }
        return i11;
    }

    public static <E> b<E> c(Set<? extends E> set, Set<? extends E> set2) {
        ct.o.o(set, "set1");
        ct.o.o(set2, "set2");
        return new a(set, set2);
    }
}
