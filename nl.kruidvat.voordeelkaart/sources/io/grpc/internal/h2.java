package io.grpc.internal;

import io.grpc.s;
import java.util.Map;

/* JADX INFO: compiled from: ScParser.java */
/* JADX INFO: loaded from: classes5.dex */
public final class h2 extends s.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f39215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f39216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f39217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f39218d;

    public h2(boolean z11, int i11, int i12, i iVar) {
        this.f39215a = z11;
        this.f39216b = i11;
        this.f39217c = i12;
        this.f39218d = (i) ct.o.o(iVar, "autoLoadBalancerFactory");
    }

    @Override // io.grpc.s.h
    public s.c a(Map<String, ?> map) {
        Object objC;
        try {
            s.c cVarF = this.f39218d.f(map);
            if (cVarF == null) {
                objC = null;
            } else {
                if (cVarF.d() != null) {
                    return s.c.b(cVarF.d());
                }
                objC = cVarF.c();
            }
            return s.c.a(j1.b(map, this.f39215a, this.f39216b, this.f39217c, objC));
        } catch (RuntimeException e11) {
            return s.c.b(io.grpc.x.f39798g.q("failed to parse service config").p(e11));
        }
    }
}
