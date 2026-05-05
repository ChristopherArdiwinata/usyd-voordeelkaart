package com.google.firebase.firestore.remote;

import c30.a;
import com.google.firebase.FirebaseApiNotAvailableException;
import com.google.firebase.internal.api.FirebaseNoSignedInUserException;
import com.ovolab.asw.consumer2.network.network.ApiManager;
import io.grpc.r;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: FirestoreCallCredentials.java */
/* JADX INFO: loaded from: classes4.dex */
final class p extends c30.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final r.g<String> f19526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final r.g<String> f19527d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final lv.a<lv.j> f19528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final lv.a<String> f19529b;

    static {
        r.d<String> dVar = io.grpc.r.f39747e;
        f19526c = r.g.e(ApiManager.HEADER_AUTHORIZATION, dVar);
        f19527d = r.g.e("x-firebase-appcheck", dVar);
    }

    p(lv.a<lv.j> aVar, lv.a<String> aVar2) {
        this.f19528a = aVar;
        this.f19529b = aVar2;
    }

    public static /* synthetic */ void b(sr.j jVar, a.AbstractC0189a abstractC0189a, sr.j jVar2, sr.j jVar3) {
        io.grpc.r rVar = new io.grpc.r();
        if (jVar.p()) {
            String str = (String) jVar.l();
            vv.r.a("FirestoreCallCredentials", "Successfully fetched auth token.", new Object[0]);
            if (str != null) {
                rVar.p(f19526c, "Bearer " + str);
            }
        } else {
            Exception excK = jVar.k();
            if (excK instanceof FirebaseApiNotAvailableException) {
                vv.r.a("FirestoreCallCredentials", "Firebase Auth API not available, not using authentication.", new Object[0]);
            } else {
                if (!(excK instanceof FirebaseNoSignedInUserException)) {
                    vv.r.d("FirestoreCallCredentials", "Failed to get auth token: %s.", excK);
                    abstractC0189a.b(io.grpc.x.f39804m.p(excK));
                    return;
                }
                vv.r.a("FirestoreCallCredentials", "No user signed in, not using authentication.", new Object[0]);
            }
        }
        if (jVar2.p()) {
            String str2 = (String) jVar2.l();
            if (str2 != null && !str2.isEmpty()) {
                vv.r.a("FirestoreCallCredentials", "Successfully fetched AppCheck token.", new Object[0]);
                rVar.p(f19527d, str2);
            }
        } else {
            Exception excK2 = jVar2.k();
            if (!(excK2 instanceof FirebaseApiNotAvailableException)) {
                vv.r.d("FirestoreCallCredentials", "Failed to get AppCheck token: %s.", excK2);
                abstractC0189a.b(io.grpc.x.f39804m.p(excK2));
                return;
            }
            vv.r.a("FirestoreCallCredentials", "Firebase AppCheck API not available.", new Object[0]);
        }
        abstractC0189a.a(rVar);
    }

    @Override // c30.a
    public void a(a.b bVar, Executor executor, final a.AbstractC0189a abstractC0189a) {
        final sr.j<String> jVarA = this.f19528a.a();
        final sr.j<String> jVarA2 = this.f19529b.a();
        sr.m.h(jVarA, jVarA2).c(vv.m.f82018b, new sr.e() { // from class: com.google.firebase.firestore.remote.o
            @Override // sr.e
            public final void a(sr.j jVar) {
                p.b(jVarA, abstractC0189a, jVarA2, jVar);
            }
        });
    }
}
