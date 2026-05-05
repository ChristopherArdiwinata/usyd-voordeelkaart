package mu;

import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: Component.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f50037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<a0<? super T>> f50038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<q> f50039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f50040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f50041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g<T> f50042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set<Class<?>> f50043g;

    public static <T> b<T> c(Class<T> cls) {
        return new b<>(cls, new Class[0]);
    }

    @SafeVarargs
    public static <T> b<T> d(Class<T> cls, Class<? super T>... clsArr) {
        return new b<>(cls, clsArr);
    }

    public static <T> b<T> e(a0<T> a0Var) {
        return new b<>(a0Var, new a0[0]);
    }

    @SafeVarargs
    public static <T> b<T> f(a0<T> a0Var, a0<? super T>... a0VarArr) {
        return new b<>(a0Var, a0VarArr);
    }

    public static <T> c<T> l(final T t11, Class<T> cls) {
        return m(cls).f(new g() { // from class: mu.a
            @Override // mu.g
            public final Object a(d dVar) {
                return c.b(t11, dVar);
            }
        }).d();
    }

    public static <T> b<T> m(Class<T> cls) {
        return c(cls).g();
    }

    @SafeVarargs
    public static <T> c<T> q(final T t11, Class<T> cls, Class<? super T>... clsArr) {
        return d(cls, clsArr).f(new g() { // from class: mu.b
            @Override // mu.g
            public final Object a(d dVar) {
                return c.a(t11, dVar);
            }
        }).d();
    }

    public Set<q> g() {
        return this.f50039c;
    }

    public g<T> h() {
        return this.f50042f;
    }

    public String i() {
        return this.f50037a;
    }

    public Set<a0<? super T>> j() {
        return this.f50038b;
    }

    public Set<Class<?>> k() {
        return this.f50043g;
    }

    public boolean n() {
        return this.f50040d == 1;
    }

    public boolean o() {
        return this.f50040d == 2;
    }

    public boolean p() {
        return this.f50041e == 0;
    }

    public c<T> r(g<T> gVar) {
        return new c<>(this.f50037a, this.f50038b, this.f50039c, this.f50040d, this.f50041e, gVar, this.f50043g);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f50038b.toArray()) + ">{" + this.f50040d + ", type=" + this.f50041e + ", deps=" + Arrays.toString(this.f50039c.toArray()) + "}";
    }

    /* JADX INFO: compiled from: Component.java */
    public static class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f50044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<a0<? super T>> f50045b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set<q> f50046c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f50047d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f50048e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private g<T> f50049f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Set<Class<?>> f50050g;

        /* JADX INFO: Access modifiers changed from: private */
        public b<T> g() {
            this.f50048e = 1;
            return this;
        }

        private b<T> i(int i11) {
            z.d(this.f50047d == 0, "Instantiation type has already been set.");
            this.f50047d = i11;
            return this;
        }

        private void j(a0<?> a0Var) {
            z.a(!this.f50045b.contains(a0Var), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public b<T> b(q qVar) {
            z.c(qVar, "Null dependency");
            j(qVar.c());
            this.f50046c.add(qVar);
            return this;
        }

        public b<T> c() {
            return i(1);
        }

        public c<T> d() {
            z.d(this.f50049f != null, "Missing required property: factory.");
            return new c<>(this.f50044a, new HashSet(this.f50045b), new HashSet(this.f50046c), this.f50047d, this.f50048e, this.f50049f, this.f50050g);
        }

        public b<T> e() {
            return i(2);
        }

        public b<T> f(g<T> gVar) {
            this.f50049f = (g) z.c(gVar, "Null factory");
            return this;
        }

        public b<T> h(@NonNull String str) {
            this.f50044a = str;
            return this;
        }

        @SafeVarargs
        private b(Class<T> cls, Class<? super T>... clsArr) {
            this.f50044a = null;
            HashSet hashSet = new HashSet();
            this.f50045b = hashSet;
            this.f50046c = new HashSet();
            this.f50047d = 0;
            this.f50048e = 0;
            this.f50050g = new HashSet();
            z.c(cls, "Null interface");
            hashSet.add(a0.b(cls));
            for (Class<? super T> cls2 : clsArr) {
                z.c(cls2, "Null interface");
                this.f50045b.add(a0.b(cls2));
            }
        }

        @SafeVarargs
        private b(a0<T> a0Var, a0<? super T>... a0VarArr) {
            this.f50044a = null;
            HashSet hashSet = new HashSet();
            this.f50045b = hashSet;
            this.f50046c = new HashSet();
            this.f50047d = 0;
            this.f50048e = 0;
            this.f50050g = new HashSet();
            z.c(a0Var, "Null interface");
            hashSet.add(a0Var);
            for (a0<? super T> a0Var2 : a0VarArr) {
                z.c(a0Var2, "Null interface");
            }
            Collections.addAll(this.f50045b, a0VarArr);
        }
    }

    private c(String str, Set<a0<? super T>> set, Set<q> set2, int i11, int i12, g<T> gVar, Set<Class<?>> set3) {
        this.f50037a = str;
        this.f50038b = Collections.unmodifiableSet(set);
        this.f50039c = Collections.unmodifiableSet(set2);
        this.f50040d = i11;
        this.f50041e = i12;
        this.f50042f = gVar;
        this.f50043g = Collections.unmodifiableSet(set3);
    }

    public static /* synthetic */ Object a(Object obj, d dVar) {
        return obj;
    }

    public static /* synthetic */ Object b(Object obj, d dVar) {
        return obj;
    }
}
