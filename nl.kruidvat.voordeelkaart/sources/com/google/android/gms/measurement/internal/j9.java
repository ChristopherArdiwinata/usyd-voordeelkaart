package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class j9 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f16309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Uri f16310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f16311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f16312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ k9 f16313e;

    j9(k9 k9Var, boolean z11, Uri uri, String str, String str2) {
        this.f16309a = z11;
        this.f16310b = uri;
        this.f16311c = str;
        this.f16312d = str2;
        Objects.requireNonNull(k9Var);
        this.f16313e = k9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleS0;
        Bundle bundleS02;
        k9 k9Var = this.f16313e;
        w9 w9Var = k9Var.f16339a;
        w9Var.h();
        String str = this.f16312d;
        Uri uri = this.f16310b;
        try {
            w6 w6Var = w9Var.f16952a;
            yd ydVarC = w6Var.C();
            if (TextUtils.isEmpty(str)) {
                bundleS0 = null;
            } else if (str.contains("gclid") || str.contains("gbraid") || str.contains("utm_campaign") || str.contains("utm_source") || str.contains("utm_medium") || str.contains("utm_id") || str.contains("dclid") || str.contains("srsltid") || str.contains("sfmc_id")) {
                bundleS0 = ydVarC.s0(Uri.parse("https://google.com/search?".concat(str)));
                if (bundleS0 != null) {
                    bundleS0.putString("_cis", Constants.REFERRER);
                }
            } else {
                ydVarC.f16952a.a().v().a("Activity created with data 'referrer' without required params");
                bundleS0 = null;
            }
            String str2 = this.f16311c;
            if (this.f16309a && (bundleS02 = w6Var.C().s0(uri)) != null) {
                bundleS02.putString("_cis", "intent");
                if (!bundleS02.containsKey("gclid") && bundleS0 != null && bundleS0.containsKey("gclid")) {
                    bundleS02.putString("_cer", String.format("gclid=%s", bundleS0.getString("gclid")));
                }
                w9Var.t(str2, "_cmp", bundleS02);
                w9Var.f16836r.b(str2, bundleS02);
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            w6Var.a().v().b("Activity created with referrer", str);
            if (w6Var.w().H(null, c5.H0)) {
                if (bundleS0 != null) {
                    w9Var.t(str2, "_cmp", bundleS0);
                    w9Var.f16836r.b(str2, bundleS0);
                } else {
                    w6Var.a().v().b("Referrer does not contain valid parameters", str);
                }
                w9Var.y("auto", "_ldl", null, true);
                return;
            }
            if (!str.contains("gclid") || (!str.contains("utm_campaign") && !str.contains("utm_source") && !str.contains("utm_medium") && !str.contains("utm_term") && !str.contains("utm_content"))) {
                w6Var.a().v().a("Activity created with data 'referrer' without required params");
            } else {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                w9Var.y("auto", "_ldl", str, true);
            }
        } catch (RuntimeException e11) {
            k9Var.f16339a.f16952a.a().o().b("Throwable caught in handleReferrerForOnActivityCreated", e11);
        }
    }
}
