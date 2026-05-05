package io.grpc.internal;

import com.google.common.base.VerifyException;
import io.grpc.internal.c2;
import io.grpc.s;
import io.grpc.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: ServiceConfigUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class k2 {

    /* JADX INFO: compiled from: ServiceConfigUtil.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f39261a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<String, ?> f39262b;

        public a(String str, Map<String, ?> map) {
            this.f39261a = (String) ct.o.o(str, "policyName");
            this.f39262b = (Map) ct.o.o(map, "rawConfigValue");
        }

        public String a() {
            return this.f39261a;
        }

        public Map<String, ?> b() {
            return this.f39262b;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f39261a.equals(aVar.f39261a) && this.f39262b.equals(aVar.f39262b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ct.k.b(this.f39261a, this.f39262b);
        }

        public String toString() {
            return ct.i.c(this).d("policyName", this.f39261a).d("rawConfigValue", this.f39262b).toString();
        }
    }

    /* JADX INFO: compiled from: ServiceConfigUtil.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.grpc.o f39263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f39264b;

        public b(io.grpc.o oVar, Object obj) {
            this.f39263a = (io.grpc.o) ct.o.o(oVar, "provider");
            this.f39264b = obj;
        }

        public Object a() {
            return this.f39264b;
        }

        public io.grpc.o b() {
            return this.f39263a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                if (ct.k.a(this.f39263a, bVar.f39263a) && ct.k.a(this.f39264b, bVar.f39264b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ct.k.b(this.f39263a, this.f39264b);
        }

        public String toString() {
            return ct.i.c(this).d("provider", this.f39263a).d("config", this.f39264b).toString();
        }
    }

    private k2() {
    }

    public static List<a> A(List<Map<String, ?>> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Map<String, ?>> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(z(it.next()));
        }
        return Collections.unmodifiableList(arrayList);
    }

    static Double a(Map<String, ?> map) {
        return b1.h(map, "backoffMultiplier");
    }

    public static Map<String, ?> b(Map<String, ?> map) {
        if (map == null) {
            return null;
        }
        return b1.j(map, "healthCheckConfig");
    }

    static Long c(Map<String, ?> map) {
        return b1.l(map, "hedgingDelay");
    }

    static Map<String, ?> d(Map<String, ?> map) {
        return b1.j(map, "hedgingPolicy");
    }

    static Long e(Map<String, ?> map) {
        return b1.l(map, "initialBackoff");
    }

    private static Set<x.b> f(Map<String, ?> map, String str) {
        List<?> listE = b1.e(map, str);
        if (listE == null) {
            return null;
        }
        return u(listE);
    }

    public static List<Map<String, ?>> g(Map<String, ?> map) {
        String strK;
        ArrayList arrayList = new ArrayList();
        if (map.containsKey("loadBalancingConfig")) {
            arrayList.addAll(b1.f(map, "loadBalancingConfig"));
        }
        if (arrayList.isEmpty() && (strK = b1.k(map, "loadBalancingPolicy")) != null) {
            arrayList.add(Collections.singletonMap(strK.toLowerCase(Locale.ROOT), Collections.EMPTY_MAP));
        }
        return Collections.unmodifiableList(arrayList);
    }

    static Integer h(Map<String, ?> map) {
        return b1.i(map, "maxAttempts");
    }

    static Integer i(Map<String, ?> map) {
        return b1.i(map, "maxAttempts");
    }

    static Long j(Map<String, ?> map) {
        return b1.l(map, "maxBackoff");
    }

    static Integer k(Map<String, ?> map) {
        return b1.i(map, "maxRequestMessageBytes");
    }

    static Integer l(Map<String, ?> map) {
        return b1.i(map, "maxResponseMessageBytes");
    }

    static List<Map<String, ?>> m(Map<String, ?> map) {
        return b1.f(map, "methodConfig");
    }

    static String n(Map<String, ?> map) {
        return b1.k(map, "method");
    }

    static List<Map<String, ?>> o(Map<String, ?> map) {
        return b1.f(map, "name");
    }

    static Set<x.b> p(Map<String, ?> map) {
        Set<x.b> setF = f(map, "nonFatalStatusCodes");
        if (setF == null) {
            return Collections.unmodifiableSet(EnumSet.noneOf(x.b.class));
        }
        ct.z.a(!setF.contains(x.b.OK), "%s must not contain OK", "nonFatalStatusCodes");
        return setF;
    }

    static Long q(Map<String, ?> map) {
        return b1.l(map, "perAttemptRecvTimeout");
    }

    static Map<String, ?> r(Map<String, ?> map) {
        return b1.j(map, "retryPolicy");
    }

    static Set<x.b> s(Map<String, ?> map) {
        Set<x.b> setF = f(map, "retryableStatusCodes");
        ct.z.a(setF != null, "%s is required in retry policy", "retryableStatusCodes");
        ct.z.a(true ^ setF.contains(x.b.OK), "%s must not contain OK", "retryableStatusCodes");
        return setF;
    }

    static String t(Map<String, ?> map) {
        return b1.k(map, "service");
    }

    private static Set<x.b> u(List<?> list) {
        x.b bVarValueOf;
        EnumSet enumSetNoneOf = EnumSet.noneOf(x.b.class);
        for (Object obj : list) {
            if (obj instanceof Double) {
                Double d11 = (Double) obj;
                int iIntValue = d11.intValue();
                ct.z.a(((double) iIntValue) == d11.doubleValue(), "Status code %s is not integral", obj);
                bVarValueOf = io.grpc.x.h(iIntValue).m();
                ct.z.a(bVarValueOf.c() == d11.intValue(), "Status code %s is not valid", obj);
            } else {
                if (!(obj instanceof String)) {
                    throw new VerifyException("Can not convert status code " + obj + " to Status.Code, because its type is " + obj.getClass());
                }
                try {
                    bVarValueOf = x.b.valueOf((String) obj);
                } catch (IllegalArgumentException e11) {
                    throw new VerifyException("Status code " + obj + " is not valid", e11);
                }
            }
            enumSetNoneOf.add(bVarValueOf);
        }
        return Collections.unmodifiableSet(enumSetNoneOf);
    }

    static c2.d0 v(Map<String, ?> map) {
        Map<String, ?> mapJ;
        if (map == null || (mapJ = b1.j(map, "retryThrottling")) == null) {
            return null;
        }
        float fFloatValue = b1.h(mapJ, "maxTokens").floatValue();
        float fFloatValue2 = b1.h(mapJ, "tokenRatio").floatValue();
        ct.o.u(fFloatValue > 0.0f, "maxToken should be greater than zero");
        ct.o.u(fFloatValue2 > 0.0f, "tokenRatio should be greater than zero");
        return new c2.d0(fFloatValue, fFloatValue2);
    }

    static Long w(Map<String, ?> map) {
        return b1.l(map, "timeout");
    }

    static Boolean x(Map<String, ?> map) {
        return b1.d(map, "waitForReady");
    }

    public static s.c y(List<a> list, io.grpc.p pVar) {
        ArrayList arrayList = new ArrayList();
        for (a aVar : list) {
            String strA = aVar.a();
            io.grpc.o oVarD = pVar.d(strA);
            if (oVarD != null) {
                if (!arrayList.isEmpty()) {
                    Logger.getLogger(k2.class.getName()).log(Level.FINEST, "{0} specified by Service Config are not available", arrayList);
                }
                s.c cVarE = oVarD.e(aVar.b());
                return cVarE.d() != null ? cVarE : s.c.a(new b(oVarD, cVarE.c()));
            }
            arrayList.add(strA);
        }
        return s.c.b(io.grpc.x.f39798g.q("None of " + arrayList + " specified by Service Config are available."));
    }

    public static a z(Map<String, ?> map) {
        if (map.size() == 1) {
            String key = map.entrySet().iterator().next().getKey();
            return new a(key, b1.j(map, key));
        }
        throw new RuntimeException("There are " + map.size() + " fields in a LoadBalancingConfig object. Exactly one is expected. Config=" + map);
    }
}
