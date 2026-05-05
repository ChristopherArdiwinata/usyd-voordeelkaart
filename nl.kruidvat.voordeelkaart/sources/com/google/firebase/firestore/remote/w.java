package com.google.firebase.firestore.remote;

import nv.d;

/* JADX INFO: compiled from: RemoteComponenetProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private s f19564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private x f19565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private r f19566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private n f19567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private m f19568e;

    protected m a(d.a aVar) {
        return new j(aVar.f55262a);
    }

    protected n b(d.a aVar) {
        return new n(aVar.f55263b, j(), h());
    }

    protected r c(d.a aVar) {
        return new r(aVar.f55263b, aVar.f55267f, aVar.f55268g, aVar.f55264c.a(), aVar.f55269h, i());
    }

    protected s d(d.a aVar) {
        return new s(aVar.f55263b, aVar.f55262a, aVar.f55264c, new p(aVar.f55267f, aVar.f55268g));
    }

    protected x e(d.a aVar) {
        return new x(aVar.f55264c.a());
    }

    public m f() {
        return (m) vv.b.d(this.f19568e, "connectivityMonitor not initialized yet", new Object[0]);
    }

    public n g() {
        return (n) vv.b.d(this.f19567d, "datastore not initialized yet", new Object[0]);
    }

    public r h() {
        return (r) vv.b.d(this.f19566c, "firestoreChannel not initialized yet", new Object[0]);
    }

    public s i() {
        return (s) vv.b.d(this.f19564a, "grpcCallProvider not initialized yet", new Object[0]);
    }

    public x j() {
        return (x) vv.b.d(this.f19565b, "remoteSerializer not initialized yet", new Object[0]);
    }

    public void k(d.a aVar) {
        this.f19565b = e(aVar);
        this.f19564a = d(aVar);
        this.f19566c = c(aVar);
        this.f19567d = b(aVar);
        this.f19568e = a(aVar);
    }
}
