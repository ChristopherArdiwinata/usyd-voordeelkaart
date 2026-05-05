package dt;

/* JADX INFO: compiled from: SingletonImmutableSet.java */
/* JADX INFO: loaded from: classes4.dex */
final class b0<E> extends m<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient E f24457c;

    b0(E e11) {
        this.f24457c = (E) ct.o.n(e11);
    }

    @Override // dt.m, dt.j
    public k<E> a() {
        return k.r(this.f24457c);
    }

    @Override // dt.j
    int b(Object[] objArr, int i11) {
        objArr[i11] = this.f24457c;
        return i11 + 1;
    }

    @Override // dt.j, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f24457c.equals(obj);
    }

    @Override // dt.j
    boolean g() {
        return false;
    }

    @Override // dt.m, dt.j, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: h */
    public d0<E> iterator() {
        return n.b(this.f24457c);
    }

    @Override // dt.m, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f24457c.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.f24457c.toString() + ']';
    }
}
