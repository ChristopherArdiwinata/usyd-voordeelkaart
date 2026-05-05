package com.google.firebase.firestore;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: CollectionReference.java */
/* JADX INFO: loaded from: classes4.dex */
public class b extends x {
    b(pv.t tVar, FirebaseFirestore firebaseFirestore) {
        super(nv.b0.a(tVar), firebaseFirestore);
        if (tVar.p() % 2 == 1) {
            return;
        }
        throw new IllegalArgumentException("Invalid collection reference. Collection references must have an odd number of segments, but " + tVar.c() + " has " + tVar.p());
    }

    @NonNull
    public e a(@NonNull String str) {
        vv.s.c(str, "Provided document path must not be null.");
        return e.b(this.f19603a.h().b(pv.t.w(str)), this.f19604b);
    }
}
