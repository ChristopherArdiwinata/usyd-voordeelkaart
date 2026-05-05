package com.google.android.gms.measurement.internal;

import android.content.Intent;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class gd extends x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ pd f16225e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    gd(pd pdVar, b8 b8Var) {
        super(b8Var);
        Objects.requireNonNull(pdVar);
        this.f16225e = pdVar;
    }

    @Override // com.google.android.gms.measurement.internal.x
    public final void a() {
        pd pdVar = this.f16225e;
        pdVar.b().h();
        String str = (String) pdVar.y0().pollFirst();
        if (str != null) {
            pdVar.z0(pdVar.e().c());
            pdVar.a().w().b("Sending trigger URI notification to app", str);
            Intent intent = new Intent();
            intent.setAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
            intent.setPackage(str);
            pd.W(pdVar.d(), intent);
        }
        pdVar.v0();
    }
}
