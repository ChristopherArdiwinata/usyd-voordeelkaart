package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.gms.internal.measurement.pf;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import dt.l;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class w9 extends e5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected k9 f16821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private mr.v f16822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f16823e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f16824f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicReference f16825g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f16826h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f16827i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f16828j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private x f16829k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private x f16830l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private PriorityQueue f16831m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f16832n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private d8 f16833o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AtomicLong f16834p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f16835q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final ge f16836r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f16837s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private x f16838t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private SharedPreferences.OnSharedPreferenceChangeListener f16839u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private x f16840v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final xd f16841w;

    protected w9(w6 w6Var) {
        super(w6Var);
        this.f16823e = new CopyOnWriteArraySet();
        this.f16826h = new Object();
        this.f16827i = false;
        this.f16828j = 1;
        this.f16837s = true;
        this.f16841w = new a9(this);
        this.f16825g = new AtomicReference();
        this.f16833o = d8.f16089c;
        this.f16835q = -1L;
        this.f16834p = new AtomicLong(0L);
        this.f16836r = new ge(w6Var);
    }

    private final mr.a0 e0(final wc wcVar) {
        try {
            URL url = new URI(wcVar.f16849c).toURL();
            final AtomicReference atomicReference = new AtomicReference();
            String strS = this.f16952a.L().s();
            w6 w6Var = this.f16952a;
            n5 n5VarW = w6Var.a().w();
            Long lValueOf = Long.valueOf(wcVar.f16847a);
            n5VarW.d("[sgtm] Uploading data from app. row_id, url, uncompressed size", lValueOf, wcVar.f16849c, Integer.valueOf(wcVar.f16848b.length));
            if (!TextUtils.isEmpty(wcVar.f16853g)) {
                w6Var.a().w().c("[sgtm] Uploading data from app. row_id", lValueOf, wcVar.f16853g);
            }
            HashMap map = new HashMap();
            Bundle bundle = wcVar.f16850d;
            for (String str : bundle.keySet()) {
                String string = bundle.getString(str);
                if (!TextUtils.isEmpty(string)) {
                    map.put(str, string);
                }
            }
            aa aaVarF = w6Var.F();
            byte[] bArr = wcVar.f16848b;
            x9 x9Var = new x9() { // from class: com.google.android.gms.measurement.internal.l9
                /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
                /* JADX WARN: Removed duplicated region for block: B:13:0x0064  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
                @Override // com.google.android.gms.measurement.internal.x9
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final /* synthetic */ void a(java.lang.String r7, int r8, java.lang.Throwable r9, byte[] r10, java.util.Map r11) {
                    /*
                        r6 = this;
                        com.google.android.gms.measurement.internal.w9 r7 = r6.f16363a
                        r7.h()
                        com.google.android.gms.measurement.internal.wc r10 = r3
                        r11 = 200(0xc8, float:2.8E-43)
                        if (r8 == r11) goto L14
                        r11 = 204(0xcc, float:2.86E-43)
                        if (r8 == r11) goto L14
                        r11 = 304(0x130, float:4.26E-43)
                        if (r8 != r11) goto L2e
                        r8 = r11
                    L14:
                        if (r9 != 0) goto L2e
                        com.google.android.gms.measurement.internal.w6 r8 = r7.f16952a
                        com.google.android.gms.measurement.internal.p5 r8 = r8.a()
                        com.google.android.gms.measurement.internal.n5 r8 = r8.w()
                        long r0 = r10.f16847a
                        java.lang.Long r9 = java.lang.Long.valueOf(r0)
                        java.lang.String r11 = "[sgtm] Upload succeeded for row_id"
                        r8.b(r11, r9)
                        mr.a0 r8 = mr.a0.SUCCESS
                        goto L69
                    L2e:
                        com.google.android.gms.measurement.internal.w6 r11 = r7.f16952a
                        com.google.android.gms.measurement.internal.p5 r11 = r11.a()
                        com.google.android.gms.measurement.internal.n5 r11 = r11.r()
                        long r0 = r10.f16847a
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
                        java.lang.String r2 = "[sgtm] Upload failed for row_id. response, exception"
                        r11.d(r2, r0, r1, r9)
                        com.google.android.gms.measurement.internal.b5 r9 = com.google.android.gms.measurement.internal.c5.f16027u
                        r11 = 0
                        java.lang.Object r9 = r9.b(r11)
                        java.lang.String r9 = (java.lang.String) r9
                        java.lang.String r11 = ","
                        java.lang.String[] r9 = r9.split(r11)
                        java.util.List r9 = java.util.Arrays.asList(r9)
                        java.lang.String r8 = java.lang.String.valueOf(r8)
                        boolean r8 = r9.contains(r8)
                        if (r8 == 0) goto L67
                        mr.a0 r8 = mr.a0.BACKOFF
                        goto L69
                    L67:
                        mr.a0 r8 = mr.a0.FAILURE
                    L69:
                        java.util.concurrent.atomic.AtomicReference r9 = r2
                        com.google.android.gms.measurement.internal.w6 r11 = r7.f16952a
                        com.google.android.gms.measurement.internal.vb r11 = r11.J()
                        com.google.android.gms.measurement.internal.g r0 = new com.google.android.gms.measurement.internal.g
                        long r1 = r10.f16847a
                        int r3 = r8.zza()
                        long r4 = r10.f16852f
                        r0.<init>(r1, r3, r4)
                        r11.k0(r0)
                        com.google.android.gms.measurement.internal.w6 r7 = r7.f16952a
                        com.google.android.gms.measurement.internal.p5 r7 = r7.a()
                        com.google.android.gms.measurement.internal.n5 r7 = r7.w()
                        java.lang.Long r10 = java.lang.Long.valueOf(r1)
                        java.lang.String r11 = "[sgtm] Updated status for row_id"
                        r7.c(r11, r10, r8)
                        monitor-enter(r9)
                        r9.set(r8)     // Catch: java.lang.Throwable -> L9d
                        r9.notifyAll()     // Catch: java.lang.Throwable -> L9d
                        monitor-exit(r9)     // Catch: java.lang.Throwable -> L9d
                        return
                    L9d:
                        r0 = move-exception
                        r7 = r0
                        monitor-exit(r9)     // Catch: java.lang.Throwable -> L9d
                        throw r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.l9.a(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
                }
            };
            aaVarF.l();
            kq.q.l(url);
            kq.q.l(bArr);
            kq.q.l(x9Var);
            aaVarF.f16952a.b().w(new z9(aaVarF, strS, url, bArr, map, x9Var));
            try {
                w6 w6Var2 = w6Var.C().f16952a;
                long jA = w6Var2.e().a() + 60000;
                synchronized (atomicReference) {
                    for (long jA2 = 60000; atomicReference.get() == null && jA2 > 0; jA2 = jA - w6Var2.e().a()) {
                        try {
                            atomicReference.wait(jA2);
                        } finally {
                        }
                    }
                }
            } catch (InterruptedException unused) {
                this.f16952a.a().r().a("[sgtm] Interrupted waiting for uploading batch");
            }
            return atomicReference.get() == null ? mr.a0.UNKNOWN : (mr.a0) atomicReference.get();
        } catch (MalformedURLException | URISyntaxException e11) {
            this.f16952a.a().o().d("[sgtm] Bad upload url for row_id", wcVar.f16849c, Long.valueOf(wcVar.f16847a), e11);
            return mr.a0.FAILURE;
        }
    }

    private final void f0(Boolean bool, boolean z11) {
        h();
        j();
        w6 w6Var = this.f16952a;
        w6Var.a().v().b("Setting app measurement enabled (FE)", bool);
        w6Var.x().s(bool);
        if (z11) {
            d6 d6VarX = w6Var.x();
            w6 w6Var2 = d6VarX.f16952a;
            d6VarX.h();
            SharedPreferences.Editor editorEdit = d6VarX.p().edit();
            if (bool != null) {
                editorEdit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit.remove("measurement_enabled_from_api");
            }
            editorEdit.apply();
        }
        if (this.f16952a.j() || !(bool == null || bool.booleanValue())) {
            Y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public final void Y() {
        w9 w9Var;
        h();
        w6 w6Var = this.f16952a;
        String strA = w6Var.x().f16072n.a();
        if (strA == null) {
            w9Var = this;
        } else if ("unset".equals(strA)) {
            w9Var = this;
            w9Var.B("app", "_npa", null, w6Var.e().a());
        } else {
            B("app", "_npa", Long.valueOf(true != "true".equals(strA) ? 0L : 1L), w6Var.e().a());
            w9Var = this;
        }
        if (!w9Var.f16952a.g() || !w9Var.f16837s) {
            w6Var.a().v().a("Updating Scion state (FE)");
            w9Var.f16952a.J().X();
        } else {
            w6Var.a().v().a("Recording app launch after enabling measurement for the first time (FE)");
            H();
            w9Var.f16952a.z().f16415e.a();
            w6Var.b().t(new m8(this));
        }
    }

    final void A(String str, String str2, long j11, Object obj) {
        this.f16952a.b().t(new r8(this, str, str2, obj, j11));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void B(java.lang.String r10, java.lang.String r11, java.lang.Object r12, long r13) {
        /*
            r9 = this;
            kq.q.f(r10)
            kq.q.f(r11)
            r9.h()
            r9.j()
            java.lang.String r0 = "allow_personalized_ads"
            boolean r0 = r0.equals(r11)
            if (r0 == 0) goto L74
            boolean r0 = r12 instanceof java.lang.String
            java.lang.String r1 = "_npa"
            if (r0 == 0) goto L53
            r0 = r12
            java.lang.String r0 = (java.lang.String) r0
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L53
            java.util.Locale r11 = java.util.Locale.ENGLISH
            java.lang.String r11 = r0.toLowerCase(r11)
            r12 = 1
            java.lang.String r0 = "false"
            boolean r11 = r0.equals(r11)
            r2 = 1
            if (r12 == r11) goto L37
            r11 = 0
            goto L38
        L37:
            r11 = r2
        L38:
            com.google.android.gms.measurement.internal.w6 r4 = r9.f16952a
            java.lang.Long r12 = java.lang.Long.valueOf(r11)
            com.google.android.gms.measurement.internal.d6 r11 = r4.x()
            com.google.android.gms.measurement.internal.c6 r11 = r11.f16072n
            long r4 = r12.longValue()
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 != 0) goto L4e
            java.lang.String r0 = "true"
        L4e:
            r11.b(r0)
        L51:
            r11 = r1
            goto L63
        L53:
            if (r12 != 0) goto L63
            com.google.android.gms.measurement.internal.w6 r11 = r9.f16952a
            com.google.android.gms.measurement.internal.d6 r11 = r11.x()
            com.google.android.gms.measurement.internal.c6 r11 = r11.f16072n
            java.lang.String r0 = "unset"
            r11.b(r0)
            goto L51
        L63:
            com.google.android.gms.measurement.internal.w6 r0 = r9.f16952a
            com.google.android.gms.measurement.internal.p5 r0 = r0.a()
            com.google.android.gms.measurement.internal.n5 r0 = r0.w()
            java.lang.String r1 = "Setting user property(FE)"
            java.lang.String r2 = "non_personalized_ads(_npa)"
            r0.c(r1, r2, r12)
        L74:
            r4 = r11
            r7 = r12
            com.google.android.gms.measurement.internal.w6 r11 = r9.f16952a
            boolean r12 = r11.g()
            if (r12 != 0) goto L8e
            com.google.android.gms.measurement.internal.w6 r10 = r9.f16952a
            com.google.android.gms.measurement.internal.p5 r10 = r10.a()
            com.google.android.gms.measurement.internal.n5 r10 = r10.w()
            java.lang.String r11 = "User property not set since app measurement is disabled"
            r10.a(r11)
            return
        L8e:
            boolean r11 = r11.m()
            if (r11 != 0) goto L95
            return
        L95:
            com.google.android.gms.measurement.internal.w6 r11 = r9.f16952a
            com.google.android.gms.measurement.internal.ud r3 = new com.google.android.gms.measurement.internal.ud
            r8 = r10
            r5 = r13
            r3.<init>(r4, r5, r7, r8)
            com.google.android.gms.measurement.internal.vb r10 = r11.J()
            r10.o(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.w9.B(java.lang.String, java.lang.String, java.lang.Object, long):void");
    }

    public final Map C(String str, String str2, boolean z11) {
        w6 w6Var = this.f16952a;
        if (w6Var.b().p()) {
            w6Var.a().o().a("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        w6Var.c();
        if (f.a()) {
            w6Var.a().o().a("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        this.f16952a.b().u(atomicReference, 5000L, "get user properties", new y8(this, atomicReference, null, str, str2, z11));
        List<ud> list = (List) atomicReference.get();
        if (list == null) {
            w6Var.a().o().b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z11));
            return Collections.EMPTY_MAP;
        }
        f2.a aVar = new f2.a(list.size());
        for (ud udVar : list) {
            Object objF = udVar.f();
            if (objF != null) {
                aVar.put(udVar.f16725b, objF);
            }
        }
        return aVar;
    }

    public final String D() {
        return (String) this.f16825g.get();
    }

    final void E(String str) {
        this.f16825g.set(str);
    }

    public final void F() {
        h();
        w6 w6Var = this.f16952a;
        if (w6Var.x().f16079u.a()) {
            w6Var.a().v().a("Deferred Deep Link already retrieved. Not fetching again.");
            return;
        }
        long jA = w6Var.x().f16080v.a();
        w6Var.x().f16080v.b(1 + jA);
        w6Var.w();
        if (jA >= 5) {
            w6Var.a().r().a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
            w6Var.x().f16079u.b(true);
        } else {
            if (this.f16838t == null) {
                this.f16838t = new t8(this, this.f16952a);
            }
            this.f16838t.b(0L);
        }
    }

    public final void G(long j11) {
        this.f16825g.set(null);
        this.f16952a.b().t(new u8(this, j11));
    }

    public final void H() {
        h();
        j();
        if (this.f16952a.m()) {
            w6 w6Var = this.f16952a;
            m mVarW = w6Var.w();
            mVarW.f16952a.c();
            Boolean boolJ = mVarW.J("google_analytics_deferred_deep_link_enabled");
            if (boolJ != null && boolJ.booleanValue()) {
                w6Var.a().v().a("Deferred Deep Link feature enabled.");
                w6Var.b().t(new Runnable() { // from class: com.google.android.gms.measurement.internal.u9
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f16717a.F();
                    }
                });
            }
            this.f16952a.J().s();
            this.f16837s = false;
            d6 d6VarX = w6Var.x();
            d6VarX.h();
            String string = d6VarX.p().getString("previous_os_version", null);
            d6VarX.f16952a.K().l();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = d6VarX.p().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            w6Var.K().l();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            t("auto", "_ou", bundle);
        }
    }

    public final void I(mr.v vVar) {
        mr.v vVar2;
        h();
        j();
        if (vVar != null && vVar != (vVar2 = this.f16822d)) {
            kq.q.q(vVar2 == null, "EventInterceptor already set.");
        }
        this.f16822d = vVar;
    }

    public final void J(mr.w wVar) {
        j();
        kq.q.l(wVar);
        if (this.f16823e.add(wVar)) {
            return;
        }
        this.f16952a.a().r().a("OnEventListener already registered");
    }

    public final void K(mr.w wVar) {
        j();
        kq.q.l(wVar);
        if (this.f16823e.remove(wVar)) {
            return;
        }
        this.f16952a.a().r().a("OnEventListener had not been registered");
    }

    public final int L(String str) {
        kq.q.f(str);
        this.f16952a.w();
        return 25;
    }

    public final void M(Bundle bundle) {
        N(bundle, this.f16952a.e().a());
    }

    public final void N(Bundle bundle, long j11) {
        kq.q.l(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            this.f16952a.a().r().a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        kq.q.l(bundle2);
        mr.p.b(bundle2, "app_id", String.class, null);
        mr.p.b(bundle2, "origin", String.class, null);
        mr.p.b(bundle2, "name", String.class, null);
        mr.p.b(bundle2, "value", Object.class, null);
        mr.p.b(bundle2, "trigger_event_name", String.class, null);
        mr.p.b(bundle2, "trigger_timeout", Long.class, 0L);
        mr.p.b(bundle2, "timed_out_event_name", String.class, null);
        mr.p.b(bundle2, "timed_out_event_params", Bundle.class, null);
        mr.p.b(bundle2, "triggered_event_name", String.class, null);
        mr.p.b(bundle2, "triggered_event_params", Bundle.class, null);
        mr.p.b(bundle2, "time_to_live", Long.class, 0L);
        mr.p.b(bundle2, "expired_event_name", String.class, null);
        mr.p.b(bundle2, "expired_event_params", Bundle.class, null);
        kq.q.f(bundle2.getString("name"));
        kq.q.f(bundle2.getString("origin"));
        kq.q.l(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j11);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        w6 w6Var = this.f16952a;
        if (w6Var.C().y0(string) != 0) {
            w6Var.a().o().b("Invalid conditional user property name", w6Var.D().c(string));
            return;
        }
        if (w6Var.C().y(string, obj) != 0) {
            w6Var.a().o().c("Invalid conditional user property value", w6Var.D().c(string), obj);
            return;
        }
        Object objZ = w6Var.C().z(string, obj);
        if (objZ == null) {
            w6Var.a().o().c("Unable to normalize conditional user property value", w6Var.D().c(string), obj);
            return;
        }
        mr.p.a(bundle2, objZ);
        long j12 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name"))) {
            w6Var.w();
            if (j12 > 15552000000L || j12 < 1) {
                w6Var.a().o().c("Invalid conditional user property timeout", w6Var.D().c(string), Long.valueOf(j12));
                return;
            }
        }
        long j13 = bundle2.getLong("time_to_live");
        w6Var.w();
        if (j13 > 15552000000L || j13 < 1) {
            w6Var.a().o().c("Invalid conditional user property time to live", w6Var.D().c(string), Long.valueOf(j13));
        } else {
            w6Var.b().t(new v8(this, bundle2));
        }
    }

    public final void O(String str, String str2, Bundle bundle) {
        w6 w6Var = this.f16952a;
        long jA = w6Var.e().a();
        kq.q.f(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jA);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        w6Var.b().t(new w8(this, bundle2));
    }

    public final ArrayList P(String str, String str2) {
        w6 w6Var = this.f16952a;
        if (w6Var.b().p()) {
            w6Var.a().o().a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        w6Var.c();
        if (f.a()) {
            w6Var.a().o().a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.f16952a.b().u(atomicReference, 5000L, "get conditional user properties", new x8(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return yd.h0(list);
        }
        w6Var.a().o().b("Timed out waiting for get conditional user properties", null);
        return new ArrayList();
    }

    public final String Q() {
        da daVarU = this.f16952a.I().u();
        if (daVarU != null) {
            return daVarU.f16094a;
        }
        return null;
    }

    public final String R() {
        da daVarU = this.f16952a.I().u();
        if (daVarU != null) {
            return daVarU.f16095b;
        }
        return null;
    }

    public final String S() {
        try {
            return mr.c0.a(this.f16952a.d(), "google_app_id", this.f16952a.H());
        } catch (IllegalStateException e11) {
            this.f16952a.a().o().b("getGoogleAppId failed with exception", e11);
            return null;
        }
    }

    final /* synthetic */ void T(SharedPreferences sharedPreferences, String str) {
        w6 w6Var = this.f16952a;
        if (!w6Var.w().H(null, c5.f15977a1)) {
            if (Objects.equals(str, OTIABTCFKeys.IABTCF_TCSTRING)) {
                w6Var.a().w().a("IABTCF_TCString change picked up in listener.");
                ((x) kq.q.l(this.f16840v)).b(500L);
                return;
            }
            return;
        }
        if (Objects.equals(str, OTIABTCFKeys.IABTCF_TCSTRING) || Objects.equals(str, OTIABTCFKeys.IABTCF_GDPRAPPLIES) || Objects.equals(str, "IABTCF_EnableAdvertiserConsentMode")) {
            w6Var.a().w().a("IABTCF_TCString change picked up in listener.");
            ((x) kq.q.l(this.f16840v)).b(500L);
        }
    }

    final /* synthetic */ void U(Bundle bundle) {
        Bundle bundle2;
        int i11;
        if (bundle.isEmpty()) {
            bundle2 = bundle;
        } else {
            w6 w6Var = this.f16952a;
            bundle2 = new Bundle(w6Var.x().f16084z.a());
            Iterator<String> it = bundle.keySet().iterator();
            while (true) {
                i11 = 0;
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                Object obj = bundle.get(next);
                if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                    if (w6Var.C().B0(obj)) {
                        w6Var.C().B(this.f16841w, null, 27, null, null, 0);
                    }
                    w6Var.a().t().c("Invalid default event parameter type. Name, value", next, obj);
                } else if (yd.N(next)) {
                    w6Var.a().t().b("Invalid default event parameter name. Name", next);
                } else if (obj == null) {
                    bundle2.remove(next);
                } else if (w6Var.C().C0("param", next, w6Var.w().x(null, false), obj)) {
                    w6Var.C().A(bundle2, next, obj);
                }
            }
            w6Var.C();
            int iV = w6Var.w().v();
            if (bundle2.size() > iV) {
                for (String str : new TreeSet(bundle2.keySet())) {
                    i11++;
                    if (i11 > iV) {
                        bundle2.remove(str);
                    }
                }
                w6Var.C().B(this.f16841w, null, 26, null, null, 0);
                w6Var.a().t().a("Too many default event parameters set. Discarding beyond event parameter limit");
            }
        }
        w6 w6Var2 = this.f16952a;
        w6Var2.x().f16084z.b(bundle2);
        if (!bundle.isEmpty() || w6Var2.w().H(null, c5.X0)) {
            this.f16952a.J().v(bundle2);
        }
    }

    final /* synthetic */ void V(int i11) {
        if (this.f16829k == null) {
            this.f16829k = new k8(this, this.f16952a);
        }
        this.f16829k.b(((long) i11) * 1000);
    }

    final /* synthetic */ void W(Boolean bool, boolean z11) {
        f0(bool, true);
    }

    final /* synthetic */ void X(d8 d8Var, long j11, boolean z11, boolean z12) {
        h();
        j();
        w6 w6Var = this.f16952a;
        d8 d8VarW = w6Var.x().w();
        if (j11 <= this.f16835q && d8.u(d8VarW.b(), d8Var.b())) {
            w6Var.a().u().b("Dropped out-of-date consent setting, proposed settings", d8Var);
            return;
        }
        d6 d6VarX = w6Var.x();
        w6 w6Var2 = d6VarX.f16952a;
        d6VarX.h();
        int iB = d8Var.b();
        if (!d6VarX.v(iB)) {
            w6Var.a().u().b("Lower precedence consent source ignored, proposed source", Integer.valueOf(d8Var.b()));
            return;
        }
        w6 w6Var3 = this.f16952a;
        SharedPreferences.Editor editorEdit = d6VarX.p().edit();
        editorEdit.putString("consent_settings", d8Var.l());
        editorEdit.putInt("consent_source", iB);
        editorEdit.apply();
        w6Var.a().w().b("Setting storage consent(FE)", d8Var);
        this.f16835q = j11;
        if (w6Var3.J().D()) {
            w6Var3.J().Z(z11);
        } else {
            w6Var3.J().Y(z11);
        }
        if (z12) {
            w6Var3.J().q(new AtomicReference());
        }
    }

    final /* synthetic */ void Z(boolean z11) {
        this.f16827i = false;
    }

    final /* synthetic */ int a0() {
        return this.f16828j;
    }

    final /* synthetic */ void b0(int i11) {
        this.f16828j = i11;
    }

    final /* synthetic */ x c0() {
        return this.f16838t;
    }

    final /* synthetic */ int d0(Throwable th2) {
        String message = th2.getMessage();
        this.f16832n = false;
        if (message == null) {
            return 2;
        }
        if (!(th2 instanceof IllegalStateException) && !message.contains("garbage collected") && !th2.getClass().getSimpleName().equals("ServiceUnavailableException")) {
            return (!(th2 instanceof SecurityException) || message.endsWith("READ_DEVICE_CONFIG")) ? 2 : 3;
        }
        if (!message.contains("Background")) {
            return 1;
        }
        this.f16832n = true;
        return 1;
    }

    public final void h0() {
        w6 w6Var = this.f16952a;
        if (!(w6Var.d().getApplicationContext() instanceof Application) || this.f16821c == null) {
            return;
        }
        ((Application) w6Var.d().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f16821c);
    }

    public final Boolean i0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) this.f16952a.b().u(atomicReference, 15000L, "boolean test flag value", new s8(this, atomicReference));
    }

    public final String j0() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) this.f16952a.b().u(atomicReference, 15000L, "String test flag value", new b9(this, atomicReference));
    }

    public final Long k0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) this.f16952a.b().u(atomicReference, 15000L, "long test flag value", new c9(this, atomicReference));
    }

    public final Integer l0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) this.f16952a.b().u(atomicReference, 15000L, "int test flag value", new d9(this, atomicReference));
    }

    @Override // com.google.android.gms.measurement.internal.e5
    protected final boolean m() {
        return false;
    }

    public final Double m0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) this.f16952a.b().u(atomicReference, 15000L, "double test flag value", new e9(this, atomicReference));
    }

    public final void n0(Boolean bool) {
        j();
        this.f16952a.b().t(new f9(this, bool));
    }

    final void o(d8 d8Var) {
        h();
        boolean z11 = (d8Var.o(mr.r.ANALYTICS_STORAGE) && d8Var.o(mr.r.AD_STORAGE)) || this.f16952a.J().C();
        w6 w6Var = this.f16952a;
        if (z11 != w6Var.j()) {
            w6Var.i(z11);
            d6 d6VarX = this.f16952a.x();
            w6 w6Var2 = d6VarX.f16952a;
            d6VarX.h();
            Boolean boolValueOf = d6VarX.p().contains("measurement_enabled_from_api") ? Boolean.valueOf(d6VarX.p().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z11 || boolValueOf == null || boolValueOf.booleanValue()) {
                f0(Boolean.valueOf(z11), false);
            }
        }
    }

    final void o0(Bundle bundle, int i11, long j11) {
        Object obj;
        String string;
        j();
        d8 d8Var = d8.f16089c;
        mr.r[] rVarArrB = c8.STORAGE.b();
        int length = rVarArrB.length;
        int i12 = 0;
        while (true) {
            obj = null;
            if (i12 >= length) {
                break;
            }
            String str = rVarArrB[i12].zze;
            if (bundle.containsKey(str) && (string = bundle.getString(str)) != null) {
                if (string.equals("granted")) {
                    obj = Boolean.TRUE;
                } else if (string.equals("denied")) {
                    obj = Boolean.FALSE;
                }
                if (obj == null) {
                    obj = string;
                    break;
                }
            }
            i12++;
        }
        if (obj != null) {
            w6 w6Var = this.f16952a;
            w6Var.a().t().b("Ignoring invalid consent setting", obj);
            w6Var.a().t().a("Valid consent values are 'granted', 'denied'");
        }
        boolean zP = this.f16952a.b().p();
        d8 d8VarE = d8.e(bundle, i11);
        if (d8VarE.c()) {
            q0(d8VarE, zP);
        }
        y yVarH = y.h(bundle, i11);
        if (yVarH.d()) {
            p0(yVarH, zP);
        }
        Boolean boolI = y.i(bundle);
        if (boolI != null) {
            String str2 = i11 == -30 ? "tcf" : "app";
            if (zP) {
                B(str2, "allow_personalized_ads", boolI.toString(), j11);
            } else {
                z(str2, "allow_personalized_ads", boolI.toString(), false, j11);
            }
        }
    }

    public final void p(String str, String str2, Bundle bundle) {
        q(str, str2, bundle, true, true, this.f16952a.e().a());
    }

    final void p0(y yVar, boolean z11) {
        g9 g9Var = new g9(this, yVar);
        if (!z11) {
            this.f16952a.b().t(g9Var);
        } else {
            h();
            g9Var.run();
        }
    }

    public final void q(String str, String str2, Bundle bundle, boolean z11, boolean z12, long j11) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        if (Objects.equals(str2, "screen_view")) {
            this.f16952a.I().s(bundle2, j11);
            return;
        }
        boolean z13 = true;
        if (z12 && this.f16822d != null && !yd.N(str2)) {
            z13 = false;
        }
        boolean z14 = z13;
        if (str == null) {
            str = "app";
        }
        x(str, str2, j11, bundle2, z12, z14, z11, null);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:56:0x00d0
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public final void q0(com.google.android.gms.measurement.internal.d8 r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.w9.q0(com.google.android.gms.measurement.internal.d8, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r() {
        w6 w6Var;
        nc ncVar;
        nc ncVar2;
        com.google.android.gms.internal.measurement.n9 n9Var;
        h();
        w6 w6Var2 = this.f16952a;
        w6Var2.a().v().a("Handle tcf update.");
        SharedPreferences sharedPreferencesQ = w6Var2.x().q();
        HashMap map = new HashMap();
        b5 b5Var = c5.f15977a1;
        if (((Boolean) b5Var.b(null)).booleanValue()) {
            dt.k kVar = pc.f16510a;
            com.google.android.gms.internal.measurement.m9 m9Var = com.google.android.gms.internal.measurement.m9.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
            oc ocVar = oc.CONSENT;
            Map.Entry entryA = mr.y.a(m9Var, ocVar);
            int i11 = 2;
            com.google.android.gms.internal.measurement.m9 m9Var2 = com.google.android.gms.internal.measurement.m9.IAB_TCF_PURPOSE_SELECT_BASIC_ADS;
            int i12 = 1;
            oc ocVar2 = oc.FLEXIBLE_LEGITIMATE_INTEREST;
            w6Var = w6Var2;
            dt.l lVarO = dt.l.o(entryA, mr.y.a(m9Var2, ocVar2), mr.y.a(com.google.android.gms.internal.measurement.m9.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE, ocVar), mr.y.a(com.google.android.gms.internal.measurement.m9.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS, ocVar), mr.y.a(com.google.android.gms.internal.measurement.m9.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE, ocVar2), mr.y.a(com.google.android.gms.internal.measurement.m9.IAB_TCF_PURPOSE_APPLY_MARKET_RESEARCH_TO_GENERATE_AUDIENCE_INSIGHTS, ocVar2), mr.y.a(com.google.android.gms.internal.measurement.m9.IAB_TCF_PURPOSE_DEVELOP_AND_IMPROVE_PRODUCTS, ocVar2));
            dt.m mVarP = dt.m.p("CH");
            char[] cArr = new char[5];
            boolean zContains = sharedPreferencesQ.contains(OTIABTCFKeys.IABTCF_TCSTRING);
            int iB = pc.b(sharedPreferencesQ, OTIABTCFKeys.IABTCF_CMPSDKID);
            int iB2 = pc.b(sharedPreferencesQ, OTIABTCFKeys.IABTCF_POLICYVERSION);
            int iB3 = pc.b(sharedPreferencesQ, OTIABTCFKeys.IABTCF_GDPRAPPLIES);
            int iB4 = pc.b(sharedPreferencesQ, OTIABTCFKeys.IABTCF_PURPOSEONETREATMENT);
            int iB5 = pc.b(sharedPreferencesQ, "IABTCF_EnableAdvertiserConsentMode");
            String strA = pc.a(sharedPreferencesQ, OTIABTCFKeys.IABTCF_PUBLISHERCC);
            l.a aVarB = dt.l.b();
            dt.d0 it = lVarO.keySet().iterator();
            while (it.hasNext()) {
                com.google.android.gms.internal.measurement.m9 m9Var3 = (com.google.android.gms.internal.measurement.m9) it.next();
                int iZza = m9Var3.zza();
                StringBuilder sb2 = new StringBuilder(String.valueOf(iZza).length() + 28);
                sb2.append(OTIABTCFKeys.IABTCF_PUBLISHERRESTRICTIONS);
                sb2.append(iZza);
                String strA2 = pc.a(sharedPreferencesQ, sb2.toString());
                if (TextUtils.isEmpty(strA2) || strA2.length() < 755) {
                    n9Var = com.google.android.gms.internal.measurement.n9.PURPOSE_RESTRICTION_UNDEFINED;
                } else {
                    int iDigit = Character.digit(strA2.charAt(754), 10);
                    n9Var = (iDigit < 0 || iDigit > com.google.android.gms.internal.measurement.n9.values().length || iDigit == 0) ? com.google.android.gms.internal.measurement.n9.PURPOSE_RESTRICTION_NOT_ALLOWED : iDigit != i12 ? iDigit != i11 ? com.google.android.gms.internal.measurement.n9.PURPOSE_RESTRICTION_UNDEFINED : com.google.android.gms.internal.measurement.n9.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST : com.google.android.gms.internal.measurement.n9.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                }
                aVarB.f(m9Var3, n9Var);
                i11 = 2;
                i12 = 1;
            }
            dt.l lVarC = aVarB.c();
            String strA3 = pc.a(sharedPreferencesQ, OTIABTCFKeys.IABTCF_PURPOSECONSENTS);
            String strA4 = pc.a(sharedPreferencesQ, OTIABTCFKeys.IABTCF_VENDORCONSENTS);
            boolean z11 = !TextUtils.isEmpty(strA4) && strA4.length() >= 755 && strA4.charAt(754) == '1';
            String strA5 = pc.a(sharedPreferencesQ, OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS);
            String strA6 = pc.a(sharedPreferencesQ, OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS);
            boolean z12 = !TextUtils.isEmpty(strA6) && strA6.length() >= 755 && strA6.charAt(754) == '1';
            cArr[0] = '2';
            ncVar = new nc(pc.d(lVarO, lVarC, mVarP, cArr, iB, iB5, iB3, iB2, iB4, strA, strA3, strA5, z11, z12, zContains));
        } else {
            w6Var = w6Var2;
            String strA7 = pc.a(sharedPreferencesQ, OTIABTCFKeys.IABTCF_VENDORCONSENTS);
            if (!"".equals(strA7) && strA7.length() > 754) {
                map.put("GoogleConsent", String.valueOf(strA7.charAt(754)));
            }
            int iB6 = pc.b(sharedPreferencesQ, OTIABTCFKeys.IABTCF_GDPRAPPLIES);
            if (iB6 != -1) {
                map.put("gdprApplies", String.valueOf(iB6));
            }
            int iB7 = pc.b(sharedPreferencesQ, "IABTCF_EnableAdvertiserConsentMode");
            if (iB7 != -1) {
                map.put("EnableAdvertiserConsentMode", String.valueOf(iB7));
            }
            int iB8 = pc.b(sharedPreferencesQ, OTIABTCFKeys.IABTCF_POLICYVERSION);
            if (iB8 != -1) {
                map.put("PolicyVersion", String.valueOf(iB8));
            }
            String strA8 = pc.a(sharedPreferencesQ, OTIABTCFKeys.IABTCF_PURPOSECONSENTS);
            if (!"".equals(strA8)) {
                map.put("PurposeConsents", strA8);
            }
            int iB9 = pc.b(sharedPreferencesQ, OTIABTCFKeys.IABTCF_CMPSDKID);
            if (iB9 != -1) {
                map.put("CmpSdkID", String.valueOf(iB9));
            }
            ncVar = new nc(map);
        }
        w6Var.a().w().b("Tcf preferences read", ncVar);
        if (!w6Var.w().H(null, b5Var)) {
            if (w6Var.x().x(ncVar)) {
                Bundle bundleB = ncVar.b();
                w6Var.a().w().b("Consent generated from Tcf", bundleB);
                if (bundleB != Bundle.EMPTY) {
                    o0(bundleB, -30, w6Var.e().a());
                }
                Bundle bundle = new Bundle();
                bundle.putString("_tcfd", ncVar.e());
                t("auto", "_tcf", bundle);
                return;
            }
            return;
        }
        d6 d6VarX = w6Var.x();
        d6VarX.h();
        String string = d6VarX.p().getString("stored_tcf_param", "");
        HashMap map2 = new HashMap();
        if (TextUtils.isEmpty(string)) {
            ncVar2 = new nc(map2);
        } else {
            for (String str : string.split(";")) {
                String[] strArrSplit = str.split("=");
                if (strArrSplit.length >= 2 && pc.f16510a.contains(strArrSplit[0])) {
                    map2.put(strArrSplit[0], strArrSplit[1]);
                }
            }
            ncVar2 = new nc(map2);
        }
        if (w6Var.x().x(ncVar)) {
            Bundle bundleB2 = ncVar.b();
            w6Var.a().w().b("Consent generated from Tcf", bundleB2);
            if (bundleB2 != Bundle.EMPTY) {
                o0(bundleB2, -30, w6Var.e().a());
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_tcfm", ncVar.d(ncVar2));
            bundle2.putString("_tcfd2", ncVar.c());
            bundle2.putString("_tcfd", ncVar.e());
            t("auto", "_tcf", bundle2);
        }
    }

    final void r0(Runnable runnable) {
        j();
        w6 w6Var = this.f16952a;
        if (w6Var.b().p()) {
            w6Var.a().o().a("Cannot retrieve and upload batches from analytics worker thread");
            return;
        }
        if (w6Var.b().q()) {
            w6Var.a().o().a("Cannot retrieve and upload batches from analytics network thread");
            return;
        }
        w6Var.c();
        if (f.a()) {
            w6Var.a().o().a("Cannot retrieve and upload batches from main thread");
            return;
        }
        w6Var.a().w().a("[sgtm] Started client-side batch upload work.");
        boolean z11 = false;
        int size = 0;
        int i11 = 0;
        while (!z11) {
            w6Var.a().w().a("[sgtm] Getting upload batches from service (FE)");
            final AtomicReference atomicReference = new AtomicReference();
            w6Var.b().u(atomicReference, 10000L, "[sgtm] Getting upload batches", new Runnable() { // from class: com.google.android.gms.measurement.internal.v9
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f16768a.f16952a.J().j0(atomicReference, mr.e0.f(mr.b0.SGTM_CLIENT));
                }
            });
            yc ycVar = (yc) atomicReference.get();
            if (ycVar == null) {
                break;
            }
            List list = ycVar.f16928a;
            if (!list.isEmpty()) {
                w6Var.a().w().b("[sgtm] Retrieved upload batches. count", Integer.valueOf(list.size()));
                size += list.size();
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z11 = false;
                        break;
                    }
                    mr.a0 a0VarE0 = e0((wc) it.next());
                    if (a0VarE0 == mr.a0.SUCCESS) {
                        i11++;
                    } else if (a0VarE0 == mr.a0.BACKOFF) {
                        z11 = true;
                        break;
                    }
                }
            } else {
                break;
            }
        }
        w6Var.a().w().c("[sgtm] Completed client-side batch upload work. total, success", Integer.valueOf(size), Integer.valueOf(i11));
        runnable.run();
    }

    public final void s() {
        h();
        w6 w6Var = this.f16952a;
        w6Var.a().v().a("Register tcfPrefChangeListener.");
        if (this.f16839u == null) {
            this.f16840v = new p8(this, this.f16952a);
            this.f16839u = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.gms.measurement.internal.r9
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final /* synthetic */ void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                    this.f16596a.T(sharedPreferences, str);
                }
            };
        }
        w6Var.x().q().registerOnSharedPreferenceChangeListener(this.f16839u);
    }

    final void s0(long j11) {
        h();
        if (this.f16830l == null) {
            this.f16830l = new h8(this, this.f16952a);
        }
        this.f16830l.b(j11);
    }

    final void t(String str, String str2, Bundle bundle) {
        h();
        u(str, str2, this.f16952a.e().a(), bundle);
    }

    final void t0() {
        h();
        x xVar = this.f16830l;
        if (xVar != null) {
            xVar.d();
        }
    }

    final void u(String str, String str2, long j11, Bundle bundle) {
        h();
        boolean z11 = true;
        if (this.f16822d != null && !yd.N(str2)) {
            z11 = false;
        }
        v(str, str2, j11, bundle, true, z11, true, null);
    }

    final void u0() {
        pf.a();
        w6 w6Var = this.f16952a;
        if (w6Var.w().H(null, c5.R0)) {
            if (w6Var.b().p()) {
                w6Var.a().o().a("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            w6Var.c();
            if (f.a()) {
                w6Var.a().o().a("Cannot get trigger URIs from main thread");
                return;
            }
            j();
            w6Var.a().w().a("Getting trigger URIs (FE)");
            final AtomicReference atomicReference = new AtomicReference();
            w6Var.b().u(atomicReference, 10000L, "get trigger URIs", new Runnable() { // from class: com.google.android.gms.measurement.internal.n9
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    w9 w9Var = this.f16438a;
                    w9Var.f16952a.J().i0(atomicReference, w9Var.f16952a.x().f16073o.a());
                }
            });
            final List list = (List) atomicReference.get();
            if (list == null) {
                w6Var.a().q().a("Timed out waiting for get trigger URIs");
            } else {
                w6Var.b().t(new Runnable() { // from class: com.google.android.gms.measurement.internal.o9
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        w9 w9Var = this.f16469a;
                        w9Var.h();
                        if (Build.VERSION.SDK_INT < 30) {
                            return;
                        }
                        List<rc> list2 = list;
                        SparseArray sparseArrayR = w9Var.f16952a.x().r();
                        for (rc rcVar : list2) {
                            int i11 = rcVar.f16606c;
                            if (!sparseArrayR.contains(i11) || ((Long) sparseArrayR.get(i11)).longValue() < rcVar.f16605b) {
                                w9Var.w0().add(rcVar);
                            }
                        }
                        w9Var.x0();
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void v(String str, String str2, long j11, Bundle bundle, boolean z11, boolean z12, boolean z13, String str3) {
        boolean z14;
        int i11;
        w6 w6Var;
        long j12;
        long j13;
        String str4;
        long j14;
        Bundle[] bundleArr;
        String str5 = str;
        kq.q.f(str5);
        kq.q.l(bundle);
        h();
        j();
        w6 w6Var2 = this.f16952a;
        if (!w6Var2.g()) {
            this.f16952a.a().v().a("Event not sent since app measurement is disabled");
            return;
        }
        List listW = this.f16952a.L().w();
        if (listW != null && !listW.contains(str2)) {
            this.f16952a.a().v().c("Dropping non-safelisted event. event name, origin", str2, str5);
            return;
        }
        if (!this.f16824f) {
            this.f16824f = true;
            try {
                try {
                    (!w6Var2.G() ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, this.f16952a.d().getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, this.f16952a.d());
                } catch (Exception e11) {
                    this.f16952a.a().r().b("Failed to invoke Tag Manager's initialize() method", e11);
                }
            } catch (ClassNotFoundException unused) {
                this.f16952a.a().u().a("Tag Manager is not found and thus will not be used");
            }
        }
        w6 w6Var3 = this.f16952a;
        if (!w6Var3.w().H(null, c5.f15995g1) && "_cmp".equals(str2) && bundle.containsKey("gclid")) {
            w6Var3.c();
            B("auto", "_lgclid", bundle.getString("gclid"), w6Var3.e().a());
        }
        w9 w9Var = this;
        w6Var3.c();
        if (z11 && yd.U(str2)) {
            w6Var3.C().w(bundle, w6Var3.x().f16084z.a());
        }
        if (!z13) {
            w6Var3.c();
            if (!"_iap".equals(str2)) {
                w6 w6Var4 = w9Var.f16952a;
                yd ydVarC = w6Var4.C();
                int i12 = 2;
                if (ydVarC.t0("event", str2)) {
                    if (ydVarC.v0("event", mr.s.f50009a, mr.s.f50010b, str2)) {
                        ydVarC.f16952a.w();
                        if (ydVarC.w0("event", 40, str2)) {
                            i12 = 0;
                        }
                    } else {
                        i12 = 13;
                    }
                }
                if (i12 != 0) {
                    w6Var3.a().q().b("Invalid public event name. Event will not be logged (FE)", w6Var3.D().a(str2));
                    yd ydVarC2 = w6Var4.C();
                    w6Var4.w();
                    w6Var4.C().B(w9Var.f16841w, null, i12, "_ev", ydVarC2.q(str2, 40, true), str2 != null ? str2.length() : 0);
                    return;
                }
            }
        }
        w6Var3.c();
        w6 w6Var5 = w9Var.f16952a;
        da daVarQ = w6Var5.I().q(false);
        if (daVarQ != null && !bundle.containsKey("_sc")) {
            daVarQ.f16097d = true;
        }
        yd.k0(daVarQ, bundle, z11 && !z13);
        boolean zEquals = "am".equals(str5);
        boolean zN = yd.N(str2);
        if (!z11 || w9Var.f16822d == null || zN) {
            z14 = zEquals;
        } else {
            if (!zEquals) {
                w6Var3.a().v().c("Passing event to registered event handler (FE)", w6Var3.D().a(str2), w6Var3.D().e(bundle));
                kq.q.l(w9Var.f16822d);
                w9Var.f16822d.a(str5, str2, bundle, j11);
                return;
            }
            z14 = true;
        }
        w6 w6Var6 = w9Var.f16952a;
        if (w6Var6.m()) {
            int iX0 = w6Var3.C().x0(str2);
            if (iX0 != 0) {
                w6Var3.a().q().b("Invalid event name. Event will not be logged (FE)", w6Var3.D().a(str2));
                yd ydVarC3 = w6Var3.C();
                w6Var3.w();
                w6Var6.C().B(w9Var.f16841w, str3, iX0, "_ev", ydVarC3.q(str2, 40, true), str2 != null ? str2.length() : 0);
                return;
            }
            Bundle bundleT = w6Var3.C().t(str3, str2, bundle, com.google.android.gms.common.util.f.b("_o", "_sn", "_sc", "_si"), z13);
            kq.q.l(bundleT);
            w6Var3.c();
            if (w6Var5.I().q(false) == null || !"_ae".equals(str2)) {
                i11 = 0;
                w6Var = w6Var5;
                j12 = 0;
            } else {
                kc kcVar = w6Var5.z().f16416f;
                j12 = 0;
                long jC = kcVar.f16346d.f16952a.e().c();
                i11 = 0;
                w6Var = w6Var5;
                long j15 = jC - kcVar.f16344b;
                kcVar.f16344b = jC;
                if (j15 > 0) {
                    w6Var3.C().Z(bundleT, j15);
                }
            }
            if (!"auto".equals(str5) && "_ssr".equals(str2)) {
                yd ydVarC4 = w6Var3.C();
                String string = bundleT.getString("_ffr");
                if (com.google.android.gms.common.util.n.b(string)) {
                    string = null;
                } else if (string != null) {
                    string = string.trim();
                }
                w6 w6Var7 = ydVarC4.f16952a;
                if (Objects.equals(string, w6Var7.x().f16081w.a())) {
                    w6Var7.a().v().a("Not logging duplicate session_start_with_rollout event");
                    return;
                }
                w6Var7.x().f16081w.b(string);
            } else if ("_ae".equals(str2)) {
                String strA = w6Var3.C().f16952a.x().f16081w.a();
                if (!TextUtils.isEmpty(strA)) {
                    bundleT.putString("_ffr", strA);
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleT);
            boolean zP = w6Var3.w().H(null, c5.V0) ? w6Var.z().p() : w6Var3.x().f16078t.a();
            if (w6Var3.x().f16075q.a() > j12 && w6Var3.x().A(j11) && zP) {
                w6Var3.a().w().a("Current session is expired, remove the session number, ID, and engagement time");
                str4 = "_ae";
                j13 = j12;
                B("auto", "_sid", null, w6Var3.e().a());
                B("auto", "_sno", null, w6Var3.e().a());
                B("auto", "_se", null, w6Var3.e().a());
                w9Var = this;
                w6Var3.x().f16076r.b(j13);
            } else {
                j13 = j12;
                str4 = "_ae";
            }
            if (bundleT.getLong("extend_session", j13) == 1) {
                w6Var3.a().w().a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                j14 = j11;
                w6Var6.z().f16415e.b(j14, true);
            } else {
                j14 = j11;
            }
            ArrayList arrayList2 = new ArrayList(bundleT.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            for (int i13 = i11; i13 < size; i13++) {
                String str6 = (String) arrayList2.get(i13);
                if (str6 != null) {
                    w6Var3.C();
                    Object obj = bundleT.get(str6);
                    if (obj instanceof Bundle) {
                        bundleArr = new Bundle[1];
                        bundleArr[i11] = (Bundle) obj;
                    } else if (obj instanceof Parcelable[]) {
                        Parcelable[] parcelableArr = (Parcelable[]) obj;
                        bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList3 = (ArrayList) obj;
                        bundleArr = (Bundle[]) arrayList3.toArray(new Bundle[arrayList3.size()]);
                    } else {
                        bundleArr = null;
                    }
                    if (bundleArr != null) {
                        bundleT.putParcelableArray(str6, bundleArr);
                    }
                }
            }
            int i14 = i11;
            while (i14 < arrayList.size()) {
                Bundle bundleQ = (Bundle) arrayList.get(i14);
                String str7 = i14 != 0 ? "_ep" : str2;
                bundleQ.putString("_o", str5);
                if (z12) {
                    bundleQ = w6Var3.C().Q(bundleQ, null);
                }
                Bundle bundle2 = bundleQ;
                w6Var.J().c0(new g0(str7, new e0(bundle2), str5, j14), str3);
                if (!z14) {
                    Iterator it = w9Var.f16823e.iterator();
                    while (it.hasNext()) {
                        ((mr.w) it.next()).a(str, str2, new Bundle(bundle2), j11);
                    }
                }
                i14++;
                str5 = str;
                j14 = j11;
            }
            w6Var3.c();
            if (w6Var.I().q(i11) == null || !str4.equals(str2)) {
                return;
            }
            w6Var.z().f16416f.d(true, true, w6Var3.e().c());
        }
    }

    final boolean v0() {
        return this.f16832n;
    }

    public final void w(String str, String str2, Bundle bundle, String str3) {
        w6.q();
        x("auto", str2, this.f16952a.e().a(), bundle, false, true, true, str3);
    }

    final PriorityQueue w0() {
        if (this.f16831m == null) {
            this.f16831m = new PriorityQueue(Comparator.comparing(p9.f16502a, q9.f16569a));
        }
        return this.f16831m;
    }

    protected final void x(String str, String str2, long j11, Bundle bundle, boolean z11, boolean z12, boolean z13, String str3) {
        int i11 = yd.f16931k;
        Bundle bundle2 = new Bundle(bundle);
        for (String str4 : bundle2.keySet()) {
            Object obj = bundle2.get(str4);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str4, new Bundle((Bundle) obj));
            } else {
                int i12 = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i12 < parcelableArr.length) {
                        Parcelable parcelable = parcelableArr[i12];
                        if (parcelable instanceof Bundle) {
                            parcelableArr[i12] = new Bundle((Bundle) parcelable);
                        }
                        i12++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i12 < list.size()) {
                        Object obj2 = list.get(i12);
                        if (obj2 instanceof Bundle) {
                            list.set(i12, new Bundle((Bundle) obj2));
                        }
                        i12++;
                    }
                }
            }
        }
        this.f16952a.b().t(new q8(this, str, str2, j11, bundle2, z11, z12, z13, str3));
    }

    final void x0() {
        rc rcVar;
        h();
        this.f16832n = false;
        if (w0().isEmpty() || this.f16827i || (rcVar = (rc) w0().poll()) == null) {
            return;
        }
        w6 w6Var = this.f16952a;
        r9.a aVarH = w6Var.C().H();
        if (aVarH != null) {
            this.f16827i = true;
            n5 n5VarW = w6Var.a().w();
            String str = rcVar.f16604a;
            n5VarW.b("Registering trigger URI", str);
            com.google.common.util.concurrent.f<l30.j0> fVarC = aVarH.c(Uri.parse(str));
            if (fVarC != null) {
                com.google.common.util.concurrent.c.a(fVarC, new j8(this, rcVar), new i8(this));
            } else {
                this.f16827i = false;
                w0().add(rcVar);
            }
        }
    }

    public final void y(String str, String str2, Object obj, boolean z11) {
        z("auto", "_ldl", obj, true, this.f16952a.e().a());
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z(java.lang.String r17, java.lang.String r18, java.lang.Object r19, boolean r20, long r21) {
        /*
            r16 = this;
            r0 = r16
            r2 = r18
            r1 = r19
            r3 = 0
            r4 = 24
            if (r20 == 0) goto L17
            com.google.android.gms.measurement.internal.w6 r5 = r0.f16952a
            com.google.android.gms.measurement.internal.yd r5 = r5.C()
            int r5 = r5.y0(r2)
        L15:
            r12 = r5
            goto L41
        L17:
            com.google.android.gms.measurement.internal.w6 r5 = r0.f16952a
            com.google.android.gms.measurement.internal.yd r5 = r5.C()
            java.lang.String r6 = "user property"
            boolean r7 = r5.t0(r6, r2)
            r8 = 6
            if (r7 != 0) goto L28
        L26:
            r12 = r8
            goto L41
        L28:
            java.lang.String[] r7 = mr.u.f50017a
            r9 = 0
            boolean r7 = r5.v0(r6, r7, r9, r2)
            if (r7 != 0) goto L34
            r5 = 15
            goto L15
        L34:
            com.google.android.gms.measurement.internal.w6 r7 = r5.f16952a
            r7.w()
            boolean r5 = r5.w0(r6, r4, r2)
            if (r5 != 0) goto L40
            goto L26
        L40:
            r12 = r3
        L41:
            r5 = 1
            if (r12 == 0) goto L67
            com.google.android.gms.measurement.internal.w6 r1 = r0.f16952a
            com.google.android.gms.measurement.internal.yd r6 = r1.C()
            r1.w()
            java.lang.String r14 = r6.q(r2, r4, r5)
            if (r2 == 0) goto L57
            int r3 = r2.length()
        L57:
            r15 = r3
            com.google.android.gms.measurement.internal.w6 r1 = r0.f16952a
            com.google.android.gms.measurement.internal.xd r10 = r0.f16841w
            com.google.android.gms.measurement.internal.yd r9 = r1.C()
            r11 = 0
            java.lang.String r13 = "_ev"
            r9.B(r10, r11, r12, r13, r14, r15)
            return
        L67:
            if (r17 != 0) goto L6c
            java.lang.String r6 = "app"
            goto L6e
        L6c:
            r6 = r17
        L6e:
            if (r1 == 0) goto Lbb
            com.google.android.gms.measurement.internal.w6 r7 = r0.f16952a
            com.google.android.gms.measurement.internal.yd r8 = r7.C()
            int r12 = r8.y(r2, r1)
            if (r12 == 0) goto Laa
            com.google.android.gms.measurement.internal.yd r6 = r7.C()
            r7.w()
            java.lang.String r14 = r6.q(r2, r4, r5)
            boolean r2 = r1 instanceof java.lang.String
            if (r2 != 0) goto L92
            boolean r2 = r1 instanceof java.lang.CharSequence
            if (r2 == 0) goto L90
            goto L92
        L90:
            r15 = r3
            goto L9b
        L92:
            java.lang.String r1 = r1.toString()
            int r3 = r1.length()
            goto L90
        L9b:
            com.google.android.gms.measurement.internal.w6 r1 = r0.f16952a
            com.google.android.gms.measurement.internal.xd r10 = r0.f16841w
            com.google.android.gms.measurement.internal.yd r9 = r1.C()
            r11 = 0
            java.lang.String r13 = "_ev"
            r9.B(r10, r11, r12, r13, r14, r15)
            return
        Laa:
            com.google.android.gms.measurement.internal.yd r3 = r7.C()
            java.lang.Object r5 = r3.z(r2, r1)
            if (r5 == 0) goto Lba
            r3 = r21
            r1 = r6
            r0.A(r1, r2, r3, r5)
        Lba:
            return
        Lbb:
            r1 = r6
            r5 = 0
            r0 = r16
            r2 = r18
            r3 = r21
            r0.A(r1, r2, r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.w9.z(java.lang.String, java.lang.String, java.lang.Object, boolean, long):void");
    }
}
