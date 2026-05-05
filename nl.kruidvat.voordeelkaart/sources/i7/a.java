package i7;

import android.net.ConnectivityManager;

/* JADX INFO: compiled from: ConnectivityManagerCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    @Deprecated
    public static boolean a(ConnectivityManager connectivityManager) {
        return connectivityManager.isActiveNetworkMetered();
    }
}
