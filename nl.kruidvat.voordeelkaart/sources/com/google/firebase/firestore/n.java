package com.google.firebase.firestore;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: FirestoreMultiDbComponent.java */
/* JADX INFO: loaded from: classes4.dex */
class n implements com.google.firebase.g, FirebaseFirestore.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, FirebaseFirestore> f19416a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.f f19417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f19418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final yv.a<lu.b> f19419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final yv.a<hu.b> f19420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final uv.k f19421f;

    n(@NonNull Context context, @NonNull com.google.firebase.f fVar, @NonNull yv.a<lu.b> aVar, @NonNull yv.a<hu.b> aVar2, uv.k kVar) {
        this.f19418c = context;
        this.f19417b = fVar;
        this.f19419d = aVar;
        this.f19420e = aVar2;
        this.f19421f = kVar;
        fVar.h(this);
    }

    @NonNull
    synchronized FirebaseFirestore a(@NonNull String str) throws Throwable {
        try {
            try {
                FirebaseFirestore firebaseFirestoreK = this.f19416a.get(str);
                if (firebaseFirestoreK == null) {
                    firebaseFirestoreK = FirebaseFirestore.k(this.f19418c, this.f19417b, this.f19419d, this.f19420e, str, this, this.f19421f);
                    this.f19416a.put(str, firebaseFirestoreK);
                }
                return firebaseFirestoreK;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }
}
