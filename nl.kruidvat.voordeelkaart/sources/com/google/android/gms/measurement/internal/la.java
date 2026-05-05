package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.adyen.checkout.components.core.Address;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class la extends e5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile da f16366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile da f16367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected da f16368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f16369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.gms.internal.measurement.h2 f16370g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f16371h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile da f16372i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private da f16373j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f16374k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f16375l;

    public la(w6 w6Var) {
        super(w6Var);
        this.f16375l = new Object();
        this.f16369f = new ConcurrentHashMap();
    }

    private final void F(String str, da daVar, boolean z11) {
        da daVar2;
        da daVar3 = this.f16366c == null ? this.f16367d : this.f16366c;
        if (daVar.f16095b == null) {
            daVar2 = new da(daVar.f16094a, str != null ? r(str, "Activity") : null, daVar.f16096c, daVar.f16098e, daVar.f16099f);
        } else {
            daVar2 = daVar;
        }
        this.f16367d = this.f16366c;
        this.f16366c = daVar2;
        w6 w6Var = this.f16952a;
        w6Var.b().t(new fa(this, daVar2, daVar3, w6Var.e().c(), z11));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void G(com.google.android.gms.measurement.internal.da r15, com.google.android.gms.measurement.internal.da r16, long r17, boolean r19, android.os.Bundle r20) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.la.G(com.google.android.gms.measurement.internal.da, com.google.android.gms.measurement.internal.da, long, boolean, android.os.Bundle):void");
    }

    private final void o(da daVar, boolean z11, long j11) {
        w6 w6Var = this.f16952a;
        w6Var.M().k(w6Var.e().c());
        if (!w6Var.z().f16416f.d(daVar != null && daVar.f16097d, z11, j11) || daVar == null) {
            return;
        }
        daVar.f16097d = false;
    }

    private final da p(@NonNull com.google.android.gms.internal.measurement.h2 h2Var) {
        kq.q.l(h2Var);
        Integer numValueOf = Integer.valueOf(h2Var.f15398a);
        Map map = this.f16369f;
        da daVar = (da) map.get(numValueOf);
        if (daVar == null) {
            da daVar2 = new da(null, r(h2Var.f15399b, "Activity"), this.f16952a.C().p0());
            map.put(numValueOf, daVar2);
            daVar = daVar2;
        }
        return this.f16372i != null ? this.f16372i : daVar;
    }

    final /* synthetic */ void A(Bundle bundle, da daVar, da daVar2, long j11) {
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        G(daVar, daVar2, j11, true, this.f16952a.C().t(null, "screen_view", bundle, null, false));
    }

    final /* synthetic */ void B(da daVar, da daVar2, long j11, boolean z11, Bundle bundle) {
        G(daVar, daVar2, j11, z11, null);
    }

    final /* synthetic */ void C(da daVar, boolean z11, long j11) {
        o(daVar, false, j11);
    }

    final /* synthetic */ da D() {
        return this.f16373j;
    }

    final /* synthetic */ void E(da daVar) {
        this.f16373j = null;
    }

    @Override // com.google.android.gms.measurement.internal.e5
    protected final boolean m() {
        return false;
    }

    public final da q(boolean z11) {
        j();
        h();
        if (!z11) {
            return this.f16368e;
        }
        da daVar = this.f16368e;
        return daVar != null ? daVar : this.f16373j;
    }

    final String r(String str, String str2) {
        if (str == null) {
            return "Activity";
        }
        String[] strArrSplit = str.split("\\.");
        int length = strArrSplit.length;
        String str3 = length > 0 ? strArrSplit[length - 1] : "";
        w6 w6Var = this.f16952a;
        return str3.length() > w6Var.w().x(null, false) ? str3.substring(0, w6Var.w().x(null, false)) : str3;
    }

    public final void s(Bundle bundle, long j11) {
        synchronized (this.f16375l) {
            try {
                if (!this.f16374k) {
                    this.f16952a.a().t().a("Cannot log screen view event when the app is in the background.");
                    return;
                }
                String string = bundle.getString("screen_name");
                if (string != null && (string.length() <= 0 || string.length() > this.f16952a.w().x(null, false))) {
                    this.f16952a.a().t().b("Invalid screen name length for screen view. Length", Integer.valueOf(string.length()));
                    return;
                }
                String string2 = bundle.getString("screen_class");
                if (string2 != null && (string2.length() <= 0 || string2.length() > this.f16952a.w().x(null, false))) {
                    this.f16952a.a().t().b("Invalid screen class length for screen view. Length", Integer.valueOf(string2.length()));
                    return;
                }
                if (string2 == null) {
                    com.google.android.gms.internal.measurement.h2 h2Var = this.f16370g;
                    string2 = h2Var != null ? r(h2Var.f15399b, "Activity") : "Activity";
                }
                da daVar = this.f16366c;
                if (this.f16371h && daVar != null) {
                    this.f16371h = false;
                    boolean zEquals = Objects.equals(daVar.f16095b, string2);
                    boolean zEquals2 = Objects.equals(daVar.f16094a, string);
                    if (zEquals && zEquals2) {
                        this.f16952a.a().t().a("Ignoring call to log screen view event with duplicate parameters.");
                        return;
                    }
                }
                w6 w6Var = this.f16952a;
                w6Var.a().w().c("Logging screen view with name, class", string == null ? Address.ADDRESS_NULL_PLACEHOLDER : string, string2 == null ? Address.ADDRESS_NULL_PLACEHOLDER : string2);
                da daVar2 = this.f16366c == null ? this.f16367d : this.f16366c;
                da daVar3 = new da(string, string2, w6Var.C().p0(), true, j11);
                this.f16366c = daVar3;
                this.f16367d = daVar2;
                this.f16372i = daVar3;
                w6Var.b().t(new ea(this, bundle, daVar3, daVar2, w6Var.e().c()));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Deprecated
    public final void t(@NonNull com.google.android.gms.internal.measurement.h2 h2Var, String str, String str2) {
        w6 w6Var = this.f16952a;
        if (!w6Var.w().N()) {
            w6Var.a().t().a("setCurrentScreen cannot be called while screen reporting is disabled.");
            return;
        }
        da daVar = this.f16366c;
        if (daVar == null) {
            w6Var.a().t().a("setCurrentScreen cannot be called while no activity active");
            return;
        }
        Map map = this.f16369f;
        Integer numValueOf = Integer.valueOf(h2Var.f15398a);
        if (map.get(numValueOf) == null) {
            w6Var.a().t().a("setCurrentScreen must be called with an activity in the activity lifecycle");
            return;
        }
        if (str2 == null) {
            str2 = r(h2Var.f15399b, "Activity");
        }
        String str3 = daVar.f16095b;
        String str4 = daVar.f16094a;
        boolean zEquals = Objects.equals(str3, str2);
        boolean zEquals2 = Objects.equals(str4, str);
        if (zEquals && zEquals2) {
            w6Var.a().t().a("setCurrentScreen cannot be called with the same class and name");
            return;
        }
        if (str != null && (str.length() <= 0 || str.length() > w6Var.w().x(null, false))) {
            w6Var.a().t().b("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
            return;
        }
        if (str2 != null && (str2.length() <= 0 || str2.length() > w6Var.w().x(null, false))) {
            w6Var.a().t().b("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
            return;
        }
        w6Var.a().w().c("Setting current screen to name, class", str == null ? Address.ADDRESS_NULL_PLACEHOLDER : str, str2);
        da daVar2 = new da(str, str2, w6Var.C().p0());
        map.put(numValueOf, daVar2);
        F(h2Var.f15399b, daVar2, true);
    }

    public final da u() {
        return this.f16366c;
    }

    public final void v(com.google.android.gms.internal.measurement.h2 h2Var, Bundle bundle) {
        Bundle bundle2;
        if (!this.f16952a.w().N() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f16369f.put(Integer.valueOf(h2Var.f15398a), new da(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    public final void w(com.google.android.gms.internal.measurement.h2 h2Var) {
        Object obj = this.f16375l;
        synchronized (obj) {
            this.f16374k = true;
            if (!Objects.equals(h2Var, this.f16370g)) {
                synchronized (obj) {
                    this.f16370g = h2Var;
                    this.f16371h = false;
                    w6 w6Var = this.f16952a;
                    if (w6Var.w().N()) {
                        this.f16372i = null;
                        w6Var.b().t(new ka(this));
                    }
                }
            }
        }
        w6 w6Var2 = this.f16952a;
        if (!w6Var2.w().N()) {
            this.f16366c = this.f16372i;
            w6Var2.b().t(new ga(this));
            return;
        }
        F(h2Var.f15399b, p(h2Var), false);
        b2 b2VarM = this.f16952a.M();
        w6 w6Var3 = b2VarM.f16952a;
        w6Var3.b().t(new a1(b2VarM, w6Var3.e().c()));
    }

    public final void x(com.google.android.gms.internal.measurement.h2 h2Var) {
        synchronized (this.f16375l) {
            this.f16374k = false;
            this.f16371h = true;
        }
        w6 w6Var = this.f16952a;
        long jC = w6Var.e().c();
        if (!w6Var.w().N()) {
            this.f16366c = null;
            w6Var.b().t(new ha(this, jC));
        } else {
            da daVarP = p(h2Var);
            this.f16367d = this.f16366c;
            this.f16366c = null;
            w6Var.b().t(new ia(this, daVarP, jC));
        }
    }

    public final void y(com.google.android.gms.internal.measurement.h2 h2Var, Bundle bundle) {
        da daVar;
        if (!this.f16952a.w().N() || bundle == null || (daVar = (da) this.f16369f.get(Integer.valueOf(h2Var.f15398a))) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", daVar.f16096c);
        bundle2.putString("name", daVar.f16094a);
        bundle2.putString("referrer_name", daVar.f16095b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    public final void z(com.google.android.gms.internal.measurement.h2 h2Var) {
        synchronized (this.f16375l) {
            try {
                if (Objects.equals(this.f16370g, h2Var)) {
                    this.f16370g = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.f16952a.w().N()) {
            this.f16369f.remove(Integer.valueOf(h2Var.f15398a));
        }
    }
}
