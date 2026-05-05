package nv;

import android.content.Context;
import com.google.firebase.firestore.local.l;
import com.google.firebase.firestore.local.s3;
import com.google.firebase.firestore.local.y0;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import nv.d;

/* JADX INFO: compiled from: FirestoreClient.java */
/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f55340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final lv.a<lv.j> f55341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final lv.a<String> f55342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final vv.e f55343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final mv.a f55344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private y0 f55345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.firebase.firestore.local.a0 f55346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.firebase.firestore.remote.z f55347h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private g0 f55348i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private h f55349j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private s3 f55350k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private s3 f55351l;

    public p(final Context context, f fVar, lv.a<lv.j> aVar, lv.a<String> aVar2, final vv.e eVar, final uv.k kVar, final d dVar) {
        this.f55340a = fVar;
        this.f55341b = aVar;
        this.f55342c = aVar2;
        this.f55343d = eVar;
        this.f55344e = new mv.a(new com.google.firebase.firestore.remote.x(fVar.a()));
        final sr.k kVar2 = new sr.k();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        eVar.i(new Runnable() { // from class: nv.l
            @Override // java.lang.Runnable
            public final void run() {
                p.d(this.f55320a, kVar2, context, dVar, kVar);
            }
        });
        aVar.c(new vv.q() { // from class: nv.m
            @Override // vv.q
            public final void a(Object obj) {
                p.a(this.f55328a, atomicBoolean, kVar2, eVar, (lv.j) obj);
            }
        });
        aVar2.c(new vv.q() { // from class: nv.n
            @Override // vv.q
            public final void a(Object obj) {
                p.c((String) obj);
            }
        });
    }

    public static /* synthetic */ void a(final p pVar, AtomicBoolean atomicBoolean, sr.k kVar, vv.e eVar, final lv.j jVar) {
        pVar.getClass();
        if (!atomicBoolean.compareAndSet(false, true)) {
            eVar.i(new Runnable() { // from class: nv.o
                @Override // java.lang.Runnable
                public final void run() {
                    p.e(this.f55338a, jVar);
                }
            });
        } else {
            vv.b.c(!kVar.a().o(), "Already fulfilled first user task", new Object[0]);
            kVar.c(jVar);
        }
    }

    public static /* synthetic */ void d(p pVar, sr.k kVar, Context context, d dVar, uv.k kVar2) {
        pVar.getClass();
        try {
            pVar.f(context, (lv.j) sr.m.a(kVar.a()), dVar, kVar2);
        } catch (InterruptedException | ExecutionException e11) {
            throw new RuntimeException(e11);
        }
    }

    public static /* synthetic */ void e(p pVar, lv.j jVar) {
        vv.b.c(pVar.f55348i != null, "SyncEngine not yet initialized", new Object[0]);
        vv.r.a("FirestoreClient", "Credential changed. Current user: %s", jVar.a());
        pVar.f55348i.l(jVar);
    }

    private void f(Context context, lv.j jVar, d dVar, uv.k kVar) {
        vv.r.a("FirestoreClient", "Initializing. user=%s", jVar.a());
        dVar.s(new d.a(context, this.f55343d, this.f55340a, jVar, 100, this.f55341b, this.f55342c, kVar));
        this.f55345f = dVar.o();
        this.f55351l = dVar.l();
        this.f55346g = dVar.n();
        this.f55347h = dVar.q();
        this.f55348i = dVar.r();
        this.f55349j = dVar.k();
        com.google.firebase.firestore.local.l lVarM = dVar.m();
        s3 s3Var = this.f55351l;
        if (s3Var != null) {
            s3Var.start();
        }
        if (lVarM != null) {
            l.a aVarF = lVarM.f();
            this.f55350k = aVarF;
            aVarF.start();
        }
    }

    private void h() {
        if (g()) {
            throw new IllegalStateException("The client has already been terminated");
        }
    }

    public boolean g() {
        return this.f55343d.k();
    }

    public sr.j<Void> i(final List<qv.f> list) {
        h();
        final sr.k kVar = new sr.k();
        this.f55343d.i(new Runnable() { // from class: nv.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f55316a.f55348i.t(list, kVar);
            }
        });
        return kVar.a();
    }

    public static /* synthetic */ void c(String str) {
    }
}
