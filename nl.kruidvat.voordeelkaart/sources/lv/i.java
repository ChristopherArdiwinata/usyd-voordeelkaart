package lv;

import androidx.annotation.NonNull;
import com.google.firebase.FirebaseApiNotAvailableException;
import sr.m;
import vv.q;
import vv.r;
import yv.a;

/* JADX INFO: compiled from: FirebaseAuthCredentialsProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends a<j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final lu.a f48854a = new lu.a() { // from class: lv.f
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private lu.b f48855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q<j> f48856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f48857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f48858e;

    public i(yv.a<lu.b> aVar) {
        aVar.a(new a.InterfaceC1333a() { // from class: lv.g
            @Override // yv.a.InterfaceC1333a
            public final void a(yv.b bVar) {
                i.e(this.f48851a, bVar);
            }
        });
    }

    public static /* synthetic */ sr.j d(i iVar, int i11, sr.j jVar) {
        synchronized (iVar) {
            try {
                if (i11 != iVar.f48857d) {
                    r.a("FirebaseAuthCredentialsProvider", "getToken aborted due to token change", new Object[0]);
                    return iVar.a();
                }
                if (jVar.p()) {
                    return m.f(((ku.a) jVar.l()).a());
                }
                return m.e(jVar.k());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static /* synthetic */ void e(i iVar, yv.b bVar) {
        synchronized (iVar) {
            iVar.f48855b = (lu.b) bVar.get();
            iVar.g();
            iVar.f48855b.b(iVar.f48854a);
        }
    }

    private synchronized j f() {
        String strA;
        try {
            lu.b bVar = this.f48855b;
            strA = bVar == null ? null : bVar.a();
        } catch (Throwable th2) {
            throw th2;
        }
        return strA != null ? new j(strA) : j.f48859b;
    }

    private synchronized void g() {
        this.f48857d++;
        q<j> qVar = this.f48856c;
        if (qVar != null) {
            qVar.a(f());
        }
    }

    @Override // lv.a
    public synchronized sr.j<String> a() {
        lu.b bVar = this.f48855b;
        if (bVar == null) {
            return m.e(new FirebaseApiNotAvailableException("auth is not available"));
        }
        sr.j<ku.a> jVarC = bVar.c(this.f48858e);
        this.f48858e = false;
        final int i11 = this.f48857d;
        return jVarC.j(vv.m.f82018b, new sr.c() { // from class: lv.h
            @Override // sr.c
            public final Object a(sr.j jVar) {
                return i.d(this.f48852a, i11, jVar);
            }
        });
    }

    @Override // lv.a
    public synchronized void b() {
        this.f48858e = true;
    }

    @Override // lv.a
    public synchronized void c(@NonNull q<j> qVar) {
        this.f48856c = qVar;
        qVar.a(f());
    }
}
