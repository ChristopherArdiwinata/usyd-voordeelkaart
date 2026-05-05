package com.google.android.gms.ads.identifier;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-identifier@@18.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class b extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f14983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f14984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final CountDownLatch f14985c;

    public b(AdvertisingIdClient advertisingIdClient, long j11) {
        super("AdIdClientAutoDisconnectThread");
        this.f14983a = new WeakReference(advertisingIdClient);
        this.f14984b = j11;
        this.f14985c = new CountDownLatch(1);
        start();
    }

    private final void a() {
        AdvertisingIdClient advertisingIdClient = (AdvertisingIdClient) this.f14983a.get();
        if (advertisingIdClient != null) {
            advertisingIdClient.d();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (this.f14985c.await(this.f14984b, TimeUnit.MILLISECONDS)) {
                return;
            }
            a();
        } catch (InterruptedException unused) {
            a();
        }
    }
}
