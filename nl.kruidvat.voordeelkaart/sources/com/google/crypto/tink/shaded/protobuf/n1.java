package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
/* JADX INFO: loaded from: classes4.dex */
public class n1 extends AbstractList<String> implements e0, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f18841a;

    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    class a implements ListIterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ListIterator<String> f18842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f18843b;

        a(int i11) {
            this.f18843b = i11;
            this.f18842a = n1.this.f18841a.listIterator(i11);
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f18842a.next();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return this.f18842a.previous();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f18842a.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f18842a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f18842a.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f18842a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    class b implements Iterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Iterator<String> f18845a;

        b() {
            this.f18845a = n1.this.f18841a.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f18845a.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f18845a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public n1(e0 e0Var) {
        this.f18841a = e0Var;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public void T0(h hVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get(int i11) {
        return (String) this.f18841a.get(i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public Object getRaw(int i11) {
        return this.f18841a.getRaw(i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public List<?> getUnderlyingElements() {
        return this.f18841a.getUnderlyingElements();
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
        return this.f18841a.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public e0 getUnmodifiableView() {
        return this;
    }
}
