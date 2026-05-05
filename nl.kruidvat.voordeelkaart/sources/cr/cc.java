package cr;

import android.content.Context;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class cc implements pb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private yv.b f21934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final yv.b f21935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final rb f21936c;

    public cc(Context context, rb rbVar) {
        this.f21936c = rbVar;
        com.google.android.datatransport.cct.a aVar = com.google.android.datatransport.cct.a.f14861g;
        pp.u.f(context);
        final np.j jVarG = pp.u.c().g(aVar);
        if (aVar.a().contains(np.c.b("json"))) {
            this.f21934a = new mu.t(new yv.b() { // from class: cr.zb
                @Override // yv.b
                public final Object get() {
                    return jVarG.a("FIREBASE_ML_SDK", byte[].class, np.c.b("json"), new np.h() { // from class: cr.bc
                        @Override // np.h
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f21935b = new mu.t(new yv.b() { // from class: cr.ac
            @Override // yv.b
            public final Object get() {
                return jVarG.a("FIREBASE_ML_SDK", byte[].class, np.c.b("proto"), new np.h() { // from class: cr.yb
                    @Override // np.h
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    static np.d b(rb rbVar, ob obVar) {
        return np.d.h(obVar.a(rbVar.a(), false));
    }

    @Override // cr.pb
    public final void a(ob obVar) {
        if (this.f21936c.a() != 0) {
            ((np.i) this.f21935b.get()).a(b(this.f21936c, obVar));
            return;
        }
        yv.b bVar = this.f21934a;
        if (bVar != null) {
            ((np.i) bVar.get()).a(b(this.f21936c, obVar));
        }
    }
}
