package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.firebase.messaging.j1;

/* JADX INFO: compiled from: WithinAppServiceBinder.java */
/* JADX INFO: loaded from: classes4.dex */
class g1 extends Binder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f19746a;

    /* JADX INFO: compiled from: WithinAppServiceBinder.java */
    interface a {
        sr.j<Void> a(Intent intent);
    }

    g1(a aVar) {
        this.f19746a = aVar;
    }

    void b(final j1.a aVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        this.f19746a.a(aVar.f19772a).c(new androidx.privacysandbox.ads.adservices.measurement.g(), new sr.e() { // from class: com.google.firebase.messaging.f1
            @Override // sr.e
            public final void a(sr.j jVar) {
                aVar.d();
            }
        });
    }
}
