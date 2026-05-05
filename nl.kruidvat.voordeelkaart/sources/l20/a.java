package l20;

import g20.i;
import g20.j;
import g20.k;
import g20.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: COSArrayList.java */
/* JADX INFO: loaded from: classes5.dex */
public class a<E> implements List<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g20.a f45754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<E> f45755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f45756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g20.d f45757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f45758e;

    public a() {
        this.f45756c = false;
        this.f45754a = new g20.a();
        this.f45755b = new ArrayList();
    }

    public static List<Float> a(g20.a aVar) {
        if (aVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(aVar.size());
        for (int i11 = 0; i11 < aVar.size(); i11++) {
            g20.b bVarR1 = aVar.R1(i11);
            if (bVarR1 instanceof k) {
                arrayList.add(Float.valueOf(((k) bVarR1).r0()));
            } else {
                arrayList.add(null);
            }
        }
        return new a(arrayList, aVar);
    }

    public static g20.a b(List<?> list) {
        if (list == null) {
            return null;
        }
        if (list instanceof a) {
            return ((a) list).f45754a;
        }
        g20.a aVar = new g20.a();
        for (Object obj : list) {
            if (obj instanceof String) {
                aVar.A0(new o((String) obj));
            } else if ((obj instanceof Integer) || (obj instanceof Long)) {
                aVar.A0(g20.h.X0(((Number) obj).longValue()));
            } else if ((obj instanceof Float) || (obj instanceof Double)) {
                aVar.A0(new g20.f(((Number) obj).floatValue()));
            } else if (obj instanceof c) {
                aVar.A0(((c) obj).d0());
            } else {
                if (obj != null) {
                    throw new IllegalArgumentException("Error: Don't know how to convert type to COSBase '" + obj.getClass().getName() + "'");
                }
                aVar.A0(j.f31167c);
            }
        }
        return aVar;
    }

    private List<g20.b> c(Collection<?> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            if (obj instanceof String) {
                arrayList.add(new o((String) obj));
            } else {
                arrayList.add(((c) obj).d0());
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.List, java.util.Collection
    public boolean add(E e11) {
        g20.d dVar = this.f45757d;
        if (dVar != null) {
            dVar.x2(this.f45758e, this.f45754a);
            this.f45757d = null;
        }
        if (e11 instanceof String) {
            this.f45754a.A0(new o((String) e11));
        } else {
            g20.a aVar = this.f45754a;
            if (aVar != null) {
                aVar.A0(((c) e11).d0());
            }
        }
        return this.f45755b.add(e11);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        if (this.f45756c) {
            throw new UnsupportedOperationException("Adding to a filtered List is not permitted");
        }
        if (this.f45757d != null && collection.size() > 0) {
            this.f45757d.x2(this.f45758e, this.f45754a);
            this.f45757d = null;
        }
        this.f45754a.W0(c(collection));
        return this.f45755b.addAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        g20.d dVar = this.f45757d;
        if (dVar != null) {
            dVar.x2(this.f45758e, null);
        }
        this.f45755b.clear();
        this.f45754a.clear();
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return this.f45755b.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return this.f45755b.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object obj) {
        return this.f45755b.equals(obj);
    }

    @Override // java.util.List
    public E get(int i11) {
        return this.f45755b.get(i11);
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return this.f45755b.hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return this.f45755b.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.f45755b.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return this.f45755b.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return this.f45755b.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return this.f45755b.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        if (this.f45756c) {
            throw new UnsupportedOperationException("removing entries from a filtered List is not permitted");
        }
        int iIndexOf = this.f45755b.indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        this.f45755b.remove(iIndexOf);
        this.f45754a.T1(iIndexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            g20.b bVarD0 = ((c) it.next()).d0();
            for (int size = this.f45754a.size() - 1; size >= 0; size--) {
                if (bVarD0.equals(this.f45754a.R1(size))) {
                    this.f45754a.T1(size);
                }
            }
        }
        return this.f45755b.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            g20.b bVarD0 = ((c) it.next()).d0();
            for (int size = this.f45754a.size() - 1; size >= 0; size--) {
                if (!bVarD0.equals(this.f45754a.R1(size))) {
                    this.f45754a.T1(size);
                }
            }
        }
        return this.f45755b.retainAll(collection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.List
    public E set(int i11, E e11) {
        if (this.f45756c) {
            throw new UnsupportedOperationException("Replacing an element in a filtered List is not permitted");
        }
        if (e11 instanceof String) {
            o oVar = new o((String) e11);
            g20.d dVar = this.f45757d;
            if (dVar != null && i11 == 0) {
                dVar.x2(this.f45758e, oVar);
            }
            this.f45754a.W1(i11, oVar);
        } else {
            g20.d dVar2 = this.f45757d;
            if (dVar2 != null && i11 == 0) {
                dVar2.x2(this.f45758e, ((c) e11).d0());
            }
            this.f45754a.W1(i11, ((c) e11).d0());
        }
        return this.f45755b.set(i11, e11);
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this.f45755b.size();
    }

    @Override // java.util.List
    public List<E> subList(int i11, int i12) {
        return this.f45755b.subList(i11, i12);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return this.f45755b.toArray();
    }

    public String toString() {
        return "COSArrayList{" + this.f45754a.toString() + "}";
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i11) {
        return this.f45755b.listIterator(i11);
    }

    @Override // java.util.List, java.util.Collection
    public <X> X[] toArray(X[] xArr) {
        return (X[]) this.f45755b.toArray(xArr);
    }

    public a(List<E> list, g20.a aVar) {
        this.f45756c = false;
        this.f45755b = list;
        this.f45754a = aVar;
        if (list.size() != aVar.size()) {
            this.f45756c = true;
        }
    }

    @Override // java.util.List
    public E remove(int i11) {
        if (!this.f45756c) {
            this.f45754a.T1(i11);
            return this.f45755b.remove(i11);
        }
        throw new UnsupportedOperationException("removing entries from a filtered List is not permitted");
    }

    @Override // java.util.List
    public boolean addAll(int i11, Collection<? extends E> collection) {
        if (!this.f45756c) {
            if (this.f45757d != null && collection.size() > 0) {
                this.f45757d.x2(this.f45758e, this.f45754a);
                this.f45757d = null;
            }
            this.f45754a.P0(i11, c(collection));
            return this.f45755b.addAll(i11, collection);
        }
        throw new UnsupportedOperationException("Inserting to a filtered List is not permitted");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.List
    public void add(int i11, E e11) {
        if (!this.f45756c) {
            g20.d dVar = this.f45757d;
            if (dVar != null) {
                dVar.x2(this.f45758e, this.f45754a);
                this.f45757d = null;
            }
            this.f45755b.add(i11, e11);
            if (e11 instanceof String) {
                this.f45754a.r0(i11, new o((String) e11));
                return;
            } else {
                this.f45754a.r0(i11, ((c) e11).d0());
                return;
            }
        }
        throw new UnsupportedOperationException("Adding an element in a filtered List is not permitted");
    }

    public a(E e11, g20.b bVar, g20.d dVar, i iVar) {
        this.f45756c = false;
        g20.a aVar = new g20.a();
        this.f45754a = aVar;
        aVar.A0(bVar);
        ArrayList arrayList = new ArrayList();
        this.f45755b = arrayList;
        arrayList.add(e11);
        this.f45757d = dVar;
        this.f45758e = iVar;
    }
}
