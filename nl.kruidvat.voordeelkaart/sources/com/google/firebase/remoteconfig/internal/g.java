package com.google.firebase.remoteconfig.internal;

import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConfigContainer.java */
/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Date f20090h = new Date(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f20091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JSONObject f20092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Date f20093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private JSONArray f20094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private JSONObject f20095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f20096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private JSONArray f20097g;

    /* JADX INFO: compiled from: ConfigContainer.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private JSONObject f20098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Date f20099b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private JSONArray f20100c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private JSONObject f20101d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f20102e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private JSONArray f20103f;

        public g a() throws JSONException {
            return new g(this.f20098a, this.f20099b, this.f20100c, this.f20101d, this.f20102e, this.f20103f);
        }

        public b b(JSONObject jSONObject) {
            try {
                this.f20098a = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        public b c(JSONArray jSONArray) {
            try {
                this.f20100c = new JSONArray(jSONArray.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        public b d(Date date) {
            this.f20099b = date;
            return this;
        }

        public b e(JSONObject jSONObject) {
            try {
                this.f20101d = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        public b f(JSONArray jSONArray) {
            try {
                this.f20103f = new JSONArray(jSONArray.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        public b g(long j11) {
            this.f20102e = j11;
            return this;
        }

        private b() {
            this.f20098a = new JSONObject();
            this.f20099b = g.f20090h;
            this.f20100c = new JSONArray();
            this.f20101d = new JSONObject();
            this.f20102e = 0L;
            this.f20103f = new JSONArray();
        }
    }

    static g b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("personalization_metadata_key");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rollout_metadata_key");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        return new g(jSONObject.getJSONObject("configs_key"), new Date(jSONObject.getLong("fetch_time_key")), jSONObject.getJSONArray("abt_experiments_key"), jSONObject2, jSONObject.optLong("template_version_number_key"), jSONArrayOptJSONArray);
    }

    private Map<String, Map<String, String>> c() throws JSONException {
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < j().length(); i11++) {
            JSONObject jSONObject = j().getJSONObject(i11);
            String string = jSONObject.getString("rolloutId");
            String string2 = jSONObject.getString("variantId");
            JSONArray jSONArray = jSONObject.getJSONArray("affectedParameterKeys");
            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                String string3 = jSONArray.getString(i12);
                if (!map.containsKey(string3)) {
                    map.put(string3, new HashMap());
                }
                Map map2 = (Map) map.get(string3);
                if (map2 != null) {
                    map2.put(string, string2);
                }
            }
        }
        return map;
    }

    private static g d(JSONObject jSONObject) throws JSONException {
        return b(new JSONObject(jSONObject.toString()));
    }

    public static b l() {
        return new b();
    }

    public JSONArray e() {
        return this.f20094d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            return this.f20091a.toString().equals(((g) obj).toString());
        }
        return false;
    }

    public Set<String> f(g gVar) throws JSONException {
        JSONObject jSONObjectG = d(gVar.f20091a).g();
        Map<String, Map<String, String>> mapC = c();
        Map<String, Map<String, String>> mapC2 = gVar.c();
        HashSet hashSet = new HashSet();
        Iterator<String> itKeys = g().keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!gVar.g().has(next)) {
                hashSet.add(next);
            } else if (!g().get(next).equals(gVar.g().get(next))) {
                hashSet.add(next);
            } else if ((i().has(next) && !gVar.i().has(next)) || (!i().has(next) && gVar.i().has(next))) {
                hashSet.add(next);
            } else if (i().has(next) && gVar.i().has(next) && !i().getJSONObject(next).toString().equals(gVar.i().getJSONObject(next).toString())) {
                hashSet.add(next);
            } else if (mapC.containsKey(next) != mapC2.containsKey(next)) {
                hashSet.add(next);
            } else if (mapC.containsKey(next) && mapC2.containsKey(next) && !mapC.get(next).equals(mapC2.get(next))) {
                hashSet.add(next);
            } else {
                jSONObjectG.remove(next);
            }
        }
        Iterator<String> itKeys2 = jSONObjectG.keys();
        while (itKeys2.hasNext()) {
            hashSet.add(itKeys2.next());
        }
        return hashSet;
    }

    public JSONObject g() {
        return this.f20092b;
    }

    public Date h() {
        return this.f20093c;
    }

    public int hashCode() {
        return this.f20091a.hashCode();
    }

    public JSONObject i() {
        return this.f20095e;
    }

    public JSONArray j() {
        return this.f20097g;
    }

    public long k() {
        return this.f20096f;
    }

    public String toString() {
        return this.f20091a.toString();
    }

    private g(JSONObject jSONObject, Date date, JSONArray jSONArray, JSONObject jSONObject2, long j11, JSONArray jSONArray2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("configs_key", jSONObject);
        jSONObject3.put("fetch_time_key", date.getTime());
        jSONObject3.put("abt_experiments_key", jSONArray);
        jSONObject3.put("personalization_metadata_key", jSONObject2);
        jSONObject3.put("template_version_number_key", j11);
        jSONObject3.put("rollout_metadata_key", jSONArray2);
        this.f20092b = jSONObject;
        this.f20093c = date;
        this.f20094d = jSONArray;
        this.f20095e = jSONObject2;
        this.f20096f = j11;
        this.f20097g = jSONArray2;
        this.f20091a = jSONObject3;
    }
}
