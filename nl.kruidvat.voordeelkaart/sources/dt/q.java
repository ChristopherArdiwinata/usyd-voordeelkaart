package dt;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import dt.q.h;
import dt.q.l;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: MapMakerInternalMap.java */
/* JADX INFO: loaded from: classes4.dex */
final class q<K, V, E extends h<K, V, E>, S extends l<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final y<Object, Object, d> f24491j = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final transient int f24492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient int f24493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient l<K, V, E, S>[] f24494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f24495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final ct.e<Object> f24496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final transient i<K, V, E, S> f24497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    transient Set<K> f24498g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    transient Collection<V> f24499h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    transient Set<Map.Entry<K, V>> f24500i;

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class a0 extends AbstractMap.SimpleEntry<K, V> {
        a0(K k11, V v11) {
            super(k11, v11);
        }

        @Override // java.util.AbstractMap.SimpleEntry, java.util.Map.Entry
        public V setValue(V v11) {
            q.this.put(getKey(), v11);
            return (V) super.setValue(v11);
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static abstract class b<K, V, E extends h<K, V, E>> implements h<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f24502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f24503b;

        b(K k11, int i11) {
            this.f24502a = k11;
            this.f24503b = i11;
        }

        @Override // dt.q.h
        public E b() {
            return null;
        }

        @Override // dt.q.h
        public final int c() {
            return this.f24503b;
        }

        @Override // dt.q.h
        public final K getKey() {
            return this.f24502a;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static abstract class c<K, V, E extends h<K, V, E>> extends WeakReference<K> implements h<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f24504a;

        c(ReferenceQueue<K> referenceQueue, K k11, int i11) {
            super(k11, referenceQueue);
            this.f24504a = i11;
        }

        @Override // dt.q.h
        public E b() {
            return null;
        }

        @Override // dt.q.h
        public final int c() {
            return this.f24504a;
        }

        @Override // dt.q.h
        public final K getKey() {
            return get();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class d implements h<Object, Object, d> {
        private d() {
            throw new AssertionError();
        }

        @Override // dt.q.h
        public int c() {
            throw new AssertionError();
        }

        @Override // dt.q.h
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public d b() {
            throw new AssertionError();
        }

        @Override // dt.q.h
        public Object getKey() {
            throw new AssertionError();
        }

        @Override // dt.q.h
        public Object getValue() {
            throw new AssertionError();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class e extends q<K, V, E, S>.g<Map.Entry<K, V>> {
        e() {
            super();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            return c();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class f extends AbstractSet<Map.Entry<K, V>> {
        f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            q.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = q.this.get(key)) != null && q.this.m().d(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return q.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new e();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && q.this.remove(key, entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return q.this.size();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    abstract class g<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f24508b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l<K, V, E, S> f24509c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        AtomicReferenceArray<E> f24510d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        E f24511e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        q<K, V, E, S>.a0 f24512f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        q<K, V, E, S>.a0 f24513g;

        g() {
            this.f24507a = q.this.f24494c.length - 1;
            a();
        }

        final void a() {
            this.f24512f = null;
            if (d() || e()) {
                return;
            }
            while (true) {
                int i11 = this.f24507a;
                if (i11 < 0) {
                    return;
                }
                l<K, V, E, S>[] lVarArr = q.this.f24494c;
                this.f24507a = i11 - 1;
                l<K, V, E, S> lVar = lVarArr[i11];
                this.f24509c = lVar;
                if (lVar.f24518b != 0) {
                    this.f24510d = this.f24509c.f24521e;
                    this.f24508b = r0.length() - 1;
                    if (e()) {
                        return;
                    }
                }
            }
        }

        boolean b(E e11) {
            try {
                Object key = e11.getKey();
                Object objD = q.this.d(e11);
                if (objD == null) {
                    this.f24509c.r();
                    return false;
                }
                this.f24512f = new a0(key, objD);
                this.f24509c.r();
                return true;
            } catch (Throwable th2) {
                this.f24509c.r();
                throw th2;
            }
        }

        q<K, V, E, S>.a0 c() {
            q<K, V, E, S>.a0 a0Var = this.f24512f;
            if (a0Var == null) {
                throw new NoSuchElementException();
            }
            this.f24513g = a0Var;
            a();
            return this.f24513g;
        }

        boolean d() {
            E e11 = this.f24511e;
            if (e11 == null) {
                return false;
            }
            while (true) {
                this.f24511e = (E) e11.b();
                E e12 = this.f24511e;
                if (e12 == null) {
                    return false;
                }
                if (b(e12)) {
                    return true;
                }
                e11 = this.f24511e;
            }
        }

        boolean e() {
            while (true) {
                int i11 = this.f24508b;
                if (i11 < 0) {
                    return false;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.f24510d;
                this.f24508b = i11 - 1;
                E e11 = atomicReferenceArray.get(i11);
                this.f24511e = e11;
                if (e11 != null && (b(e11) || d())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f24512f != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            dt.d.c(this.f24513g != null);
            q.this.remove(this.f24513g.getKey());
            this.f24513g = null;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    interface h<K, V, E extends h<K, V, E>> {
        E b();

        int c();

        K getKey();

        V getValue();
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    interface i<K, V, E extends h<K, V, E>, S extends l<K, V, E, S>> {
        void a(S s11, E e11, V v11);

        m b();

        S c(q<K, V, E, S> qVar, int i11);

        E d(S s11, K k11, int i11, E e11);

        E e(S s11, E e11, E e12);
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class j extends q<K, V, E, S>.g<K> {
        j() {
            super();
        }

        @Override // java.util.Iterator
        public K next() {
            return c().getKey();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class k extends AbstractSet<K> {
        k() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            q.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return q.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return q.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new j();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return q.this.remove(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return q.this.size();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static abstract class m {
        public static final m STRONG = new a("STRONG", 0);
        public static final m WEAK = new b("WEAK", 1);
        private static final /* synthetic */ m[] $VALUES = a();

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        enum a extends m {
            a(String str, int i11) {
                super(str, i11, null);
            }

            @Override // dt.q.m
            ct.e<Object> b() {
                return ct.e.c();
            }
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        enum b extends m {
            b(String str, int i11) {
                super(str, i11, null);
            }

            @Override // dt.q.m
            ct.e<Object> b() {
                return ct.e.f();
            }
        }

        private m(String str, int i11) {
        }

        private static /* synthetic */ m[] a() {
            return new m[]{STRONG, WEAK};
        }

        public static m valueOf(String str) {
            return (m) Enum.valueOf(m.class, str);
        }

        public static m[] values() {
            return (m[]) $VALUES.clone();
        }

        abstract ct.e<Object> b();

        /* synthetic */ m(String str, int i11, a aVar) {
            this(str, i11);
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static class n<K, V> extends b<K, V, n<K, V>> implements h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile V f24523c;

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static final class a<K, V> implements i<K, V, n<K, V>, o<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a<?, ?> f24524a = new a<>();

            a() {
            }

            static <K, V> a<K, V> g() {
                return (a<K, V>) f24524a;
            }

            @Override // dt.q.i
            public m b() {
                return m.STRONG;
            }

            @Override // dt.q.i
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public n<K, V> e(o<K, V> oVar, n<K, V> nVar, n<K, V> nVar2) {
                n<K, V> nVarD = d(oVar, nVar.f24502a, nVar.f24503b, nVar2);
                ((n) nVarD).f24523c = ((n) nVar).f24523c;
                return nVarD;
            }

            @Override // dt.q.i
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public n<K, V> d(o<K, V> oVar, K k11, int i11, n<K, V> nVar) {
                return nVar == null ? new n<>(k11, i11, null) : new b(k11, i11, nVar);
            }

            @Override // dt.q.i
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public o<K, V> c(q<K, V, n<K, V>, o<K, V>> qVar, int i11) {
                return new o<>(qVar, i11);
            }

            @Override // dt.q.i
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public void a(o<K, V> oVar, n<K, V> nVar, V v11) {
                ((n) nVar).f24523c = v11;
            }
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        private static final class b<K, V> extends n<K, V> {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final n<K, V> f24525d;

            b(K k11, int i11, n<K, V> nVar) {
                super(k11, i11, null);
                this.f24525d = nVar;
            }

            @Override // dt.q.b, dt.q.h
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public n<K, V> b() {
                return this.f24525d;
            }
        }

        /* synthetic */ n(Object obj, int i11, a aVar) {
            this(obj, i11);
        }

        @Override // dt.q.h
        public final V getValue() {
            return this.f24523c;
        }

        private n(K k11, int i11) {
            super(k11, i11);
            this.f24523c = null;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static class p<K, V> extends b<K, V, p<K, V>> implements x<K, V, p<K, V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile y<K, V, p<K, V>> f24526c;

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static final class a<K, V> implements i<K, V, p<K, V>, C0345q<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a<?, ?> f24527a = new a<>();

            a() {
            }

            static <K, V> a<K, V> g() {
                return (a<K, V>) f24527a;
            }

            @Override // dt.q.i
            public m b() {
                return m.WEAK;
            }

            @Override // dt.q.i
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public p<K, V> e(C0345q<K, V> c0345q, p<K, V> pVar, p<K, V> pVar2) {
                if (l.n(pVar)) {
                    return null;
                }
                p<K, V> pVarD = d(c0345q, pVar.f24502a, pVar.f24503b, pVar2);
                ((p) pVarD).f24526c = ((p) pVar).f24526c.b(((C0345q) c0345q).f24529g, pVarD);
                return pVarD;
            }

            @Override // dt.q.i
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public p<K, V> d(C0345q<K, V> c0345q, K k11, int i11, p<K, V> pVar) {
                return pVar == null ? new p<>(k11, i11, null) : new b(k11, i11, pVar);
            }

            @Override // dt.q.i
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public C0345q<K, V> c(q<K, V, p<K, V>, C0345q<K, V>> qVar, int i11) {
                return new C0345q<>(qVar, i11);
            }

            @Override // dt.q.i
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public void a(C0345q<K, V> c0345q, p<K, V> pVar, V v11) {
                y yVar = ((p) pVar).f24526c;
                ((p) pVar).f24526c = new z(((C0345q) c0345q).f24529g, v11, pVar);
                yVar.clear();
            }
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        private static final class b<K, V> extends p<K, V> {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final p<K, V> f24528d;

            b(K k11, int i11, p<K, V> pVar) {
                super(k11, i11, null);
                this.f24528d = pVar;
            }

            @Override // dt.q.b, dt.q.h
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public p<K, V> b() {
                return this.f24528d;
            }
        }

        /* synthetic */ p(Object obj, int i11, a aVar) {
            this(obj, i11);
        }

        @Override // dt.q.x
        public final y<K, V, p<K, V>> a() {
            return this.f24526c;
        }

        @Override // dt.q.h
        public final V getValue() {
            return this.f24526c.get();
        }

        private p(K k11, int i11) {
            super(k11, i11);
            this.f24526c = q.l();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class r extends q<K, V, E, S>.g<V> {
        r() {
            super();
        }

        @Override // java.util.Iterator
        public V next() {
            return c().getValue();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    final class s extends AbstractCollection<V> {
        s() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            q.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return q.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return q.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new r();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return q.this.size();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static class t<K, V> extends c<K, V, t<K, V>> implements h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile V f24532b;

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static final class a<K, V> implements i<K, V, t<K, V>, u<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a<?, ?> f24533a = new a<>();

            a() {
            }

            static <K, V> a<K, V> g() {
                return (a<K, V>) f24533a;
            }

            @Override // dt.q.i
            public m b() {
                return m.STRONG;
            }

            @Override // dt.q.i
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public t<K, V> e(u<K, V> uVar, t<K, V> tVar, t<K, V> tVar2) {
                K key = tVar.getKey();
                if (key == null) {
                    return null;
                }
                t<K, V> tVarD = d(uVar, key, tVar.f24504a, tVar2);
                ((t) tVarD).f24532b = ((t) tVar).f24532b;
                return tVarD;
            }

            @Override // dt.q.i
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public t<K, V> d(u<K, V> uVar, K k11, int i11, t<K, V> tVar) {
                return tVar == null ? new t<>(((u) uVar).f24535g, k11, i11, null) : new b(((u) uVar).f24535g, k11, i11, tVar, null);
            }

            @Override // dt.q.i
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public u<K, V> c(q<K, V, t<K, V>, u<K, V>> qVar, int i11) {
                return new u<>(qVar, i11);
            }

            @Override // dt.q.i
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public void a(u<K, V> uVar, t<K, V> tVar, V v11) {
                ((t) tVar).f24532b = v11;
            }
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        private static final class b<K, V> extends t<K, V> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final t<K, V> f24534c;

            /* synthetic */ b(ReferenceQueue referenceQueue, Object obj, int i11, t tVar, a aVar) {
                this(referenceQueue, obj, i11, tVar);
            }

            @Override // dt.q.c, dt.q.h
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public t<K, V> b() {
                return this.f24534c;
            }

            private b(ReferenceQueue<K> referenceQueue, K k11, int i11, t<K, V> tVar) {
                super(referenceQueue, k11, i11, null);
                this.f24534c = tVar;
            }
        }

        /* synthetic */ t(ReferenceQueue referenceQueue, Object obj, int i11, a aVar) {
            this(referenceQueue, obj, i11);
        }

        @Override // dt.q.h
        public final V getValue() {
            return this.f24532b;
        }

        private t(ReferenceQueue<K> referenceQueue, K k11, int i11) {
            super(referenceQueue, k11, i11);
            this.f24532b = null;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    private static class v<K, V> extends c<K, V, v<K, V>> implements x<K, V, v<K, V>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile y<K, V, v<K, V>> f24536b;

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        static final class a<K, V> implements i<K, V, v<K, V>, w<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a<?, ?> f24537a = new a<>();

            a() {
            }

            static <K, V> a<K, V> g() {
                return (a<K, V>) f24537a;
            }

            @Override // dt.q.i
            public m b() {
                return m.WEAK;
            }

            @Override // dt.q.i
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public v<K, V> e(w<K, V> wVar, v<K, V> vVar, v<K, V> vVar2) {
                K key = vVar.getKey();
                if (key == null || l.n(vVar)) {
                    return null;
                }
                v<K, V> vVarD = d(wVar, key, vVar.f24504a, vVar2);
                ((v) vVarD).f24536b = ((v) vVar).f24536b.b(((w) wVar).f24540h, vVarD);
                return vVarD;
            }

            @Override // dt.q.i
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public v<K, V> d(w<K, V> wVar, K k11, int i11, v<K, V> vVar) {
                return vVar == null ? new v<>(((w) wVar).f24539g, k11, i11) : new b(((w) wVar).f24539g, k11, i11, vVar);
            }

            @Override // dt.q.i
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public w<K, V> c(q<K, V, v<K, V>, w<K, V>> qVar, int i11) {
                return new w<>(qVar, i11);
            }

            @Override // dt.q.i
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public void a(w<K, V> wVar, v<K, V> vVar, V v11) {
                y yVar = ((v) vVar).f24536b;
                ((v) vVar).f24536b = new z(((w) wVar).f24540h, v11, vVar);
                yVar.clear();
            }
        }

        /* JADX INFO: compiled from: MapMakerInternalMap.java */
        private static final class b<K, V> extends v<K, V> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final v<K, V> f24538c;

            b(ReferenceQueue<K> referenceQueue, K k11, int i11, v<K, V> vVar) {
                super(referenceQueue, k11, i11);
                this.f24538c = vVar;
            }

            @Override // dt.q.c, dt.q.h
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public v<K, V> b() {
                return this.f24538c;
            }
        }

        v(ReferenceQueue<K> referenceQueue, K k11, int i11) {
            super(referenceQueue, k11, i11);
            this.f24536b = q.l();
        }

        @Override // dt.q.x
        public final y<K, V, v<K, V>> a() {
            return this.f24536b;
        }

        @Override // dt.q.h
        public final V getValue() {
            return this.f24536b.get();
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    interface x<K, V, E extends h<K, V, E>> extends h<K, V, E> {
        y<K, V, E> a();
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    interface y<K, V, E extends h<K, V, E>> {
        E a();

        y<K, V, E> b(ReferenceQueue<V> referenceQueue, E e11);

        void clear();

        V get();
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class z<K, V, E extends h<K, V, E>> extends WeakReference<V> implements y<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final E f24541a;

        z(ReferenceQueue<V> referenceQueue, V v11, E e11) {
            super(v11, referenceQueue);
            this.f24541a = e11;
        }

        @Override // dt.q.y
        public E a() {
            return this.f24541a;
        }

        @Override // dt.q.y
        public y<K, V, E> b(ReferenceQueue<V> referenceQueue, E e11) {
            return new z(referenceQueue, get(), e11);
        }
    }

    private q(dt.p pVar, i<K, V, E, S> iVar) {
        this.f24495d = Math.min(pVar.a(), WXMediaMessage.THUMB_LENGTH_LIMIT);
        this.f24496e = pVar.c();
        this.f24497f = iVar;
        int iMin = Math.min(pVar.b(), WXVideoFileObject.FILE_SIZE_LIMIT);
        int i11 = 0;
        int i12 = 1;
        int i13 = 0;
        int i14 = 1;
        while (i14 < this.f24495d) {
            i13++;
            i14 <<= 1;
        }
        this.f24493b = 32 - i13;
        this.f24492a = i14 - 1;
        this.f24494c = f(i14);
        int i15 = iMin / i14;
        while (i12 < (i14 * i15 < iMin ? i15 + 1 : i15)) {
            i12 <<= 1;
        }
        while (true) {
            l<K, V, E, S>[] lVarArr = this.f24494c;
            if (i11 >= lVarArr.length) {
                return;
            }
            lVarArr[i11] = c(i12);
            i11++;
        }
    }

    static <K, V> q<K, V, ? extends h<K, V, ?>, ?> b(dt.p pVar) {
        m mVarD = pVar.d();
        m mVar = m.STRONG;
        if (mVarD == mVar && pVar.e() == mVar) {
            return new q<>(pVar, n.a.g());
        }
        if (pVar.d() == mVar && pVar.e() == m.WEAK) {
            return new q<>(pVar, p.a.g());
        }
        m mVarD2 = pVar.d();
        m mVar2 = m.WEAK;
        if (mVarD2 == mVar2 && pVar.e() == mVar) {
            return new q<>(pVar, t.a.g());
        }
        if (pVar.d() == mVar2 && pVar.e() == mVar2) {
            return new q<>(pVar, v.a.g());
        }
        throw new AssertionError();
    }

    static int j(int i11) {
        int i12 = i11 + ((i11 << 15) ^ (-12931));
        int i13 = i12 ^ (i12 >>> 10);
        int i14 = i13 + (i13 << 3);
        int i15 = i14 ^ (i14 >>> 6);
        int i16 = i15 + (i15 << 2) + (i15 << 14);
        return i16 ^ (i16 >>> 16);
    }

    static <K, V, E extends h<K, V, E>> y<K, V, E> l() {
        return (y<K, V, E>) f24491j;
    }

    l<K, V, E, S> c(int i11) {
        return this.f24497f.c(this, i11);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (l<K, V, E, S> lVar : this.f24494c) {
            lVar.a();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iE = e(obj);
        return k(iE).c(obj, iE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        boolean z11 = false;
        if (obj == null) {
            return false;
        }
        l<K, V, E, S>[] lVarArr = this.f24494c;
        long j11 = -1;
        int i11 = 0;
        while (i11 < 3) {
            int length = lVarArr.length;
            long j12 = 0;
            for (?? r102 = z11; r102 < length; r102++) {
                l<K, V, E, S> lVar = lVarArr[r102];
                int i12 = lVar.f24518b;
                AtomicReferenceArray<E> atomicReferenceArray = lVar.f24521e;
                for (?? r13 = z11; r13 < atomicReferenceArray.length(); r13++) {
                    E eB = atomicReferenceArray.get(r13);
                    while (eB != null) {
                        V vL = lVar.l(eB);
                        boolean z12 = z11;
                        if (vL != null && m().d(obj, vL)) {
                            return true;
                        }
                        eB = eB.b();
                        z11 = z12;
                    }
                }
                j12 += (long) lVar.f24519c;
                z11 = z11;
            }
            boolean z13 = z11;
            if (j12 == j11) {
                return z13;
            }
            i11++;
            j11 = j12;
            z11 = z13;
        }
        return z11;
    }

    V d(E e11) {
        if (e11.getKey() == null) {
            return null;
        }
        return (V) e11.getValue();
    }

    int e(Object obj) {
        return j(this.f24496e.e(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f24500i;
        if (set != null) {
            return set;
        }
        f fVar = new f();
        this.f24500i = fVar;
        return fVar;
    }

    final l<K, V, E, S>[] f(int i11) {
        return new l[i11];
    }

    void g(E e11) {
        int iC = e11.c();
        k(iC).u(e11, iC);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iE = e(obj);
        return k(iE).h(obj, iE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void h(y<K, V, E> yVar) {
        h hVarA = yVar.a();
        int iC = hVarA.c();
        k(iC).v(hVarA.getKey(), iC, yVar);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        l<K, V, E, S>[] lVarArr = this.f24494c;
        long j11 = 0;
        for (int i11 = 0; i11 < lVarArr.length; i11++) {
            if (lVarArr[i11].f24518b != 0) {
                return false;
            }
            j11 += (long) lVarArr[i11].f24519c;
        }
        if (j11 == 0) {
            return true;
        }
        for (int i12 = 0; i12 < lVarArr.length; i12++) {
            if (lVarArr[i12].f24518b != 0) {
                return false;
            }
            j11 -= (long) lVarArr[i12].f24519c;
        }
        return j11 == 0;
    }

    l<K, V, E, S> k(int i11) {
        return this.f24494c[(i11 >>> this.f24493b) & this.f24492a];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f24498g;
        if (set != null) {
            return set;
        }
        k kVar = new k();
        this.f24498g = kVar;
        return kVar;
    }

    ct.e<Object> m() {
        return this.f24497f.b().b();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k11, V v11) {
        ct.o.n(k11);
        ct.o.n(v11);
        int iE = e(k11);
        return k(iE).t(k11, iE, v11, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K k11, V v11) {
        ct.o.n(k11);
        ct.o.n(v11);
        int iE = e(k11);
        return k(iE).t(k11, iE, v11, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iE = e(obj);
        return k(iE).x(obj, iE);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K k11, V v11, V v12) {
        ct.o.n(k11);
        ct.o.n(v12);
        if (v11 == null) {
            return false;
        }
        int iE = e(k11);
        return k(iE).B(k11, iE, v11, v12);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j11 = 0;
        for (l<K, V, E, S> lVar : this.f24494c) {
            j11 += (long) lVar.f24518b;
        }
        return gt.a.a(j11);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f24499h;
        if (collection != null) {
            return collection;
        }
        s sVar = new s();
        this.f24499h = sVar;
        return sVar;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iE = e(obj);
        return k(iE).y(obj, iE, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K k11, V v11) {
        ct.o.n(k11);
        ct.o.n(v11);
        int iE = e(k11);
        return k(iE).A(k11, iE, v11);
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    class a implements y<Object, Object, d> {
        a() {
        }

        @Override // dt.q.y
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public d a() {
            return null;
        }

        @Override // dt.q.y
        public Object get() {
            return null;
        }

        @Override // dt.q.y
        public void clear() {
        }

        @Override // dt.q.y
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public y<Object, Object, d> b(ReferenceQueue<Object> referenceQueue, d dVar) {
            return this;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static abstract class l<K, V, E extends h<K, V, E>, S extends l<K, V, E, S>> extends ReentrantLock {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final q<K, V, E, S> f24517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile int f24518b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f24519c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f24520d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile AtomicReferenceArray<E> f24521e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicInteger f24522f = new AtomicInteger();

        l(q<K, V, E, S> qVar, int i11) {
            this.f24517a = qVar;
            m(q(i11));
        }

        static <K, V, E extends h<K, V, E>> boolean n(E e11) {
            return e11.getValue() == null;
        }

        V A(K k11, int i11, V v11) {
            lock();
            try {
                s();
                AtomicReferenceArray<E> atomicReferenceArray = this.f24521e;
                int length = (atomicReferenceArray.length() - 1) & i11;
                E e11 = atomicReferenceArray.get(length);
                for (h hVarB = e11; hVarB != null; hVarB = hVarB.b()) {
                    Object key = hVarB.getKey();
                    if (hVarB.c() == i11 && key != null && this.f24517a.f24496e.d(k11, key)) {
                        V v12 = (V) hVarB.getValue();
                        if (v12 != null) {
                            this.f24519c++;
                            F(hVarB, v11);
                            return v12;
                        }
                        if (n(hVarB)) {
                            this.f24519c++;
                            h hVarZ = z(e11, hVarB);
                            int i12 = this.f24518b - 1;
                            atomicReferenceArray.set(length, (E) hVarZ);
                            this.f24518b = i12;
                        }
                        return null;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        boolean B(K k11, int i11, V v11, V v12) {
            lock();
            try {
                s();
                AtomicReferenceArray<E> atomicReferenceArray = this.f24521e;
                int length = (atomicReferenceArray.length() - 1) & i11;
                E e11 = atomicReferenceArray.get(length);
                for (h hVarB = e11; hVarB != null; hVarB = hVarB.b()) {
                    Object key = hVarB.getKey();
                    if (hVarB.c() == i11 && key != null && this.f24517a.f24496e.d(k11, key)) {
                        Object value = hVarB.getValue();
                        if (value != null) {
                            if (!this.f24517a.m().d(v11, value)) {
                                return false;
                            }
                            this.f24519c++;
                            F(hVarB, v12);
                            return true;
                        }
                        if (n(hVarB)) {
                            this.f24519c++;
                            h hVarZ = z(e11, hVarB);
                            int i12 = this.f24518b - 1;
                            atomicReferenceArray.set(length, (E) hVarZ);
                            this.f24518b = i12;
                        }
                        return false;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        void C() {
            D();
        }

        void D() {
            if (tryLock()) {
                try {
                    p();
                    this.f24522f.set(0);
                } finally {
                    unlock();
                }
            }
        }

        abstract S E();

        void F(E e11, V v11) {
            this.f24517a.f24497f.a(E(), e11, v11);
        }

        void G() {
            if (tryLock()) {
                try {
                    p();
                } finally {
                    unlock();
                }
            }
        }

        void a() {
            if (this.f24518b != 0) {
                lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = this.f24521e;
                    for (int i11 = 0; i11 < atomicReferenceArray.length(); i11++) {
                        atomicReferenceArray.set(i11, null);
                    }
                    o();
                    this.f24522f.set(0);
                    this.f24519c++;
                    this.f24518b = 0;
                    unlock();
                } catch (Throwable th2) {
                    unlock();
                    throw th2;
                }
            }
        }

        <T> void b(ReferenceQueue<T> referenceQueue) {
            while (referenceQueue.poll() != null) {
            }
        }

        boolean c(Object obj, int i11) {
            try {
                boolean z11 = false;
                if (this.f24518b == 0) {
                    return false;
                }
                h hVarK = k(obj, i11);
                if (hVarK != null) {
                    if (hVarK.getValue() != null) {
                        z11 = true;
                    }
                }
                return z11;
            } finally {
                r();
            }
        }

        E d(E e11, E e12) {
            return (E) this.f24517a.f24497f.e(E(), e11, e12);
        }

        void e(ReferenceQueue<K> referenceQueue) {
            int i11 = 0;
            do {
                Reference<? extends K> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.f24517a.g((h) referencePoll);
                i11++;
            } while (i11 != 16);
        }

        void f(ReferenceQueue<V> referenceQueue) {
            int i11 = 0;
            do {
                Reference<? extends V> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.f24517a.h((y) referencePoll);
                i11++;
            } while (i11 != 16);
        }

        /* JADX WARN: Multi-variable type inference failed */
        void g() {
            AtomicReferenceArray<E> atomicReferenceArray = this.f24521e;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i11 = this.f24518b;
            AtomicReferenceArray<E> atomicReferenceArrayQ = q(length << 1);
            this.f24520d = (atomicReferenceArrayQ.length() * 3) / 4;
            int length2 = atomicReferenceArrayQ.length() - 1;
            for (int i12 = 0; i12 < length; i12++) {
                E eB = atomicReferenceArray.get(i12);
                if (eB != null) {
                    h hVarB = eB.b();
                    int iC = eB.c() & length2;
                    if (hVarB == null) {
                        atomicReferenceArrayQ.set(iC, eB);
                    } else {
                        h hVar = eB;
                        while (hVarB != null) {
                            int iC2 = hVarB.c() & length2;
                            if (iC2 != iC) {
                                hVar = hVarB;
                                iC = iC2;
                            }
                            hVarB = hVarB.b();
                        }
                        atomicReferenceArrayQ.set(iC, hVar);
                        while (eB != hVar) {
                            int iC3 = eB.c() & length2;
                            h hVarD = d(eB, (h) atomicReferenceArrayQ.get(iC3));
                            if (hVarD != null) {
                                atomicReferenceArrayQ.set(iC3, hVarD);
                            } else {
                                i11--;
                            }
                            eB = eB.b();
                        }
                    }
                }
            }
            this.f24521e = atomicReferenceArrayQ;
            this.f24518b = i11;
        }

        V h(Object obj, int i11) {
            try {
                h hVarK = k(obj, i11);
                if (hVarK == null) {
                    r();
                    return null;
                }
                V v11 = (V) hVarK.getValue();
                if (v11 == null) {
                    G();
                }
                return v11;
            } finally {
                r();
            }
        }

        E i(Object obj, int i11) {
            if (this.f24518b == 0) {
                return null;
            }
            for (E e11 = (E) j(i11); e11 != null; e11 = (E) e11.b()) {
                if (e11.c() == i11) {
                    Object key = e11.getKey();
                    if (key == null) {
                        G();
                    } else if (this.f24517a.f24496e.d(obj, key)) {
                        return e11;
                    }
                }
            }
            return null;
        }

        E j(int i11) {
            return this.f24521e.get(i11 & (r0.length() - 1));
        }

        E k(Object obj, int i11) {
            return (E) i(obj, i11);
        }

        V l(E e11) {
            if (e11.getKey() == null) {
                G();
                return null;
            }
            V v11 = (V) e11.getValue();
            if (v11 != null) {
                return v11;
            }
            G();
            return null;
        }

        void m(AtomicReferenceArray<E> atomicReferenceArray) {
            this.f24520d = (atomicReferenceArray.length() * 3) / 4;
            this.f24521e = atomicReferenceArray;
        }

        AtomicReferenceArray<E> q(int i11) {
            return new AtomicReferenceArray<>(i11);
        }

        void r() {
            if ((this.f24522f.incrementAndGet() & 63) == 0) {
                C();
            }
        }

        void s() {
            D();
        }

        V t(K k11, int i11, V v11, boolean z11) {
            lock();
            try {
                s();
                int i12 = this.f24518b + 1;
                if (i12 > this.f24520d) {
                    g();
                    i12 = this.f24518b + 1;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.f24521e;
                int length = (atomicReferenceArray.length() - 1) & i11;
                E e11 = atomicReferenceArray.get(length);
                for (h hVarB = e11; hVarB != null; hVarB = hVarB.b()) {
                    Object key = hVarB.getKey();
                    if (hVarB.c() == i11 && key != null && this.f24517a.f24496e.d(k11, key)) {
                        V v12 = (V) hVarB.getValue();
                        if (v12 == null) {
                            this.f24519c++;
                            F(hVarB, v11);
                            this.f24518b = this.f24518b;
                            unlock();
                            return null;
                        }
                        if (z11) {
                            unlock();
                            return v12;
                        }
                        this.f24519c++;
                        F(hVarB, v11);
                        unlock();
                        return v12;
                    }
                }
                this.f24519c++;
                h hVarD = this.f24517a.f24497f.d(E(), k11, i11, e11);
                F(hVarD, v11);
                atomicReferenceArray.set(length, (E) hVarD);
                this.f24518b = i12;
                unlock();
                return null;
            } catch (Throwable th2) {
                unlock();
                throw th2;
            }
        }

        boolean u(E e11, int i11) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.f24521e;
                int length = i11 & (atomicReferenceArray.length() - 1);
                E e12 = atomicReferenceArray.get(length);
                for (h hVarB = e12; hVarB != null; hVarB = hVarB.b()) {
                    if (hVarB == e11) {
                        this.f24519c++;
                        h hVarZ = z(e12, hVarB);
                        int i12 = this.f24518b - 1;
                        atomicReferenceArray.set(length, (E) hVarZ);
                        this.f24518b = i12;
                        return true;
                    }
                }
                unlock();
                return false;
            } finally {
                unlock();
            }
        }

        boolean v(K k11, int i11, y<K, V, E> yVar) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.f24521e;
                int length = (atomicReferenceArray.length() - 1) & i11;
                E e11 = atomicReferenceArray.get(length);
                for (h hVarB = e11; hVarB != null; hVarB = hVarB.b()) {
                    Object key = hVarB.getKey();
                    if (hVarB.c() == i11 && key != null && this.f24517a.f24496e.d(k11, key)) {
                        if (((x) hVarB).a() != yVar) {
                            return false;
                        }
                        this.f24519c++;
                        h hVarZ = z(e11, hVarB);
                        int i12 = this.f24518b - 1;
                        atomicReferenceArray.set(length, (E) hVarZ);
                        this.f24518b = i12;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        V x(Object obj, int i11) {
            lock();
            try {
                s();
                AtomicReferenceArray<E> atomicReferenceArray = this.f24521e;
                int length = (atomicReferenceArray.length() - 1) & i11;
                E e11 = atomicReferenceArray.get(length);
                for (h hVarB = e11; hVarB != null; hVarB = hVarB.b()) {
                    Object key = hVarB.getKey();
                    if (hVarB.c() == i11 && key != null && this.f24517a.f24496e.d(obj, key)) {
                        V v11 = (V) hVarB.getValue();
                        if (v11 == null && !n(hVarB)) {
                            return null;
                        }
                        this.f24519c++;
                        h hVarZ = z(e11, hVarB);
                        int i12 = this.f24518b - 1;
                        atomicReferenceArray.set(length, (E) hVarZ);
                        this.f24518b = i12;
                        return v11;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x003d, code lost:
        
            if (r8.f24517a.m().d(r11, r4.getValue()) == false) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
        
            r5 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
        
            if (n(r4) == false) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
        
            r8.f24519c++;
            r9 = z(r3, r4);
            r10 = r8.f24518b - 1;
            r0.set(r1, (E) r9);
            r8.f24518b = r10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
        
            return r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
        
            return false;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        boolean y(java.lang.Object r9, int r10, java.lang.Object r11) {
            /*
                r8 = this;
                r8.lock()
                r8.s()     // Catch: java.lang.Throwable -> L5c
                java.util.concurrent.atomic.AtomicReferenceArray<E extends dt.q$h<K, V, E>> r0 = r8.f24521e     // Catch: java.lang.Throwable -> L5c
                int r1 = r0.length()     // Catch: java.lang.Throwable -> L5c
                r2 = 1
                int r1 = r1 - r2
                r1 = r1 & r10
                java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L5c
                dt.q$h r3 = (dt.q.h) r3     // Catch: java.lang.Throwable -> L5c
                r4 = r3
            L16:
                r5 = 0
                if (r4 == 0) goto L67
                java.lang.Object r6 = r4.getKey()     // Catch: java.lang.Throwable -> L5c
                int r7 = r4.c()     // Catch: java.lang.Throwable -> L5c
                if (r7 != r10) goto L62
                if (r6 == 0) goto L62
                dt.q<K, V, E extends dt.q$h<K, V, E>, S extends dt.q$l<K, V, E, S>> r7 = r8.f24517a     // Catch: java.lang.Throwable -> L5c
                ct.e<java.lang.Object> r7 = r7.f24496e     // Catch: java.lang.Throwable -> L5c
                boolean r6 = r7.d(r9, r6)     // Catch: java.lang.Throwable -> L5c
                if (r6 == 0) goto L62
                java.lang.Object r9 = r4.getValue()     // Catch: java.lang.Throwable -> L5c
                dt.q<K, V, E extends dt.q$h<K, V, E>, S extends dt.q$l<K, V, E, S>> r10 = r8.f24517a     // Catch: java.lang.Throwable -> L5c
                ct.e r10 = r10.m()     // Catch: java.lang.Throwable -> L5c
                boolean r9 = r10.d(r11, r9)     // Catch: java.lang.Throwable -> L5c
                if (r9 == 0) goto L41
                r5 = r2
                goto L47
            L41:
                boolean r9 = n(r4)     // Catch: java.lang.Throwable -> L5c
                if (r9 == 0) goto L5e
            L47:
                int r9 = r8.f24519c     // Catch: java.lang.Throwable -> L5c
                int r9 = r9 + r2
                r8.f24519c = r9     // Catch: java.lang.Throwable -> L5c
                dt.q$h r9 = r8.z(r3, r4)     // Catch: java.lang.Throwable -> L5c
                int r10 = r8.f24518b     // Catch: java.lang.Throwable -> L5c
                int r10 = r10 - r2
                r0.set(r1, r9)     // Catch: java.lang.Throwable -> L5c
                r8.f24518b = r10     // Catch: java.lang.Throwable -> L5c
                r8.unlock()
                return r5
            L5c:
                r9 = move-exception
                goto L6b
            L5e:
                r8.unlock()
                return r5
            L62:
                dt.q$h r4 = r4.b()     // Catch: java.lang.Throwable -> L5c
                goto L16
            L67:
                r8.unlock()
                return r5
            L6b:
                r8.unlock()
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: dt.q.l.y(java.lang.Object, int, java.lang.Object):boolean");
        }

        E z(E e11, E e12) {
            int i11 = this.f24518b;
            E e13 = (E) e12.b();
            while (e11 != e12) {
                h hVarD = d(e11, e13);
                if (hVarD != null) {
                    e13 = (E) hVarD;
                } else {
                    i11--;
                }
                e11 = (E) e11.b();
            }
            this.f24518b = i11;
            return e13;
        }

        void o() {
        }

        void p() {
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class o<K, V> extends l<K, V, n<K, V>, o<K, V>> {
        o(q<K, V, n<K, V>, o<K, V>> qVar, int i11) {
            super(qVar, i11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // dt.q.l
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public o<K, V> E() {
            return this;
        }
    }

    /* JADX INFO: renamed from: dt.q$q, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class C0345q<K, V> extends l<K, V, p<K, V>, C0345q<K, V>> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ReferenceQueue<V> f24529g;

        C0345q(q<K, V, p<K, V>, C0345q<K, V>> qVar, int i11) {
            super(qVar, i11);
            this.f24529g = new ReferenceQueue<>();
        }

        @Override // dt.q.l
        void o() {
            b(this.f24529g);
        }

        @Override // dt.q.l
        void p() {
            f(this.f24529g);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // dt.q.l
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public C0345q<K, V> E() {
            return this;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class u<K, V> extends l<K, V, t<K, V>, u<K, V>> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ReferenceQueue<K> f24535g;

        u(q<K, V, t<K, V>, u<K, V>> qVar, int i11) {
            super(qVar, i11);
            this.f24535g = new ReferenceQueue<>();
        }

        @Override // dt.q.l
        void o() {
            b(this.f24535g);
        }

        @Override // dt.q.l
        void p() {
            e(this.f24535g);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // dt.q.l
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public u<K, V> E() {
            return this;
        }
    }

    /* JADX INFO: compiled from: MapMakerInternalMap.java */
    static final class w<K, V> extends l<K, V, v<K, V>, w<K, V>> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ReferenceQueue<K> f24539g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final ReferenceQueue<V> f24540h;

        w(q<K, V, v<K, V>, w<K, V>> qVar, int i11) {
            super(qVar, i11);
            this.f24539g = new ReferenceQueue<>();
            this.f24540h = new ReferenceQueue<>();
        }

        @Override // dt.q.l
        void o() {
            b(this.f24539g);
        }

        @Override // dt.q.l
        void p() {
            e(this.f24539g);
            f(this.f24540h);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // dt.q.l
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public w<K, V> E() {
            return this;
        }
    }
}
