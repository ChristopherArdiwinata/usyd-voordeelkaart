package xn;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import xn.b;

/* JADX INFO: compiled from: DefaultConnectivityMonitorFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class e implements c {
    @Override // xn.c
    @NonNull
    public b a(@NonNull Context context, @NonNull b.a aVar) {
        boolean z11 = b7.a.a(context, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z11 ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        return z11 ? new d(context, aVar) : new n();
    }
}
