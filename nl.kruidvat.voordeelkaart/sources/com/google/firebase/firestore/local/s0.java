package com.google.firebase.firestore.local;

import com.google.firebase.firestore.local.g0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MemoryPersistence.java */
/* JADX INFO: loaded from: classes4.dex */
public final class s0 extends y0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c1 f19323j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f19324k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l0 f19316c = new l0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<lv.j, q0> f19317d = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final m0 f19319f = new m0();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final u0 f19320g = new u0(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final i0 f19321h = new i0();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final t0 f19322i = new t0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<lv.j, j0> f19318e = new HashMap();

    private s0() {
    }

    public static s0 n() {
        s0 s0Var = new s0();
        s0Var.t(new k0(s0Var));
        return s0Var;
    }

    public static s0 o(g0.b bVar, p pVar) {
        s0 s0Var = new s0();
        s0Var.t(new o0(s0Var, bVar, pVar));
        return s0Var;
    }

    private void t(c1 c1Var) {
        this.f19323j = c1Var;
    }

    @Override // com.google.firebase.firestore.local.y0
    a a() {
        return this.f19321h;
    }

    @Override // com.google.firebase.firestore.local.y0
    b b(lv.j jVar) {
        j0 j0Var = this.f19318e.get(jVar);
        if (j0Var != null) {
            return j0Var;
        }
        j0 j0Var2 = new j0();
        this.f19318e.put(jVar, j0Var2);
        return j0Var2;
    }

    @Override // com.google.firebase.firestore.local.y0
    g c() {
        return this.f19316c;
    }

    @Override // com.google.firebase.firestore.local.y0
    v0 e(lv.j jVar, m mVar) {
        q0 q0Var = this.f19317d.get(jVar);
        if (q0Var != null) {
            return q0Var;
        }
        q0 q0Var2 = new q0(this, jVar);
        this.f19317d.put(jVar, q0Var2);
        return q0Var2;
    }

    @Override // com.google.firebase.firestore.local.y0
    w0 f() {
        return new r0();
    }

    @Override // com.google.firebase.firestore.local.y0
    public c1 g() {
        return this.f19323j;
    }

    @Override // com.google.firebase.firestore.local.y0
    public boolean j() {
        return this.f19324k;
    }

    @Override // com.google.firebase.firestore.local.y0
    <T> T k(String str, vv.t<T> tVar) {
        this.f19323j.l();
        try {
            return tVar.get();
        } finally {
            this.f19323j.k();
        }
    }

    @Override // com.google.firebase.firestore.local.y0
    void l(String str, Runnable runnable) {
        this.f19323j.l();
        try {
            runnable.run();
        } finally {
            this.f19323j.k();
        }
    }

    @Override // com.google.firebase.firestore.local.y0
    public void m() {
        vv.b.c(!this.f19324k, "MemoryPersistence double-started!", new Object[0]);
        this.f19324k = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.firestore.local.y0
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public m0 d(lv.j jVar) {
        return this.f19319f;
    }

    Iterable<q0> q() {
        return this.f19317d.values();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.firestore.local.y0
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public t0 h() {
        return this.f19322i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.firestore.local.y0
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public u0 i() {
        return this.f19320g;
    }
}
