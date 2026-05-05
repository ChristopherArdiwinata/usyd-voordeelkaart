package com.google.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class w1 extends AbstractList<String> implements j0, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j0 f20505a;

    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    class a implements ListIterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ListIterator<String> f20506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f20507b;

        a(int i11) {
            this.f20507b = i11;
            this.f20506a = w1.this.f20505a.listIterator(i11);
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f20506a.next();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return this.f20506a.previous();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f20506a.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f20506a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f20506a.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f20506a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    class b implements Iterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Iterator<String> f20509a;

        b() {
            this.f20509a = w1.this.f20505a.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f20509a.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f20509a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public w1(j0 j0Var) {
        this.f20505a = j0Var;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get(int i11) {
        return (String) this.f20505a.get(i11);
    }

    @Override // com.google.protobuf.j0
    public Object getRaw(int i11) {
        return this.f20505a.getRaw(i11);
    }

    @Override // com.google.protobuf.j0
    public List<?> getUnderlyingElements() {
        return this.f20505a.getUnderlyingElements();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new b();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(int i11) {
        return new a(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f20505a.size();
    }

    @Override // com.google.protobuf.j0
    public void z(i iVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.j0
    public j0 getUnmodifiableView() {
        return this;
    }
}
