package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class x5 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pd f16868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f16869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16870c;

    x5(pd pdVar) {
        kq.q.l(pdVar);
        this.f16868a = pdVar;
    }

    public final void a() {
        pd pdVar = this.f16868a;
        pdVar.O0();
        pdVar.b().h();
        if (this.f16869b) {
            return;
        }
        pdVar.d().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.f16870c = pdVar.E0().m();
        pdVar.a().w().b("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.f16870c));
        this.f16869b = true;
    }

    public final void b() {
        pd pdVar = this.f16868a;
        pdVar.O0();
        pdVar.b().h();
        pdVar.b().h();
        if (this.f16869b) {
            pdVar.a().w().a("Unregistering connectivity change receiver");
            this.f16869b = false;
            this.f16870c = false;
            try {
                pdVar.d().unregisterReceiver(this);
            } catch (IllegalArgumentException e11) {
                this.f16868a.a().o().b("Failed to unregister the network broadcast receiver", e11);
            }
        }
    }

    final /* synthetic */ pd c() {
        return this.f16868a;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        pd pdVar = this.f16868a;
        pdVar.O0();
        String action = intent.getAction();
        pdVar.a().w().b("NetworkBroadcastReceiver received action", action);
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            pdVar.a().r().b("NetworkBroadcastReceiver received unknown action", action);
            return;
        }
        boolean zM = pdVar.E0().m();
        if (this.f16870c != zM) {
            this.f16870c = zM;
            pdVar.b().t(new w5(this, zM));
        }
    }
}
