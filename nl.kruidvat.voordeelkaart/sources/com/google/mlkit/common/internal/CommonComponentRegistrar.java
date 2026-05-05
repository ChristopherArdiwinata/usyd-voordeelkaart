package com.google.mlkit.common.internal;

import androidx.annotation.NonNull;
import ar.f;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import mu.c;
import mu.g;
import mu.q;
import qx.c;
import rx.a;
import rx.d;
import rx.i;
import rx.j;
import rx.n;
import sx.b;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public final List getComponents() {
        return f.i(n.f66409b, c.c(b.class).b(q.k(i.class)).f(new g() { // from class: ox.a
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return new sx.b((i) dVar.a(i.class));
            }
        }).d(), c.c(j.class).f(new g() { // from class: ox.b
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return new j();
            }
        }).d(), c.c(qx.c.class).b(q.o(c.a.class)).f(new g() { // from class: ox.c
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return new qx.c(dVar.c(c.a.class));
            }
        }).d(), mu.c.c(d.class).b(q.m(j.class)).f(new g() { // from class: ox.d
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return new rx.d(dVar.d(j.class));
            }
        }).d(), mu.c.c(a.class).f(new g() { // from class: ox.e
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return rx.a.a();
            }
        }).d(), mu.c.c(rx.b.class).b(q.k(a.class)).f(new g() { // from class: ox.f
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return new rx.b((rx.a) dVar.a(rx.a.class));
            }
        }).d(), mu.c.c(px.a.class).b(q.k(i.class)).f(new g() { // from class: ox.g
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return new px.a((i) dVar.a(i.class));
            }
        }).d(), mu.c.m(c.a.class).b(q.m(px.a.class)).f(new g() { // from class: ox.h
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return new c.a(qx.a.class, dVar.d(px.a.class));
            }
        }).d());
    }
}
