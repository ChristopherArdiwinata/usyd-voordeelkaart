package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.datatransport.cct.a;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import ev.b;
import java.util.Arrays;
import java.util.List;
import mu.a0;
import mu.c;
import mu.d;
import mu.g;
import mu.q;
import np.j;
import pp.u;
import rw.h;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    public static /* synthetic */ j a(d dVar) {
        u.f((Context) dVar.a(Context.class));
        return u.c().g(a.f14861g);
    }

    public static /* synthetic */ j b(d dVar) {
        u.f((Context) dVar.a(Context.class));
        return u.c().g(a.f14862h);
    }

    public static /* synthetic */ j c(d dVar) {
        u.f((Context) dVar.a(Context.class));
        return u.c().g(a.f14862h);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public List<c<?>> getComponents() {
        return Arrays.asList(c.c(j.class).h(LIBRARY_NAME).b(q.k(Context.class)).f(new g() { // from class: ev.c
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return TransportRegistrar.c(dVar);
            }
        }).d(), c.e(a0.a(ev.a.class, j.class)).b(q.k(Context.class)).f(new g() { // from class: ev.d
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return TransportRegistrar.b(dVar);
            }
        }).d(), c.e(a0.a(b.class, j.class)).b(q.k(Context.class)).f(new g() { // from class: ev.e
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return TransportRegistrar.a(dVar);
            }
        }).d(), h.b(LIBRARY_NAME, "19.0.0"));
    }
}
