package jq;

import java.util.Objects;
import jq.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class y implements c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f42659a;

    y(e eVar) {
        Objects.requireNonNull(eVar);
        this.f42659a = eVar;
    }

    @Override // jq.c.a
    public final void a(boolean z11) {
        Boolean boolValueOf = Boolean.valueOf(z11);
        e eVar = this.f42659a;
        eVar.f().sendMessage(eVar.f().obtainMessage(1, boolValueOf));
    }
}
