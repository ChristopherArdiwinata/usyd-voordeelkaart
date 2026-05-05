package com.google.firebase.firestore.local;

import android.database.Cursor;
import android.util.SparseArray;
import com.google.firebase.firestore.local.g0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: SQLiteLruReferenceDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
public class x1 implements c1, c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o2 f19396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private nv.u f19397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f19398c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g0 f19399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d1 f19400e;

    x1(o2 o2Var, g0.b bVar) {
        this.f19396a = o2Var;
        this.f19399d = new g0(this, bVar);
    }

    public static /* synthetic */ void r(x1 x1Var, int[] iArr, List list, pv.t[] tVarArr, Cursor cursor) {
        x1Var.getClass();
        pv.t tVarB = f.b(cursor.getString(0));
        pv.k kVarI = pv.k.i(tVarB);
        if (!x1Var.t(kVarI)) {
            iArr[0] = iArr[0] + 1;
            list.add(kVarI);
            x1Var.v(kVarI);
        }
        tVarArr[0] = tVarB;
    }

    private boolean t(pv.k kVar) {
        if (this.f19400e.c(kVar)) {
            return true;
        }
        return u(kVar);
    }

    private boolean u(pv.k kVar) {
        return !this.f19396a.B("SELECT 1 FROM document_mutations WHERE path = ?").b(f.c(kVar.n())).f();
    }

    private void v(pv.k kVar) {
        this.f19396a.u("DELETE FROM target_documents WHERE path = ? AND target_id = 0", f.c(kVar.n()));
    }

    private void x(pv.k kVar) {
        this.f19396a.u("INSERT OR REPLACE INTO target_documents (target_id, path, sequence_number) VALUES (0, ?, ?)", f.c(kVar.n()), Long.valueOf(d()));
    }

    @Override // com.google.firebase.firestore.local.c0
    public long a() {
        return this.f19396a.v();
    }

    @Override // com.google.firebase.firestore.local.c0
    public g0 b() {
        return this.f19399d;
    }

    @Override // com.google.firebase.firestore.local.c1
    public void c(pv.k kVar) {
        x(kVar);
    }

    @Override // com.google.firebase.firestore.local.c1
    public long d() {
        vv.b.c(this.f19398c != -1, "Attempting to get a sequence number outside of a transaction", new Object[0]);
        return this.f19398c;
    }

    @Override // com.google.firebase.firestore.local.c1
    public void e(pv.k kVar) {
        x(kVar);
    }

    @Override // com.google.firebase.firestore.local.c0
    public void f(final vv.k<Long> kVar) {
        this.f19396a.B("select sequence_number from target_documents group by path having COUNT(*) = 1 AND target_id = 0").e(new vv.k() { // from class: com.google.firebase.firestore.local.w1
            @Override // vv.k
            public final void accept(Object obj) {
                kVar.accept(Long.valueOf(((Cursor) obj).getLong(0)));
            }
        });
    }

    @Override // com.google.firebase.firestore.local.c0
    public int g(long j11) {
        final int[] iArr = new int[1];
        final ArrayList arrayList = new ArrayList();
        final pv.t[] tVarArr = {pv.t.f61979b};
        while (this.f19396a.B("select path from target_documents group by path having COUNT(*) = 1 AND target_id = 0 AND sequence_number <= ? AND path > ? LIMIT ?").b(Long.valueOf(j11), f.c(tVarArr[0]), 100).e(new vv.k() { // from class: com.google.firebase.firestore.local.u1
            @Override // vv.k
            public final void accept(Object obj) {
                x1.r(this.f19371a, iArr, arrayList, tVarArr, (Cursor) obj);
            }
        }) == 100) {
        }
        this.f19396a.h().removeAll(arrayList);
        return iArr[0];
    }

    @Override // com.google.firebase.firestore.local.c1
    public void h(pv.k kVar) {
        x(kVar);
    }

    @Override // com.google.firebase.firestore.local.c1
    public void i(pv.k kVar) {
        x(kVar);
    }

    @Override // com.google.firebase.firestore.local.c0
    public int j(long j11, SparseArray<?> sparseArray) {
        return this.f19396a.i().o(j11, sparseArray);
    }

    @Override // com.google.firebase.firestore.local.c1
    public void k() {
        vv.b.c(this.f19398c != -1, "Committing a transaction without having started one", new Object[0]);
        this.f19398c = -1L;
    }

    @Override // com.google.firebase.firestore.local.c1
    public void l() {
        vv.b.c(this.f19398c == -1, "Starting a transaction without committing the previous one", new Object[0]);
        this.f19398c = this.f19397b.a();
    }

    @Override // com.google.firebase.firestore.local.c0
    public void m(vv.k<u3> kVar) {
        this.f19396a.i().k(kVar);
    }

    @Override // com.google.firebase.firestore.local.c1
    public void n(u3 u3Var) {
        this.f19396a.i().a(u3Var.l(d()));
    }

    @Override // com.google.firebase.firestore.local.c0
    public long o() {
        return this.f19396a.i().m() + ((Long) this.f19396a.B("SELECT COUNT(*) FROM (SELECT sequence_number FROM target_documents GROUP BY path HAVING COUNT(*) = 1 AND target_id = 0)").d(new vv.p() { // from class: com.google.firebase.firestore.local.v1
            @Override // vv.p
            public final Object apply(Object obj) {
                return Long.valueOf(((Cursor) obj).getLong(0));
            }
        })).longValue();
    }

    @Override // com.google.firebase.firestore.local.c1
    public void p(d1 d1Var) {
        this.f19400e = d1Var;
    }

    void w(long j11) {
        this.f19397b = new nv.u(j11);
    }
}
