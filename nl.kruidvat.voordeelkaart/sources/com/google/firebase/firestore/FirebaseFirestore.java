package com.google.firebase.firestore;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.firebase.firestore.l;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseFirestore {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final vv.p<l, nv.d> f19051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f19052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pv.f f19053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f19054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final lv.a<lv.j> f19055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final lv.a<String> f19056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.firebase.f f19057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f0 f19058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f19059i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final uv.k f19062l;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final m f19061k = new m(new vv.p() { // from class: com.google.firebase.firestore.k
        @Override // vv.p
        public final Object apply(Object obj) {
            return this.f19082a.j((vv.e) obj);
        }
    });

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private l f19060j = new l.b().f();

    public interface a {
    }

    FirebaseFirestore(Context context, pv.f fVar, String str, lv.a<lv.j> aVar, lv.a<String> aVar2, @NonNull vv.p<l, nv.d> pVar, com.google.firebase.f fVar2, a aVar3, uv.k kVar) {
        this.f19052b = (Context) vv.s.b(context);
        this.f19053c = (pv.f) vv.s.b((pv.f) vv.s.b(fVar));
        this.f19058h = new f0(fVar);
        this.f19054d = (String) vv.s.b(str);
        this.f19055e = (lv.a) vv.s.b(aVar);
        this.f19056f = (lv.a) vv.s.b(aVar2);
        this.f19051a = (vv.p) vv.s.b(pVar);
        this.f19057g = fVar2;
        this.f19059i = aVar3;
        this.f19062l = kVar;
    }

    @NonNull
    private static com.google.firebase.f f() {
        com.google.firebase.f fVarL = com.google.firebase.f.l();
        if (fVarL != null) {
            return fVarL;
        }
        throw new IllegalStateException("You must call FirebaseApp.initializeApp first.");
    }

    @NonNull
    public static FirebaseFirestore g() {
        return h(f(), "(default)");
    }

    @NonNull
    public static FirebaseFirestore h(@NonNull com.google.firebase.f fVar, @NonNull String str) {
        vv.s.c(fVar, "Provided FirebaseApp must not be null.");
        vv.s.c(str, "Provided database name must not be null.");
        n nVar = (n) fVar.j(n.class);
        vv.s.c(nVar, "Firestore component is not present.");
        return nVar.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public nv.p j(vv.e eVar) {
        nv.p pVar;
        synchronized (this.f19061k) {
            pVar = new nv.p(this.f19052b, new nv.f(this.f19053c, this.f19054d, this.f19060j.c(), this.f19060j.e()), this.f19055e, this.f19056f, eVar, this.f19062l, this.f19051a.apply(this.f19060j));
        }
        return pVar;
    }

    @NonNull
    static FirebaseFirestore k(@NonNull Context context, @NonNull com.google.firebase.f fVar, @NonNull yv.a<lu.b> aVar, @NonNull yv.a<hu.b> aVar2, @NonNull String str, @NonNull a aVar3, uv.k kVar) {
        String strE = fVar.n().e();
        if (strE == null) {
            throw new IllegalArgumentException("FirebaseOptions.getProjectId() cannot be null");
        }
        return new FirebaseFirestore(context, pv.f.b(strE, str), fVar.m(), new lv.i(aVar), new lv.e(aVar2), new vv.p() { // from class: com.google.firebase.firestore.j
            @Override // vv.p
            public final Object apply(Object obj) {
                return nv.d.h((l) obj);
            }
        }, fVar, aVar3, kVar);
    }

    @Keep
    static void setClientLanguage(@NonNull String str) {
        com.google.firebase.firestore.remote.r.g(str);
    }

    <T> T b(vv.p<nv.p, T> pVar) {
        return (T) this.f19061k.a(pVar);
    }

    @NonNull
    public b c(@NonNull String str) {
        vv.s.c(str, "Provided collection path must not be null.");
        this.f19061k.b();
        return new b(pv.t.w(str), this);
    }

    @NonNull
    public e d(@NonNull String str) {
        vv.s.c(str, "Provided document path must not be null.");
        this.f19061k.b();
        return e.b(pv.t.w(str), this);
    }

    @NonNull
    pv.f e() {
        return this.f19053c;
    }

    @NonNull
    f0 i() {
        return this.f19058h;
    }
}
