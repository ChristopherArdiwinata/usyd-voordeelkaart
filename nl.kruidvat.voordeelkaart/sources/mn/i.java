package mn;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: LruArrayPool.java */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements mn.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g<a, Object> f49950a = new g<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f49951b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, NavigableMap<Integer, Integer>> f49952c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, mn.a<?>> f49953d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f49954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f49955f;

    /* JADX INFO: compiled from: LruArrayPool.java */
    private static final class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f49956a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f49957b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Class<?> f49958c;

        a(b bVar) {
            this.f49956a = bVar;
        }

        @Override // mn.l
        public void a() {
            this.f49956a.c(this);
        }

        void b(int i11, Class<?> cls) {
            this.f49957b = i11;
            this.f49958c = cls;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f49957b == aVar.f49957b && this.f49958c == aVar.f49958c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i11 = this.f49957b * 31;
            Class<?> cls = this.f49958c;
            return i11 + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f49957b + "array=" + this.f49958c + '}';
        }
    }

    /* JADX INFO: compiled from: LruArrayPool.java */
    private static final class b extends c<a> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // mn.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        a e(int i11, Class<?> cls) {
            a aVarB = b();
            aVarB.b(i11, cls);
            return aVarB;
        }
    }

    public i(int i11) {
        this.f49954e = i11;
    }

    private void e(int i11, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapL = l(cls);
        Integer num = navigableMapL.get(Integer.valueOf(i11));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapL.remove(Integer.valueOf(i11));
                return;
            } else {
                navigableMapL.put(Integer.valueOf(i11), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i11 + ", this: " + this);
    }

    private void f() {
        g(this.f49954e);
    }

    private void g(int i11) {
        while (this.f49955f > i11) {
            Object objF = this.f49950a.f();
            fo.k.e(objF);
            mn.a aVarH = h(objF);
            this.f49955f -= aVarH.b(objF) * aVarH.a();
            e(aVarH.b(objF), objF.getClass());
            if (Log.isLoggable(aVarH.getTag(), 2)) {
                Log.v(aVarH.getTag(), "evicted: " + aVarH.b(objF));
            }
        }
    }

    private <T> mn.a<T> h(T t11) {
        return i(t11.getClass());
    }

    private <T> mn.a<T> i(Class<T> cls) {
        mn.a<T> fVar;
        mn.a<T> aVar = (mn.a) this.f49953d.get(cls);
        if (aVar != null) {
            return aVar;
        }
        if (cls.equals(int[].class)) {
            fVar = new h();
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            fVar = new f();
        }
        this.f49953d.put(cls, fVar);
        return fVar;
    }

    private <T> T j(a aVar) {
        return (T) this.f49950a.a(aVar);
    }

    private <T> T k(a aVar, Class<T> cls) {
        mn.a<T> aVarI = i(cls);
        T t11 = (T) j(aVar);
        if (t11 != null) {
            this.f49955f -= aVarI.b(t11) * aVarI.a();
            e(aVarI.b(t11), cls);
        }
        if (t11 != null) {
            return t11;
        }
        if (Log.isLoggable(aVarI.getTag(), 2)) {
            Log.v(aVarI.getTag(), "Allocated " + aVar.f49957b + " bytes");
        }
        return aVarI.newArray(aVar.f49957b);
    }

    private NavigableMap<Integer, Integer> l(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f49952c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f49952c.put(cls, treeMap);
        return treeMap;
    }

    private boolean m() {
        int i11 = this.f49955f;
        return i11 == 0 || this.f49954e / i11 >= 2;
    }

    private boolean n(int i11) {
        return i11 <= this.f49954e / 2;
    }

    private boolean o(int i11, Integer num) {
        if (num != null) {
            return m() || num.intValue() <= i11 * 8;
        }
        return false;
    }

    @Override // mn.b
    public synchronized void a(int i11) {
        try {
            if (i11 >= 40) {
                b();
            } else if (i11 >= 20 || i11 == 15) {
                g(this.f49954e / 2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // mn.b
    public synchronized void b() {
        g(0);
    }

    @Override // mn.b
    public synchronized <T> T c(int i11, Class<T> cls) {
        Integer numCeilingKey;
        try {
            numCeilingKey = l(cls).ceilingKey(Integer.valueOf(i11));
        } catch (Throwable th2) {
            throw th2;
        }
        return (T) k(o(i11, numCeilingKey) ? this.f49951b.e(numCeilingKey.intValue(), cls) : this.f49951b.e(i11, cls), cls);
    }

    @Override // mn.b
    public synchronized <T> T d(int i11, Class<T> cls) {
        return (T) k(this.f49951b.e(i11, cls), cls);
    }

    @Override // mn.b
    public synchronized <T> void put(T t11) {
        Class<?> cls = t11.getClass();
        mn.a<T> aVarI = i(cls);
        int iB = aVarI.b(t11);
        int iA = aVarI.a() * iB;
        if (n(iA)) {
            a aVarE = this.f49951b.e(iB, cls);
            this.f49950a.d(aVarE, t11);
            NavigableMap<Integer, Integer> navigableMapL = l(cls);
            Integer num = navigableMapL.get(Integer.valueOf(aVarE.f49957b));
            Integer numValueOf = Integer.valueOf(aVarE.f49957b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapL.put(numValueOf, Integer.valueOf(iIntValue));
            this.f49955f += iA;
            f();
        }
    }
}
