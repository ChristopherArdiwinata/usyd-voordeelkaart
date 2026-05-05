package com.google.firebase.firestore;

/* JADX INFO: compiled from: FirestoreClientProvider.java */
/* JADX INFO: loaded from: classes4.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final vv.p<vv.e, nv.p> f19413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private nv.p f19414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private vv.e f19415c = new vv.e();

    m(vv.p<vv.e, nv.p> pVar) {
        this.f19413a = pVar;
    }

    synchronized <T> T a(vv.p<nv.p, T> pVar) {
        b();
        return pVar.apply(this.f19414b);
    }

    synchronized void b() {
        if (!c()) {
            this.f19414b = this.f19413a.apply(this.f19415c);
        }
    }

    boolean c() {
        return this.f19414b != null;
    }
}
