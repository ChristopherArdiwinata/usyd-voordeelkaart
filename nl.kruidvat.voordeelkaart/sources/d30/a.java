package d30;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.util.Log;
import c30.e;
import c30.g0;
import c30.h0;
import c30.n;
import ct.o;
import io.grpc.ManagedChannelProvider;
import io.grpc.g;
import io.grpc.j;
import io.grpc.q;

/* JADX INFO: compiled from: AndroidChannelBuilder.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends g<a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ManagedChannelProvider f23028c = j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q<?> f23029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f23030b;

    /* JADX INFO: compiled from: AndroidChannelBuilder.java */
    static final class b extends g0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g0 f23031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Context f23032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ConnectivityManager f23033c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Object f23034d = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Runnable f23035e;

        /* JADX INFO: renamed from: d30.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AndroidChannelBuilder.java */
        class RunnableC0319a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c f23036a;

            RunnableC0319a(c cVar) {
                this.f23036a = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f23033c.unregisterNetworkCallback(this.f23036a);
            }
        }

        /* JADX INFO: renamed from: d30.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AndroidChannelBuilder.java */
        class RunnableC0320b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f23038a;

            RunnableC0320b(d dVar) {
                this.f23038a = dVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f23032b.unregisterReceiver(this.f23038a);
            }
        }

        /* JADX INFO: compiled from: AndroidChannelBuilder.java */
        private class c extends ConnectivityManager.NetworkCallback {
            private c() {
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                b.this.f23031a.i();
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onBlockedStatusChanged(Network network, boolean z11) {
                if (z11) {
                    return;
                }
                b.this.f23031a.i();
            }
        }

        /* JADX INFO: compiled from: AndroidChannelBuilder.java */
        private class d extends BroadcastReceiver {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f23041a;

            private d() {
                this.f23041a = false;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                boolean z11 = this.f23041a;
                boolean z12 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
                this.f23041a = z12;
                if (!z12 || z11) {
                    return;
                }
                b.this.f23031a.i();
            }
        }

        b(g0 g0Var, Context context) {
            this.f23031a = g0Var;
            this.f23032b = context;
            if (context == null) {
                this.f23033c = null;
                return;
            }
            this.f23033c = (ConnectivityManager) context.getSystemService("connectivity");
            try {
                p();
            } catch (SecurityException e11) {
                Log.w("AndroidChannelBuilder", "Failed to configure network monitoring. Does app have ACCESS_NETWORK_STATE permission?", e11);
            }
        }

        private void p() {
            if (this.f23033c != null) {
                c cVar = new c();
                this.f23033c.registerDefaultNetworkCallback(cVar);
                this.f23035e = new RunnableC0319a(cVar);
            } else {
                d dVar = new d();
                this.f23032b.registerReceiver(dVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                this.f23035e = new RunnableC0320b(dVar);
            }
        }

        private void q() {
            synchronized (this.f23034d) {
                try {
                    Runnable runnable = this.f23035e;
                    if (runnable != null) {
                        runnable.run();
                        this.f23035e = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // c30.b
        public String a() {
            return this.f23031a.a();
        }

        @Override // c30.b
        public <RequestT, ResponseT> e<RequestT, ResponseT> h(h0<RequestT, ResponseT> h0Var, io.grpc.b bVar) {
            return this.f23031a.h(h0Var, bVar);
        }

        @Override // c30.g0
        public void i() {
            this.f23031a.i();
        }

        @Override // c30.g0
        public n j(boolean z11) {
            return this.f23031a.j(z11);
        }

        @Override // c30.g0
        public void k(n nVar, Runnable runnable) {
            this.f23031a.k(nVar, runnable);
        }

        @Override // c30.g0
        public g0 l() {
            q();
            return this.f23031a.l();
        }
    }

    private a(q<?> qVar) {
        this.f23029a = (q) o.o(qVar, "delegateBuilder");
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 4 */
    private static ManagedChannelProvider j() {
        try {
            try {
                ManagedChannelProvider managedChannelProvider = (ManagedChannelProvider) e30.g.class.asSubclass(ManagedChannelProvider.class).getConstructor(null).newInstance(null);
                if (j.a(managedChannelProvider)) {
                    return managedChannelProvider;
                }
                Log.w("AndroidChannelBuilder", "OkHttpChannelProvider.isAvailable() returned false");
                return null;
            } catch (Exception e11) {
                Log.w("AndroidChannelBuilder", "Failed to construct OkHttpChannelProvider", e11);
                return null;
            }
        } catch (ClassCastException e12) {
            Log.w("AndroidChannelBuilder", "Couldn't cast OkHttpChannelProvider to ManagedChannelProvider", e12);
            return null;
        }
    }

    public static a k(q<?> qVar) {
        return new a(qVar);
    }

    @Override // io.grpc.f, io.grpc.q
    public g0 a() {
        return new b(this.f23029a.a(), this.f23030b);
    }

    @Override // io.grpc.g, io.grpc.f
    protected q<?> e() {
        return this.f23029a;
    }

    public a i(Context context) {
        this.f23030b = context;
        return this;
    }
}
