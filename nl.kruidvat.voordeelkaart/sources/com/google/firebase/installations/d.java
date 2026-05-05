package com.google.firebase.installations;

import sr.k;

/* JADX INFO: compiled from: GetAuthTokenListener.java */
/* JADX INFO: loaded from: classes4.dex */
class d implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f19632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k<f> f19633b;

    public d(h hVar, k<f> kVar) {
        this.f19632a = hVar;
        this.f19633b = kVar;
    }

    @Override // com.google.firebase.installations.g
    public boolean a(Exception exc) {
        this.f19633b.d(exc);
        return true;
    }

    @Override // com.google.firebase.installations.g
    public boolean b(bw.d dVar) {
        if (!dVar.k() || this.f19632a.f(dVar)) {
            return false;
        }
        this.f19633b.c(f.a().b(dVar.b()).d(dVar.c()).c(dVar.h()).a());
        return true;
    }
}
