package ct;

import ct.v;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: Suppliers.java */
/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: compiled from: Suppliers.java */
    static final class a<T> implements u<T>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Object f22748a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final u<T> f22749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile transient boolean f22750c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        transient T f22751d;

        a(u<T> uVar) {
            this.f22749b = (u) o.n(uVar);
        }

        @Override // ct.u
        public T get() {
            if (!this.f22750c) {
                synchronized (this.f22748a) {
                    try {
                        if (!this.f22750c) {
                            T t11 = this.f22749b.get();
                            this.f22751d = t11;
                            this.f22750c = true;
                            return t11;
                        }
                    } finally {
                    }
                }
            }
            return (T) j.a(this.f22751d);
        }

        public String toString() {
            Object obj;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Suppliers.memoize(");
            if (this.f22750c) {
                obj = "<supplier that returned " + this.f22751d + ">";
            } else {
                obj = this.f22749b;
            }
            sb2.append(obj);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Suppliers.java */
    static final class b<T> implements u<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final u<Void> f22752d = new u() { // from class: ct.w
            @Override // ct.u
            public final Object get() {
                return v.b.a();
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f22753a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile u<T> f22754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private T f22755c;

        b(u<T> uVar) {
            this.f22754b = (u) o.n(uVar);
        }

        public static /* synthetic */ Void a() {
            throw new IllegalStateException();
        }

        @Override // ct.u
        public T get() {
            u<T> uVar = this.f22754b;
            u<T> uVar2 = (u<T>) f22752d;
            if (uVar != uVar2) {
                synchronized (this.f22753a) {
                    try {
                        if (this.f22754b != uVar2) {
                            T t11 = this.f22754b.get();
                            this.f22755c = t11;
                            this.f22754b = uVar2;
                            return t11;
                        }
                    } finally {
                    }
                }
            }
            return (T) j.a(this.f22755c);
        }

        public String toString() {
            Object obj = this.f22754b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Suppliers.memoize(");
            if (obj == f22752d) {
                obj = "<supplier that returned " + this.f22755c + ">";
            }
            sb2.append(obj);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: Suppliers.java */
    private static final class c<T> implements u<T>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final T f22756a;

        c(T t11) {
            this.f22756a = t11;
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return Objects.equals(this.f22756a, ((c) obj).f22756a);
            }
            return false;
        }

        @Override // ct.u
        public T get() {
            return this.f22756a;
        }

        public int hashCode() {
            return Objects.hash(this.f22756a);
        }

        public String toString() {
            return "Suppliers.ofInstance(" + this.f22756a + ")";
        }
    }

    public static <T> u<T> a(u<T> uVar) {
        return ((uVar instanceof b) || (uVar instanceof a)) ? uVar : uVar instanceof Serializable ? new a(uVar) : new b(uVar);
    }

    public static <T> u<T> b(T t11) {
        return new c(t11);
    }
}
