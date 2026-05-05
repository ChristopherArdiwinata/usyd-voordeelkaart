package cp;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: TypeNameIdResolver.java */
/* JADX INFO: loaded from: classes4.dex */
public class t extends s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final to.q<?> f21819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final ConcurrentHashMap<String, String> f21820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final Map<String, ro.k> f21821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final boolean f21822f;

    protected t(to.q<?> qVar, ro.k kVar, ConcurrentHashMap<String, String> concurrentHashMap, HashMap<String, ro.k> map) {
        super(kVar, qVar.A());
        this.f21819c = qVar;
        this.f21820d = concurrentHashMap;
        this.f21821e = map;
        this.f21822f = qVar.E(ro.q.ACCEPT_CASE_INSENSITIVE_VALUES);
    }

    protected static String g(Class<?> cls) {
        String name = cls.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf < 0 ? name : name.substring(iLastIndexOf + 1);
    }

    public static t i(to.q<?> qVar, ro.k kVar, Collection<bp.b> collection, boolean z11, boolean z12) {
        HashMap map;
        ConcurrentHashMap concurrentHashMap;
        if (z11 == z12) {
            throw new IllegalArgumentException();
        }
        if (z11) {
            concurrentHashMap = new ConcurrentHashMap();
            map = null;
        } else {
            map = new HashMap();
            concurrentHashMap = new ConcurrentHashMap(4);
        }
        boolean zE = qVar.E(ro.q.ACCEPT_CASE_INSENSITIVE_VALUES);
        if (collection != null) {
            for (bp.b bVar : collection) {
                Class<?> clsB = bVar.b();
                String strA = bVar.c() ? bVar.a() : g(clsB);
                if (z11) {
                    concurrentHashMap.put(clsB.getName(), strA);
                }
                if (z12) {
                    if (zE) {
                        strA = strA.toLowerCase();
                    }
                    ro.k kVar2 = (ro.k) map.get(strA);
                    if (kVar2 == null || !clsB.isAssignableFrom(kVar2.q())) {
                        map.put(strA, qVar.e(clsB));
                    }
                }
            }
        }
        return new t(qVar, kVar, concurrentHashMap, map);
    }

    @Override // bp.f
    public String a(Object obj) {
        return j(obj.getClass());
    }

    @Override // bp.f
    public String b() {
        TreeSet treeSet = new TreeSet();
        for (Map.Entry<String, ro.k> entry : this.f21821e.entrySet()) {
            if (entry.getValue().D()) {
                treeSet.add(entry.getKey());
            }
        }
        return treeSet.toString();
    }

    @Override // bp.f
    public ro.k d(ro.e eVar, String str) {
        return h(str);
    }

    @Override // bp.f
    public String e(Object obj, Class<?> cls) {
        return obj == null ? j(cls) : a(obj);
    }

    protected ro.k h(String str) {
        if (this.f21822f) {
            str = str.toLowerCase();
        }
        return this.f21821e.get(str);
    }

    protected String j(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        String name = cls.getName();
        String strG = this.f21820d.get(name);
        if (strG == null) {
            Class<?> clsQ = this.f21817a.I(cls).q();
            if (this.f21819c.D()) {
                strG = this.f21819c.g().d0(this.f21819c.B(clsQ).s());
            }
            if (strG == null) {
                strG = g(clsQ);
            }
            this.f21820d.put(name, strG);
        }
        return strG;
    }

    public String toString() {
        return String.format("[%s; id-to-type=%s]", getClass().getName(), this.f21821e);
    }
}
