package com.google.firebase.firestore;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class FirestoreRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fst";

    public static /* synthetic */ n a(mu.d dVar) {
        return new n((Context) dVar.a(Context.class), (com.google.firebase.f) dVar.a(com.google.firebase.f.class), dVar.i(lu.b.class), dVar.i(hu.b.class), new uv.b(dVar.d(rw.i.class), dVar.d(wv.j.class), (com.google.firebase.m) dVar.a(com.google.firebase.m.class)));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<mu.c<?>> getComponents() {
        return Arrays.asList(mu.c.c(n.class).h(LIBRARY_NAME).b(mu.q.k(com.google.firebase.f.class)).b(mu.q.k(Context.class)).b(mu.q.i(wv.j.class)).b(mu.q.i(rw.i.class)).b(mu.q.a(lu.b.class)).b(mu.q.a(hu.b.class)).b(mu.q.h(com.google.firebase.m.class)).f(new mu.g() { // from class: com.google.firebase.firestore.o
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return FirestoreRegistrar.a(dVar);
            }
        }).d(), rw.h.b(LIBRARY_NAME, "26.1.0"));
    }
}
