package com.google.firebase.messaging;

import android.util.Log;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: RequestDeduplicator.java */
/* JADX INFO: loaded from: classes4.dex */
class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f19795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, sr.j<String>> f19796b = new f2.a();

    /* JADX INFO: compiled from: RequestDeduplicator.java */
    interface a {
        sr.j<String> start();
    }

    s0(Executor executor) {
        this.f19795a = executor;
    }

    public static /* synthetic */ sr.j a(s0 s0Var, String str, sr.j jVar) {
        synchronized (s0Var) {
            s0Var.f19796b.remove(str);
        }
        return jVar;
    }

    synchronized sr.j<String> b(final String str, a aVar) {
        sr.j<String> jVar = this.f19796b.get(str);
        if (jVar != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + str);
            }
            return jVar;
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Making new request for: " + str);
        }
        sr.j jVarJ = aVar.start().j(this.f19795a, new sr.c() { // from class: com.google.firebase.messaging.r0
            @Override // sr.c
            public final Object a(sr.j jVar2) {
                return s0.a(this.f19792a, str, jVar2);
            }
        });
        this.f19796b.put(str, (sr.j<String>) jVarJ);
        return jVarJ;
    }
}
