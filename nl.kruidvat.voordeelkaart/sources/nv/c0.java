package nv;

import com.google.firebase.firestore.FirebaseFirestoreException;

/* JADX INFO: compiled from: QueryListener.java */
/* JADX INFO: loaded from: classes4.dex */
public class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.firestore.g<q0> f55249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f55250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private x f55251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private q0 f55252d;

    private void e(q0 q0Var) {
        vv.b.c(!this.f55250b, "Trying to raise initial event for second time", new Object[0]);
        q0 q0VarC = q0.c(q0Var.g(), q0Var.e(), q0Var.f(), q0Var.i(), q0Var.b(), q0Var.h());
        this.f55250b = true;
        this.f55249a.a(q0VarC, null);
    }

    private boolean f(q0 q0Var, x xVar) {
        vv.b.c(!this.f55250b, "Determining whether to raise first event but already had first event.", new Object[0]);
        if (!q0Var.i() || !a()) {
            return true;
        }
        xVar.equals(x.OFFLINE);
        throw null;
    }

    public boolean a() {
        return true;
    }

    public void b(FirebaseFirestoreException firebaseFirestoreException) {
        this.f55249a.a(null, firebaseFirestoreException);
    }

    public boolean c(x xVar) {
        this.f55251c = xVar;
        q0 q0Var = this.f55252d;
        if (q0Var == null || this.f55250b || !f(q0Var, xVar)) {
            return false;
        }
        e(this.f55252d);
        return true;
    }

    public boolean d(q0 q0Var) {
        vv.b.c(!q0Var.d().isEmpty() || q0Var.a(), "We got a new snapshot with no changes?", new Object[0]);
        throw null;
    }
}
