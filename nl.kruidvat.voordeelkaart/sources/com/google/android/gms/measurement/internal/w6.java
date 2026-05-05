package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.dataflow.qual.Pure;
import org.checkerframework.dataflow.qual.SideEffectFree;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class w6 implements b8 {
    private static volatile w6 E;
    private int A;
    private int B;
    final long D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f16789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f16790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f16791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f16792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d6 f16793e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p5 f16794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final s6 f16795g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final mc f16796h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final yd f16797i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final i5 f16798j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.gms.common.util.e f16799k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final la f16800l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final w9 f16801m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final b2 f16802n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final aa f16803o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f16804p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private h5 f16805q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private vb f16806r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a0 f16807s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private f5 f16808t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ca f16809u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Boolean f16811w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f16812x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private volatile Boolean f16813y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private volatile boolean f16814z;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f16810v = false;
    private final AtomicInteger C = new AtomicInteger(0);

    w6(f8 f8Var) {
        kq.q.l(f8Var);
        Context context = f8Var.f16171a;
        f fVar = new f(context);
        this.f16791c = fVar;
        v4.f16735a = fVar;
        this.f16789a = context;
        this.f16790b = f8Var.f16175e;
        this.f16813y = f8Var.f16172b;
        this.f16804p = f8Var.f16177g;
        this.f16814z = true;
        com.google.android.gms.internal.measurement.j9.b(context);
        com.google.android.gms.common.util.e eVarD = com.google.android.gms.common.util.h.d();
        this.f16799k = eVarD;
        Long l11 = f8Var.f16176f;
        this.D = l11 != null ? l11.longValue() : eVarD.a();
        this.f16792d = new m(this);
        d6 d6Var = new d6(this);
        d6Var.m();
        this.f16793e = d6Var;
        p5 p5Var = new p5(this);
        p5Var.m();
        this.f16794f = p5Var;
        yd ydVar = new yd(this);
        ydVar.m();
        this.f16797i = ydVar;
        this.f16798j = new i5(new e8(f8Var, this));
        this.f16802n = new b2(this);
        la laVar = new la(this);
        laVar.k();
        this.f16800l = laVar;
        w9 w9Var = new w9(this);
        w9Var.k();
        this.f16801m = w9Var;
        mc mcVar = new mc(this);
        mcVar.k();
        this.f16796h = mcVar;
        aa aaVar = new aa(this);
        aaVar.m();
        this.f16803o = aaVar;
        s6 s6Var = new s6(this);
        s6Var.m();
        this.f16795g = s6Var;
        com.google.android.gms.internal.measurement.f2 f2Var = f8Var.f16174d;
        boolean z11 = f2Var == null || f2Var.f15359b == 0;
        if (context.getApplicationContext() instanceof Application) {
            t(w9Var);
            if (w9Var.f16952a.f16789a.getApplicationContext() instanceof Application) {
                Application application = (Application) w9Var.f16952a.f16789a.getApplicationContext();
                if (w9Var.f16821c == null) {
                    w9Var.f16821c = new k9(w9Var);
                }
                if (z11) {
                    application.unregisterActivityLifecycleCallbacks(w9Var.f16821c);
                    application.registerActivityLifecycleCallbacks(w9Var.f16821c);
                    p5 p5Var2 = w9Var.f16952a.f16794f;
                    u(p5Var2);
                    p5Var2.w().a("Registered activity lifecycle callback");
                }
            }
        } else {
            u(p5Var);
            p5Var.r().a("Application context is not an Application");
        }
        s6Var.t(new u6(this, f8Var));
    }

    public static w6 O(Context context, com.google.android.gms.internal.measurement.f2 f2Var, Long l11) {
        Bundle bundle;
        if (f2Var != null) {
            Bundle bundle2 = f2Var.f15361d;
            f2Var = new com.google.android.gms.internal.measurement.f2(f2Var.f15358a, f2Var.f15359b, f2Var.f15360c, bundle2, null);
        }
        kq.q.l(context);
        kq.q.l(context.getApplicationContext());
        if (E == null) {
            synchronized (w6.class) {
                try {
                    if (E == null) {
                        E = new w6(new f8(context, f2Var, l11));
                    }
                } finally {
                }
            }
        } else if (f2Var != null && (bundle = f2Var.f15361d) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            kq.q.l(E);
            E.f16813y = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled"));
        }
        kq.q.l(E);
        return E;
    }

    static final void q() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    private static final void r(d4 d4Var) {
        if (d4Var == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    private static final void s(z7 z7Var) {
        if (z7Var == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    private static final void t(e5 e5Var) {
        if (e5Var == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!e5Var.i()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(e5Var.getClass())));
        }
    }

    private static final void u(a8 a8Var) {
        if (a8Var == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!a8Var.k()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(a8Var.getClass())));
        }
    }

    @SideEffectFree
    final s6 A() {
        return this.f16795g;
    }

    @Pure
    public final w9 B() {
        w9 w9Var = this.f16801m;
        t(w9Var);
        return w9Var;
    }

    @Pure
    public final yd C() {
        yd ydVar = this.f16797i;
        s(ydVar);
        return ydVar;
    }

    @Pure
    public final i5 D() {
        return this.f16798j;
    }

    @Pure
    public final h5 E() {
        t(this.f16805q);
        return this.f16805q;
    }

    @Pure
    public final aa F() {
        aa aaVar = this.f16803o;
        u(aaVar);
        return aaVar;
    }

    @Pure
    public final boolean G() {
        return this.f16790b;
    }

    @Pure
    public final String H() {
        return this.f16804p;
    }

    @Pure
    public final la I() {
        la laVar = this.f16800l;
        t(laVar);
        return laVar;
    }

    @Pure
    public final vb J() {
        t(this.f16806r);
        return this.f16806r;
    }

    @Pure
    public final a0 K() {
        u(this.f16807s);
        return this.f16807s;
    }

    @Pure
    public final f5 L() {
        t(this.f16808t);
        return this.f16808t;
    }

    @Pure
    public final b2 M() {
        b2 b2Var = this.f16802n;
        r(b2Var);
        return b2Var;
    }

    @Pure
    public final ca N() {
        r(this.f16809u);
        return this.f16809u;
    }

    final void P(boolean z11) {
        this.f16813y = Boolean.valueOf(z11);
    }

    @Override // com.google.android.gms.measurement.internal.b8
    @Pure
    public final p5 a() {
        p5 p5Var = this.f16794f;
        u(p5Var);
        return p5Var;
    }

    @Override // com.google.android.gms.measurement.internal.b8
    @Pure
    public final s6 b() {
        s6 s6Var = this.f16795g;
        u(s6Var);
        return s6Var;
    }

    @Override // com.google.android.gms.measurement.internal.b8
    @Pure
    public final f c() {
        return this.f16791c;
    }

    @Override // com.google.android.gms.measurement.internal.b8
    @Pure
    public final Context d() {
        return this.f16789a;
    }

    @Override // com.google.android.gms.measurement.internal.b8
    @Pure
    public final com.google.android.gms.common.util.e e() {
        return this.f16799k;
    }

    public final boolean f() {
        return this.f16813y != null && this.f16813y.booleanValue();
    }

    public final boolean g() {
        return h() == 0;
    }

    public final int h() {
        s6 s6Var = this.f16795g;
        u(s6Var);
        s6Var.h();
        m mVar = this.f16792d;
        if (mVar.L()) {
            return 1;
        }
        u(s6Var);
        s6Var.h();
        if (!this.f16814z) {
            return 8;
        }
        d6 d6Var = this.f16793e;
        s(d6Var);
        Boolean boolT = d6Var.t();
        if (boolT != null) {
            return boolT.booleanValue() ? 0 : 3;
        }
        f fVar = mVar.f16952a.f16791c;
        Boolean boolJ = mVar.J("firebase_analytics_collection_enabled");
        return boolJ != null ? boolJ.booleanValue() ? 0 : 4 : (this.f16813y == null || this.f16813y.booleanValue()) ? 0 : 7;
    }

    public final void i(boolean z11) {
        s6 s6Var = this.f16795g;
        u(s6Var);
        s6Var.h();
        this.f16814z = z11;
    }

    public final boolean j() {
        s6 s6Var = this.f16795g;
        u(s6Var);
        s6Var.h();
        return this.f16814z;
    }

    final void k() {
        this.A++;
    }

    final void l() {
        this.C.incrementAndGet();
    }

    protected final boolean m() {
        if (!this.f16810v) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        s6 s6Var = this.f16795g;
        u(s6Var);
        s6Var.h();
        Boolean bool = this.f16811w;
        if (bool == null || this.f16812x == 0 || (!bool.booleanValue() && Math.abs(this.f16799k.c() - this.f16812x) > 1000)) {
            this.f16812x = this.f16799k.c();
            yd ydVar = this.f16797i;
            s(ydVar);
            boolean z11 = false;
            if (ydVar.M("android.permission.INTERNET")) {
                s(ydVar);
                if (ydVar.M("android.permission.ACCESS_NETWORK_STATE")) {
                    Context context = this.f16789a;
                    if (rq.d.a(context).f() || this.f16792d.m() || (yd.j0(context) && yd.E(context, false))) {
                        z11 = true;
                    }
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z11);
            this.f16811w = boolValueOf;
            if (boolValueOf.booleanValue()) {
                s(ydVar);
                this.f16811w = Boolean.valueOf(ydVar.o(L().r()));
            }
        }
        return this.f16811w.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean n() {
        /*
            Method dump skipped, instruction units count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.w6.n():boolean");
    }

    final /* synthetic */ void o(String str, int i11, Throwable th2, byte[] bArr, Map map) {
        int i12;
        if (i11 != 200 && i11 != 204) {
            i12 = 304;
            if (i11 != 304) {
                i12 = i11;
            }
            p5 p5Var = this.f16794f;
            u(p5Var);
            p5Var.r().c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i12), th2);
        }
        i12 = i11;
        if (th2 == null) {
            d6 d6Var = this.f16793e;
            s(d6Var);
            d6Var.f16079u.b(true);
            if (bArr == null || bArr.length == 0) {
                p5 p5Var2 = this.f16794f;
                u(p5Var2);
                p5Var2.v().a("Deferred Deep Link response empty.");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr));
                String strOptString = jSONObject.optString(Constants.DEEPLINK, "");
                if (TextUtils.isEmpty(strOptString)) {
                    p5 p5Var3 = this.f16794f;
                    u(p5Var3);
                    p5Var3.v().a("Deferred Deep Link is empty.");
                    return;
                }
                String strOptString2 = jSONObject.optString("gclid", "");
                String strOptString3 = jSONObject.optString("gbraid", "");
                String strOptString4 = jSONObject.optString("gad_source", "");
                double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
                Bundle bundle = new Bundle();
                yd ydVar = this.f16797i;
                s(ydVar);
                w6 w6Var = ydVar.f16952a;
                if (!TextUtils.isEmpty(strOptString)) {
                    Context context = w6Var.f16789a;
                    List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0);
                    if (listQueryIntentActivities != null && !listQueryIntentActivities.isEmpty()) {
                        if (!TextUtils.isEmpty(strOptString3)) {
                            bundle.putString("gbraid", strOptString3);
                        }
                        if (!TextUtils.isEmpty(strOptString4)) {
                            bundle.putString("gad_source", strOptString4);
                        }
                        bundle.putString("gclid", strOptString2);
                        bundle.putString("_cis", "ddp");
                        this.f16801m.t("auto", "_cmp", bundle);
                        s(ydVar);
                        if (TextUtils.isEmpty(strOptString)) {
                            return;
                        }
                        try {
                            SharedPreferences.Editor editorEdit = context.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                            editorEdit.putString(Constants.DEEPLINK, strOptString);
                            editorEdit.putLong("timestamp", Double.doubleToRawLongBits(dOptDouble));
                            if (editorEdit.commit()) {
                                Intent intent = new Intent("android.google.analytics.action.DEEPLINK_ACTION");
                                Context context2 = ydVar.f16952a.f16789a;
                                if (Build.VERSION.SDK_INT < 34) {
                                    context2.sendBroadcast(intent);
                                    return;
                                } else {
                                    context2.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                                    return;
                                }
                            }
                            return;
                        } catch (RuntimeException e11) {
                            p5 p5Var4 = ydVar.f16952a.f16794f;
                            u(p5Var4);
                            p5Var4.o().b("Failed to persist Deferred Deep Link. exception", e11);
                            return;
                        }
                    }
                }
                p5 p5Var5 = this.f16794f;
                u(p5Var5);
                p5Var5.r().d("Deferred Deep Link validation failed. gclid, gbraid, deep link", strOptString2, strOptString3, strOptString);
                return;
            } catch (JSONException e12) {
                p5 p5Var6 = this.f16794f;
                u(p5Var6);
                p5Var6.o().b("Failed to parse the Deferred Deep Link response. exception", e12);
                return;
            }
        }
        p5 p5Var7 = this.f16794f;
        u(p5Var7);
        p5Var7.r().c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i12), th2);
    }

    final /* synthetic */ void p(f8 f8Var) {
        s6 s6Var = this.f16795g;
        u(s6Var);
        s6Var.h();
        m mVar = this.f16792d;
        mVar.u();
        a0 a0Var = new a0(this);
        a0Var.m();
        this.f16807s = a0Var;
        com.google.android.gms.internal.measurement.f2 f2Var = f8Var.f16174d;
        f5 f5Var = new f5(this, f8Var.f16173c, f2Var == null ? 0L : f2Var.f15358a);
        f5Var.k();
        this.f16808t = f5Var;
        h5 h5Var = new h5(this);
        h5Var.k();
        this.f16805q = h5Var;
        vb vbVar = new vb(this);
        vbVar.k();
        this.f16806r = vbVar;
        yd ydVar = this.f16797i;
        ydVar.n();
        this.f16793e.n();
        this.f16808t.l();
        ca caVar = new ca(this);
        caVar.k();
        this.f16809u = caVar;
        caVar.l();
        p5 p5Var = this.f16794f;
        u(p5Var);
        n5 n5VarU = p5Var.u();
        mVar.A();
        n5VarU.b("App measurement initialized, version", 133005L);
        u(p5Var);
        p5Var.u().a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String strQ = f5Var.q();
        s(ydVar);
        if (ydVar.P(strQ, mVar.R())) {
            u(p5Var);
            p5Var.u().a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
        } else {
            u(p5Var);
            p5Var.u().a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strQ)));
        }
        u(p5Var);
        p5Var.v().a("Debug-level message logging enabled");
        int i11 = this.A;
        AtomicInteger atomicInteger = this.C;
        if (i11 != atomicInteger.get()) {
            u(p5Var);
            p5Var.o().c("Not all components initialized", Integer.valueOf(this.A), Integer.valueOf(atomicInteger.get()));
        }
        this.f16810v = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final void v(com.google.android.gms.internal.measurement.f2 r14) {
        /*
            Method dump skipped, instruction units count: 1043
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.w6.v(com.google.android.gms.internal.measurement.f2):void");
    }

    @Pure
    public final m w() {
        return this.f16792d;
    }

    @Pure
    public final d6 x() {
        d6 d6Var = this.f16793e;
        s(d6Var);
        return d6Var;
    }

    public final p5 y() {
        p5 p5Var = this.f16794f;
        if (p5Var == null || !p5Var.k()) {
            return null;
        }
        return p5Var;
    }

    @Pure
    public final mc z() {
        mc mcVar = this.f16796h;
        t(mcVar);
        return mcVar;
    }
}
