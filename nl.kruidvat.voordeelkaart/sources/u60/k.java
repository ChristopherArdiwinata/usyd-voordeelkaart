package u60;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.collections.a1;
import kotlin.collections.n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u0;

/* JADX INFO: compiled from: SmartSet.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class k<T> extends kotlin.collections.j<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f75322c = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f75323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f75324b;

    /* JADX INFO: compiled from: SmartSet.kt */
    private static final class a<T> implements Iterator<T>, a40.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator<T> f75325a;

        public a(T[] array) {
            s.i(array, "array");
            this.f75325a = kotlin.jvm.internal.c.a(array);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f75325a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            return this.f75325a.next();
        }
    }

    /* JADX INFO: compiled from: SmartSet.kt */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final <T> k<T> a() {
            return new k<>(null);
        }

        public final <T> k<T> b(Collection<? extends T> set) {
            s.i(set, "set");
            k<T> kVar = new k<>(null);
            kVar.addAll(set);
            return kVar;
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: SmartSet.kt */
    private static final class c<T> implements Iterator<T>, a40.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f75326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f75327b = true;

        public c(T t11) {
            this.f75326a = t11;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f75327b;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f75327b) {
                throw new NoSuchElementException();
            }
            this.f75327b = false;
            return this.f75326a;
        }
    }

    public /* synthetic */ k(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final <T> k<T> c() {
        return f75322c.a();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(T t11) {
        Object obj;
        if (size() == 0) {
            this.f75323a = t11;
        } else if (size() == 1) {
            if (s.e(this.f75323a, t11)) {
                return false;
            }
            this.f75323a = new Object[]{this.f75323a, t11};
        } else if (size() < 5) {
            Object obj2 = this.f75323a;
            s.g(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] objArr = (Object[]) obj2;
            if (n.d0(objArr, t11)) {
                return false;
            }
            if (size() == 4) {
                LinkedHashSet linkedHashSetF = a1.f(Arrays.copyOf(objArr, objArr.length));
                linkedHashSetF.add(t11);
                obj = linkedHashSetF;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, size() + 1);
                s.h(objArrCopyOf, "copyOf(...)");
                objArrCopyOf[objArrCopyOf.length - 1] = t11;
                obj = objArrCopyOf;
            }
            this.f75323a = obj;
        } else {
            Object obj3 = this.f75323a;
            s.g(obj3, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!u0.e(obj3).add(t11)) {
                return false;
            }
        }
        d(size() + 1);
        return true;
    }

    @Override // kotlin.collections.j
    public int b() {
        return this.f75324b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f75323a = null;
        d(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (size() == 0) {
            return false;
        }
        if (size() == 1) {
            return s.e(this.f75323a, obj);
        }
        if (size() < 5) {
            Object obj2 = this.f75323a;
            s.g(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return n.d0((Object[]) obj2, obj);
        }
        Object obj3 = this.f75323a;
        s.g(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    public void d(int i11) {
        this.f75324b = i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<T> iterator() {
        if (size() == 0) {
            return Collections.EMPTY_SET.iterator();
        }
        if (size() == 1) {
            return new c(this.f75323a);
        }
        if (size() < 5) {
            Object obj = this.f75323a;
            s.g(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return new a((Object[]) obj);
        }
        Object obj2 = this.f75323a;
        s.g(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
        return u0.e(obj2).iterator();
    }

    private k() {
    }
}
