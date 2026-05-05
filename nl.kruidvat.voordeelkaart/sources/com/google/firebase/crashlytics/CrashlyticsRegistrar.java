package com.google.firebase.crashlytics;

import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.f;
import du.b;
import du.c;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import mu.a0;
import mu.d;
import mu.q;
import pu.g;
import rw.h;
import tu.i;
import xw.c;
import zv.e;

/* JADX INFO: loaded from: classes4.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0<ExecutorService> f19029a = a0.a(du.a.class, ExecutorService.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0<ExecutorService> f19030b = a0.a(b.class, ExecutorService.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0<ExecutorService> f19031c = a0.a(c.class, ExecutorService.class);

    static {
        xw.b.a(c.a.CRASHLYTICS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public a b(d dVar) {
        i.f(false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        a aVarC = a.c((f) dVar.a(f.class), (e) dVar.a(e.class), dVar.i(pu.a.class), dVar.i(cu.a.class), dVar.i(uw.a.class), (ExecutorService) dVar.g(this.f19029a), (ExecutorService) dVar.g(this.f19030b), (ExecutorService) dVar.g(this.f19031c));
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 16) {
            g.f().b("Initializing Crashlytics blocked main for " + jCurrentTimeMillis2 + " ms");
        }
        return aVarC;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<mu.c<?>> getComponents() {
        return Arrays.asList(mu.c.c(a.class).h("fire-cls").b(q.k(f.class)).b(q.k(e.class)).b(q.l(this.f19029a)).b(q.l(this.f19030b)).b(q.l(this.f19031c)).b(q.a(pu.a.class)).b(q.a(cu.a.class)).b(q.a(uw.a.class)).f(new mu.g() { // from class: ou.f
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return this.f59029a.b(dVar);
            }
        }).e().d(), h.b("fire-cls", "20.0.4"));
    }
}
