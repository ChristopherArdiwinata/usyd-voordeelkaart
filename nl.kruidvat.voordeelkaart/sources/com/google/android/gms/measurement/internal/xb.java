package com.google.android.gms.measurement.internal;

import android.content.pm.PackageManager;
import android.util.Pair;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class xb extends ad {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f16884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a6 f16885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a6 f16886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a6 f16887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a6 f16888h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a6 f16889i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a6 f16890j;

    xb(pd pdVar) {
        super(pdVar);
        this.f16884d = new HashMap();
        d6 d6VarX = this.f16952a.x();
        Objects.requireNonNull(d6VarX);
        this.f16885e = new a6(d6VarX, "last_delete_stale", 0L);
        d6 d6VarX2 = this.f16952a.x();
        Objects.requireNonNull(d6VarX2);
        this.f16886f = new a6(d6VarX2, "last_delete_stale_batch", 0L);
        d6 d6VarX3 = this.f16952a.x();
        Objects.requireNonNull(d6VarX3);
        this.f16887g = new a6(d6VarX3, "backoff", 0L);
        d6 d6VarX4 = this.f16952a.x();
        Objects.requireNonNull(d6VarX4);
        this.f16888h = new a6(d6VarX4, "last_upload", 0L);
        d6 d6VarX5 = this.f16952a.x();
        Objects.requireNonNull(d6VarX5);
        this.f16889i = new a6(d6VarX5, "last_upload_attempt", 0L);
        d6 d6VarX6 = this.f16952a.x();
        Objects.requireNonNull(d6VarX6);
        this.f16890j = new a6(d6VarX6, "midnight_offset", 0L);
    }

    @Override // com.google.android.gms.measurement.internal.ad
    protected final boolean l() {
        return false;
    }

    final Pair m(String str, d8 d8Var) {
        return d8Var.o(mr.r.AD_STORAGE) ? n(str) : new Pair("", Boolean.FALSE);
    }

    @Deprecated
    final Pair n(String str) throws Throwable {
        wb wbVar;
        AdvertisingIdClient.Info advertisingIdInfo;
        h();
        w6 w6Var = this.f16952a;
        long jC = w6Var.e().c();
        wb wbVar2 = (wb) this.f16884d.get(str);
        if (wbVar2 != null && jC < wbVar2.f16846c) {
            return new Pair(wbVar2.f16844a, Boolean.valueOf(wbVar2.f16845b));
        }
        AdvertisingIdClient.a(true);
        long jD = w6Var.w().D(str, c5.f15978b) + jC;
        try {
            try {
                advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(w6Var.d());
            } catch (PackageManager.NameNotFoundException unused) {
                advertisingIdInfo = null;
                if (wbVar2 != null && jC < wbVar2.f16846c + this.f16952a.w().D(str, c5.f15981c)) {
                    return new Pair(wbVar2.f16844a, Boolean.valueOf(wbVar2.f16845b));
                }
            }
        } catch (Exception e11) {
            this.f16952a.a().v().b("Unable to get advertising id", e11);
            wbVar = new wb("", false, jD);
        }
        if (advertisingIdInfo == null) {
            return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
        }
        String id2 = advertisingIdInfo.getId();
        wbVar = id2 != null ? new wb(id2, advertisingIdInfo.isLimitAdTrackingEnabled(), jD) : new wb("", advertisingIdInfo.isLimitAdTrackingEnabled(), jD);
        this.f16884d.put(str, wbVar);
        AdvertisingIdClient.a(false);
        return new Pair(wbVar.f16844a, Boolean.valueOf(wbVar.f16845b));
    }

    @Deprecated
    final String o(String str, boolean z11) {
        h();
        String str2 = z11 ? (String) n(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest messageDigestC = yd.C();
        if (messageDigestC == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestC.digest(str2.getBytes())));
    }
}
