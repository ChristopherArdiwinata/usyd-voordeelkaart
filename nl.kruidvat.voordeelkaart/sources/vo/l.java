package vo;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: JavaUtilCollectionsDeserializers.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l {

    /* JADX INFO: compiled from: JavaUtilCollectionsDeserializers.java */
    private static class a implements ip.j<Object, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ro.k f81447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f81448b;

        a(int i11, ro.k kVar) {
            this.f81447a = kVar;
            this.f81448b = i11;
        }

        private void c(int i11) {
            if (i11 == 1) {
                return;
            }
            throw new IllegalArgumentException("Can not deserialize Singleton container from " + i11 + " entries");
        }

        @Override // ip.j
        public ro.k a(hp.p pVar) {
            return this.f81447a;
        }

        @Override // ip.j
        public ro.k b(hp.p pVar) {
            return this.f81447a;
        }

        @Override // ip.j
        public Object convert(Object obj) {
            if (obj == null) {
                return null;
            }
            switch (this.f81448b) {
                case 1:
                    Set set = (Set) obj;
                    c(set.size());
                    return Collections.singleton(set.iterator().next());
                case 2:
                    List list = (List) obj;
                    c(list.size());
                    return Collections.singletonList(list.get(0));
                case 3:
                    Map map = (Map) obj;
                    c(map.size());
                    Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
                    return Collections.singletonMap(entry.getKey(), entry.getValue());
                case 4:
                    return Collections.unmodifiableSet((Set) obj);
                case 5:
                    return Collections.unmodifiableList((List) obj);
                case 6:
                    return Collections.unmodifiableMap((Map) obj);
                case 7:
                    return Collections.synchronizedSet((Set) obj);
                case 8:
                    return Collections.synchronizedCollection((Collection) obj);
                case 9:
                    return Collections.synchronizedList((List) obj);
                case 10:
                    return Collections.synchronizedMap((Map) obj);
                default:
                    return obj;
            }
        }
    }

    private static String a(String str) {
        if (str.startsWith("Singleton")) {
            return str.substring(9);
        }
        return null;
    }

    private static String b(String str) {
        if (str.startsWith("Synchronized")) {
            return str.substring(12);
        }
        return null;
    }

    private static String c(String str) {
        if (str.startsWith("Unmodifiable")) {
            return str.substring(12);
        }
        return null;
    }

    private static String d(String str) {
        if (str.startsWith("java.util.Arrays$")) {
            return str.substring(17);
        }
        return null;
    }

    private static String e(String str) {
        if (str.startsWith("java.util.ImmutableCollections$")) {
            return str.substring(31);
        }
        return null;
    }

    private static String f(String str) {
        if (str.startsWith("java.util.Collections$")) {
            return str.substring(22);
        }
        return null;
    }

    static a g(int i11, ro.k kVar, Class<?> cls) {
        return new a(i11, kVar.i(cls));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static ro.l<?> h(ro.g r8, ro.k r9) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vo.l.h(ro.g, ro.k):ro.l");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static ro.l<?> i(ro.g r5, ro.k r6) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            java.lang.Class r5 = r6.q()
            java.lang.String r5 = r5.getName()
            java.lang.String r0 = f(r5)
            r1 = 6
            java.lang.Class<java.util.Map> r2 = java.util.Map.class
            java.lang.String r3 = "Map"
            r4 = 0
            if (r0 == 0) goto L4a
            java.lang.String r5 = c(r0)
            if (r5 == 0) goto L25
            boolean r5 = r5.contains(r3)
            if (r5 == 0) goto L5b
            vo.l$a r5 = g(r1, r6, r2)
            goto L5c
        L25:
            java.lang.String r5 = a(r0)
            if (r5 == 0) goto L37
            boolean r5 = r5.contains(r3)
            if (r5 == 0) goto L5b
            r5 = 3
            vo.l$a r5 = g(r5, r6, r2)
            goto L5c
        L37:
            java.lang.String r5 = b(r0)
            if (r5 == 0) goto L5b
            boolean r5 = r5.contains(r3)
            if (r5 == 0) goto L5b
            r5 = 10
            vo.l$a r5 = g(r5, r6, r2)
            goto L5c
        L4a:
            java.lang.String r5 = e(r5)
            if (r5 == 0) goto L5b
            boolean r5 = r5.contains(r3)
            if (r5 == 0) goto L5b
            vo.l$a r5 = g(r1, r6, r2)
            goto L5c
        L5b:
            r5 = r4
        L5c:
            if (r5 != 0) goto L5f
            return r4
        L5f:
            wo.b0 r6 = new wo.b0
            r6.<init>(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: vo.l.i(ro.g, ro.k):ro.l");
    }
}
