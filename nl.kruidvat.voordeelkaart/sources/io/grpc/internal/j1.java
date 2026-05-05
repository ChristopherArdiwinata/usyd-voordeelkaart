package io.grpc.internal;

import io.grpc.b;
import io.grpc.i;
import io.grpc.internal.c2;
import io.grpc.n;
import io.grpc.x;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ManagedChannelServiceConfig.java */
/* JADX INFO: loaded from: classes5.dex */
final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f39240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, b> f39241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, b> f39242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c2.d0 f39243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f39244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<String, ?> f39245f;

    /* JADX INFO: compiled from: ManagedChannelServiceConfig.java */
    static final class b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final b.c<b> f39246g = b.c.b("io.grpc.internal.ManagedChannelServiceConfig.MethodInfo");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Long f39247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Boolean f39248b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Integer f39249c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Integer f39250d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final d2 f39251e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final t0 f39252f;

        b(Map<String, ?> map, boolean z11, int i11, int i12) {
            this.f39247a = k2.w(map);
            this.f39248b = k2.x(map);
            Integer numL = k2.l(map);
            this.f39249c = numL;
            if (numL != null) {
                ct.o.j(numL.intValue() >= 0, "maxInboundMessageSize %s exceeds bounds", numL);
            }
            Integer numK = k2.k(map);
            this.f39250d = numK;
            if (numK != null) {
                ct.o.j(numK.intValue() >= 0, "maxOutboundMessageSize %s exceeds bounds", numK);
            }
            Map<String, ?> mapR = z11 ? k2.r(map) : null;
            this.f39251e = mapR == null ? null : b(mapR, i11);
            Map<String, ?> mapD = z11 ? k2.d(map) : null;
            this.f39252f = mapD != null ? a(mapD, i12) : null;
        }

        private static t0 a(Map<String, ?> map, int i11) {
            int iIntValue = ((Integer) ct.o.o(k2.h(map), "maxAttempts cannot be empty")).intValue();
            ct.o.h(iIntValue >= 2, "maxAttempts must be greater than 1: %s", iIntValue);
            int iMin = Math.min(iIntValue, i11);
            long jLongValue = ((Long) ct.o.o(k2.c(map), "hedgingDelay cannot be empty")).longValue();
            ct.o.i(jLongValue >= 0, "hedgingDelay must not be negative: %s", jLongValue);
            return new t0(iMin, jLongValue, k2.p(map));
        }

        private static d2 b(Map<String, ?> map, int i11) {
            int iIntValue = ((Integer) ct.o.o(k2.i(map), "maxAttempts cannot be empty")).intValue();
            ct.o.h(iIntValue >= 2, "maxAttempts must be greater than 1: %s", iIntValue);
            int iMin = Math.min(iIntValue, i11);
            long jLongValue = ((Long) ct.o.o(k2.e(map), "initialBackoff cannot be empty")).longValue();
            ct.o.i(jLongValue > 0, "initialBackoffNanos must be greater than 0: %s", jLongValue);
            long jLongValue2 = ((Long) ct.o.o(k2.j(map), "maxBackoff cannot be empty")).longValue();
            ct.o.i(jLongValue2 > 0, "maxBackoff must be greater than 0: %s", jLongValue2);
            Double d11 = (Double) ct.o.o(k2.a(map), "backoffMultiplier cannot be empty");
            double dDoubleValue = d11.doubleValue();
            ct.o.j(dDoubleValue > 0.0d, "backoffMultiplier must be greater than 0: %s", d11);
            Long lQ = k2.q(map);
            ct.o.j(lQ == null || lQ.longValue() >= 0, "perAttemptRecvTimeout cannot be negative: %s", lQ);
            Set<x.b> setS = k2.s(map);
            ct.o.e((lQ == null && setS.isEmpty()) ? false : true, "retryableStatusCodes cannot be empty without perAttemptRecvTimeout");
            return new d2(iMin, jLongValue, jLongValue2, dDoubleValue, lQ, setS);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return ct.k.a(this.f39247a, bVar.f39247a) && ct.k.a(this.f39248b, bVar.f39248b) && ct.k.a(this.f39249c, bVar.f39249c) && ct.k.a(this.f39250d, bVar.f39250d) && ct.k.a(this.f39251e, bVar.f39251e) && ct.k.a(this.f39252f, bVar.f39252f);
        }

        public int hashCode() {
            return ct.k.b(this.f39247a, this.f39248b, this.f39249c, this.f39250d, this.f39251e, this.f39252f);
        }

        public String toString() {
            return ct.i.c(this).d("timeoutNanos", this.f39247a).d("waitForReady", this.f39248b).d("maxInboundMessageSize", this.f39249c).d("maxOutboundMessageSize", this.f39250d).d("retryPolicy", this.f39251e).d("hedgingPolicy", this.f39252f).toString();
        }
    }

    /* JADX INFO: compiled from: ManagedChannelServiceConfig.java */
    static final class c extends io.grpc.i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final j1 f39253b;

        @Override // io.grpc.i
        public i.b a(n.g gVar) {
            return i.b.d().b(this.f39253b).a();
        }

        private c(j1 j1Var) {
            this.f39253b = j1Var;
        }
    }

    j1(b bVar, Map<String, b> map, Map<String, b> map2, c2.d0 d0Var, Object obj, Map<String, ?> map3) {
        this.f39240a = bVar;
        this.f39241b = Collections.unmodifiableMap(new HashMap(map));
        this.f39242c = Collections.unmodifiableMap(new HashMap(map2));
        this.f39243d = d0Var;
        this.f39244e = obj;
        this.f39245f = map3 != null ? Collections.unmodifiableMap(new HashMap(map3)) : null;
    }

    static j1 a() {
        return new j1(null, new HashMap(), new HashMap(), null, null, null);
    }

    static j1 b(Map<String, ?> map, boolean z11, int i11, int i12, Object obj) {
        c2.d0 d0VarV = z11 ? k2.v(map) : null;
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        Map<String, ?> mapB = k2.b(map);
        List<Map<String, ?>> listM = k2.m(map);
        if (listM == null) {
            return new j1(null, map2, map3, d0VarV, obj, mapB);
        }
        b bVar = null;
        for (Map<String, ?> map4 : listM) {
            b bVar2 = new b(map4, z11, i11, i12);
            List<Map<String, ?>> listO = k2.o(map4);
            if (listO != null && !listO.isEmpty()) {
                for (Map<String, ?> map5 : listO) {
                    String strT = k2.t(map5);
                    String strN = k2.n(map5);
                    if (ct.t.a(strT)) {
                        ct.o.j(ct.t.a(strN), "missing service name for method %s", strN);
                        ct.o.j(bVar == null, "Duplicate default method config in service config %s", map);
                        bVar = bVar2;
                    } else if (ct.t.a(strN)) {
                        ct.o.j(!map3.containsKey(strT), "Duplicate service %s", strT);
                        map3.put(strT, bVar2);
                    } else {
                        String strB = c30.h0.b(strT, strN);
                        ct.o.j(!map2.containsKey(strB), "Duplicate method name %s", strB);
                        map2.put(strB, bVar2);
                    }
                }
            }
        }
        return new j1(bVar, map2, map3, d0VarV, obj, mapB);
    }

    io.grpc.i c() {
        if (this.f39242c.isEmpty() && this.f39241b.isEmpty() && this.f39240a == null) {
            return null;
        }
        return new c();
    }

    Map<String, ?> d() {
        return this.f39245f;
    }

    Object e() {
        return this.f39244e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j1.class == obj.getClass()) {
            j1 j1Var = (j1) obj;
            if (ct.k.a(this.f39240a, j1Var.f39240a) && ct.k.a(this.f39241b, j1Var.f39241b) && ct.k.a(this.f39242c, j1Var.f39242c) && ct.k.a(this.f39243d, j1Var.f39243d) && ct.k.a(this.f39244e, j1Var.f39244e)) {
                return true;
            }
        }
        return false;
    }

    b f(c30.h0<?, ?> h0Var) {
        b bVar = this.f39241b.get(h0Var.c());
        if (bVar == null) {
            bVar = this.f39242c.get(h0Var.d());
        }
        return bVar == null ? this.f39240a : bVar;
    }

    c2.d0 g() {
        return this.f39243d;
    }

    public int hashCode() {
        return ct.k.b(this.f39240a, this.f39241b, this.f39242c, this.f39243d, this.f39244e);
    }

    public String toString() {
        return ct.i.c(this).d("defaultMethodConfig", this.f39240a).d("serviceMethodMap", this.f39241b).d("serviceMap", this.f39242c).d("retryThrottling", this.f39243d).d("loadBalancingConfig", this.f39244e).toString();
    }
}
