package com.google.firebase.perf.session.gauges;

import android.app.ActivityManager;
import android.content.Context;
import com.google.firebase.perf.util.o;

/* JADX INFO: compiled from: GaugeMetadataManager.java */
/* JADX INFO: loaded from: classes4.dex */
class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final kw.a f19981e = kw.a.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runtime f19982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ActivityManager f19983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ActivityManager.MemoryInfo f19984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f19985d;

    i(Context context) {
        this(Runtime.getRuntime(), context);
    }

    public int a() {
        return o.c(com.google.firebase.perf.util.k.BYTES.b(this.f19984c.totalMem));
    }

    public int b() {
        return o.c(com.google.firebase.perf.util.k.BYTES.b(this.f19982a.maxMemory()));
    }

    public int c() {
        return o.c(com.google.firebase.perf.util.k.MEGABYTES.b(this.f19983b.getMemoryClass()));
    }

    i(Runtime runtime, Context context) {
        this.f19982a = runtime;
        this.f19985d = context;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.f19983b = activityManager;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        this.f19984c = memoryInfo;
        activityManager.getMemoryInfo(memoryInfo);
    }
}
