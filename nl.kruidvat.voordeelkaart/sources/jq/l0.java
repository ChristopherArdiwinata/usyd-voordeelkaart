package jq;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class l0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f42595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k0 f42596b;

    public l0(k0 k0Var) {
        this.f42596b = k0Var;
    }

    public final void a(Context context) {
        this.f42595a = context;
    }

    public final synchronized void b() {
        try {
            Context context = this.f42595a;
            if (context != null) {
                context.unregisterReceiver(this);
            }
            this.f42595a = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f42596b.a();
            b();
        }
    }
}
