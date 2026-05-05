package com.google.firebase.firestore.remote;

import java.util.Locale;
import vv.e;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: OnlineStateTracker.java */
/* JADX INFO: loaded from: classes4.dex */
public class v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e.b f19560c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final vv.e f19562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f19563f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private nv.x f19558a = nv.x.UNKNOWN;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f19561d = true;

    /* JADX INFO: compiled from: OnlineStateTracker.java */
    interface a {
        void a(nv.x xVar);
    }

    v(vv.e eVar, a aVar) {
        this.f19562e = eVar;
        this.f19563f = aVar;
    }

    public static /* synthetic */ void a(v vVar) {
        vVar.f19560c = null;
        vv.b.c(vVar.f19558a == nv.x.UNKNOWN, "Timer should be canceled if we transitioned to a different state.", new Object[0]);
        vVar.f(String.format(Locale.ENGLISH, "Backend didn't respond within %d seconds\n", 10));
        vVar.g(nv.x.OFFLINE);
    }

    private void b() {
        e.b bVar = this.f19560c;
        if (bVar != null) {
            bVar.c();
            this.f19560c = null;
        }
    }

    private void f(String str) {
        String str2 = String.format("Could not reach Cloud Firestore backend. %s\nThis typically indicates that your device does not have a healthy Internet connection at the moment. The client will operate in offline mode until it is able to successfully connect to the backend.", str);
        if (!this.f19561d) {
            vv.r.a("OnlineStateTracker", "%s", str2);
        } else {
            vv.r.d("OnlineStateTracker", "%s", str2);
            this.f19561d = false;
        }
    }

    private void g(nv.x xVar) {
        if (xVar != this.f19558a) {
            this.f19558a = xVar;
            this.f19563f.a(xVar);
        }
    }

    nv.x c() {
        return this.f19558a;
    }

    void d(io.grpc.x xVar) {
        if (this.f19558a == nv.x.ONLINE) {
            g(nv.x.UNKNOWN);
            vv.b.c(this.f19559b == 0, "watchStreamFailures must be 0", new Object[0]);
            vv.b.c(this.f19560c == null, "onlineStateTimer must be null", new Object[0]);
            return;
        }
        int i11 = this.f19559b + 1;
        this.f19559b = i11;
        if (i11 >= 1) {
            b();
            f(String.format(Locale.ENGLISH, "Connection failed %d times. Most recent error: %s", 1, xVar));
            g(nv.x.OFFLINE);
        }
    }

    void e() {
        if (this.f19559b == 0) {
            g(nv.x.UNKNOWN);
            vv.b.c(this.f19560c == null, "onlineStateTimer shouldn't be started yet", new Object[0]);
            this.f19560c = this.f19562e.h(e.d.ONLINE_STATE_TIMEOUT, 10000L, new Runnable() { // from class: com.google.firebase.firestore.remote.u
                @Override // java.lang.Runnable
                public final void run() {
                    v.a(this.f19557a);
                }
            });
        }
    }

    void h(nv.x xVar) {
        b();
        this.f19559b = 0;
        if (xVar == nv.x.ONLINE) {
            this.f19561d = false;
        }
        g(xVar);
    }
}
