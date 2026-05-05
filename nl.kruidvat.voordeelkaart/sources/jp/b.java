package jp;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;
import jp.a;

/* JADX INFO: compiled from: LinkedDeque.java */
/* JADX INFO: loaded from: classes4.dex */
final class b<E extends jp.a<E>> extends AbstractCollection<E> implements Deque<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    E f42451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    E f42452b;

    /* JADX INFO: compiled from: LinkedDeque.java */
    class a extends b<E>.c {
        a(jp.a aVar) {
            super(aVar);
        }

        @Override // jp.b.c
        E a() {
            return (E) this.f42455a.b();
        }
    }

    /* JADX INFO: renamed from: jp.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LinkedDeque.java */
    class C0599b extends b<E>.c {
        C0599b(jp.a aVar) {
            super(aVar);
        }

        @Override // jp.b.c
        E a() {
            return (E) this.f42455a.d();
        }
    }

    /* JADX INFO: compiled from: LinkedDeque.java */
    abstract class c implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        E f42455a;

        c(E e11) {
            this.f42455a = e11;
        }

        abstract E a();

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            E e11 = this.f42455a;
            this.f42455a = (E) a();
            return e11;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f42455a != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    b() {
    }

    @Override // java.util.Deque
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void push(E e11) {
        addFirst(e11);
    }

    @Override // java.util.Deque, java.util.Queue
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public E remove() {
        return (E) removeFirst();
    }

    boolean C(E e11) {
        if (!f(e11)) {
            return false;
        }
        G(e11);
        return true;
    }

    @Override // java.util.Deque
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public E removeFirst() {
        d();
        return (E) pollFirst();
    }

    @Override // java.util.Deque
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public E removeLast() {
        d();
        return (E) pollLast();
    }

    void G(E e11) {
        E e12 = (E) e11.d();
        E e13 = (E) e11.b();
        if (e12 == null) {
            this.f42451a = e13;
        } else {
            e12.e(e13);
            e11.f(null);
        }
        if (e13 == null) {
            this.f42452b = e12;
        } else {
            e13.f(e12);
            e11.e(null);
        }
    }

    E H() {
        E e11 = this.f42451a;
        E e12 = (E) e11.b();
        e11.e(null);
        this.f42451a = e12;
        if (e12 == null) {
            this.f42452b = null;
            return e11;
        }
        e12.f(null);
        return e11;
    }

    E I() {
        E e11 = this.f42452b;
        E e12 = (E) e11.d();
        e11.f(null);
        this.f42452b = e12;
        if (e12 == null) {
            this.f42451a = null;
            return e11;
        }
        e12.e(null);
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Deque, java.util.Queue
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean add(E e11) {
        return offerLast(e11);
    }

    @Override // java.util.Deque
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void addFirst(E e11) {
        if (!offerFirst(e11)) {
            throw new IllegalArgumentException();
        }
    }

    @Override // java.util.Deque
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void addLast(E e11) {
        if (!offerLast(e11)) {
            throw new IllegalArgumentException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        jp.a aVar = this.f42451a;
        while (aVar != null) {
            jp.a aVarB = aVar.b();
            aVar.f(null);
            aVar.e(null);
            aVar = aVarB;
        }
        this.f42452b = null;
        this.f42451a = null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Deque
    public boolean contains(Object obj) {
        return (obj instanceof jp.a) && f((jp.a) obj);
    }

    void d() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.Deque
    public Iterator<E> descendingIterator() {
        return new C0599b(this.f42452b);
    }

    boolean f(jp.a<?> aVar) {
        return (aVar.d() == null && aVar.b() == null && aVar != this.f42451a) ? false : true;
    }

    @Override // java.util.Deque, java.util.Queue
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public E element() {
        return (E) getFirst();
    }

    @Override // java.util.Deque
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public E getFirst() {
        d();
        return (E) peekFirst();
    }

    @Override // java.util.Deque
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public E getLast() {
        d();
        return (E) peekLast();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.f42451a == null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Deque
    public Iterator<E> iterator() {
        return new a(this.f42451a);
    }

    void j(E e11) {
        E e12 = this.f42451a;
        this.f42451a = e11;
        if (e12 == null) {
            this.f42452b = e11;
        } else {
            e12.f(e11);
            e11.e(e12);
        }
    }

    void l(E e11) {
        E e12 = this.f42452b;
        this.f42452b = e11;
        if (e12 == null) {
            this.f42451a = e11;
        } else {
            e12.e(e11);
            e11.f(e12);
        }
    }

    public void m(E e11) {
        if (e11 != this.f42452b) {
            G(e11);
            l(e11);
        }
    }

    @Override // java.util.Deque, java.util.Queue
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public boolean offer(E e11) {
        return offerLast(e11);
    }

    @Override // java.util.Deque
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public boolean offerFirst(E e11) {
        if (f(e11)) {
            return false;
        }
        j(e11);
        return true;
    }

    @Override // java.util.Deque
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public boolean offerLast(E e11) {
        if (f(e11)) {
            return false;
        }
        l(e11);
        return true;
    }

    @Override // java.util.Deque, java.util.Queue
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public E peek() {
        return (E) peekFirst();
    }

    @Override // java.util.Deque
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public E peekFirst() {
        return this.f42451a;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Deque
    public boolean removeFirstOccurrence(Object obj) {
        return remove(obj);
    }

    @Override // java.util.Deque
    public boolean removeLastOccurrence(Object obj) {
        return remove(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Deque
    public int size() {
        int i11 = 0;
        for (jp.a aVarB = this.f42451a; aVarB != null; aVarB = aVarB.b()) {
            i11++;
        }
        return i11;
    }

    @Override // java.util.Deque
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public E peekLast() {
        return this.f42452b;
    }

    @Override // java.util.Deque, java.util.Queue
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public E poll() {
        return (E) pollFirst();
    }

    @Override // java.util.Deque
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public E pollFirst() {
        if (isEmpty()) {
            return null;
        }
        return (E) H();
    }

    @Override // java.util.Deque
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public E pollLast() {
        if (isEmpty()) {
            return null;
        }
        return (E) I();
    }

    @Override // java.util.Deque
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public E pop() {
        return (E) removeFirst();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Deque
    public boolean remove(Object obj) {
        return (obj instanceof jp.a) && C((jp.a) obj);
    }
}
