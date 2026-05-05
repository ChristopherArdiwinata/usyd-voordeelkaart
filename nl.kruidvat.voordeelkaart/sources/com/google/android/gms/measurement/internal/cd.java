package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class cd extends vc {
    cd(pd pdVar) {
        super(pdVar);
    }

    private final String k(String str) {
        String strX = this.f16779b.D0().x(str);
        if (TextUtils.isEmpty(strX)) {
            return (String) c5.f16021r.b(null);
        }
        Uri uri = Uri.parse((String) c5.f16021r.b(null));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        String authority = uri.getAuthority();
        StringBuilder sb2 = new StringBuilder(String.valueOf(strX).length() + 1 + String.valueOf(authority).length());
        sb2.append(strX);
        sb2.append(".");
        sb2.append(authority);
        builderBuildUpon.authority(sb2.toString());
        return builderBuildUpon.build().toString();
    }

    private static final boolean l(String str) {
        String str2 = (String) c5.f16025t.b(null);
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        for (String str3 : str2.split(",")) {
            if (str.equalsIgnoreCase(str3.trim())) {
                return true;
            }
        }
        return false;
    }

    public final bd i(String str) {
        v5 v5VarJ0;
        pd pdVar = this.f16779b;
        v5 v5VarJ02 = pdVar.F0().J0(str);
        bd bdVar = null;
        if (v5VarJ02 == null || !v5VarJ02.V()) {
            return new bd(k(str), Collections.EMPTY_MAP, mr.b0.GOOGLE_ANALYTICS, null);
        }
        com.google.android.gms.internal.measurement.h7 h7VarF = com.google.android.gms.internal.measurement.o7.F();
        h7VarF.w(2);
        h7VarF.v((com.google.android.gms.internal.measurement.j7) kq.q.l(com.google.android.gms.internal.measurement.j7.a(v5VarJ02.M())));
        String strP0 = v5VarJ02.p0();
        com.google.android.gms.internal.measurement.f5 f5VarW = pdVar.D0().w(str);
        if (f5VarW == null || (v5VarJ0 = pdVar.F0().J0(str)) == null || ((!f5VarW.S() || f5VarW.T().G() != 100) && !this.f16952a.C().P(str, v5VarJ0.l0()) && (TextUtils.isEmpty(strP0) || Math.abs(strP0.hashCode() % 100) >= f5VarW.T().G()))) {
            h7VarF.x(3);
            return new bd(k(str), Collections.EMPTY_MAP, mr.b0.GOOGLE_ANALYTICS, (com.google.android.gms.internal.measurement.o7) h7VarF.s());
        }
        String strO0 = v5VarJ02.o0();
        h7VarF.w(2);
        com.google.android.gms.internal.measurement.f5 f5VarW2 = pdVar.D0().w(v5VarJ02.o0());
        if (f5VarW2 == null || !f5VarW2.S()) {
            this.f16952a.a().w().b("[sgtm] Missing sgtm_setting in remote config. appId", strO0);
            h7VarF.x(4);
        } else {
            HashMap map = new HashMap();
            if (!TextUtils.isEmpty(v5VarJ02.l0())) {
                map.put("x-gtm-server-preview", v5VarJ02.l0());
            }
            String strH = f5VarW2.T().H();
            com.google.android.gms.internal.measurement.j7 j7VarA = com.google.android.gms.internal.measurement.j7.a(v5VarJ02.M());
            if (j7VarA != null && j7VarA != com.google.android.gms.internal.measurement.j7.CLIENT_UPLOAD_ELIGIBLE) {
                h7VarF.v(j7VarA);
            } else if (l(v5VarJ02.o0())) {
                h7VarF.v(com.google.android.gms.internal.measurement.j7.PINNED_TO_SERVICE_UPLOAD);
            } else if (TextUtils.isEmpty(strH)) {
                h7VarF.v(com.google.android.gms.internal.measurement.j7.MISSING_SGTM_SERVER_URL);
            } else {
                this.f16952a.a().w().b("[sgtm] Eligible for client side upload. appId", strO0);
                h7VarF.w(3);
                h7VarF.v(com.google.android.gms.internal.measurement.j7.CLIENT_UPLOAD_ELIGIBLE);
                bdVar = new bd(strH, map, mr.b0.SGTM_CLIENT, (com.google.android.gms.internal.measurement.o7) h7VarF.s());
            }
            f5VarW2.T().E();
            f5VarW2.T().F();
            w6 w6Var = this.f16952a;
            w6Var.c();
            if (TextUtils.isEmpty(strH)) {
                h7VarF.x(6);
                w6Var.a().w().b("[sgtm] Local service, missing sgtm_server_url", v5VarJ02.o0());
            } else {
                w6Var.a().w().b("[sgtm] Eligible for local service direct upload. appId", strO0);
                h7VarF.w(5);
                h7VarF.x(2);
                bdVar = new bd(strH, map, mr.b0.SGTM, (com.google.android.gms.internal.measurement.o7) h7VarF.s());
            }
        }
        return bdVar != null ? bdVar : new bd(k(str), Collections.EMPTY_MAP, mr.b0.GOOGLE_ANALYTICS, (com.google.android.gms.internal.measurement.o7) h7VarF.s());
    }

    final boolean j(String str, com.google.android.gms.internal.measurement.j7 j7Var) {
        com.google.android.gms.internal.measurement.f5 f5VarW;
        h();
        return (j7Var != com.google.android.gms.internal.measurement.j7.CLIENT_UPLOAD_ELIGIBLE || l(str) || (f5VarW = this.f16779b.D0().w(str)) == null || !f5VarW.S() || f5VarW.T().H().isEmpty()) ? false : true;
    }
}
