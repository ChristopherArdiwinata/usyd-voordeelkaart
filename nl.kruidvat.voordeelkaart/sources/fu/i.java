package fu;

import androidx.annotation.NonNull;
import com.google.firebase.FirebaseException;
import eu.e;
import gu.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: DefaultFirebaseAppCheck.java */
/* JADX INFO: loaded from: classes4.dex */
public class i extends eu.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.f f30671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final yv.b<wv.i> f30672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<hu.a> f30673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<e.a> f30674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q f30675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final r f30676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Executor f30677g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Executor f30678h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Executor f30679i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final sr.j<Void> f30680j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final gu.a f30681k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private eu.b f30682l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private eu.a f30683m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private eu.c f30684n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private sr.j<eu.c> f30685o;

    public i(@NonNull com.google.firebase.f fVar, @NonNull yv.b<wv.i> bVar, @du.d Executor executor, @du.c Executor executor2, @du.a Executor executor3, @du.b ScheduledExecutorService scheduledExecutorService) {
        kq.q.l(fVar);
        kq.q.l(bVar);
        this.f30671a = fVar;
        this.f30672b = bVar;
        this.f30673c = new ArrayList();
        this.f30674d = new ArrayList();
        this.f30675e = new q(fVar.k(), fVar.o());
        this.f30676f = new r(fVar.k(), this, executor2, scheduledExecutorService);
        this.f30677g = executor;
        this.f30678h = executor2;
        this.f30679i = executor3;
        this.f30680j = p(executor3);
        this.f30681k = new a.C0460a();
    }

    public static /* synthetic */ sr.j f(i iVar, sr.j jVar) {
        iVar.getClass();
        return jVar.p() ? sr.m.f(c.c((eu.c) jVar.l())) : sr.m.f(c.d(new FirebaseException(iVar.l(jVar.k(), "Unknown error generating App Check token"), jVar.k())));
    }

    public static /* synthetic */ sr.j h(i iVar, eu.c cVar) {
        iVar.r(cVar);
        Iterator<e.a> it = iVar.f30674d.iterator();
        while (it.hasNext()) {
            it.next().a(cVar);
        }
        c cVarC = c.c(cVar);
        Iterator<hu.a> it2 = iVar.f30673c.iterator();
        while (it2.hasNext()) {
            it2.next().a(cVarC);
        }
        return sr.m.f(cVar);
    }

    public static /* synthetic */ sr.j i(final i iVar, boolean z11, sr.j jVar) {
        if (!z11 && iVar.n()) {
            return sr.m.f(c.c(iVar.f30684n));
        }
        if (iVar.f30683m == null) {
            return sr.m.f(c.d(new FirebaseException("No AppCheckProvider installed.")));
        }
        sr.j<eu.c> jVar2 = iVar.f30685o;
        if (jVar2 == null || jVar2.o() || iVar.f30685o.n()) {
            iVar.f30685o = iVar.k();
        }
        return iVar.f30685o.j(iVar.f30678h, new sr.c() { // from class: fu.d
            @Override // sr.c
            public final Object a(sr.j jVar3) {
                return i.f(this.f30663a, jVar3);
            }
        });
    }

    public static /* synthetic */ void j(i iVar, sr.k kVar) {
        eu.c cVarC = iVar.f30675e.c();
        if (cVarC != null) {
            iVar.q(cVarC);
        }
        kVar.c(null);
    }

    private String l(@NonNull Exception exc, String str) {
        return exc.getMessage() != null ? exc.getMessage() : str;
    }

    private boolean n() {
        eu.c cVar = this.f30684n;
        return cVar != null && cVar.a() - this.f30681k.a() > 300000;
    }

    private sr.j<Void> p(@NonNull Executor executor) {
        final sr.k kVar = new sr.k();
        executor.execute(new Runnable() { // from class: fu.e
            @Override // java.lang.Runnable
            public final void run() {
                i.j(this.f30664a, kVar);
            }
        });
        return kVar.a();
    }

    private void r(@NonNull final eu.c cVar) {
        this.f30679i.execute(new Runnable() { // from class: fu.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f30667a.f30675e.d(cVar);
            }
        });
        q(cVar);
        this.f30676f.d(cVar);
    }

    @Override // hu.b
    @NonNull
    public sr.j<eu.d> a(final boolean z11) {
        return this.f30680j.j(this.f30678h, new sr.c() { // from class: fu.h
            @Override // sr.c
            public final Object a(sr.j jVar) {
                return i.i(this.f30669a, z11, jVar);
            }
        });
    }

    @Override // hu.b
    public void b(@NonNull hu.a aVar) {
        kq.q.l(aVar);
        this.f30673c.add(aVar);
        this.f30676f.e(this.f30673c.size() + this.f30674d.size());
        if (n()) {
            aVar.a(c.c(this.f30684n));
        }
    }

    @Override // eu.e
    public void e(@NonNull eu.b bVar) {
        o(bVar, this.f30671a.t());
    }

    sr.j<eu.c> k() {
        return this.f30683m.a().q(this.f30677g, new sr.i() { // from class: fu.f
            @Override // sr.i
            public final sr.j a(Object obj) {
                return i.h(this.f30666a, (eu.c) obj);
            }
        });
    }

    @NonNull
    yv.b<wv.i> m() {
        return this.f30672b;
    }

    public void o(@NonNull eu.b bVar, boolean z11) {
        kq.q.l(bVar);
        this.f30682l = bVar;
        this.f30683m = bVar.a(this.f30671a);
        this.f30676f.f(z11);
    }

    void q(@NonNull eu.c cVar) {
        this.f30684n = cVar;
    }
}
