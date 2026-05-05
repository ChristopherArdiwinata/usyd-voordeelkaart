package dt;

import java.util.Objects;

/* JADX INFO: compiled from: RegularImmutableList.java */
/* JADX INFO: loaded from: classes4.dex */
final class x<E> extends k<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final k<Object> f24542e = new x(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Object[] f24543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f24544d;

    x(Object[] objArr, int i11) {
        this.f24543c = objArr;
        this.f24544d = i11;
    }

    @Override // dt.k, dt.j
    int b(Object[] objArr, int i11) {
        System.arraycopy(this.f24543c, 0, objArr, i11, this.f24544d);
        return i11 + this.f24544d;
    }

    @Override // dt.j
    Object[] c() {
        return this.f24543c;
    }

    @Override // dt.j
    int d() {
        return this.f24544d;
    }

    @Override // dt.j
    int f() {
        return 0;
    }

    @Override // dt.j
    boolean g() {
        return false;
    }

    @Override // java.util.List
    public E get(int i11) {
        ct.o.l(i11, this.f24544d);
        E e11 = (E) this.f24543c[i11];
        Objects.requireNonNull(e11);
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f24544d;
    }
}
