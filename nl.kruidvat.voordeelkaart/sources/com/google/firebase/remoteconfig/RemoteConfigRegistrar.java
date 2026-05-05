package com.google.firebase.remoteconfig;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.f;
import com.google.firebase.remoteconfig.RemoteConfigRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import mu.a0;
import mu.d;
import mu.g;
import mu.q;
import rw.h;
import zv.e;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class RemoteConfigRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-rc";

    public static /* synthetic */ c a(a0 a0Var, d dVar) {
        return new c((Context) dVar.a(Context.class), (ScheduledExecutorService) dVar.g(a0Var), (f) dVar.a(f.class), (e) dVar.a(e.class), ((com.google.firebase.abt.component.a) dVar.a(com.google.firebase.abt.component.a.class)).b("frc"), dVar.d(cu.a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<mu.c<?>> getComponents() {
        final a0 a0VarA = a0.a(du.b.class, ScheduledExecutorService.class);
        return Arrays.asList(mu.c.d(c.class, uw.a.class).h(LIBRARY_NAME).b(q.k(Context.class)).b(q.l(a0VarA)).b(q.k(f.class)).b(q.k(e.class)).b(q.k(com.google.firebase.abt.component.a.class)).b(q.i(cu.a.class)).f(new g() { // from class: sw.m
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return RemoteConfigRegistrar.a(a0VarA, dVar);
            }
        }).e().d(), h.b(LIBRARY_NAME, "23.0.1"));
    }
}
