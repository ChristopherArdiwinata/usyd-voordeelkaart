package j30;

import io.grpc.internal.b1;
import io.grpc.internal.k2;
import io.grpc.internal.r2;
import io.grpc.n;
import io.grpc.o;
import io.grpc.p;
import io.grpc.s;
import io.grpc.x;
import j30.h;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: OutlierDetectionLoadBalancerProvider.java */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends o {
    private s.c f(Map<String, ?> map) {
        Long l11 = b1.l(map, "interval");
        Long l12 = b1.l(map, "baseEjectionTime");
        Long l13 = b1.l(map, "maxEjectionTime");
        Integer numI = b1.i(map, "maxEjectionPercentage");
        h.g.a aVar = new h.g.a();
        if (l11 != null) {
            aVar.e(l11);
        }
        if (l12 != null) {
            aVar.b(l12);
        }
        if (l13 != null) {
            aVar.g(l13);
        }
        if (numI != null) {
            aVar.f(numI);
        }
        Map<String, ?> mapJ = b1.j(map, "successRateEjection");
        if (mapJ != null) {
            h.g.c.a aVar2 = new h.g.c.a();
            Integer numI2 = b1.i(mapJ, "stdevFactor");
            Integer numI3 = b1.i(mapJ, "enforcementPercentage");
            Integer numI4 = b1.i(mapJ, "minimumHosts");
            Integer numI5 = b1.i(mapJ, "requestVolume");
            if (numI2 != null) {
                aVar2.e(numI2);
            }
            if (numI3 != null) {
                aVar2.b(numI3);
            }
            if (numI4 != null) {
                aVar2.c(numI4);
            }
            if (numI5 != null) {
                aVar2.d(numI5);
            }
            aVar.h(aVar2.a());
        }
        Map<String, ?> mapJ2 = b1.j(map, "failurePercentageEjection");
        if (mapJ2 != null) {
            h.g.b.a aVar3 = new h.g.b.a();
            Integer numI6 = b1.i(mapJ2, "threshold");
            Integer numI7 = b1.i(mapJ2, "enforcementPercentage");
            Integer numI8 = b1.i(mapJ2, "minimumHosts");
            Integer numI9 = b1.i(mapJ2, "requestVolume");
            if (numI6 != null) {
                aVar3.e(numI6);
            }
            if (numI7 != null) {
                aVar3.b(numI7);
            }
            if (numI8 != null) {
                aVar3.c(numI8);
            }
            if (numI9 != null) {
                aVar3.d(numI9);
            }
            aVar.d(aVar3.a());
        }
        List<k2.a> listA = k2.A(b1.f(map, "childPolicy"));
        if (listA == null || listA.isEmpty()) {
            return s.c.b(x.f39810s.q("No child policy in outlier_detection_experimental LB policy: " + map));
        }
        s.c cVarY = k2.y(listA, p.b());
        if (cVarY.d() != null) {
            return cVarY;
        }
        aVar.c((k2.b) cVarY.c());
        return s.c.a(aVar.a());
    }

    @Override // io.grpc.n.c
    public n a(n.e eVar) {
        return new h(eVar, r2.f39463a);
    }

    @Override // io.grpc.o
    public String b() {
        return "outlier_detection_experimental";
    }

    @Override // io.grpc.o
    public int c() {
        return 5;
    }

    @Override // io.grpc.o
    public boolean d() {
        return true;
    }

    @Override // io.grpc.o
    public s.c e(Map<String, ?> map) {
        try {
            return f(map);
        } catch (RuntimeException e11) {
            return s.c.b(x.f39811t.p(e11).q("Failed parsing configuration for " + b()));
        }
    }
}
