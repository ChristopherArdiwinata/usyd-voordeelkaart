package com.google.firebase.installations;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.firebase.installations.FirebaseInstallationsException;
import cw.d;
import cw.f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kq.q;
import mu.t;
import sr.j;
import sr.k;
import sr.m;
import wv.i;

/* JADX INFO: compiled from: FirebaseInstallations.java */
/* JADX INFO: loaded from: classes4.dex */
public class c implements zv.e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Object f19615m = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final ThreadFactory f19616n = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.f f19617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cw.c f19618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final bw.c f19619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h f19620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t<bw.b> f19621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final zv.g f19622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f19623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ExecutorService f19624h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Executor f19625i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f19626j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Set<aw.a> f19627k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<g> f19628l;

    /* JADX INFO: compiled from: FirebaseInstallations.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f19629a = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f19629a.getAndIncrement())));
        }
    }

    /* JADX INFO: compiled from: FirebaseInstallations.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f19631b;

        static {
            int[] iArr = new int[f.b.values().length];
            f19631b = iArr;
            try {
                iArr[f.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19631b[f.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19631b[f.b.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[d.b.values().length];
            f19630a = iArr2;
            try {
                iArr2[d.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19630a[d.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    c(final com.google.firebase.f fVar, @NonNull yv.b<i> bVar, @NonNull ExecutorService executorService, @NonNull Executor executor) {
        this(executorService, executor, fVar, new cw.c(fVar.k(), bVar), new bw.c(fVar), h.c(), new t(new yv.b() { // from class: zv.a
            @Override // yv.b
            public final Object get() {
                return com.google.firebase.installations.c.e(fVar);
            }
        }), new zv.g());
    }

    private synchronized void A(String str) {
        this.f19626j = str;
    }

    private synchronized void B(bw.d dVar, bw.d dVar2) {
        if (this.f19627k.size() != 0 && !TextUtils.equals(dVar.d(), dVar2.d())) {
            Iterator<aw.a> it = this.f19627k.iterator();
            while (it.hasNext()) {
                it.next().a(dVar2.d());
            }
        }
    }

    public static /* synthetic */ bw.b e(com.google.firebase.f fVar) {
        return new bw.b(fVar);
    }

    private j<f> f() {
        k kVar = new k();
        h(new d(this.f19620d, kVar));
        return kVar.a();
    }

    private j<String> g() {
        k kVar = new k();
        h(new e(kVar));
        return kVar.a();
    }

    private void h(g gVar) {
        synchronized (this.f19623g) {
            this.f19628l.add(gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(boolean z11) {
        bw.d dVarX;
        bw.d dVarR = r();
        try {
            if (dVarR.i() || dVarR.l()) {
                dVarX = x(dVarR);
            } else {
                if (!z11 && !this.f19620d.f(dVarR)) {
                    return;
                }
                dVarX = k(dVarR);
            }
            u(dVarX);
            B(dVarR, dVarX);
            if (dVarX.k()) {
                A(dVarX.d());
            }
            if (dVarX.i()) {
                y(new FirebaseInstallationsException(FirebaseInstallationsException.a.BAD_CONFIG));
            } else if (dVarX.j()) {
                y(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                z(dVarX);
            }
        } catch (FirebaseInstallationsException e11) {
            y(e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(final boolean z11) {
        bw.d dVarS = s();
        if (z11) {
            dVarS = dVarS.p();
        }
        z(dVarS);
        this.f19625i.execute(new Runnable() { // from class: zv.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f93618a.i(z11);
            }
        });
    }

    private bw.d k(@NonNull bw.d dVar) throws FirebaseInstallationsException {
        cw.f fVarE = this.f19618b.e(l(), dVar.d(), t(), dVar.f());
        int i11 = b.f19631b[fVarE.b().ordinal()];
        if (i11 == 1) {
            return dVar.o(fVarE.c(), fVarE.d(), this.f19620d.b());
        }
        if (i11 == 2) {
            return dVar.q("BAD CONFIG");
        }
        if (i11 != 3) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.a.UNAVAILABLE);
        }
        A(null);
        return dVar.r();
    }

    private synchronized String n() {
        return this.f19626j;
    }

    private bw.b o() {
        return this.f19621e.get();
    }

    @NonNull
    public static c p() {
        return q(com.google.firebase.f.l());
    }

    @NonNull
    public static c q(@NonNull com.google.firebase.f fVar) {
        q.b(fVar != null, "Null is not a valid value of FirebaseApp.");
        return (c) fVar.j(zv.e.class);
    }

    /* JADX WARN: Finally extract failed */
    private bw.d r() {
        bw.d dVarD;
        synchronized (f19615m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f19617a.k(), "generatefid.lock");
                try {
                    dVarD = this.f19619c.d();
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th2) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return dVarD;
    }

    /* JADX WARN: Finally extract failed */
    private bw.d s() {
        bw.d dVarD;
        synchronized (f19615m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f19617a.k(), "generatefid.lock");
                try {
                    dVarD = this.f19619c.d();
                    if (dVarD.j()) {
                        dVarD = this.f19619c.b(dVarD.t(w(dVarD)));
                    }
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th2) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return dVarD;
    }

    /* JADX WARN: Finally extract failed */
    private void u(bw.d dVar) {
        synchronized (f19615m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f19617a.k(), "generatefid.lock");
                try {
                    this.f19619c.b(dVar);
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th2) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    private void v() {
        q.g(m(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        q.g(t(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        q.g(l(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        q.b(h.h(m()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        q.b(h.g(l()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    private String w(bw.d dVar) {
        if ((!this.f19617a.m().equals("CHIME_ANDROID_SDK") && !this.f19617a.u()) || !dVar.m()) {
            return this.f19622f.a();
        }
        String strF = o().f();
        return TextUtils.isEmpty(strF) ? this.f19622f.a() : strF;
    }

    private bw.d x(bw.d dVar) throws FirebaseInstallationsException {
        cw.d dVarD = this.f19618b.d(l(), dVar.d(), t(), m(), (dVar.d() == null || dVar.d().length() != 11) ? null : o().i());
        int i11 = b.f19630a[dVarD.e().ordinal()];
        if (i11 == 1) {
            return dVar.s(dVarD.c(), dVarD.d(), this.f19620d.b(), dVarD.b().c(), dVarD.b().d());
        }
        if (i11 == 2) {
            return dVar.q("BAD CONFIG");
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.a.UNAVAILABLE);
    }

    private void y(Exception exc) {
        synchronized (this.f19623g) {
            try {
                Iterator<g> it = this.f19628l.iterator();
                while (it.hasNext()) {
                    if (it.next().a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void z(bw.d dVar) {
        synchronized (this.f19623g) {
            try {
                Iterator<g> it = this.f19628l.iterator();
                while (it.hasNext()) {
                    if (it.next().b(dVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // zv.e
    @NonNull
    public j<f> a(final boolean z11) {
        v();
        j<f> jVarF = f();
        this.f19624h.execute(new Runnable() { // from class: zv.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f93616a.j(z11);
            }
        });
        return jVarF;
    }

    @Override // zv.e
    @NonNull
    public j<String> getId() {
        v();
        String strN = n();
        if (strN != null) {
            return m.f(strN);
        }
        j<String> jVarG = g();
        this.f19624h.execute(new Runnable() { // from class: zv.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f93615a.j(false);
            }
        });
        return jVarG;
    }

    String l() {
        return this.f19617a.n().b();
    }

    String m() {
        return this.f19617a.n().c();
    }

    String t() {
        return this.f19617a.n().e();
    }

    c(ExecutorService executorService, Executor executor, com.google.firebase.f fVar, cw.c cVar, bw.c cVar2, h hVar, t<bw.b> tVar, zv.g gVar) {
        this.f19623g = new Object();
        this.f19627k = new HashSet();
        this.f19628l = new ArrayList();
        this.f19617a = fVar;
        this.f19618b = cVar;
        this.f19619c = cVar2;
        this.f19620d = hVar;
        this.f19621e = tVar;
        this.f19622f = gVar;
        this.f19624h = executorService;
        this.f19625i = executor;
    }
}
