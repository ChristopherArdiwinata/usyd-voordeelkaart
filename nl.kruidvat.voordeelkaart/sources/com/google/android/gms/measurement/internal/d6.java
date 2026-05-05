package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class d6 extends a8 {
    static final Pair A = new Pair("", 0L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SharedPreferences f16061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SharedPreferences f16062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b6 f16063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a6 f16064f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a6 f16065g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c6 f16066h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f16067i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f16068j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f16069k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a6 f16070l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final y5 f16071m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final c6 f16072n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final z5 f16073o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final y5 f16074p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final a6 f16075q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final a6 f16076r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f16077s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final y5 f16078t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final y5 f16079u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final a6 f16080v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final c6 f16081w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final c6 f16082x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final a6 f16083y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final z5 f16084z;

    d6(w6 w6Var) {
        super(w6Var);
        this.f16070l = new a6(this, "session_timeout", 1800000L);
        this.f16071m = new y5(this, "start_new_session", true);
        this.f16075q = new a6(this, "last_pause_time", 0L);
        this.f16076r = new a6(this, "session_id", 0L);
        this.f16072n = new c6(this, "non_personalized_ads", null);
        this.f16073o = new z5(this, "last_received_uri_timestamps_by_source", null);
        this.f16074p = new y5(this, "allow_remote_dynamite", false);
        this.f16064f = new a6(this, "first_open_time", 0L);
        this.f16065g = new a6(this, "app_install_time", 0L);
        this.f16066h = new c6(this, "app_instance_id", null);
        this.f16078t = new y5(this, "app_backgrounded", false);
        this.f16079u = new y5(this, "deep_link_retrieval_complete", false);
        this.f16080v = new a6(this, "deep_link_retrieval_attempts", 0L);
        this.f16081w = new c6(this, "firebase_feature_rollouts", null);
        this.f16082x = new c6(this, "deferred_attribution_cache", null);
        this.f16083y = new a6(this, "deferred_attribution_cache_timestamp", 0L);
        this.f16084z = new z5(this, "default_event_parameters", null);
    }

    final boolean A(long j11) {
        return j11 - this.f16070l.a() > this.f16075q.a();
    }

    @Override // com.google.android.gms.measurement.internal.a8
    protected final boolean i() {
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.a8
    @EnsuresNonNull.List({@EnsuresNonNull({"this.preferences"}), @EnsuresNonNull({"this.monitoringSample"})})
    protected final void j() {
        w6 w6Var = this.f16952a;
        SharedPreferences sharedPreferences = w6Var.d().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.f16061c = sharedPreferences;
        boolean z11 = sharedPreferences.getBoolean("has_been_opened", false);
        this.f16077s = z11;
        if (!z11) {
            SharedPreferences.Editor editorEdit = this.f16061c.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        w6Var.w();
        this.f16063e = new b6(this, "health_monitor", Math.max(0L, ((Long) c5.f15984d.b(null)).longValue()), null);
    }

    final Pair o(String str) {
        h();
        if (!w().o(mr.r.AD_STORAGE)) {
            return new Pair("", Boolean.FALSE);
        }
        w6 w6Var = this.f16952a;
        long jC = w6Var.e().c();
        String str2 = this.f16067i;
        if (str2 != null && jC < this.f16069k) {
            return new Pair(str2, Boolean.valueOf(this.f16068j));
        }
        this.f16069k = jC + w6Var.w().D(str, c5.f15978b);
        AdvertisingIdClient.a(true);
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(w6Var.d());
            this.f16067i = "";
            String id2 = advertisingIdInfo.getId();
            if (id2 != null) {
                this.f16067i = id2;
            }
            this.f16068j = advertisingIdInfo.isLimitAdTrackingEnabled();
        } catch (Exception e11) {
            this.f16952a.a().v().b("Unable to get advertising id", e11);
            this.f16067i = "";
        }
        AdvertisingIdClient.a(false);
        return new Pair(this.f16067i, Boolean.valueOf(this.f16068j));
    }

    protected final SharedPreferences p() {
        h();
        l();
        kq.q.l(this.f16061c);
        return this.f16061c;
    }

    protected final SharedPreferences q() {
        h();
        l();
        if (this.f16062d == null) {
            w6 w6Var = this.f16952a;
            String strValueOf = String.valueOf(w6Var.d().getPackageName());
            n5 n5VarW = w6Var.a().w();
            String strConcat = strValueOf.concat("_preferences");
            n5VarW.b("Default prefs file", strConcat);
            this.f16062d = w6Var.d().getSharedPreferences(strConcat, 0);
        }
        return this.f16062d;
    }

    final SparseArray r() {
        Bundle bundleA = this.f16073o.a();
        int[] intArray = bundleA.getIntArray("uriSources");
        long[] longArray = bundleA.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray();
        }
        if (intArray.length != longArray.length) {
            this.f16952a.a().o().a("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray();
        }
        SparseArray sparseArray = new SparseArray();
        for (int i11 = 0; i11 < intArray.length; i11++) {
            sparseArray.put(intArray[i11], Long.valueOf(longArray[i11]));
        }
        return sparseArray;
    }

    final void s(Boolean bool) {
        h();
        SharedPreferences.Editor editorEdit = p().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
    }

    final Boolean t() {
        h();
        if (p().contains("measurement_enabled")) {
            return Boolean.valueOf(p().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    final y u() {
        h();
        return y.g(p().getString("dma_consent_settings", null));
    }

    final boolean v(int i11) {
        return d8.u(i11, p().getInt("consent_source", 100));
    }

    final d8 w() {
        h();
        return d8.f(p().getString("consent_settings", "G1"), p().getInt("consent_source", 100));
    }

    protected final boolean x(nc ncVar) {
        h();
        String string = p().getString("stored_tcf_param", "");
        String strA = ncVar.a();
        if (strA.equals(string)) {
            return false;
        }
        SharedPreferences.Editor editorEdit = p().edit();
        editorEdit.putString("stored_tcf_param", strA);
        editorEdit.apply();
        return true;
    }

    final void y(boolean z11) {
        h();
        this.f16952a.a().w().b("App measurement setting deferred collection", Boolean.valueOf(z11));
        SharedPreferences.Editor editorEdit = p().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z11);
        editorEdit.apply();
    }

    final boolean z() {
        SharedPreferences sharedPreferences = this.f16061c;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }
}
