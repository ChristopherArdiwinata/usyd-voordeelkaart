package com.google.android.gms.measurement.internal;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class j6 implements com.google.android.gms.internal.measurement.xc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f16303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ o6 f16304b;

    j6(o6 o6Var, String str) {
        this.f16303a = str;
        Objects.requireNonNull(o6Var);
        this.f16304b = o6Var;
    }

    @Override // com.google.android.gms.internal.measurement.xc
    public final String a(String str) {
        Map map = (Map) this.f16304b.p().get(this.f16303a);
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return (String) map.get(str);
    }
}
