package ar;

import android.content.Context;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class r0 implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private yv.b f9059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final yv.b f9060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i0 f9061c;

    public r0(Context context, i0 i0Var) {
        this.f9061c = i0Var;
        com.google.android.datatransport.cct.a aVar = com.google.android.datatransport.cct.a.f14861g;
        pp.u.f(context);
        final np.j jVarG = pp.u.c().g(aVar);
        if (aVar.a().contains(np.c.b("json"))) {
            this.f9059a = new mu.t(new yv.b() { // from class: ar.o0
                @Override // yv.b
                public final Object get() {
                    return jVarG.a("FIREBASE_ML_SDK", byte[].class, np.c.b("json"), new np.h() { // from class: ar.q0
                        @Override // np.h
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f9060b = new mu.t(new yv.b() { // from class: ar.p0
            @Override // yv.b
            public final Object get() {
                return jVarG.a("FIREBASE_ML_SDK", byte[].class, np.c.b("proto"), new np.h() { // from class: ar.n0
                    @Override // np.h
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }
}
