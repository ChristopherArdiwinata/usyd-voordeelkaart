package com.bumptech.glide.load.engine;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Jobs.java */
/* JADX INFO: loaded from: classes3.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<jn.e, k<?>> f14249a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<jn.e, k<?>> f14250b = new HashMap();

    p() {
    }

    private Map<jn.e, k<?>> b(boolean z11) {
        return z11 ? this.f14250b : this.f14249a;
    }

    k<?> a(jn.e eVar, boolean z11) {
        return b(z11).get(eVar);
    }

    void c(jn.e eVar, k<?> kVar) {
        b(kVar.p()).put(eVar, kVar);
    }

    void d(jn.e eVar, k<?> kVar) {
        Map<jn.e, k<?>> mapB = b(kVar.p());
        if (kVar.equals(mapB.get(eVar))) {
            mapB.remove(eVar);
        }
    }
}
