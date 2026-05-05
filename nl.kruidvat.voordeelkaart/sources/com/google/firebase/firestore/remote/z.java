package com.google.firebase.firestore.remote;

import com.google.firebase.firestore.local.b1;
import com.google.firebase.firestore.local.u3;
import com.google.firebase.firestore.remote.c0;
import com.google.firebase.firestore.remote.d0;
import com.google.firebase.firestore.remote.e0;
import com.google.firebase.firestore.remote.f0;
import com.google.firebase.firestore.remote.m;
import com.google.firebase.firestore.remote.v;
import com.google.firebase.firestore.remote.z;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: RemoteStore.java */
/* JADX INFO: loaded from: classes4.dex */
public final class z implements d0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pv.f f19586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f19587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.firestore.local.a0 f19588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f19589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m f19590e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final v f19592g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final e0 f19594i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f0 f19595j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private d0 f19596k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f19593h = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<Integer, u3> f19591f = new HashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Deque<qv.g> f19597l = new ArrayDeque();

    /* JADX INFO: compiled from: RemoteStore.java */
    class a implements e0.a {
        a() {
        }

        @Override // uv.p
        public void a(io.grpc.x xVar) {
            z.this.u(xVar);
        }

        @Override // uv.p
        public void b() {
            z.this.v();
        }

        @Override // com.google.firebase.firestore.remote.e0.a
        public void d(pv.v vVar, c0 c0Var) {
            z.this.t(vVar, c0Var);
        }
    }

    /* JADX INFO: compiled from: RemoteStore.java */
    class b implements f0.a {
        b() {
        }

        @Override // uv.p
        public void a(io.grpc.x xVar) {
            z.this.y(xVar);
        }

        @Override // uv.p
        public void b() {
            z.this.f19595j.C();
        }

        @Override // com.google.firebase.firestore.remote.f0.a
        public void c() {
            z.this.z();
        }

        @Override // com.google.firebase.firestore.remote.f0.a
        public void e(pv.v vVar, List<qv.i> list) {
            z.this.A(vVar, list);
        }
    }

    /* JADX INFO: compiled from: RemoteStore.java */
    public interface c {
        void a(nv.x xVar);

        cv.e<pv.k> b(int i11);

        void c(int i11, io.grpc.x xVar);

        void d(qv.h hVar);

        void e(uv.l lVar);

        void f(int i11, io.grpc.x xVar);
    }

    public z(pv.f fVar, final c cVar, com.google.firebase.firestore.local.a0 a0Var, n nVar, final vv.e eVar, m mVar) {
        this.f19586a = fVar;
        this.f19587b = cVar;
        this.f19588c = a0Var;
        this.f19589d = nVar;
        this.f19590e = mVar;
        Objects.requireNonNull(cVar);
        this.f19592g = new v(eVar, new v.a() { // from class: com.google.firebase.firestore.remote.y
            @Override // com.google.firebase.firestore.remote.v.a
            public final void a(nv.x xVar) {
                cVar.a(xVar);
            }
        });
        this.f19594i = nVar.a(new a());
        this.f19595j = nVar.b(new b());
        mVar.a(new vv.k() { // from class: uv.m
            @Override // vv.k
            public final void accept(Object obj) {
                z.d(this.f76587a, eVar, (m.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(pv.v vVar, List<qv.i> list) {
        this.f19587b.d(qv.h.a(this.f19597l.poll(), vVar, list, this.f19595j.x()));
        r();
    }

    private void C(c0.d dVar) {
        vv.b.c(dVar.a() != null, "Processing target error without a cause", new Object[0]);
        for (Integer num : dVar.d()) {
            if (this.f19591f.containsKey(num)) {
                this.f19591f.remove(num);
                this.f19596k.q(num.intValue());
                this.f19587b.c(num.intValue(), dVar.a());
            }
        }
    }

    private void D(pv.v vVar) {
        vv.b.c(!vVar.equals(pv.v.f61980b), "Can't raise event for unknown SnapshotVersion", new Object[0]);
        uv.l lVarC = this.f19596k.c(vVar);
        for (Map.Entry<Integer, uv.q> entry : lVarC.d().entrySet()) {
            uv.q value = entry.getValue();
            if (!value.d().isEmpty()) {
                Integer key = entry.getKey();
                key.intValue();
                u3 u3Var = this.f19591f.get(key);
                if (u3Var != null) {
                    this.f19591f.put(key, u3Var.k(value.d(), vVar));
                }
            }
        }
        for (Map.Entry<Integer, b1> entry2 : lVarC.e().entrySet()) {
            Integer key2 = entry2.getKey();
            int iIntValue = key2.intValue();
            u3 u3Var2 = this.f19591f.get(key2);
            if (u3Var2 != null) {
                this.f19591f.put(key2, u3Var2.k(com.google.protobuf.i.f20331b, u3Var2.f()));
                F(iIntValue);
                G(new u3(u3Var2.g(), iIntValue, u3Var2.e(), entry2.getValue()));
            }
        }
        this.f19587b.e(lVarC);
    }

    private void E() {
        this.f19593h = false;
        p();
        this.f19592g.h(nv.x.UNKNOWN);
        this.f19595j.l();
        this.f19594i.l();
        q();
    }

    private void F(int i11) {
        this.f19596k.o(i11);
        this.f19594i.z(i11);
    }

    private void G(u3 u3Var) {
        this.f19596k.o(u3Var.h());
        if (!u3Var.d().isEmpty() || u3Var.f().compareTo(pv.v.f61980b) > 0) {
            u3Var = u3Var.i(Integer.valueOf(b(u3Var.h()).size()));
        }
        this.f19594i.A(u3Var);
    }

    private boolean H() {
        return (!n() || this.f19594i.n() || this.f19591f.isEmpty()) ? false : true;
    }

    private boolean I() {
        return (!n() || this.f19595j.n() || this.f19597l.isEmpty()) ? false : true;
    }

    private void K() {
        vv.b.c(H(), "startWatchStream() called when shouldStartWatchStream() is false.", new Object[0]);
        this.f19596k = new d0(this.f19586a, this);
        this.f19594i.t();
        this.f19592g.e();
    }

    private void L() {
        vv.b.c(I(), "startWriteStream() called when shouldStartWriteStream() is false.", new Object[0]);
        this.f19595j.t();
    }

    public static /* synthetic */ void c(z zVar, m.a aVar) {
        zVar.getClass();
        if (aVar.equals(m.a.REACHABLE) && zVar.f19592g.c().equals(nv.x.ONLINE)) {
            return;
        }
        if (!(aVar.equals(m.a.UNREACHABLE) && zVar.f19592g.c().equals(nv.x.OFFLINE)) && zVar.n()) {
            vv.r.a("RemoteStore", "Restarting streams for network reachability change.", new Object[0]);
            zVar.E();
        }
    }

    public static /* synthetic */ void d(final z zVar, vv.e eVar, final m.a aVar) {
        zVar.getClass();
        eVar.i(new Runnable() { // from class: uv.n
            @Override // java.lang.Runnable
            public final void run() {
                z.c(this.f76589a, aVar);
            }
        });
    }

    private void l(qv.g gVar) {
        vv.b.c(m(), "addToWritePipeline called when pipeline is full", new Object[0]);
        this.f19597l.add(gVar);
        if (this.f19595j.m() && this.f19595j.y()) {
            this.f19595j.D(gVar.h());
        }
    }

    private boolean m() {
        return n() && this.f19597l.size() < 10;
    }

    private void o() {
        this.f19596k = null;
    }

    private void p() {
        this.f19594i.u();
        this.f19595j.u();
        if (!this.f19597l.isEmpty()) {
            vv.r.a("RemoteStore", "Stopping write stream with %d pending writes", Integer.valueOf(this.f19597l.size()));
            this.f19597l.clear();
        }
        o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(pv.v vVar, c0 c0Var) {
        this.f19592g.h(nv.x.ONLINE);
        vv.b.c((this.f19594i == null || this.f19596k == null) ? false : true, "WatchStream and WatchStreamAggregator should both be non-null", new Object[0]);
        boolean z11 = c0Var instanceof c0.d;
        c0.d dVar = z11 ? (c0.d) c0Var : null;
        if (dVar != null && dVar.b().equals(c0.e.Removed) && dVar.a() != null) {
            C(dVar);
            return;
        }
        if (c0Var instanceof c0.b) {
            this.f19596k.i((c0.b) c0Var);
        } else if (c0Var instanceof c0.c) {
            this.f19596k.j((c0.c) c0Var);
        } else {
            vv.b.c(z11, "Expected watchChange to be an instance of WatchTargetChange", new Object[0]);
            this.f19596k.k((c0.d) c0Var);
        }
        if (vVar.equals(pv.v.f61980b) || vVar.compareTo(this.f19588c.q()) < 0) {
            return;
        }
        D(vVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(io.grpc.x xVar) {
        if (xVar.o()) {
            vv.b.c(!H(), "Watch stream was stopped gracefully while still needed.", new Object[0]);
        }
        o();
        if (!H()) {
            this.f19592g.h(nv.x.UNKNOWN);
        } else {
            this.f19592g.d(xVar);
            K();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        Iterator<u3> it = this.f19591f.values().iterator();
        while (it.hasNext()) {
            G(it.next());
        }
    }

    private void w(io.grpc.x xVar) {
        vv.b.c(!xVar.o(), "Handling write error with status OK.", new Object[0]);
        if (n.f(xVar)) {
            qv.g gVarPoll = this.f19597l.poll();
            this.f19595j.l();
            this.f19587b.f(gVarPoll.e(), xVar);
            r();
        }
    }

    private void x(io.grpc.x xVar) {
        vv.b.c(!xVar.o(), "Handling write error with status OK.", new Object[0]);
        if (n.e(xVar)) {
            vv.r.a("RemoteStore", "RemoteStore error before completed handshake; resetting stream token %s: %s", vv.a0.p(this.f19595j.x()), xVar);
            f0 f0Var = this.f19595j;
            com.google.protobuf.i iVar = f0.f19487v;
            f0Var.B(iVar);
            this.f19588c.A(iVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(io.grpc.x xVar) {
        if (xVar.o()) {
            vv.b.c(!I(), "Write stream was stopped gracefully while still needed.", new Object[0]);
        }
        if (!xVar.o() && !this.f19597l.isEmpty()) {
            if (this.f19595j.y()) {
                w(xVar);
            } else {
                x(xVar);
            }
        }
        if (I()) {
            L();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        this.f19588c.A(this.f19595j.x());
        Iterator<qv.g> it = this.f19597l.iterator();
        while (it.hasNext()) {
            this.f19595j.D(it.next().h());
        }
    }

    public void B(u3 u3Var) {
        Integer numValueOf = Integer.valueOf(u3Var.h());
        if (this.f19591f.containsKey(numValueOf)) {
            return;
        }
        this.f19591f.put(numValueOf, u3Var);
        if (H()) {
            K();
        } else if (this.f19594i.m()) {
            G(u3Var);
        }
    }

    public void J() {
        q();
    }

    public void M(int i11) {
        vv.b.c(this.f19591f.remove(Integer.valueOf(i11)) != null, "stopListening called on target no currently watched: %d", Integer.valueOf(i11));
        if (this.f19594i.m()) {
            F(i11);
        }
        if (this.f19591f.isEmpty()) {
            if (this.f19594i.m()) {
                this.f19594i.o();
            } else if (n()) {
                this.f19592g.h(nv.x.UNKNOWN);
            }
        }
    }

    @Override // com.google.firebase.firestore.remote.d0.c
    public u3 a(int i11) {
        return this.f19591f.get(Integer.valueOf(i11));
    }

    @Override // com.google.firebase.firestore.remote.d0.c
    public cv.e<pv.k> b(int i11) {
        return this.f19587b.b(i11);
    }

    public boolean n() {
        return this.f19593h;
    }

    public void q() {
        this.f19593h = true;
        if (n()) {
            this.f19595j.B(this.f19588c.r());
            if (H()) {
                K();
            } else {
                this.f19592g.h(nv.x.UNKNOWN);
            }
            r();
        }
    }

    public void r() {
        int iE = this.f19597l.isEmpty() ? -1 : this.f19597l.getLast().e();
        while (true) {
            if (!m()) {
                break;
            }
            qv.g gVarT = this.f19588c.t(iE);
            if (gVarT != null) {
                l(gVarT);
                iE = gVarT.e();
            } else if (this.f19597l.size() == 0) {
                this.f19595j.o();
            }
        }
        if (I()) {
            L();
        }
    }

    public void s() {
        if (n()) {
            vv.r.a("RemoteStore", "Restarting streams for new credential.", new Object[0]);
            E();
        }
    }
}
