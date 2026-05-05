package com.google.firebase.appcheck;

import com.google.firebase.appcheck.FirebaseAppCheckRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.f;
import du.a;
import du.b;
import eu.e;
import fu.i;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import mu.a0;
import mu.c;
import mu.d;
import mu.g;
import mu.q;
import wv.h;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseAppCheckRegistrar implements ComponentRegistrar {
    public static /* synthetic */ e a(a0 a0Var, a0 a0Var2, a0 a0Var3, a0 a0Var4, d dVar) {
        return new i((f) dVar.a(f.class), dVar.d(wv.i.class), (Executor) dVar.g(a0Var), (Executor) dVar.g(a0Var2), (Executor) dVar.g(a0Var3), (ScheduledExecutorService) dVar.g(a0Var4));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c<?>> getComponents() {
        final a0 a0VarA = a0.a(du.d.class, Executor.class);
        final a0 a0VarA2 = a0.a(du.c.class, Executor.class);
        final a0 a0VarA3 = a0.a(a.class, Executor.class);
        final a0 a0VarA4 = a0.a(b.class, ScheduledExecutorService.class);
        return Arrays.asList(c.d(e.class, hu.b.class).h("fire-app-check").b(q.k(f.class)).b(q.l(a0VarA)).b(q.l(a0VarA2)).b(q.l(a0VarA3)).b(q.l(a0VarA4)).b(q.i(wv.i.class)).f(new g() { // from class: eu.g
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return FirebaseAppCheckRegistrar.a(a0VarA, a0VarA2, a0VarA3, a0VarA4, dVar);
            }
        }).c().d(), h.a(), rw.h.b("fire-app-check", "19.0.2"));
    }
}
