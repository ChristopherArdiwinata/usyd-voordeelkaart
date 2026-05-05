package com.google.firebase.installations;

import sr.k;

/* JADX INFO: compiled from: GetIdListener.java */
/* JADX INFO: loaded from: classes4.dex */
class e implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final k<String> f19634a;

    public e(k<String> kVar) {
        this.f19634a = kVar;
    }

    @Override // com.google.firebase.installations.g
    public boolean a(Exception exc) {
        return false;
    }

    @Override // com.google.firebase.installations.g
    public boolean b(bw.d dVar) {
        if (!dVar.l() && !dVar.k() && !dVar.i()) {
            return false;
        }
        this.f19634a.e(dVar.d());
        return true;
    }
}
