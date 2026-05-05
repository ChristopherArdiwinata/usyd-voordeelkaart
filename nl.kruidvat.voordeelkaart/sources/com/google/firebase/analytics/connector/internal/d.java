package com.google.firebase.analytics.connector.internal;

import cu.a;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Set f18965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a.b f18966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final lr.a f18967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f18968d;

    public d(lr.a aVar, a.b bVar) {
        this.f18966b = bVar;
        this.f18967c = aVar;
        c cVar = new c(this);
        this.f18968d = cVar;
        aVar.f(cVar);
        this.f18965a = new HashSet();
    }

    final /* synthetic */ a.b a() {
        return this.f18966b;
    }
}
