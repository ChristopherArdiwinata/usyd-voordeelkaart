package com.google.firebase.appcheck.playintegrity;

import com.google.firebase.appcheck.playintegrity.FirebaseAppCheckPlayIntegrityRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.f;
import du.b;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import ju.i;
import mu.a0;
import mu.c;
import mu.d;
import mu.g;
import mu.q;
import rw.h;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseAppCheckPlayIntegrityRegistrar implements ComponentRegistrar {
    public static /* synthetic */ i a(a0 a0Var, a0 a0Var2, d dVar) {
        return new i((f) dVar.a(f.class), (Executor) dVar.g(a0Var), (Executor) dVar.g(a0Var2));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c<?>> getComponents() {
        final a0 a0VarA = a0.a(du.c.class, Executor.class);
        final a0 a0VarA2 = a0.a(b.class, Executor.class);
        return Arrays.asList(c.c(i.class).h("fire-app-check-play-integrity").b(q.k(f.class)).b(q.l(a0VarA)).b(q.l(a0VarA2)).f(new g() { // from class: iu.a
            @Override // mu.g
            public final Object a(d dVar) {
                return FirebaseAppCheckPlayIntegrityRegistrar.a(a0VarA, a0VarA2, dVar);
            }
        }).d(), h.b("fire-app-check-play-integrity", "19.0.2"));
    }
}
