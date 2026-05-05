package com.google.firebase.firestore;

/* JADX INFO: compiled from: Query.java */
/* JADX INFO: loaded from: classes4.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final nv.b0 f19603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final FirebaseFirestore f19604b;

    x(nv.b0 b0Var, FirebaseFirestore firebaseFirestore) {
        this.f19603a = (nv.b0) vv.s.b(b0Var);
        this.f19604b = (FirebaseFirestore) vv.s.b(firebaseFirestore);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f19603a.equals(xVar.f19603a) && this.f19604b.equals(xVar.f19604b);
    }

    public int hashCode() {
        return (this.f19603a.hashCode() * 31) + this.f19604b.hashCode();
    }
}
