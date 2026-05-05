package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.ag;
import com.google.android.gms.internal.measurement.vg;
import com.google.android.gms.internal.measurement.wg;
import com.google.android.gms.internal.measurement.zzd;
import com.google.android.gms.internal.measurement.zzmr;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class o6 extends ad implements l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f16453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Map f16454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Map f16455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Map f16456g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f16457h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f16458i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final f2.c0 f16459j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final ag f16460k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map f16461l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map f16462m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map f16463n;

    o6(pd pdVar) {
        super(pdVar);
        this.f16453d = new f2.a();
        this.f16454e = new f2.a();
        this.f16455f = new f2.a();
        this.f16456g = new f2.a();
        this.f16457h = new f2.a();
        this.f16461l = new f2.a();
        this.f16462m = new f2.a();
        this.f16463n = new f2.a();
        this.f16458i = new f2.a();
        this.f16459j = new h6(this, 20);
        this.f16460k = new i6(this);
    }

    private final void q(String str) throws Throwable {
        j();
        h();
        kq.q.f(str);
        Map map = this.f16457h;
        if (map.get(str) == null) {
            p pVarN0 = this.f16779b.F0().N0(str);
            if (pVarN0 != null) {
                com.google.android.gms.internal.measurement.e5 e5Var = (com.google.android.gms.internal.measurement.e5) t(str, pVarN0.f16476a).q();
                r(str, e5Var);
                this.f16453d.put(str, u((com.google.android.gms.internal.measurement.f5) e5Var.s()));
                map.put(str, (com.google.android.gms.internal.measurement.f5) e5Var.s());
                s(str, (com.google.android.gms.internal.measurement.f5) e5Var.s());
                this.f16461l.put(str, e5Var.D());
                this.f16462m.put(str, pVarN0.f16477b);
                this.f16463n.put(str, pVarN0.f16478c);
                return;
            }
            this.f16453d.put(str, null);
            this.f16455f.put(str, null);
            this.f16454e.put(str, null);
            this.f16456g.put(str, null);
            map.put(str, null);
            this.f16461l.put(str, null);
            this.f16462m.put(str, null);
            this.f16463n.put(str, null);
            this.f16458i.put(str, null);
        }
    }

    private final void r(String str, com.google.android.gms.internal.measurement.e5 e5Var) {
        HashSet hashSet = new HashSet();
        f2.a aVar = new f2.a();
        f2.a aVar2 = new f2.a();
        f2.a aVar3 = new f2.a();
        Iterator it = e5Var.C().iterator();
        while (it.hasNext()) {
            hashSet.add(((com.google.android.gms.internal.measurement.b5) it.next()).E());
        }
        for (int i11 = 0; i11 < e5Var.v(); i11++) {
            com.google.android.gms.internal.measurement.c5 c5Var = (com.google.android.gms.internal.measurement.c5) e5Var.w(i11).q();
            if (c5Var.v().isEmpty()) {
                this.f16952a.a().r().a("EventConfig contained null event name");
            } else {
                String strV = c5Var.v();
                String strB = mr.s.b(c5Var.v());
                if (!TextUtils.isEmpty(strB)) {
                    c5Var.w(strB);
                    e5Var.x(i11, c5Var);
                }
                if (c5Var.x() && c5Var.y()) {
                    aVar.put(strV, Boolean.TRUE);
                }
                if (c5Var.z() && c5Var.B()) {
                    aVar2.put(c5Var.v(), Boolean.TRUE);
                }
                if (c5Var.C()) {
                    if (c5Var.D() < 2 || c5Var.D() > 65535) {
                        this.f16952a.a().r().c("Invalid sampling rate. Event name, sample rate", c5Var.v(), Integer.valueOf(c5Var.D()));
                    } else {
                        aVar3.put(c5Var.v(), Integer.valueOf(c5Var.D()));
                    }
                }
            }
        }
        this.f16454e.put(str, hashSet);
        this.f16455f.put(str, aVar);
        this.f16456g.put(str, aVar2);
        this.f16458i.put(str, aVar3);
    }

    private final void s(final String str, com.google.android.gms.internal.measurement.f5 f5Var) {
        if (f5Var.N() == 0) {
            this.f16459j.f(str);
            return;
        }
        w6 w6Var = this.f16952a;
        w6Var.a().w().b("EES programs found", Integer.valueOf(f5Var.N()));
        com.google.android.gms.internal.measurement.x7 x7Var = (com.google.android.gms.internal.measurement.x7) f5Var.M().get(0);
        try {
            com.google.android.gms.internal.measurement.c1 c1Var = new com.google.android.gms.internal.measurement.c1();
            c1Var.a("internal.remoteConfig", new Callable() { // from class: com.google.android.gms.measurement.internal.n6
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return new com.google.android.gms.internal.measurement.wb("internal.remoteConfig", new j6(this.f16428a, str));
                }
            });
            c1Var.a("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.k6
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    final o6 o6Var = this.f16334a;
                    final String str2 = str;
                    return new wg("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.m6
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Object call() {
                            o6 o6Var2 = o6Var;
                            u uVarF0 = o6Var2.f16779b.F0();
                            String str3 = str2;
                            v5 v5VarJ0 = uVarF0.J0(str3);
                            HashMap map = new HashMap();
                            map.put("platform", "android");
                            map.put("package_name", str3);
                            o6Var2.f16952a.w().A();
                            map.put("gmp_version", 133005L);
                            if (v5VarJ0 != null) {
                                String strD0 = v5VarJ0.D0();
                                if (strD0 != null) {
                                    map.put("app_version", strD0);
                                }
                                map.put("app_version_int", Long.valueOf(v5VarJ0.F0()));
                                map.put("dynamite_version", Long.valueOf(v5VarJ0.b()));
                            }
                            return map;
                        }
                    });
                }
            });
            c1Var.a("internal.logger", new Callable() { // from class: com.google.android.gms.measurement.internal.l6
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return new vg(this.f16357a.f16460k);
                }
            });
            c1Var.f(x7Var);
            this.f16459j.e(str, c1Var);
            w6Var.a().w().c("EES program loaded for appId, activities", str, Integer.valueOf(x7Var.F().F()));
            Iterator it = x7Var.F().E().iterator();
            while (it.hasNext()) {
                w6Var.a().w().b("EES program activity", ((com.google.android.gms.internal.measurement.u7) it.next()).E());
            }
        } catch (zzd unused) {
            this.f16952a.a().o().b("Failed to load EES program. appId", str);
        }
    }

    private final com.google.android.gms.internal.measurement.f5 t(String str, byte[] bArr) {
        if (bArr == null) {
            return com.google.android.gms.internal.measurement.f5.V();
        }
        try {
            com.google.android.gms.internal.measurement.f5 f5Var = (com.google.android.gms.internal.measurement.f5) ((com.google.android.gms.internal.measurement.e5) td.W(com.google.android.gms.internal.measurement.f5.U(), bArr)).s();
            this.f16952a.a().w().c("Parsed config. version, gmp_app_id", f5Var.E() ? Long.valueOf(f5Var.F()) : null, f5Var.G() ? f5Var.H() : null);
            return f5Var;
        } catch (zzmr e11) {
            this.f16952a.a().r().c("Unable to merge remote config. appId", p5.x(str), e11);
            return com.google.android.gms.internal.measurement.f5.V();
        } catch (RuntimeException e12) {
            this.f16952a.a().r().c("Unable to merge remote config. appId", p5.x(str), e12);
            return com.google.android.gms.internal.measurement.f5.V();
        }
    }

    private static final Map u(com.google.android.gms.internal.measurement.f5 f5Var) {
        f2.a aVar = new f2.a();
        if (f5Var != null) {
            for (com.google.android.gms.internal.measurement.n5 n5Var : f5Var.I()) {
                aVar.put(n5Var.E(), n5Var.F());
            }
        }
        return aVar;
    }

    private static final mr.r v(int i11) {
        int i12 = i11 - 1;
        if (i12 == 1) {
            return mr.r.AD_STORAGE;
        }
        if (i12 == 2) {
            return mr.r.ANALYTICS_STORAGE;
        }
        if (i12 == 3) {
            return mr.r.AD_USER_DATA;
        }
        if (i12 != 4) {
            return null;
        }
        return mr.r.AD_PERSONALIZATION;
    }

    protected final void A(String str) {
        h();
        this.f16462m.put(str, null);
    }

    final void B(String str) {
        h();
        this.f16457h.remove(str);
    }

    protected final boolean C(String str, byte[] bArr, String str2, String str3) throws Throwable {
        j();
        h();
        kq.q.f(str);
        com.google.android.gms.internal.measurement.e5 e5Var = (com.google.android.gms.internal.measurement.e5) t(str, bArr).q();
        r(str, e5Var);
        s(str, (com.google.android.gms.internal.measurement.f5) e5Var.s());
        this.f16457h.put(str, (com.google.android.gms.internal.measurement.f5) e5Var.s());
        this.f16461l.put(str, e5Var.D());
        this.f16462m.put(str, str2);
        this.f16463n.put(str, str3);
        this.f16453d.put(str, u((com.google.android.gms.internal.measurement.f5) e5Var.s()));
        this.f16779b.F0().Y(str, new ArrayList(e5Var.y()));
        try {
            e5Var.z();
            bArr = ((com.google.android.gms.internal.measurement.f5) e5Var.s()).f();
        } catch (RuntimeException e11) {
            this.f16952a.a().r().c("Unable to serialize reduced-size config. Storing full config instead. appId", p5.x(str), e11);
        }
        u uVarF0 = this.f16779b.F0();
        kq.q.f(str);
        uVarF0.h();
        uVarF0.j();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        contentValues.put("e_tag", str3);
        try {
            if (uVarF0.u0().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                uVarF0.f16952a.a().o().b("Failed to update remote config (got 0). appId", p5.x(str));
            }
        } catch (SQLiteException e12) {
            uVarF0.f16952a.a().o().c("Error storing remote config. appId", p5.x(str), e12);
        }
        e5Var.B();
        this.f16457h.put(str, (com.google.android.gms.internal.measurement.f5) e5Var.s());
        return true;
    }

    final boolean D(String str, String str2) throws Throwable {
        Boolean bool;
        h();
        q(str);
        if (H(str) && yd.N(str2)) {
            return true;
        }
        if (I(str) && yd.r0(str2)) {
            return true;
        }
        Map map = (Map) this.f16455f.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final boolean E(String str, String str2) throws Throwable {
        Boolean bool;
        h();
        q(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.f16456g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final Set F(String str) {
        h();
        q(str);
        return (Set) this.f16454e.get(str);
    }

    final int G(String str, String str2) throws Throwable {
        Integer num;
        h();
        q(str);
        Map map = (Map) this.f16458i.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    final boolean H(String str) {
        return "1".equals(f(str, "measurement.upload.blacklist_internal"));
    }

    final boolean I(String str) {
        return "1".equals(f(str, "measurement.upload.blacklist_public"));
    }

    final boolean J(String str) throws Throwable {
        h();
        q(str);
        Map map = this.f16454e;
        if (map.get(str) != null) {
            return ((Set) map.get(str)).contains("device_model") || ((Set) map.get(str)).contains("device_info");
        }
        return false;
    }

    final boolean K(String str) throws Throwable {
        h();
        q(str);
        Map map = this.f16454e;
        if (map.get(str) != null) {
            return ((Set) map.get(str)).contains("os_version") || ((Set) map.get(str)).contains("device_info");
        }
        return false;
    }

    final boolean L(String str) throws Throwable {
        h();
        q(str);
        Map map = this.f16454e;
        return map.get(str) != null && ((Set) map.get(str)).contains("user_id");
    }

    final boolean M(String str) throws Throwable {
        h();
        q(str);
        Map map = this.f16454e;
        return map.get(str) != null && ((Set) map.get(str)).contains("google_signals");
    }

    final boolean N(String str) throws Throwable {
        h();
        q(str);
        Map map = this.f16454e;
        return map.get(str) != null && ((Set) map.get(str)).contains("app_instance_id");
    }

    final boolean O(String str) throws Throwable {
        h();
        q(str);
        Map map = this.f16454e;
        return map.get(str) != null && ((Set) map.get(str)).contains("enhanced_user_id");
    }

    final boolean P(String str, mr.r rVar) throws Throwable {
        h();
        q(str);
        com.google.android.gms.internal.measurement.z4 z4VarR = R(str);
        if (z4VarR == null) {
            return false;
        }
        Iterator it = z4VarR.E().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.google.android.gms.internal.measurement.n4 n4Var = (com.google.android.gms.internal.measurement.n4) it.next();
            if (rVar == v(n4Var.F())) {
                if (n4Var.G() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    final mr.r Q(String str, mr.r rVar) {
        h();
        q(str);
        com.google.android.gms.internal.measurement.z4 z4VarR = R(str);
        if (z4VarR == null) {
            return null;
        }
        for (com.google.android.gms.internal.measurement.p4 p4Var : z4VarR.F()) {
            if (rVar == v(p4Var.F())) {
                return v(p4Var.G());
            }
        }
        return null;
    }

    final com.google.android.gms.internal.measurement.z4 R(String str) {
        h();
        q(str);
        com.google.android.gms.internal.measurement.f5 f5VarW = w(str);
        if (f5VarW == null || !f5VarW.Q()) {
            return null;
        }
        return f5VarW.R();
    }

    final boolean S(String str) {
        h();
        q(str);
        com.google.android.gms.internal.measurement.z4 z4VarR = R(str);
        return z4VarR == null || !z4VarR.H() || z4VarR.I();
    }

    final SortedSet T(String str) {
        h();
        q(str);
        TreeSet treeSet = new TreeSet();
        com.google.android.gms.internal.measurement.z4 z4VarR = R(str);
        if (z4VarR != null) {
            Iterator it = z4VarR.G().iterator();
            while (it.hasNext()) {
                treeSet.add(((com.google.android.gms.internal.measurement.w4) it.next()).E());
            }
        }
        return treeSet;
    }

    @Override // com.google.android.gms.measurement.internal.l
    public final String f(String str, String str2) throws Throwable {
        h();
        q(str);
        Map map = (Map) this.f16453d.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.ad
    protected final boolean l() {
        return false;
    }

    final mr.q m(String str, mr.r rVar) {
        h();
        q(str);
        com.google.android.gms.internal.measurement.z4 z4VarR = R(str);
        if (z4VarR == null) {
            return mr.q.UNINITIALIZED;
        }
        for (com.google.android.gms.internal.measurement.n4 n4Var : z4VarR.J()) {
            if (v(n4Var.F()) == rVar) {
                int iG = n4Var.G() - 1;
                return iG != 1 ? iG != 2 ? mr.q.UNINITIALIZED : mr.q.DENIED : mr.q.GRANTED;
            }
        }
        return mr.q.UNINITIALIZED;
    }

    final boolean n(String str) throws Throwable {
        h();
        q(str);
        com.google.android.gms.internal.measurement.z4 z4VarR = R(str);
        if (z4VarR == null) {
            return false;
        }
        for (com.google.android.gms.internal.measurement.n4 n4Var : z4VarR.E()) {
            if (n4Var.F() == 3 && n4Var.H() == 3) {
                return true;
            }
        }
        return false;
    }

    final /* synthetic */ com.google.android.gms.internal.measurement.c1 o(String str) throws Throwable {
        j();
        kq.q.f(str);
        p pVarN0 = this.f16779b.F0().N0(str);
        if (pVarN0 == null) {
            return null;
        }
        this.f16952a.a().w().b("Populate EES config from database on cache miss. appId", str);
        s(str, t(str, pVarN0.f16476a));
        return (com.google.android.gms.internal.measurement.c1) this.f16459j.i().get(str);
    }

    final /* synthetic */ Map p() {
        return this.f16453d;
    }

    protected final com.google.android.gms.internal.measurement.f5 w(String str) {
        j();
        h();
        kq.q.f(str);
        q(str);
        return (com.google.android.gms.internal.measurement.f5) this.f16457h.get(str);
    }

    final String x(String str) {
        h();
        q(str);
        return (String) this.f16461l.get(str);
    }

    protected final String y(String str) {
        h();
        return (String) this.f16462m.get(str);
    }

    protected final String z(String str) {
        h();
        return (String) this.f16463n.get(str);
    }
}
