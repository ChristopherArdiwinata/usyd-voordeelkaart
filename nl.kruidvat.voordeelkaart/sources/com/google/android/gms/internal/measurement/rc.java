package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class rc {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final rc f15628c = new rc();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f15629d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f15631b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final vc f15630a = new ac();

    private rc() {
    }

    public static rc a() {
        return f15628c;
    }

    public final uc b(Class cls) {
        nb.a(cls, "messageType");
        ConcurrentMap concurrentMap = this.f15631b;
        uc ucVarA = (uc) concurrentMap.get(cls);
        if (ucVarA == null) {
            ucVarA = this.f15630a.a(cls);
            nb.a(cls, "messageType");
            uc ucVar = (uc) concurrentMap.putIfAbsent(cls, ucVarA);
            if (ucVar != null) {
                return ucVar;
            }
        }
        return ucVarA;
    }
}
