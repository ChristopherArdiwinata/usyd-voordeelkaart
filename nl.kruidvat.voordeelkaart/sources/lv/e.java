package lv;

import androidx.annotation.NonNull;
import com.google.firebase.FirebaseApiNotAvailableException;
import sr.m;
import vv.q;
import vv.r;
import yv.a;

/* JADX INFO: compiled from: FirebaseAppCheckTokenProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends a<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private q<String> f48846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private hu.b f48847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f48848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final hu.a f48849d = new hu.a() { // from class: lv.b
        @Override // hu.a
        public final void a(eu.d dVar) {
            this.f48844a.g(dVar);
        }
    };

    public e(yv.a<hu.b> aVar) {
        aVar.a(new a.InterfaceC1333a() { // from class: lv.c
            @Override // yv.a.InterfaceC1333a
            public final void a(yv.b bVar) {
                e.d(this.f48845a, bVar);
            }
        });
    }

    public static /* synthetic */ void d(e eVar, yv.b bVar) {
        synchronized (eVar) {
            try {
                hu.b bVar2 = (hu.b) bVar.get();
                eVar.f48847b = bVar2;
                if (bVar2 != null) {
                    bVar2.b(eVar.f48849d);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static /* synthetic */ sr.j f(sr.j jVar) {
        return jVar.p() ? m.f(((eu.d) jVar.l()).b()) : m.e(jVar.k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void g(@NonNull eu.d dVar) {
        try {
            if (dVar.a() != null) {
                r.d("FirebaseAppCheckTokenProvider", "Error getting App Check token; using placeholder token instead. Error: " + dVar.a(), new Object[0]);
            }
            q<String> qVar = this.f48846a;
            if (qVar != null) {
                qVar.a(dVar.b());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // lv.a
    public synchronized sr.j<String> a() {
        hu.b bVar = this.f48847b;
        if (bVar == null) {
            return m.e(new FirebaseApiNotAvailableException("AppCheck is not available"));
        }
        sr.j<eu.d> jVarA = bVar.a(this.f48848c);
        this.f48848c = false;
        return jVarA.j(vv.m.f82018b, new sr.c() { // from class: lv.d
            @Override // sr.c
            public final Object a(sr.j jVar) {
                return e.f(jVar);
            }
        });
    }

    @Override // lv.a
    public synchronized void b() {
        this.f48848c = true;
    }

    @Override // lv.a
    public synchronized void c(@NonNull q<String> qVar) {
        this.f48846a = qVar;
    }
}
