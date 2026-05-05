package ip;

/* JADX INFO: compiled from: PrimitiveArrayBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class w<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected T f39963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected a<T> f39964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected a<T> f39965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f39966d;

    /* JADX INFO: compiled from: PrimitiveArrayBuilder.java */
    static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final T f39967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f39968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a<T> f39969c;

        public a(T t11, int i11) {
            this.f39967a = t11;
            this.f39968b = i11;
        }

        public int a(T t11, int i11) {
            System.arraycopy(this.f39967a, 0, t11, i11, this.f39968b);
            return i11 + this.f39968b;
        }

        public T b() {
            return this.f39967a;
        }

        public void c(a<T> aVar) {
            if (this.f39969c != null) {
                throw new IllegalStateException();
            }
            this.f39969c = aVar;
        }

        public a<T> d() {
            return this.f39969c;
        }
    }

    protected w() {
    }

    protected abstract T a(int i11);

    protected void b() {
        a<T> aVar = this.f39965c;
        if (aVar != null) {
            this.f39963a = aVar.b();
        }
        this.f39965c = null;
        this.f39964b = null;
        this.f39966d = 0;
    }

    public final T c(T t11, int i11) {
        a<T> aVar = new a<>(t11, i11);
        if (this.f39964b == null) {
            this.f39965c = aVar;
            this.f39964b = aVar;
        } else {
            this.f39965c.c(aVar);
            this.f39965c = aVar;
        }
        this.f39966d += i11;
        return a(i11 < 16384 ? i11 + i11 : i11 + (i11 >> 2));
    }

    public int d() {
        return this.f39966d;
    }

    public T e(T t11, int i11) {
        int i12 = this.f39966d + i11;
        T tA = a(i12);
        int iA = 0;
        for (a<T> aVarD = this.f39964b; aVarD != null; aVarD = aVarD.d()) {
            iA = aVarD.a(tA, iA);
        }
        System.arraycopy(t11, 0, tA, iA, i11);
        int i13 = iA + i11;
        if (i13 == i12) {
            return tA;
        }
        throw new IllegalStateException("Should have gotten " + i12 + " entries, got " + i13);
    }

    public T f() {
        b();
        T t11 = this.f39963a;
        return t11 == null ? a(12) : t11;
    }
}
