package br;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class vk implements dk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private yv.b f11257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final yv.b f11258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final fk f11259c;

    public vk(Context context, fk fkVar) {
        this.f11259c = fkVar;
        com.google.android.datatransport.cct.a aVar = com.google.android.datatransport.cct.a.f14861g;
        pp.u.f(context);
        final np.j jVarG = pp.u.c().g(aVar);
        if (aVar.a().contains(np.c.b("json"))) {
            this.f11257a = new mu.t(new yv.b() { // from class: br.sk
                @Override // yv.b
                public final Object get() {
                    return jVarG.a("FIREBASE_ML_SDK", byte[].class, np.c.b("json"), new np.h() { // from class: br.uk
                        @Override // np.h
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f11258b = new mu.t(new yv.b() { // from class: br.tk
            @Override // yv.b
            public final Object get() {
                return jVarG.a("FIREBASE_ML_SDK", byte[].class, np.c.b("proto"), new np.h() { // from class: br.rk
                    @Override // np.h
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    static np.d b(fk fkVar, ck ckVar) {
        int iA = fkVar.a();
        return ckVar.zza() != 0 ? np.d.f(ckVar.h(iA, false)) : np.d.h(ckVar.h(iA, false));
    }

    @Override // br.dk
    public final void a(ck ckVar) {
        if (this.f11259c.a() != 0) {
            ((np.i) this.f11258b.get()).a(b(this.f11259c, ckVar));
            return;
        }
        yv.b bVar = this.f11257a;
        if (bVar != null) {
            ((np.i) bVar.get()).a(b(this.f11259c, ckVar));
        }
    }
}
