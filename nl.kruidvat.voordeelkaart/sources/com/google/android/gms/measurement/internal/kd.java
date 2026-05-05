package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class kd implements xd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ pd f16347a;

    kd(pd pdVar) {
        Objects.requireNonNull(pdVar);
        this.f16347a = pdVar;
    }

    @Override // com.google.android.gms.measurement.internal.xd
    public final void a(String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            this.f16347a.b().t(new jd(this, str, str2, bundle));
            return;
        }
        pd pdVar = this.f16347a;
        if (pdVar.x0() != null) {
            pdVar.x0().a().o().b("AppId not known when logging event", str2);
        }
    }
}
