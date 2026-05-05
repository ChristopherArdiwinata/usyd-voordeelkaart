package a;

import android.app.Application;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import com.cyberfend.cyfsecurity.CircleProgressBar;

/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static ConnectivityManager.NetworkCallback f419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static Application f420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static LinkProperties f421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static Handler f422d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static Runnable f423e = new v();

    class a extends ConnectivityManager.NetworkCallback {
        a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            try {
                super.onAvailable(network);
                w.f422d.removeCallbacks(w.f423e);
                w.f422d.postDelayed(w.f423e, 200L);
            } catch (Exception unused) {
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            super.onCapabilitiesChanged(network, networkCapabilities);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            try {
                super.onLinkPropertiesChanged(network, linkProperties);
                linkProperties.getLinkAddresses().isEmpty();
                w.f421c = linkProperties;
            } catch (Exception unused) {
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
        }
    }

    static void a() {
        if (f419a == null) {
            f419a = new a();
        }
    }

    public static Boolean b() {
        if (b7.a.a(f420b, CircleProgressBar.h("xk{}B@H\u0005RDRroWQJEW\u0016vm~yhan~jbb{aQv[S|}I")) != 0) {
            return Boolean.TRUE;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) f420b.getSystemService(CircleProgressBar.h("zjqaHJXBTHTf"));
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities != null) {
            return networkCapabilities.hasTransport(1) ? Boolean.TRUE : networkCapabilities.hasTransport(0) ? Boolean.TRUE : networkCapabilities.hasTransport(3) ? Boolean.TRUE : Boolean.valueOf(networkCapabilities.hasTransport(4));
        }
        return Boolean.FALSE;
    }

    public static void c() {
        try {
            if (com.cyberfend.cyfsecurity.c.c()) {
                return;
            }
            a();
            ((ConnectivityManager) f420b.getSystemService(CircleProgressBar.h("zjqaHJXBTHTf"))).registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), f419a);
        } catch (Exception unused) {
        }
    }

    public static void d(Application application) {
        f420b = application;
    }

    public static void e() {
        try {
            if (f419a != null) {
                ((ConnectivityManager) f420b.getSystemService(CircleProgressBar.h("zjqaHJXBTHTf"))).unregisterNetworkCallback(f419a);
                f419a = null;
            }
        } catch (Exception unused) {
        }
    }
}
