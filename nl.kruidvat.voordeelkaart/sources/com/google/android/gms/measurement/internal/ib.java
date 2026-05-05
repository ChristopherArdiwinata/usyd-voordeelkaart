package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ib implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ComponentName f16289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ pb f16290b;

    ib(pb pbVar, ComponentName componentName) {
        this.f16289a = componentName;
        Objects.requireNonNull(pbVar);
        this.f16290b = pbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16290b.f16509c.K(this.f16289a);
    }
}
