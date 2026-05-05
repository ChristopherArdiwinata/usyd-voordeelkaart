package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class b2 extends d4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f15922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f15923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f15924d;

    public b2(w6 w6Var) {
        super(w6Var);
        this.f15923c = new f2.a();
        this.f15922b = new f2.a();
    }

    private final void o(long j11, da daVar) {
        if (daVar == null) {
            this.f16952a.a().w().a("Not logging ad exposure. No active activity");
            return;
        }
        if (j11 < 1000) {
            this.f16952a.a().w().b("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j11));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j11);
        yd.k0(daVar, bundle, true);
        this.f16952a.B().t("am", "_xa", bundle);
    }

    private final void p(String str, long j11, da daVar) {
        if (daVar == null) {
            this.f16952a.a().w().a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j11 < 1000) {
            this.f16952a.a().w().b("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j11));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j11);
        yd.k0(daVar, bundle, true);
        this.f16952a.B().t("am", "_xu", bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void n(long j11) {
        Map map = this.f15922b;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            map.put((String) it.next(), Long.valueOf(j11));
        }
        if (map.isEmpty()) {
            return;
        }
        this.f15924d = j11;
    }

    public final void i(String str, long j11) {
        if (str == null || str.length() == 0) {
            this.f16952a.a().o().a("Ad unit id must be a non-empty string");
        } else {
            this.f16952a.b().t(new a(this, str, j11));
        }
    }

    public final void j(String str, long j11) {
        if (str == null || str.length() == 0) {
            this.f16952a.a().o().a("Ad unit id must be a non-empty string");
        } else {
            this.f16952a.b().t(new z(this, str, j11));
        }
    }

    public final void k(long j11) {
        da daVarQ = this.f16952a.I().q(false);
        Map map = this.f15922b;
        for (String str : map.keySet()) {
            p(str, j11 - ((Long) map.get(str)).longValue(), daVarQ);
        }
        if (!map.isEmpty()) {
            o(j11 - this.f15924d, daVarQ);
        }
        n(j11);
    }

    final /* synthetic */ void l(String str, long j11) {
        h();
        kq.q.f(str);
        Map map = this.f15923c;
        if (map.isEmpty()) {
            this.f15924d = j11;
        }
        Integer num = (Integer) map.get(str);
        if (num != null) {
            map.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (map.size() >= 100) {
            this.f16952a.a().r().a("Too many ads visible");
        } else {
            map.put(str, 1);
            this.f15922b.put(str, Long.valueOf(j11));
        }
    }

    final /* synthetic */ void m(String str, long j11) {
        h();
        kq.q.f(str);
        Map map = this.f15923c;
        Integer num = (Integer) map.get(str);
        if (num == null) {
            this.f16952a.a().o().b("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        da daVarQ = this.f16952a.I().q(false);
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            map.put(str, Integer.valueOf(iIntValue));
            return;
        }
        map.remove(str);
        Map map2 = this.f15922b;
        Long l11 = (Long) map2.get(str);
        if (l11 == null) {
            this.f16952a.a().o().a("First ad unit exposure time was never set");
        } else {
            long jLongValue = j11 - l11.longValue();
            map2.remove(str);
            p(str, jLongValue, daVarQ);
        }
        if (map.isEmpty()) {
            long j12 = this.f15924d;
            if (j12 == 0) {
                this.f16952a.a().o().a("First ad exposure time was never set");
            } else {
                o(j11 - j12, daVarQ);
                this.f15924d = 0L;
            }
        }
    }
}
