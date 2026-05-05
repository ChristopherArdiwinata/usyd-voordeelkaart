package xn;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.util.Log;
import androidx.annotation.NonNull;
import fo.f;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import xn.b;

/* JADX INFO: compiled from: SingletonConnectivityReceiver.java */
/* JADX INFO: loaded from: classes3.dex */
final class r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile r f87687d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f87688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set<b.a> f87689b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f87690c;

    /* JADX INFO: compiled from: SingletonConnectivityReceiver.java */
    class a implements f.b<ConnectivityManager> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f87691a;

        a(Context context) {
            this.f87691a = context;
        }

        @Override // fo.f.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.f87691a.getSystemService("connectivity");
        }
    }

    /* JADX INFO: compiled from: SingletonConnectivityReceiver.java */
    class b implements b.a {
        b() {
        }

        @Override // xn.b.a
        public void a(boolean z11) {
            ArrayList arrayList;
            fo.l.b();
            synchronized (r.this) {
                arrayList = new ArrayList(r.this.f87689b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((b.a) it.next()).a(z11);
            }
        }
    }

    /* JADX INFO: compiled from: SingletonConnectivityReceiver.java */
    private interface c {
        void a();

        boolean b();
    }

    /* JADX INFO: compiled from: SingletonConnectivityReceiver.java */
    private static final class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f87694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b.a f87695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final f.b<ConnectivityManager> f87696c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ConnectivityManager.NetworkCallback f87697d = new a();

        /* JADX INFO: compiled from: SingletonConnectivityReceiver.java */
        class a extends ConnectivityManager.NetworkCallback {

            /* JADX INFO: renamed from: xn.r$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SingletonConnectivityReceiver.java */
            class RunnableC1299a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ boolean f87699a;

                RunnableC1299a(boolean z11) {
                    this.f87699a = z11;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.a(this.f87699a);
                }
            }

            a() {
            }

            private void b(boolean z11) {
                fo.l.x(new RunnableC1299a(z11));
            }

            void a(boolean z11) {
                fo.l.b();
                d dVar = d.this;
                boolean z12 = dVar.f87694a;
                dVar.f87694a = z11;
                if (z12 != z11) {
                    dVar.f87695b.a(z11);
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(@NonNull Network network) {
                b(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(@NonNull Network network) {
                b(false);
            }
        }

        d(f.b<ConnectivityManager> bVar, b.a aVar) {
            this.f87696c = bVar;
            this.f87695b = aVar;
        }

        @Override // xn.r.c
        public void a() {
            this.f87696c.get().unregisterNetworkCallback(this.f87697d);
        }

        @Override // xn.r.c
        public boolean b() {
            this.f87694a = this.f87696c.get().getActiveNetwork() != null;
            try {
                this.f87696c.get().registerDefaultNetworkCallback(this.f87697d);
                return true;
            } catch (RuntimeException e11) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register callback", e11);
                }
                return false;
            }
        }
    }

    private r(@NonNull Context context) {
        this.f87688a = new d(fo.f.a(new a(context)), new b());
    }

    static r a(@NonNull Context context) {
        if (f87687d == null) {
            synchronized (r.class) {
                try {
                    if (f87687d == null) {
                        f87687d = new r(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f87687d;
    }

    private void b() {
        if (this.f87690c || this.f87689b.isEmpty()) {
            return;
        }
        this.f87690c = this.f87688a.b();
    }

    private void c() {
        if (this.f87690c && this.f87689b.isEmpty()) {
            this.f87688a.a();
            this.f87690c = false;
        }
    }

    synchronized void d(b.a aVar) {
        this.f87689b.add(aVar);
        b();
    }

    synchronized void e(b.a aVar) {
        this.f87689b.remove(aVar);
        c();
    }
}
