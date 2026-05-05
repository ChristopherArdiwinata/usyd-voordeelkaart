package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import mu.a0;
import mu.q;
import wv.i;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    public static /* synthetic */ zv.e a(mu.d dVar) {
        return new c((com.google.firebase.f) dVar.a(com.google.firebase.f.class), dVar.d(i.class), (ExecutorService) dVar.g(a0.a(du.a.class, ExecutorService.class)), nu.i.b((Executor) dVar.g(a0.a(du.b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<mu.c<?>> getComponents() {
        return Arrays.asList(mu.c.c(zv.e.class).h(LIBRARY_NAME).b(q.k(com.google.firebase.f.class)).b(q.i(i.class)).b(q.l(a0.a(du.a.class, ExecutorService.class))).b(q.l(a0.a(du.b.class, Executor.class))).f(new mu.g() { // from class: zv.f
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return FirebaseInstallationsRegistrar.a(dVar);
            }
        }).d(), wv.h.a(), rw.h.b(LIBRARY_NAME, "19.0.1"));
    }
}
