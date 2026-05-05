package xa;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ra.w;
import va.NetworkState;

/* JADX INFO: compiled from: NetworkStateTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a%\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013\"\u0018\u0010\u0017\u001a\u00020\n*\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroid/content/Context;", "context", "Lbb/b;", "taskExecutor", "Lxa/h;", "Lva/h;", "a", "(Landroid/content/Context;Lbb/b;)Lxa/h;", "Landroid/net/ConnectivityManager;", "connectivityManager", "", "isBlocked", "c", "(Landroid/net/ConnectivityManager;Z)Lva/h;", "Landroid/net/NetworkCapabilities;", "capabilities", "d", "(Landroid/net/NetworkCapabilities;Z)Lva/h;", "", "Ljava/lang/String;", "TAG", "e", "(Landroid/net/ConnectivityManager;)Z", "isActiveNetworkValidated", "work-runtime_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f86315a;

    static {
        String strI = w.i("NetworkStateTracker");
        s.h(strI, "tagWithPrefix(...)");
        f86315a = strI;
    }

    public static final h<NetworkState> a(Context context, bb.b taskExecutor) {
        s.i(context, "context");
        s.i(taskExecutor, "taskExecutor");
        return new j(context, taskExecutor);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final va.NetworkState c(android.net.ConnectivityManager r7, boolean r8) {
        /*
            java.lang.String r0 = "connectivityManager"
            kotlin.jvm.internal.s.i(r7, r0)
            android.net.NetworkInfo r0 = r7.getActiveNetworkInfo()     // Catch: java.lang.SecurityException -> L3a
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L1b
            boolean r3 = r0.isConnected()     // Catch: java.lang.SecurityException -> L17
            if (r3 == 0) goto L1b
            r3 = r1
            r1 = r2
            r4 = r1
            goto L1d
        L17:
            r0 = move-exception
            r7 = r0
            r5 = r8
            goto L3d
        L1b:
            r3 = r1
            r4 = r2
        L1d:
            boolean r2 = e(r7)     // Catch: java.lang.SecurityException -> L3a
            boolean r7 = i7.a.a(r7)     // Catch: java.lang.SecurityException -> L3a
            if (r0 == 0) goto L2e
            boolean r0 = r0.isRoaming()     // Catch: java.lang.SecurityException -> L17
            if (r0 != 0) goto L2e
            goto L2f
        L2e:
            r4 = r3
        L2f:
            va.h r0 = new va.h     // Catch: java.lang.SecurityException -> L3a
            r3 = r7
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.SecurityException -> L37
            return r0
        L37:
            r0 = move-exception
        L38:
            r7 = r0
            goto L3d
        L3a:
            r0 = move-exception
            r5 = r8
            goto L38
        L3d:
            ra.w r8 = ra.w.e()
            java.lang.String r0 = xa.k.f86315a
            java.lang.String r1 = "Unable to get active network state"
            r8.d(r0, r1, r7)
            va.h r1 = new va.h
            r4 = 0
            r6 = r5
            r5 = 1
            r2 = 0
            r3 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: xa.k.c(android.net.ConnectivityManager, boolean):va.h");
    }

    public static final NetworkState d(NetworkCapabilities capabilities, boolean z11) {
        s.i(capabilities, "capabilities");
        return new NetworkState(capabilities.hasCapability(12), capabilities.hasCapability(16), !capabilities.hasCapability(11), capabilities.hasCapability(18), z11);
    }

    public static final boolean e(ConnectivityManager connectivityManager) {
        s.i(connectivityManager, "<this>");
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null) {
                return networkCapabilities.hasCapability(16);
            }
            return false;
        } catch (SecurityException e11) {
            w.e().d(f86315a, "Unable to validate active network", e11);
            return false;
        }
    }
}
