package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: ConfigRealtimeHandler.java */
/* JADX INFO: loaded from: classes4.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<sw.c> f20142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f20143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f20144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.f f20145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final zv.e f20146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f20147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f20148g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f20149h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final t f20150i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ScheduledExecutorService f20151j;

    public p(com.google.firebase.f fVar, zv.e eVar, m mVar, f fVar2, Context context, String str, t tVar, ScheduledExecutorService scheduledExecutorService) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f20142a = linkedHashSet;
        this.f20143b = new s(fVar, eVar, mVar, fVar2, context, str, linkedHashSet, tVar, scheduledExecutorService);
        this.f20145d = fVar;
        this.f20144c = mVar;
        this.f20146e = eVar;
        this.f20147f = fVar2;
        this.f20148g = context;
        this.f20149h = str;
        this.f20150i = tVar;
        this.f20151j = scheduledExecutorService;
    }

    private synchronized void a() {
        if (!this.f20142a.isEmpty()) {
            this.f20143b.C();
        }
    }

    public synchronized void b(boolean z11) {
        this.f20143b.z(z11);
        if (!z11) {
            a();
        }
    }
}
