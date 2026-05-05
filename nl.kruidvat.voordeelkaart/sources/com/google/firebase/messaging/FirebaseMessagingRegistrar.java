package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    public static /* synthetic */ FirebaseMessaging a(mu.a0 a0Var, mu.d dVar) {
        return new FirebaseMessaging((com.google.firebase.f) dVar.a(com.google.firebase.f.class), (xv.a) dVar.a(xv.a.class), dVar.d(rw.i.class), dVar.d(wv.j.class), (zv.e) dVar.a(zv.e.class), dVar.e(a0Var), (kv.d) dVar.a(kv.d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<mu.c<?>> getComponents() {
        final mu.a0 a0VarA = mu.a0.a(ev.b.class, np.j.class);
        return Arrays.asList(mu.c.c(FirebaseMessaging.class).h(LIBRARY_NAME).b(mu.q.k(com.google.firebase.f.class)).b(mu.q.h(xv.a.class)).b(mu.q.i(rw.i.class)).b(mu.q.i(wv.j.class)).b(mu.q.k(zv.e.class)).b(mu.q.j(a0VarA)).b(mu.q.k(kv.d.class)).f(new mu.g() { // from class: com.google.firebase.messaging.b0
            @Override // mu.g
            public final Object a(mu.d dVar) {
                return FirebaseMessagingRegistrar.a(a0VarA, dVar);
            }
        }).c().d(), rw.h.b(LIBRARY_NAME, "25.0.1"));
    }
}
