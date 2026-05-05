package jp;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: PrivateMaxEntriesMap.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final int f42457p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final int f42458q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final int f42459r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ConcurrentMap<K, i<K, V>> f42460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f42461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long[] f42462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final jp.b<i<K, V>> f42463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final AtomicLong f42464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final AtomicLong f42465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Lock f42466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Queue<Runnable> f42467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final AtomicLongArray f42468i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final AtomicLongArray f42469j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final AtomicReferenceArray<i<K, V>> f42470k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final AtomicReference<d> f42471l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    transient Set<K> f42472m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    transient Collection<V> f42473n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    transient Set<Map.Entry<K, V>> f42474o;

    /* JADX INFO: compiled from: PrivateMaxEntriesMap.java */
    final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i<K, V> f42475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f42476b;

        b(i<K, V> iVar, int i11) {
            this.f42476b = i11;
            this.f42475a = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            AtomicLong atomicLong = c.this.f42464e;
            atomicLong.lazySet(atomicLong.get() + ((long) this.f42476b));
            if (((n) this.f42475a.get()).b()) {
                c.this.f42463d.add(this.f42475a);
                c.this.o();
            }
        }
    }

    /* JADX INFO: renamed from: jp.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PrivateMaxEntriesMap.java */
    public static final class C0600c<K, V> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f42480c = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f42479b = 16;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f42478a = 16;

        public c<K, V> a() {
            c.h(this.f42480c >= 0);
            return new c<>(this);
        }

        public C0600c<K, V> b(int i11) {
            c.f(i11 > 0);
            this.f42478a = i11;
            return this;
        }

        public C0600c<K, V> c(int i11) {
            c.f(i11 >= 0);
            this.f42479b = i11;
            return this;
        }

        public C0600c<K, V> d(long j11) {
            c.f(j11 >= 0);
            this.f42480c = j11;
            return this;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: PrivateMaxEntriesMap.java */
    static abstract class d {
        private static final /* synthetic */ d[] $VALUES;
        public static final d IDLE;
        public static final d PROCESSING;
        public static final d REQUIRED;

        /* JADX INFO: compiled from: PrivateMaxEntriesMap.java */
        enum a extends d {
            a(String str, int i11) {
                super(str, i11);
            }

            @Override // jp.c.d
            boolean a(boolean z11) {
                return !z11;
            }
        }

        /* JADX INFO: compiled from: PrivateMaxEntriesMap.java */
        enum b extends d {
            b(String str, int i11) {
                super(str, i11);
            }

            @Override // jp.c.d
            boolean a(boolean z11) {
                return true;
            }
        }

        /* JADX INFO: renamed from: jp.c$d$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PrivateMaxEntriesMap.java */
        enum C0601c extends d {
            C0601c(String str, int i11) {
                super(str, i11);
            }

            @Override // jp.c.d
            boolean a(boolean z11) {
                return false;
            }
        }

        static {
            a aVar = new a("IDLE", 0);
            IDLE = aVar;
            b bVar = new b("REQUIRED", 1);
            REQUIRED = bVar;
            C0601c c0601c = new C0601c("PROCESSING", 2);
            PROCESSING = c0601c;
            $VALUES = new d[]{aVar, bVar, c0601c};
        }

        private d(String str, int i11) {
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }

        abstract boolean a(boolean z11);
    }

    /* JADX INFO: compiled from: PrivateMaxEntriesMap.java */
    final class e implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator<i<K, V>> f42481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        i<K, V> f42482b;

        e() {
            this.f42481a = c.this.f42460a.values().iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f42482b = this.f42481a.next();
            return new o(this.f42482b);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f42481a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            c.h(this.f42482b != null);
            c.this.remove(this.f42482b.f42491a);
            this.f42482b = null;
        }
    }

    /* JADX INFO: compiled from: PrivateMaxEntriesMap.java */
    final class f extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c<K, V> f42484a;

        f() {
            this.f42484a = c.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            throw new UnsupportedOperationException("ConcurrentLinkedHashMap does not allow add to be called on entrySet()");
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f42484a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            i<K, V> iVar = this.f42484a.f42460a.get(entry.getKey());
            return iVar != null && iVar.g().equals(entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new e();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f42484a.remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f42484a.size();
        }
    }

    /* JADX INFO: compiled from: PrivateMaxEntriesMap.java */
    final class g implements Iterator<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator<K> f42486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        K f42487b;

        g() {
            this.f42486a = c.this.f42460a.keySet().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f42486a.hasNext();
        }

        @Override // java.util.Iterator
        public K next() {
            K next = this.f42486a.next();
            this.f42487b = next;
            return next;
        }

        @Override // java.util.Iterator
        public void remove() {
            c.h(this.f42487b != null);
            c.this.remove(this.f42487b);
            this.f42487b = null;
        }
    }

    /* JADX INFO: compiled from: PrivateMaxEntriesMap.java */
    final class h extends AbstractSet<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c<K, V> f42489a;

        h() {
            this.f42489a = c.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f42489a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return c.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return this.f42489a.remove(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f42489a.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return this.f42489a.f42460a.keySet().toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) this.f42489a.f42460a.keySet().toArray(tArr);
        }
    }

    /* JADX INFO: compiled from: PrivateMaxEntriesMap.java */
    static final class i<K, V> extends AtomicReference<n<V>> implements jp.a<i<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f42491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        i<K, V> f42492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        i<K, V> f42493c;

        i(K k11, n<V> nVar) {
            super(nVar);
            this.f42491a = k11;
        }

        @Override // jp.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i<K, V> b() {
            return this.f42493c;
        }

        @Override // jp.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public i<K, V> d() {
            return this.f42492b;
        }

        V g() {
            return ((n) get()).f42504b;
        }

        @Override // jp.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(i<K, V> iVar) {
            this.f42493c = iVar;
        }

        @Override // jp.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void f(i<K, V> iVar) {
            this.f42492b = iVar;
        }
    }

    /* JADX INFO: compiled from: PrivateMaxEntriesMap.java */
    final class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i<K, V> f42494a;

        j(i<K, V> iVar) {
            this.f42494a = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f42463d.C(this.f42494a);
            c.this.q(this.f42494a);
        }
    }

    /* JADX INFO: compiled from: PrivateMaxEntriesMap.java */
    final class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f42496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final i<K, V> f42497b;

        k(i<K, V> iVar, int i11) {
            this.f42496a = i11;
            this.f42497b = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            AtomicLong atomicLong = c.this.f42464e;
            atomicLong.lazySet(atomicLong.get() + ((long) this.f42496a));
            c.this.d(this.f42497b);
            c.this.o();
        }
    }

    /* JADX INFO: compiled from: PrivateMaxEntriesMap.java */
    final class l implements Iterator<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator<i<K, V>> f42499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        i<K, V> f42500b;

        l() {
            this.f42499a = c.this.f42460a.values().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f42499a.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            i<K, V> next = this.f42499a.next();
            this.f42500b = next;
            return next.g();
        }

        @Override // java.util.Iterator
        public void remove() {
            c.h(this.f42500b != null);
            c.this.remove(this.f42500b.f42491a);
            this.f42500b = null;
        }
    }

    /* JADX INFO: compiled from: PrivateMaxEntriesMap.java */
    final class m extends AbstractCollection<V> {
        m() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            c.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return c.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new l();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return c.this.size();
        }
    }

    /* JADX INFO: compiled from: PrivateMaxEntriesMap.java */
    static final class n<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f42503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final V f42504b;

        n(V v11, int i11) {
            this.f42503a = i11;
            this.f42504b = v11;
        }

        boolean a(Object obj) {
            V v11 = this.f42504b;
            return obj == v11 || v11.equals(obj);
        }

        boolean b() {
            return this.f42503a > 0;
        }
    }

    /* JADX INFO: compiled from: PrivateMaxEntriesMap.java */
    final class o extends AbstractMap.SimpleEntry<K, V> {
        o(i<K, V> iVar) {
            super(iVar.f42491a, iVar.g());
        }

        @Override // java.util.AbstractMap.SimpleEntry, java.util.Map.Entry
        public V setValue(V v11) {
            c.this.put(getKey(), v11);
            return (V) super.setValue(v11);
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f42457p = iAvailableProcessors;
        int iMin = Math.min(4, e(iAvailableProcessors));
        f42458q = iMin;
        f42459r = iMin - 1;
    }

    c(C0600c<K, V> c0600c) {
        int i11 = c0600c.f42478a;
        this.f42461b = i11;
        this.f42465f = new AtomicLong(Math.min(c0600c.f42480c, 9223372034707292160L));
        this.f42460a = new ConcurrentHashMap(c0600c.f42479b, 0.75f, i11);
        this.f42466g = new ReentrantLock();
        this.f42464e = new AtomicLong();
        this.f42463d = new jp.b<>();
        this.f42467h = new ConcurrentLinkedQueue();
        this.f42471l = new AtomicReference<>(d.IDLE);
        int i12 = f42458q;
        this.f42462c = new long[i12];
        this.f42468i = new AtomicLongArray(i12);
        this.f42469j = new AtomicLongArray(i12);
        this.f42470k = new AtomicReferenceArray<>(i12 * 16);
    }

    static int e(int i11) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i11 - 1));
    }

    static void f(boolean z11) {
        if (!z11) {
            throw new IllegalArgumentException();
        }
    }

    static void g(Object obj) {
        obj.getClass();
    }

    static void h(boolean z11) {
        if (!z11) {
            throw new IllegalStateException();
        }
    }

    static int t() {
        return ((int) Thread.currentThread().getId()) & f42459r;
    }

    private static int u(int i11, int i12) {
        return (i11 * 16) + i12;
    }

    void b(i<K, V> iVar) {
        int iT = t();
        k(iT, v(iT, iVar));
    }

    void c(Runnable runnable) {
        this.f42467h.add(runnable);
        this.f42471l.lazySet(d.REQUIRED);
        x();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f42466g.lock();
        while (true) {
            try {
                i<K, V> iVar = (i) this.f42463d.poll();
                if (iVar == null) {
                    break;
                }
                this.f42460a.remove(iVar.f42491a, iVar);
                q(iVar);
            } catch (Throwable th2) {
                this.f42466g.unlock();
                throw th2;
            }
        }
        for (int i11 = 0; i11 < this.f42470k.length(); i11++) {
            this.f42470k.lazySet(i11, null);
        }
        while (true) {
            Runnable runnablePoll = this.f42467h.poll();
            if (runnablePoll == null) {
                this.f42466g.unlock();
                return;
            }
            runnablePoll.run();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.f42460a.containsKey(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        g(obj);
        Iterator<i<K, V>> it = this.f42460a.values().iterator();
        while (it.hasNext()) {
            if (it.next().g().equals(obj)) {
                return true;
            }
        }
        return false;
    }

    void d(i<K, V> iVar) {
        if (this.f42463d.f(iVar)) {
            this.f42463d.m(iVar);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f42474o;
        if (set != null) {
            return set;
        }
        f fVar = new f();
        this.f42474o = fVar;
        return fVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        i<K, V> iVar = this.f42460a.get(obj);
        if (iVar == null) {
            return null;
        }
        b(iVar);
        return iVar.g();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this.f42460a.isEmpty();
    }

    void j() {
        m();
        n();
    }

    void k(int i11, long j11) {
        if (this.f42471l.get().a(j11 - this.f42469j.get(i11) < 4)) {
            x();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f42472m;
        if (set != null) {
            return set;
        }
        h hVar = new h();
        this.f42472m = hVar;
        return hVar;
    }

    void l(int i11) {
        int iU;
        i<K, V> iVar;
        long j11 = this.f42468i.get(i11);
        for (int i12 = 0; i12 < 8 && (iVar = this.f42470k.get((iU = u(i11, (int) (this.f42462c[i11] & 15))))) != null; i12++) {
            this.f42470k.lazySet(iU, null);
            d(iVar);
            long[] jArr = this.f42462c;
            jArr[i11] = jArr[i11] + 1;
        }
        this.f42469j.lazySet(i11, j11);
    }

    void m() {
        int id2 = (int) Thread.currentThread().getId();
        int i11 = f42458q + id2;
        while (id2 < i11) {
            l(f42459r & id2);
            id2++;
        }
    }

    void n() {
        Runnable runnablePoll;
        for (int i11 = 0; i11 < 16 && (runnablePoll = this.f42467h.poll()) != null; i11++) {
            runnablePoll.run();
        }
    }

    void o() {
        i<K, V> iVar;
        while (p() && (iVar = (i) this.f42463d.poll()) != null) {
            this.f42460a.remove(iVar.f42491a, iVar);
            q(iVar);
        }
    }

    boolean p() {
        return this.f42464e.get() > this.f42465f.get();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k11, V v11) {
        return s(k11, v11, false);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K k11, V v11) {
        return s(k11, v11, true);
    }

    void q(i<K, V> iVar) {
        n nVar;
        do {
            nVar = (n) iVar.get();
        } while (!iVar.compareAndSet(nVar, new n(nVar.f42504b, 0)));
        AtomicLong atomicLong = this.f42464e;
        atomicLong.lazySet(atomicLong.get() - ((long) Math.abs(nVar.f42503a)));
    }

    void r(i<K, V> iVar) {
        n nVar;
        do {
            nVar = (n) iVar.get();
            if (!nVar.b()) {
                return;
            }
        } while (!iVar.compareAndSet(nVar, new n(nVar.f42504b, -nVar.f42503a)));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        i<K, V> iVarRemove = this.f42460a.remove(obj);
        if (iVarRemove == null) {
            return null;
        }
        r(iVarRemove);
        c(new j(iVarRemove));
        return iVarRemove.g();
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K k11, V v11) {
        n nVar;
        g(k11);
        g(v11);
        n nVar2 = new n(v11, 1);
        i<K, V> iVar = this.f42460a.get(k11);
        if (iVar == null) {
            return null;
        }
        do {
            nVar = (n) iVar.get();
            if (!nVar.b()) {
                return null;
            }
        } while (!iVar.compareAndSet(nVar, nVar2));
        int i11 = 1 - nVar.f42503a;
        if (i11 == 0) {
            b(iVar);
        } else {
            c(new k(iVar, i11));
        }
        return nVar.f42504b;
    }

    V s(K k11, V v11, boolean z11) {
        n nVar;
        g(k11);
        g(v11);
        n nVar2 = new n(v11, 1);
        i<K, V> iVar = new i<>(k11, nVar2);
        while (true) {
            i<K, V> iVarPutIfAbsent = this.f42460a.putIfAbsent(iVar.f42491a, iVar);
            if (iVarPutIfAbsent == null) {
                c(new b(iVar, 1));
                return null;
            }
            if (z11) {
                b(iVarPutIfAbsent);
                return iVarPutIfAbsent.g();
            }
            do {
                nVar = (n) iVarPutIfAbsent.get();
                if (!nVar.b()) {
                    break;
                }
            } while (!iVarPutIfAbsent.compareAndSet(nVar, nVar2));
            int i11 = 1 - nVar.f42503a;
            if (i11 == 0) {
                b(iVarPutIfAbsent);
            } else {
                c(new k(iVarPutIfAbsent, i11));
            }
            return nVar.f42504b;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f42460a.size();
    }

    long v(int i11, i<K, V> iVar) {
        long j11 = this.f42468i.get(i11);
        this.f42468i.lazySet(i11, 1 + j11);
        this.f42470k.lazySet(u(i11, (int) (15 & j11)), iVar);
        return j11;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f42473n;
        if (collection != null) {
            return collection;
        }
        m mVar = new m();
        this.f42473n = mVar;
        return mVar;
    }

    void x() {
        if (this.f42466g.tryLock()) {
            try {
                AtomicReference<d> atomicReference = this.f42471l;
                d dVar = d.PROCESSING;
                atomicReference.lazySet(dVar);
                j();
                androidx.camera.view.i.a(this.f42471l, dVar, d.IDLE);
                this.f42466g.unlock();
            } catch (Throwable th2) {
                androidx.camera.view.i.a(this.f42471l, d.PROCESSING, d.IDLE);
                this.f42466g.unlock();
                throw th2;
            }
        }
    }

    boolean z(i<K, V> iVar, n<V> nVar) {
        if (nVar.b()) {
            return iVar.compareAndSet(nVar, new n(nVar.f42504b, -nVar.f42503a));
        }
        return false;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        i<K, V> iVar = this.f42460a.get(obj);
        if (iVar != null && obj2 != null) {
            n<V> nVar = (n) iVar.get();
            while (true) {
                if (!nVar.a(obj2)) {
                    break;
                }
                if (z(iVar, nVar)) {
                    if (this.f42460a.remove(obj, iVar)) {
                        c(new j(iVar));
                        return true;
                    }
                } else {
                    nVar = (n) iVar.get();
                    if (!nVar.b()) {
                        break;
                    }
                }
            }
        }
        return false;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K k11, V v11, V v12) {
        n nVar;
        g(k11);
        g(v11);
        g(v12);
        n nVar2 = new n(v12, 1);
        i<K, V> iVar = this.f42460a.get(k11);
        if (iVar == null) {
            return false;
        }
        do {
            nVar = (n) iVar.get();
            if (!nVar.b() || !nVar.a(v11)) {
                return false;
            }
        } while (!iVar.compareAndSet(nVar, nVar2));
        int i11 = 1 - nVar.f42503a;
        if (i11 == 0) {
            b(iVar);
        } else {
            c(new k(iVar, i11));
        }
        return true;
    }
}
