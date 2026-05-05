package com.google.firebase.remoteconfig.internal;

import android.content.SharedPreferences;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import sw.i;

/* JADX INFO: compiled from: ConfigSharedPrefsClient.java */
/* JADX INFO: loaded from: classes4.dex */
public class t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Date f20180f = new Date(-1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final Date f20181g = new Date(-1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f20182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f20183b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f20184c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f20185d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f20186e = new Object();

    /* JADX INFO: compiled from: ConfigSharedPrefsClient.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f20187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Date f20188b;

        a(int i11, Date date) {
            this.f20187a = i11;
            this.f20188b = date;
        }

        Date a() {
            return this.f20188b;
        }

        int b() {
            return this.f20187a;
        }
    }

    /* JADX INFO: compiled from: ConfigSharedPrefsClient.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f20189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Date f20190b;

        public b(int i11, Date date) {
            this.f20189a = i11;
            this.f20190b = date;
        }

        Date a() {
            return this.f20190b;
        }

        int b() {
            return this.f20189a;
        }
    }

    public t(SharedPreferences sharedPreferences) {
        this.f20182a = sharedPreferences;
    }

    a a() {
        a aVar;
        synchronized (this.f20184c) {
            aVar = new a(this.f20182a.getInt("num_failed_fetches", 0), new Date(this.f20182a.getLong("backoff_end_time_in_millis", -1L)));
        }
        return aVar;
    }

    public Map<String, String> b() {
        try {
            JSONObject jSONObject = new JSONObject(this.f20182a.getString("customSignals", "{}"));
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next));
            }
            return map;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    public long c() {
        return this.f20182a.getLong("fetch_timeout_in_seconds", 60L);
    }

    public sw.h d() {
        v vVarA;
        synchronized (this.f20183b) {
            long j11 = this.f20182a.getLong("last_fetch_time_in_millis", -1L);
            int i11 = this.f20182a.getInt("last_fetch_status", 0);
            vVarA = v.b().c(i11).d(j11).b(new i.b().d(this.f20182a.getLong("fetch_timeout_in_seconds", 60L)).e(this.f20182a.getLong("minimum_fetch_interval_in_seconds", m.f20117j)).c()).a();
        }
        return vVarA;
    }

    String e() {
        return this.f20182a.getString("last_fetch_etag", null);
    }

    Date f() {
        return new Date(this.f20182a.getLong("last_fetch_time_in_millis", -1L));
    }

    long g() {
        return this.f20182a.getLong("last_template_version", 0L);
    }

    public long h() {
        return this.f20182a.getLong("minimum_fetch_interval_in_seconds", m.f20117j);
    }

    public b i() {
        b bVar;
        synchronized (this.f20185d) {
            bVar = new b(this.f20182a.getInt("num_failed_realtime_streams", 0), new Date(this.f20182a.getLong("realtime_backoff_end_time_in_millis", -1L)));
        }
        return bVar;
    }

    void j() {
        l(0, f20181g);
    }

    void k() {
        p(0, f20181g);
    }

    void l(int i11, Date date) {
        synchronized (this.f20184c) {
            this.f20182a.edit().putInt("num_failed_fetches", i11).putLong("backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    void m(String str) {
        synchronized (this.f20183b) {
            this.f20182a.edit().putString("last_fetch_etag", str).apply();
        }
    }

    void n(long j11) {
        synchronized (this.f20183b) {
            this.f20182a.edit().putLong("last_template_version", j11).apply();
        }
    }

    public void o(Date date) {
        synchronized (this.f20185d) {
            this.f20182a.edit().putLong("realtime_backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    void p(int i11, Date date) {
        synchronized (this.f20185d) {
            this.f20182a.edit().putInt("num_failed_realtime_streams", i11).putLong("realtime_backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    void q() {
        synchronized (this.f20183b) {
            this.f20182a.edit().putInt("last_fetch_status", 1).apply();
        }
    }

    void r(Date date) {
        synchronized (this.f20183b) {
            this.f20182a.edit().putInt("last_fetch_status", -1).putLong("last_fetch_time_in_millis", date.getTime()).apply();
        }
    }

    void s() {
        synchronized (this.f20183b) {
            this.f20182a.edit().putInt("last_fetch_status", 2).apply();
        }
    }
}
