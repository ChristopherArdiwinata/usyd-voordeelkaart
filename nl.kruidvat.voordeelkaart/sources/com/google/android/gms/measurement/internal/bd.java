package com.google.android.gms.measurement.internal;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class bd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f15951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final mr.b0 f15952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.internal.measurement.o7 f15953d;

    bd(String str, Map map, mr.b0 b0Var, com.google.android.gms.internal.measurement.o7 o7Var) {
        this.f15950a = str;
        this.f15951b = map;
        this.f15952c = b0Var;
        this.f15953d = o7Var;
    }

    public final String a() {
        return this.f15950a;
    }

    public final Map b() {
        Map map = this.f15951b;
        return map == null ? Collections.EMPTY_MAP : map;
    }

    public final mr.b0 c() {
        return this.f15952c;
    }

    public final com.google.android.gms.internal.measurement.o7 d() {
        return this.f15953d;
    }
}
