package io.grpc.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ConnectivityStateManager.java */
/* JADX INFO: loaded from: classes5.dex */
final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<a> f39578a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile c30.n f39579b = c30.n.IDLE;

    /* JADX INFO: compiled from: ConnectivityStateManager.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f39580a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f39581b;

        a(Runnable runnable, Executor executor) {
            this.f39580a = runnable;
            this.f39581b = executor;
        }

        void a() {
            this.f39581b.execute(this.f39580a);
        }
    }

    x() {
    }

    c30.n a() {
        c30.n nVar = this.f39579b;
        if (nVar != null) {
            return nVar;
        }
        throw new UnsupportedOperationException("Channel state API is not implemented");
    }

    void b(c30.n nVar) {
        ct.o.o(nVar, "newState");
        if (this.f39579b == nVar || this.f39579b == c30.n.SHUTDOWN) {
            return;
        }
        this.f39579b = nVar;
        if (this.f39578a.isEmpty()) {
            return;
        }
        ArrayList<a> arrayList = this.f39578a;
        this.f39578a = new ArrayList<>();
        Iterator<a> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    void c(Runnable runnable, Executor executor, c30.n nVar) {
        ct.o.o(runnable, "callback");
        ct.o.o(executor, "executor");
        ct.o.o(nVar, "source");
        a aVar = new a(runnable, executor);
        if (this.f39579b != nVar) {
            aVar.a();
        } else {
            this.f39578a.add(aVar);
        }
    }
}
