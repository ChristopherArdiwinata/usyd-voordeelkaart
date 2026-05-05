package com.google.firebase.firestore.remote;

import com.google.firebase.firestore.local.u3;
import cx.o;
import java.util.Map;
import vv.e;

/* JADX INFO: compiled from: WatchStream.java */
/* JADX INFO: loaded from: classes4.dex */
public class e0 extends c<cx.o, cx.p, a> {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final com.google.protobuf.i f19484t = com.google.protobuf.i.f20331b;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final x f19485s;

    /* JADX INFO: compiled from: WatchStream.java */
    interface a extends uv.p {
        void d(pv.v vVar, c0 c0Var);
    }

    e0(r rVar, vv.e eVar, x xVar, a aVar) {
        super(rVar, cx.m.a(), eVar, e.d.LISTEN_STREAM_CONNECTION_BACKOFF, e.d.LISTEN_STREAM_IDLE, e.d.HEALTH_CHECK_TIMEOUT, aVar);
        this.f19485s = xVar;
    }

    public void A(u3 u3Var) {
        vv.b.c(m(), "Watching queries requires an open stream", new Object[0]);
        o.b bVarC = cx.o.h0().D(this.f19485s.b()).C(this.f19485s.X(u3Var));
        Map<String, String> mapQ = this.f19485s.Q(u3Var);
        if (mapQ != null) {
            bVarC.B(mapQ);
        }
        w(bVarC.build());
    }

    @Override // com.google.firebase.firestore.remote.c
    public /* bridge */ /* synthetic */ void l() {
        super.l();
    }

    @Override // com.google.firebase.firestore.remote.c
    public /* bridge */ /* synthetic */ boolean m() {
        return super.m();
    }

    @Override // com.google.firebase.firestore.remote.c
    public /* bridge */ /* synthetic */ boolean n() {
        return super.n();
    }

    @Override // com.google.firebase.firestore.remote.c
    public /* bridge */ /* synthetic */ void t() {
        super.t();
    }

    @Override // com.google.firebase.firestore.remote.c
    public /* bridge */ /* synthetic */ void u() {
        super.u();
    }

    @Override // com.google.firebase.firestore.remote.c
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void p(cx.p pVar) {
        q(pVar);
    }

    @Override // com.google.firebase.firestore.remote.c
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void q(cx.p pVar) {
        this.f19454l.e();
        c0 c0VarD = this.f19485s.D(pVar);
        ((a) this.f19455m).d(this.f19485s.C(pVar), c0VarD);
    }

    public void z(int i11) {
        vv.b.c(m(), "Unwatching targets requires an open stream", new Object[0]);
        w(cx.o.h0().D(this.f19485s.b()).E(i11).build());
    }
}
