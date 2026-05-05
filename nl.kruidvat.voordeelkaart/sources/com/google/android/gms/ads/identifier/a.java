package com.google.android.gms.ads.identifier;

import android.net.Uri;
import dq.c;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-identifier@@18.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class a extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Map f14982a;

    a(AdvertisingIdClient advertisingIdClient, Map map) {
        this.f14982a = map;
        Objects.requireNonNull(advertisingIdClient);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Uri.Builder builderBuildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
        Map map = this.f14982a;
        for (String str : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str, (String) map.get(str));
        }
        c.a(builderBuildUpon.build().toString());
    }
}
