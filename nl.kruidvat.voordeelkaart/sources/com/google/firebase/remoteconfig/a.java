package com.google.firebase.remoteconfig;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.abt.AbtException;
import com.google.firebase.f;
import com.google.firebase.remoteconfig.internal.g;
import com.google.firebase.remoteconfig.internal.m;
import com.google.firebase.remoteconfig.internal.o;
import com.google.firebase.remoteconfig.internal.p;
import com.google.firebase.remoteconfig.internal.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import nu.i;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sr.j;
import sw.h;
import zv.e;

/* JADX INFO: compiled from: FirebaseRemoteConfig.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final byte[] f20024n = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f20025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f20026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zt.b f20027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f20028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.firebase.remoteconfig.internal.f f20029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.firebase.remoteconfig.internal.f f20030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.firebase.remoteconfig.internal.f f20031g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final m f20032h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final o f20033i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final t f20034j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final e f20035k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p f20036l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final tw.e f20037m;

    a(Context context, f fVar, e eVar, zt.b bVar, Executor executor, com.google.firebase.remoteconfig.internal.f fVar2, com.google.firebase.remoteconfig.internal.f fVar3, com.google.firebase.remoteconfig.internal.f fVar4, m mVar, o oVar, t tVar, p pVar, tw.e eVar2) {
        this.f20025a = context;
        this.f20026b = fVar;
        this.f20035k = eVar;
        this.f20027c = bVar;
        this.f20028d = executor;
        this.f20029e = fVar2;
        this.f20030f = fVar3;
        this.f20031g = fVar4;
        this.f20032h = mVar;
        this.f20033i = oVar;
        this.f20034j = tVar;
        this.f20036l = pVar;
        this.f20037m = eVar2;
    }

    public static /* synthetic */ j d(final a aVar, j jVar, j jVar2, j jVar3) {
        aVar.getClass();
        if (!jVar.p() || jVar.l() == null) {
            return sr.m.f(Boolean.FALSE);
        }
        g gVar = (g) jVar.l();
        return (!jVar2.p() || k(gVar, (g) jVar2.l())) ? aVar.f20030f.i(gVar).i(aVar.f20028d, new sr.c() { // from class: sw.g
            @Override // sr.c
            public final Object a(sr.j jVar4) {
                return Boolean.valueOf(this.f69957a.l(jVar4));
            }
        }) : sr.m.f(Boolean.FALSE);
    }

    private static boolean k(g gVar, g gVar2) {
        return gVar2 == null || !gVar.h().equals(gVar2.h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l(j<g> jVar) {
        if (!jVar.p()) {
            return false;
        }
        this.f20029e.d();
        g gVarL = jVar.l();
        if (gVarL == null) {
            Log.e("FirebaseRemoteConfig", "Activated configs written to disk are null.");
            return true;
        }
        p(gVarL.e());
        this.f20037m.d(gVarL);
        return true;
    }

    static List<Map<String, String>> o(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            HashMap map = new HashMap();
            JSONObject jSONObject = jSONArray.getJSONObject(i11);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            arrayList.add(map);
        }
        return arrayList;
    }

    @NonNull
    public j<Boolean> e() {
        final j<g> jVarE = this.f20029e.e();
        final j<g> jVarE2 = this.f20030f.e();
        return sr.m.k(jVarE, jVarE2).j(this.f20028d, new sr.c() { // from class: sw.e
            @Override // sr.c
            public final Object a(sr.j jVar) {
                return com.google.firebase.remoteconfig.a.d(this.f69954a, jVarE, jVarE2, jVar);
            }
        });
    }

    @NonNull
    public j<Void> f() {
        return this.f20032h.i().q(i.a(), new sr.i() { // from class: sw.f
            @Override // sr.i
            public final sr.j a(Object obj) {
                return sr.m.f(null);
            }
        });
    }

    @NonNull
    public j<Boolean> g() {
        return f().q(this.f20028d, new sr.i() { // from class: sw.d
            @Override // sr.i
            public final sr.j a(Object obj) {
                return this.f69953a.e();
            }
        });
    }

    @NonNull
    public Map<String, sw.j> h() {
        return this.f20033i.d();
    }

    @NonNull
    public h i() {
        return this.f20034j.d();
    }

    tw.e j() {
        return this.f20037m;
    }

    void m(boolean z11) {
        this.f20036l.b(z11);
    }

    void n() {
        this.f20030f.e();
        this.f20031g.e();
        this.f20029e.e();
    }

    void p(@NonNull JSONArray jSONArray) {
        if (this.f20027c == null) {
            return;
        }
        try {
            this.f20027c.m(o(jSONArray));
        } catch (AbtException e11) {
            Log.w("FirebaseRemoteConfig", "Could not update ABT experiments.", e11);
        } catch (JSONException e12) {
            Log.e("FirebaseRemoteConfig", "Could not parse ABT experiments from the JSON response.", e12);
        }
    }
}
