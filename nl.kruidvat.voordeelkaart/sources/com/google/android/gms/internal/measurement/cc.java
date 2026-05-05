package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class cc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bc f15256a;

    private cc(qd qdVar, Object obj, qd qdVar2, Object obj2) {
        this.f15256a = new bc(qdVar, "", qdVar2, "");
    }

    public static cc a(qd qdVar, Object obj, qd qdVar2, Object obj2) {
        return new cc(qdVar, "", qdVar2, "");
    }

    static void b(ja jaVar, bc bcVar, Object obj, Object obj2) throws IOException {
        ta.f(jaVar, bcVar.f15233a, 1, obj);
        ta.f(jaVar, bcVar.f15235c, 2, obj2);
    }

    static int c(bc bcVar, Object obj, Object obj2) {
        return ta.h(bcVar.f15233a, 1, obj) + ta.h(bcVar.f15235c, 2, obj2);
    }

    public final int d(int i11, Object obj, Object obj2) {
        bc bcVar = this.f15256a;
        int iG = ja.G(i11 << 3);
        int iC = c(bcVar, obj, obj2);
        return iG + ja.G(iC) + iC;
    }

    final bc e() {
        return this.f15256a;
    }
}
