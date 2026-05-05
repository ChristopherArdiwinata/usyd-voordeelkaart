package nl.kruidvat.customer.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import com.adyen.threeds2.R;
import i70.p0;
import i70.r0;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConnectivityHandler.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0005*\u0001\u0018\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00128\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lnl/kruidvat/customer/utils/n;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "c", "()Z", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Li70/b0;", "Lnl/kruidvat/customer/utils/m;", "b", "Li70/b0;", "_isConnected", "Li70/p0;", "Li70/p0;", "d", "()Li70/p0;", "isConnected", "_offlineModalShown", "nl/kruidvat/customer/utils/n$a", "e", "Lnl/kruidvat/customer/utils/n$a;", "networkCallback", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<ConnectionUiState> _isConnected;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p0<ConnectionUiState> isConnected;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<Boolean> _offlineModalShown;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final a networkCallback;

    /* JADX INFO: compiled from: ConnectivityHandler.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"nl/kruidvat/customer/utils/n$a", "Landroid/net/ConnectivityManager$NetworkCallback;", "Landroid/net/Network;", "network", "Ll30/j0;", "onAvailable", "(Landroid/net/Network;)V", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onCapabilitiesChanged", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "onLost", "onUnavailable", "()V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends ConnectivityManager.NetworkCallback {
        a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            Object value;
            kotlin.jvm.internal.s.i(network, "network");
            lk0.a.INSTANCE.a("onAvailable", new Object[0]);
            i70.b0 b0Var = n.this._isConnected;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, ((ConnectionUiState) value).a("CONNECTED", System.currentTimeMillis())));
            n.this._offlineModalShown.setValue(Boolean.FALSE);
            super.onAvailable(network);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            kotlin.jvm.internal.s.i(network, "network");
            kotlin.jvm.internal.s.i(networkCapabilities, "networkCapabilities");
            int linkDownstreamBandwidthKbps = networkCapabilities.getLinkDownstreamBandwidthKbps();
            boolean zHasCapability = networkCapabilities.hasCapability(12);
            boolean zHasCapability2 = networkCapabilities.hasCapability(11);
            lk0.a.INSTANCE.a("onCapabilitiesChanged internet: " + zHasCapability + ", unMetered: " + zHasCapability2 + " downloadSpeed: " + linkDownstreamBandwidthKbps, new Object[0]);
            super.onCapabilitiesChanged(network, networkCapabilities);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            Object value;
            kotlin.jvm.internal.s.i(network, "network");
            lk0.a.INSTANCE.a("onLost", new Object[0]);
            i70.b0 b0Var = n.this._isConnected;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, ((ConnectionUiState) value).a("DISCONNECTED", System.currentTimeMillis())));
            super.onLost(network);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
            lk0.a.INSTANCE.a("onUnavailable", new Object[0]);
            super.onUnavailable();
        }
    }

    public n(Context context) {
        kotlin.jvm.internal.s.i(context, "context");
        this.context = context;
        i70.b0<ConnectionUiState> b0VarA = r0.a(new ConnectionUiState(null, 0L, 3, null));
        this._isConnected = b0VarA;
        this.isConnected = i70.i.b(b0VarA);
        this._offlineModalShown = r0.a(Boolean.FALSE);
        a aVar = new a();
        this.networkCallback = aVar;
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).addTransportType(1).addTransportType(0).build();
        Object systemService = context.getSystemService((Class<Object>) ConnectivityManager.class);
        kotlin.jvm.internal.s.g(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ((ConnectivityManager) systemService).requestNetwork(networkRequestBuild, aVar);
    }

    public final boolean c() {
        if (this._offlineModalShown.getValue().booleanValue()) {
            return false;
        }
        this._offlineModalShown.setValue(Boolean.TRUE);
        return true;
    }

    public final p0<ConnectionUiState> d() {
        return this.isConnected;
    }
}
