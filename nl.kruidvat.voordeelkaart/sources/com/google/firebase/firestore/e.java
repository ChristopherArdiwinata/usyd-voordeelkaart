package com.google.firebase.firestore;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: DocumentReference.java */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pv.k f19075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FirebaseFirestore f19076b;

    e(pv.k kVar, FirebaseFirestore firebaseFirestore) {
        this.f19075a = (pv.k) vv.s.b(kVar);
        this.f19076b = (FirebaseFirestore) vv.s.b(firebaseFirestore);
    }

    public static e b(pv.t tVar, FirebaseFirestore firebaseFirestore) {
        if (tVar.p() % 2 == 0) {
            return new e(pv.k.i(tVar), firebaseFirestore);
        }
        throw new IllegalArgumentException("Invalid document reference. Document references must have an even number of segments, but " + tVar.c() + " has " + tVar.p());
    }

    @NonNull
    public FirebaseFirestore c() {
        return this.f19076b;
    }

    @NonNull
    public String d() {
        pv.f fVarE = this.f19076b.e();
        return String.format("projects/%s/databases/%s/documents/%s", fVarE.d(), fVarE.c(), e());
    }

    @NonNull
    public String e() {
        return this.f19075a.n().c();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f19075a.equals(eVar.f19075a) && this.f19076b.equals(eVar.f19076b);
    }

    @NonNull
    public sr.j<Void> f(@NonNull Object obj) {
        return g(obj, c0.f19070c);
    }

    @NonNull
    public sr.j<Void> g(@NonNull Object obj, @NonNull c0 c0Var) {
        vv.s.c(obj, "Provided data must not be null.");
        vv.s.c(c0Var, "Provided options must not be null.");
        final List listSingletonList = Collections.singletonList((c0Var.b() ? this.f19076b.i().g(obj, c0Var.a()) : this.f19076b.i().l(obj)).a(this.f19075a, qv.m.f63811c));
        return ((sr.j) this.f19076b.b(new vv.p() { // from class: com.google.firebase.firestore.d
            @Override // vv.p
            public final Object apply(Object obj2) {
                return ((nv.p) obj2).i(listSingletonList);
            }
        })).i(vv.m.f82018b, vv.a0.r());
    }

    public int hashCode() {
        return (this.f19075a.hashCode() * 31) + this.f19076b.hashCode();
    }

    @NonNull
    public String toString() {
        return "DocumentReference{key=" + this.f19075a + ", firestore=" + this.f19076b + '}';
    }
}
