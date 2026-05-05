package dt;

/* JADX INFO: compiled from: RegularImmutableSet.java */
/* JADX INFO: loaded from: classes4.dex */
final class z<E> extends m<E> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object[] f24559h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final z<Object> f24560i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Object[] f24561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f24562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final transient Object[] f24563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient int f24564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient int f24565g;

    static {
        Object[] objArr = new Object[0];
        f24559h = objArr;
        f24560i = new z<>(objArr, 0, objArr, 0, 0);
    }

    z(Object[] objArr, int i11, Object[] objArr2, int i12, int i13) {
        this.f24561c = objArr;
        this.f24562d = i11;
        this.f24563e = objArr2;
        this.f24564f = i12;
        this.f24565g = i13;
    }

    @Override // dt.j
    int b(Object[] objArr, int i11) {
        System.arraycopy(this.f24561c, 0, objArr, i11, this.f24565g);
        return i11 + this.f24565g;
    }

    @Override // dt.j
    Object[] c() {
        return this.f24561c;
    }

    @Override // dt.j, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Object[] objArr = this.f24563e;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iB = i.b(obj);
        while (true) {
            int i11 = iB & this.f24564f;
            Object obj2 = objArr[i11];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iB = i11 + 1;
        }
    }

    @Override // dt.j
    int d() {
        return this.f24565g;
    }

    @Override // dt.j
    int f() {
        return 0;
    }

    @Override // dt.j
    boolean g() {
        return false;
    }

    @Override // dt.m, dt.j, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: h */
    public d0<E> iterator() {
        return a().iterator();
    }

    @Override // dt.m, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f24562d;
    }

    @Override // dt.m
    k<E> m() {
        return k.j(this.f24561c, this.f24565g);
    }

    @Override // dt.m
    boolean n() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f24565g;
    }
}
