package com.google.android.play.core.integrity;

import android.os.Bundle;
import at.x;
import at.z;
import com.google.android.gms.common.api.ApiException;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class g extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f18635a = new z("OnRequestIntegrityTokenCallback");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final sr.k f18636f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ h f18637g;

    g(h hVar, sr.k kVar) {
        this.f18637g = hVar;
        this.f18636f = kVar;
    }

    @Override // at.y
    public final void E0(Bundle bundle) {
        this.f18637g.f18643f.v(this.f18636f);
        this.f18635a.c("onRequestIntegrityToken", new Object[0]);
        ApiException apiExceptionA = this.f18637g.f18642e.a(bundle);
        if (apiExceptionA != null) {
            this.f18636f.d(apiExceptionA);
            return;
        }
        String string = bundle.getString("token");
        if (string == null) {
            this.f18636f.d(new IntegrityServiceException(-100, null));
            return;
        }
        f fVar = new f(this, this.f18637g.f18639b, bundle.getLong("request.token.sid"));
        sr.k kVar = this.f18636f;
        b bVar = new b();
        bVar.b(string);
        bVar.a(fVar);
        kVar.e(bVar.c());
    }
}
