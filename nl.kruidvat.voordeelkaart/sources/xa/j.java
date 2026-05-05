package xa;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import ra.w;
import va.NetworkState;

/* JADX INFO: compiled from: NetworkStateTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u001b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001c¨\u0006\u001e"}, d2 = {"Lxa/j;", "Lxa/h;", "Lva/h;", "Landroid/content/Context;", "context", "Lbb/b;", "taskExecutor", "<init>", "(Landroid/content/Context;Lbb/b;)V", "o", "()Lva/h;", "Ll30/j0;", "i", "()V", "j", "Landroid/net/ConnectivityManager;", "f", "Landroid/net/ConnectivityManager;", "connectivityManager", "", "g", "Ljava/lang/Object;", "lock", "", "h", "Z", "isBlocked", "xa/j$a", "Lxa/j$a;", "networkCallback", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j extends h<NetworkState> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ConnectivityManager connectivityManager;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Object lock;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private volatile boolean isBlocked;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final a networkCallback;

    /* JADX INFO: compiled from: NetworkStateTracker.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"xa/j$a", "Landroid/net/ConnectivityManager$NetworkCallback;", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "capabilities", "Ll30/j0;", "onCapabilitiesChanged", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "onLost", "(Landroid/net/Network;)V", "", "blocked", "onBlockedStatusChanged", "(Landroid/net/Network;Z)V", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends ConnectivityManager.NetworkCallback {
        a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onBlockedStatusChanged(Network network, boolean blocked) {
            s.i(network, "network");
            if (s.e(network, j.this.connectivityManager.getActiveNetwork())) {
                w.e().a(k.f86315a, "Network blocked status changed: " + blocked);
                NetworkState networkStateE = j.this.e();
                Object obj = j.this.lock;
                j jVar = j.this;
                synchronized (obj) {
                    if (jVar.isBlocked == blocked) {
                        return;
                    }
                    jVar.isBlocked = blocked;
                    j0 j0Var = j0.f45804a;
                    j.this.h(NetworkState.b(networkStateE, false, false, false, false, blocked, 15, null));
                }
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities capabilities) {
            s.i(network, "network");
            s.i(capabilities, "capabilities");
            w.e().a(k.f86315a, "Network capabilities changed: " + capabilities);
            j jVar = j.this;
            jVar.h(Build.VERSION.SDK_INT >= 28 ? k.d(capabilities, jVar.isBlocked) : k.c(jVar.connectivityManager, j.this.isBlocked));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            s.i(network, "network");
            w.e().a(k.f86315a, "Network connection lost");
            j.this.h(new NetworkState(false, false, false, false, false));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, bb.b taskExecutor) {
        super(context, taskExecutor);
        s.i(context, "context");
        s.i(taskExecutor, "taskExecutor");
        Object systemService = getAppContext().getSystemService("connectivity");
        s.g(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.connectivityManager = (ConnectivityManager) systemService;
        this.lock = new Object();
        this.networkCallback = new a();
    }

    @Override // xa.h
    public void i() {
        try {
            w.e().a(k.f86315a, "Registering network callback");
            ab.m.a(this.connectivityManager, this.networkCallback);
        } catch (IllegalArgumentException e11) {
            w.e().d(k.f86315a, "Received exception while registering network callback", e11);
        } catch (SecurityException e12) {
            w.e().d(k.f86315a, "Received exception while registering network callback", e12);
        }
    }

    @Override // xa.h
    public void j() {
        try {
            w.e().a(k.f86315a, "Unregistering network callback");
            this.connectivityManager.unregisterNetworkCallback(this.networkCallback);
        } catch (IllegalArgumentException e11) {
            w.e().d(k.f86315a, "Received exception while unregistering network callback", e11);
        } catch (SecurityException e12) {
            w.e().d(k.f86315a, "Received exception while unregistering network callback", e12);
        }
    }

    @Override // xa.h
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public NetworkState f() {
        if (Build.VERSION.SDK_INT >= 28) {
            ConnectivityManager connectivityManager = this.connectivityManager;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null) {
                return k.d(networkCapabilities, this.isBlocked);
            }
        }
        return k.c(this.connectivityManager, this.isBlocked);
    }
}
