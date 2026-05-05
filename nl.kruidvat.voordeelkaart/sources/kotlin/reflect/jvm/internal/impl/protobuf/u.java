package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
/* JADX INFO: loaded from: classes5.dex */
public class u extends AbstractList<String> implements RandomAccess, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f45258a;

    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    class a implements ListIterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ListIterator<String> f45259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f45260b;

        a(int i11) {
            this.f45260b = i11;
            this.f45259a = u.this.f45258a.listIterator(i11);
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f45259a.next();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return this.f45259a.previous();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f45259a.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f45259a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f45259a.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f45259a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    class b implements Iterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Iterator<String> f45262a;

        b() {
            this.f45262a = u.this.f45258a.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f45262a.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f45262a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public u(m mVar) {
        this.f45258a = mVar;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get(int i11) {
        return this.f45258a.get(i11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.m
    public d getByteString(int i11) {
        return this.f45258a.getByteString(i11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.m
    public List<?> getUnderlyingElements() {
        return this.f45258a.getUnderlyingElements();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new b();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(int i11) {
        return new a(i11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.m
    public void n0(d dVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f45258a.size();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.m
    public m getUnmodifiableView() {
        return this;
    }
}
