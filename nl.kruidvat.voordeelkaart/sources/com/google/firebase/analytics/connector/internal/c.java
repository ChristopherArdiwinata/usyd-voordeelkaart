package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import java.util.Objects;
import lr.a;
import mr.s;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class c implements a.InterfaceC0714a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f18964a;

    public c(d dVar) {
        Objects.requireNonNull(dVar);
        this.f18964a = dVar;
    }

    @Override // mr.w
    public final void a(String str, String str2, Bundle bundle, long j11) {
        d dVar = this.f18964a;
        if (dVar.f18965a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            int i11 = b.f18963g;
            String strA = s.a(str2);
            if (strA != null) {
                str2 = strA;
            }
            bundle2.putString("events", str2);
            dVar.a().a(2, bundle2);
        }
    }
}
