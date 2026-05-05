package ip;

import java.io.Serializable;

/* JADX INFO: compiled from: RootNameLookup.java */
/* JADX INFO: loaded from: classes4.dex */
public class y implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient p<hp.b, ro.w> f39971a = new p<>(20, 200);

    public ro.w a(Class<?> cls, to.q<?> qVar) {
        hp.b bVar = new hp.b(cls);
        ro.w wVar = this.f39971a.get(bVar);
        if (wVar != null) {
            return wVar;
        }
        ro.w wVarU = qVar.g().U(qVar.B(cls).s());
        if (wVarU == null || !wVarU.e()) {
            wVarU = ro.w.a(cls.getSimpleName());
        }
        this.f39971a.b(bVar, wVarU);
        return wVarU;
    }

    public ro.w b(ro.k kVar, to.q<?> qVar) {
        return a(kVar.q(), qVar);
    }
}
