package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class g9 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ y f16213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w9 f16214b;

    g9(w9 w9Var, y yVar) {
        this.f16213a = yVar;
        Objects.requireNonNull(w9Var);
        this.f16214b = w9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w9 w9Var = this.f16214b;
        w6 w6Var = w9Var.f16952a;
        d6 d6VarX = w6Var.x();
        w6 w6Var2 = d6VarX.f16952a;
        d6VarX.h();
        y yVarU = d6VarX.u();
        y yVar = this.f16213a;
        if (!d8.u(yVar.b(), yVarU.b())) {
            w6Var.a().u().b("Lower precedence consent source ignored, proposed source", Integer.valueOf(yVar.b()));
            return;
        }
        SharedPreferences.Editor editorEdit = d6VarX.p().edit();
        editorEdit.putString("dma_consent_settings", yVar.e());
        editorEdit.apply();
        w6Var.a().w().b("Setting DMA consent(FE)", yVar);
        w6 w6Var3 = w9Var.f16952a;
        if (w6Var3.J().D()) {
            w6Var3.J().a0();
        } else {
            w6Var3.J().Y(false);
        }
    }
}
