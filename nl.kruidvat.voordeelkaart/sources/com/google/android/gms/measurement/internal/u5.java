package com.google.android.gms.measurement.internal;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class u5 extends ad {
    public u5(pd pdVar) {
        super(pdVar);
    }

    @Override // com.google.android.gms.measurement.internal.ad
    protected final boolean l() {
        return false;
    }

    public final boolean m() {
        j();
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f16952a.d().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public final void n(String str, bd bdVar, com.google.android.gms.internal.measurement.x6 x6Var, r5 r5Var) {
        u5 u5Var;
        String str2;
        URL url;
        byte[] bArrF;
        h();
        j();
        try {
            url = new URI(bdVar.a()).toURL();
            this.f16779b.K0();
            bArrF = x6Var.f();
            u5Var = this;
            str2 = str;
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
            u5Var = this;
            str2 = str;
        }
        try {
            this.f16952a.b().w(new t5(u5Var, str2, url, bArrF, bdVar.b(), r5Var));
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            u5Var.f16952a.a().o().c("Failed to parse URL. Not uploading MeasurementBatch. appId", p5.x(str2), bdVar.a());
        }
    }

    public final void o(v5 v5Var, Map map, r5 r5Var) {
        u5 u5Var;
        URL url;
        h();
        j();
        kq.q.l(v5Var);
        kq.q.l(r5Var);
        cd cdVarC0 = this.f16779b.C0();
        Uri.Builder builder = new Uri.Builder();
        Uri.Builder builderAppendQueryParameter = builder.scheme((String) c5.f15990f.b(null)).encodedAuthority((String) c5.f15993g.b(null)).path("config/app/".concat(String.valueOf(v5Var.r0()))).appendQueryParameter("platform", "android");
        cdVarC0.f16952a.w().A();
        builderAppendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(133005L)).appendQueryParameter("runtime_version", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2);
        String string = builder.build().toString();
        try {
            url = new URI(string).toURL();
            u5Var = this;
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
            u5Var = this;
        }
        try {
            this.f16952a.b().w(new t5(u5Var, v5Var.o0(), url, null, map, r5Var));
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            u5Var.f16952a.a().o().c("Failed to parse config URL. Not fetching. appId", p5.x(v5Var.o0()), string);
        }
    }
}
