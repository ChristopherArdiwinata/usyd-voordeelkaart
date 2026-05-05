package com.google.firebase.firestore.local;

import java.util.Map;

/* JADX INFO: compiled from: LocalDocumentsResult.java */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cv.c<pv.k, pv.h> f19234b;

    n(int i11, cv.c<pv.k, pv.h> cVar) {
        this.f19233a = i11;
        this.f19234b = cVar;
    }

    public static n a(int i11, Map<pv.k, x0> map) {
        cv.c<pv.k, pv.h> cVarA = pv.i.a();
        for (Map.Entry<pv.k, x0> entry : map.entrySet()) {
            cVarA = cVarA.f(entry.getKey(), entry.getValue().a());
        }
        return new n(i11, cVarA);
    }

    public int b() {
        return this.f19233a;
    }

    public cv.c<pv.k, pv.h> c() {
        return this.f19234b;
    }
}
