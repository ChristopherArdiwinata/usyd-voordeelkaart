package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.adjust.sdk.Constants;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class ge {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w6 f16226a;

    public ge(w6 w6Var) {
        this.f16226a = w6Var;
    }

    final void a() {
        w6 w6Var = this.f16226a;
        w6Var.b().h();
        if (e()) {
            if (d()) {
                w6Var.x().f16082x.b(null);
                Bundle bundle = new Bundle();
                bundle.putString("source", "(not set)");
                bundle.putString(Constants.MEDIUM, "(not set)");
                bundle.putString("_cis", "intent");
                bundle.putLong("_cc", 1L);
                w6Var.B().t("auto", "_cmpx", bundle);
            } else {
                String strA = w6Var.x().f16082x.a();
                if (TextUtils.isEmpty(strA)) {
                    w6Var.a().p().a("Cache still valid but referrer not found");
                } else {
                    long jA = w6Var.x().f16083y.a() / 3600000;
                    Uri uri = Uri.parse(strA);
                    Bundle bundle2 = new Bundle();
                    Pair pair = new Pair(uri.getPath(), bundle2);
                    for (String str : uri.getQueryParameterNames()) {
                        bundle2.putString(str, uri.getQueryParameter(str));
                    }
                    ((Bundle) pair.second).putLong("_cc", (jA - 1) * 3600000);
                    Object obj = pair.first;
                    w6Var.B().t(obj == null ? "app" : (String) obj, "_cmp", (Bundle) pair.second);
                }
                w6Var.x().f16082x.b(null);
            }
            w6Var.x().f16083y.b(0L);
        }
    }

    final void b(String str, Bundle bundle) {
        String string;
        w6 w6Var = this.f16226a;
        w6Var.b().h();
        if (w6Var.g()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            if (true == str.isEmpty()) {
                str = "auto";
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        w6Var.x().f16082x.b(string);
        w6Var.x().f16083y.b(w6Var.e().a());
    }

    final void c() {
        if (e() && d()) {
            this.f16226a.x().f16082x.b(null);
        }
    }

    final boolean d() {
        if (!e()) {
            return false;
        }
        w6 w6Var = this.f16226a;
        return w6Var.e().a() - w6Var.x().f16083y.a() > w6Var.w().D(null, c5.f16006k0);
    }

    final boolean e() {
        return this.f16226a.x().f16083y.a() > 0;
    }
}
