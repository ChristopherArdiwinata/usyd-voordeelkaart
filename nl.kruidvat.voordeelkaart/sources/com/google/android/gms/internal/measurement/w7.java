package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class w7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f15743a = new HashMap();

    public final void a(String str, Callable callable) {
        this.f15743a.put(str, callable);
    }
}
