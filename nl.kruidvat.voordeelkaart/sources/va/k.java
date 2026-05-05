package va;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import l30.j0;
import l30.s;
import l30.z;
import ra.w;
import va.b;

/* JADX INFO: compiled from: WorkConstraintsTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0011\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J;\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u001e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00062\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00040\u001aj\u0002`\u001c¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010!\u001a\u0004\u0018\u00010\b*\u00020\u0017¢\u0006\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010$R0\u0010)\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00040\u001aj\u0002`\u001c\u0012\u0004\u0012\u00020\u00060&8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b'\u0010(R$\u0010/\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00105\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0016\u00106\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b!\u00100¨\u00067"}, d2 = {"Lva/k;", "Landroid/net/ConnectivityManager$NetworkCallback;", "<init>", "()V", "Ll30/j0;", "e", "Landroid/net/NetworkRequest;", "request", "Landroid/net/NetworkCapabilities;", "capabilities", "", "d", "(Landroid/net/NetworkRequest;Landroid/net/NetworkCapabilities;)Z", "Landroid/net/Network;", "network", "networkCapabilities", "onCapabilitiesChanged", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "blocked", "onBlockedStatusChanged", "(Landroid/net/Network;Z)V", "onLost", "(Landroid/net/Network;)V", "Landroid/net/ConnectivityManager;", "connManager", "networkRequest", "Lkotlin/Function1;", "Lva/b;", "Landroidx/work/impl/constraints/OnConstraintState;", "onConstraintState", "Lkotlin/Function0;", "b", "(Landroid/net/ConnectivityManager;Landroid/net/NetworkRequest;Lz30/l;)Lz30/a;", "f", "(Landroid/net/ConnectivityManager;)Landroid/net/NetworkCapabilities;", "", "Ljava/lang/Object;", "requestsLock", "", "c", "Ljava/util/Map;", "requests", "Landroid/net/NetworkCapabilities;", "getCachedCapabilities", "()Landroid/net/NetworkCapabilities;", "setCachedCapabilities", "(Landroid/net/NetworkCapabilities;)V", "cachedCapabilities", "Z", "getCapabilitiesInitialized", "()Z", "setCapabilitiesInitialized", "(Z)V", "capabilitiesInitialized", "isBlocked", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class k extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f80378a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final Object requestsLock = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final Map<z30.l<b, j0>, NetworkRequest> requests = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static NetworkCapabilities cachedCapabilities;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static boolean capabilitiesInitialized;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static boolean isBlocked;

    private k() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(z30.l lVar, ConnectivityManager connectivityManager) {
        synchronized (requestsLock) {
            Map<z30.l<b, j0>, NetworkRequest> map = requests;
            map.remove(lVar);
            if (map.isEmpty()) {
                w.e().a(n.f80390a, "NetworkRequestConstraintController unregister shared callback");
                connectivityManager.unregisterNetworkCallback(f80378a);
                isBlocked = false;
                cachedCapabilities = null;
                capabilitiesInitialized = false;
            }
        }
        return j0.f45804a;
    }

    private final boolean d(NetworkRequest request, NetworkCapabilities capabilities) {
        return !isBlocked && request.canBeSatisfiedBy(capabilities);
    }

    private final void e() {
        ArrayList<s> arrayList = new ArrayList();
        synchronized (requestsLock) {
            try {
                Iterator<T> it = requests.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    arrayList.add(z.a((z30.l) entry.getKey(), f80378a.d((NetworkRequest) entry.getValue(), cachedCapabilities) ? b.a.f80352a : new b.ConstraintsNotMet(7)));
                }
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (s sVar : arrayList) {
            ((z30.l) sVar.a()).invoke((b) sVar.b());
        }
    }

    public final z30.a<j0> b(final ConnectivityManager connManager, NetworkRequest networkRequest, final z30.l<? super b, j0> onConstraintState) {
        kotlin.jvm.internal.s.i(connManager, "connManager");
        kotlin.jvm.internal.s.i(networkRequest, "networkRequest");
        kotlin.jvm.internal.s.i(onConstraintState, "onConstraintState");
        synchronized (requestsLock) {
            try {
                Map<z30.l<b, j0>, NetworkRequest> map = requests;
                boolean zIsEmpty = map.isEmpty();
                map.put(onConstraintState, networkRequest);
                if (zIsEmpty) {
                    w.e().a(n.f80390a, "NetworkRequestConstraintController register shared callback");
                    connManager.registerDefaultNetworkCallback(f80378a);
                }
                w.e().a(n.f80390a, "NetworkRequestConstraintController send initial capabilities");
                k kVar = f80378a;
                onConstraintState.invoke(kVar.d(networkRequest, kVar.f(connManager)) ? b.a.f80352a : new b.ConstraintsNotMet(7));
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return new z30.a() { // from class: va.j
            @Override // z30.a
            public final Object invoke() {
                return k.c(onConstraintState, connManager);
            }
        };
    }

    public final NetworkCapabilities f(ConnectivityManager connectivityManager) {
        kotlin.jvm.internal.s.i(connectivityManager, "<this>");
        if (capabilitiesInitialized) {
            return cachedCapabilities;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        cachedCapabilities = networkCapabilities;
        capabilitiesInitialized = true;
        return networkCapabilities;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onBlockedStatusChanged(Network network, boolean blocked) {
        kotlin.jvm.internal.s.i(network, "network");
        w.e().a(n.f80390a, "NetworkRequestConstraintController onBlockedStatusChanged callback");
        synchronized (requestsLock) {
            if (isBlocked == blocked) {
                return;
            }
            isBlocked = blocked;
            j0 j0Var = j0.f45804a;
            e();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        kotlin.jvm.internal.s.i(network, "network");
        kotlin.jvm.internal.s.i(networkCapabilities, "networkCapabilities");
        w.e().a(n.f80390a, "NetworkRequestConstraintController onCapabilitiesChanged callback");
        synchronized (requestsLock) {
            cachedCapabilities = networkCapabilities;
            j0 j0Var = j0.f45804a;
        }
        e();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        kotlin.jvm.internal.s.i(network, "network");
        w.e().a(n.f80390a, "NetworkRequestConstraintController onLost callback");
        synchronized (requestsLock) {
            try {
                cachedCapabilities = null;
                Iterator<T> it = requests.keySet().iterator();
                while (it.hasNext()) {
                    ((z30.l) it.next()).invoke(new b.ConstraintsNotMet(7));
                }
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
