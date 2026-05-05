package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class wg extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Callable f15749c;

    public wg(String str, Callable callable) {
        super("internal.appMetadata");
        this.f15749c = callable;
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final p j(t4 t4Var, List list) {
        try {
            return v6.a(this.f15749c.call());
        } catch (Exception unused) {
            return p.f15590w;
        }
    }
}
