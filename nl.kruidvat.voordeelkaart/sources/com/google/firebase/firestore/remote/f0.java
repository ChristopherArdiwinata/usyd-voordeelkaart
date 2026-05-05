package com.google.firebase.firestore.remote;

import cx.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import vv.e;

/* JADX INFO: compiled from: WriteStream.java */
/* JADX INFO: loaded from: classes4.dex */
public class f0 extends c<cx.z, cx.a0, a> {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final com.google.protobuf.i f19487v = com.google.protobuf.i.f20331b;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final x f19488s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f19489t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private com.google.protobuf.i f19490u;

    /* JADX INFO: compiled from: WriteStream.java */
    public interface a extends uv.p {
        void c();

        void e(pv.v vVar, List<qv.i> list);
    }

    f0(r rVar, vv.e eVar, x xVar, a aVar) {
        super(rVar, cx.m.b(), eVar, e.d.WRITE_STREAM_CONNECTION_BACKOFF, e.d.WRITE_STREAM_IDLE, e.d.HEALTH_CHECK_TIMEOUT, aVar);
        this.f19489t = false;
        this.f19490u = f19487v;
        this.f19488s = xVar;
    }

    @Override // com.google.firebase.firestore.remote.c
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void q(cx.a0 a0Var) {
        this.f19490u = a0Var.c0();
        this.f19454l.e();
        pv.v vVarB = this.f19488s.B(a0Var.Y());
        int iE0 = a0Var.e0();
        ArrayList arrayList = new ArrayList(iE0);
        for (int i11 = 0; i11 < iE0; i11++) {
            arrayList.add(this.f19488s.p(a0Var.d0(i11), vVarB));
        }
        ((a) this.f19455m).e(vVarB, arrayList);
    }

    void B(com.google.protobuf.i iVar) {
        this.f19490u = (com.google.protobuf.i) vv.s.b(iVar);
    }

    void C() {
        vv.b.c(m(), "Writing handshake requires an opened stream", new Object[0]);
        vv.b.c(!this.f19489t, "Handshake already completed", new Object[0]);
        w(cx.z.g0().C(this.f19488s.b()).build());
    }

    void D(List<qv.f> list) {
        vv.b.c(m(), "Writing mutations requires an opened stream", new Object[0]);
        vv.b.c(this.f19489t, "Handshake must be complete before writing mutations", new Object[0]);
        z.b bVarG0 = cx.z.g0();
        Iterator<qv.f> it = list.iterator();
        while (it.hasNext()) {
            bVarG0.B(this.f19488s.R(it.next()));
        }
        bVarG0.D(this.f19490u);
        w(bVarG0.build());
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
    public void t() {
        this.f19489t = false;
        super.t();
    }

    @Override // com.google.firebase.firestore.remote.c
    public /* bridge */ /* synthetic */ void u() {
        super.u();
    }

    @Override // com.google.firebase.firestore.remote.c
    protected void v() {
        if (this.f19489t) {
            D(Collections.EMPTY_LIST);
        }
    }

    com.google.protobuf.i x() {
        return this.f19490u;
    }

    boolean y() {
        return this.f19489t;
    }

    @Override // com.google.firebase.firestore.remote.c
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void p(cx.a0 a0Var) {
        this.f19490u = a0Var.c0();
        this.f19489t = true;
        ((a) this.f19455m).c();
    }
}
