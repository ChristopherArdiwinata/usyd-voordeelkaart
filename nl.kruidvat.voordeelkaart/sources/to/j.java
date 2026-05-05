package to;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ContextAttributes.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j {
    public static j b() {
        return a.b();
    }

    public abstract Object a(Object obj);

    public abstract j c(Object obj, Object obj2);

    /* JADX INFO: compiled from: ContextAttributes.java */
    public static class a extends j implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected static final a f74013c = new a(Collections.EMPTY_MAP);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected static final Object f74014d = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Map<?, ?> f74015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected transient Map<Object, Object> f74016b;

        protected a(Map<?, ?> map) {
            this.f74015a = map;
            this.f74016b = null;
        }

        public static j b() {
            return f74013c;
        }

        @Override // to.j
        public Object a(Object obj) {
            Object obj2;
            Map<Object, Object> map = this.f74016b;
            if (map == null || (obj2 = map.get(obj)) == null) {
                return this.f74015a.get(obj);
            }
            if (obj2 == f74014d) {
                return null;
            }
            return obj2;
        }

        @Override // to.j
        public j c(Object obj, Object obj2) {
            if (obj2 == null) {
                if (!this.f74015a.containsKey(obj)) {
                    Map<Object, Object> map = this.f74016b;
                    if (map != null && map.containsKey(obj)) {
                        this.f74016b.remove(obj);
                    }
                    return this;
                }
                obj2 = f74014d;
            }
            Map<Object, Object> map2 = this.f74016b;
            if (map2 == null) {
                return d(obj, obj2);
            }
            map2.put(obj, obj2);
            return this;
        }

        protected j d(Object obj, Object obj2) {
            HashMap map = new HashMap();
            if (obj2 == null) {
                obj2 = f74014d;
            }
            map.put(obj, obj2);
            return new a(this.f74015a, map);
        }

        protected a(Map<?, ?> map, Map<Object, Object> map2) {
            this.f74015a = map;
            this.f74016b = map2;
        }
    }
}
