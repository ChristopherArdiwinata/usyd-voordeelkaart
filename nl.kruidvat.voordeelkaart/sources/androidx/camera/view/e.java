package androidx.camera.view;

import androidx.camera.view.m;
import androidx.concurrent.futures.c;
import androidx.view.k0;
import b1.y0;
import i1.e0;
import i1.v1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: PreviewStreamStateObserver.java */
/* JADX INFO: loaded from: classes.dex */
final class e implements v1.a<e0.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i1.d0 f4191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k0<m.f> f4192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m.f f4193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f4194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    com.google.common.util.concurrent.f<Void> f4195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f4196f = false;

    /* JADX INFO: compiled from: PreviewStreamStateObserver.java */
    class a implements l1.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f4197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b1.p f4198b;

        a(List list, b1.p pVar) {
            this.f4197a = list;
            this.f4198b = pVar;
        }

        @Override // l1.c
        public void b(Throwable th2) {
            e.this.f4195e = null;
            if (this.f4197a.isEmpty()) {
                return;
            }
            Iterator it = this.f4197a.iterator();
            while (it.hasNext()) {
                ((i1.d0) this.f4198b).e((i1.l) it.next());
            }
            this.f4197a.clear();
        }

        @Override // l1.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Void r22) {
            e.this.f4195e = null;
        }
    }

    /* JADX INFO: compiled from: PreviewStreamStateObserver.java */
    class b extends i1.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c.a f4200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b1.p f4201b;

        b(c.a aVar, b1.p pVar) {
            this.f4200a = aVar;
            this.f4201b = pVar;
        }

        @Override // i1.l
        public void b(int i11, i1.v vVar) {
            this.f4200a.c(null);
            ((i1.d0) this.f4201b).e(this);
        }
    }

    e(i1.d0 d0Var, k0<m.f> k0Var, n nVar) {
        this.f4191a = d0Var;
        this.f4192b = k0Var;
        this.f4194d = nVar;
        synchronized (this) {
            this.f4193c = k0Var.e();
        }
    }

    public static /* synthetic */ Object b(e eVar, b1.p pVar, List list, c.a aVar) {
        eVar.getClass();
        b bVar = eVar.new b(aVar, pVar);
        list.add(bVar);
        ((i1.d0) pVar).m(k1.a.a(), bVar);
        return "waitForCaptureResult";
    }

    public static /* synthetic */ Void d(e eVar, Void r12) {
        eVar.getClass();
        eVar.i(m.f.STREAMING);
        return null;
    }

    private void e() {
        com.google.common.util.concurrent.f<Void> fVar = this.f4195e;
        if (fVar != null) {
            fVar.cancel(false);
            this.f4195e = null;
        }
    }

    private void h(b1.p pVar) {
        i(m.f.IDLE);
        ArrayList arrayList = new ArrayList();
        l1.d dVarD = l1.d.a(j(pVar, arrayList)).e(new l1.a() { // from class: androidx.camera.view.b
            @Override // l1.a
            public final com.google.common.util.concurrent.f apply(Object obj) {
                return this.f4169a.f4194d.j();
            }
        }, k1.a.a()).d(new p0.a() { // from class: androidx.camera.view.c
            @Override // p0.a
            public final Object apply(Object obj) {
                return e.d(this.f4174a, (Void) obj);
            }
        }, k1.a.a());
        this.f4195e = dVarD;
        l1.n.j(dVarD, new a(arrayList, pVar), k1.a.a());
    }

    private com.google.common.util.concurrent.f<Void> j(final b1.p pVar, final List<i1.l> list) {
        return androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: androidx.camera.view.d
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return e.b(this.f4176a, pVar, list, aVar);
            }
        });
    }

    void f() {
        e();
    }

    @Override // i1.v1.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void a(e0.a aVar) {
        if (aVar == e0.a.CLOSING || aVar == e0.a.CLOSED || aVar == e0.a.RELEASING || aVar == e0.a.RELEASED) {
            i(m.f.IDLE);
            if (this.f4196f) {
                this.f4196f = false;
                e();
                return;
            }
            return;
        }
        if ((aVar == e0.a.OPENING || aVar == e0.a.OPEN || aVar == e0.a.PENDING_OPEN) && !this.f4196f) {
            h(this.f4191a);
            this.f4196f = true;
        }
    }

    void i(m.f fVar) {
        synchronized (this) {
            try {
                if (this.f4193c.equals(fVar)) {
                    return;
                }
                this.f4193c = fVar;
                y0.a("StreamStateObserver", "Update Preview stream state to " + fVar);
                this.f4192b.l(fVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // i1.v1.a
    public void onError(Throwable th2) {
        f();
        i(m.f.IDLE);
    }
}
