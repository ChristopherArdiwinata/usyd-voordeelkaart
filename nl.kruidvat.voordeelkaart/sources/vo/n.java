package vo;

import java.io.IOException;
import uo.u;

/* JADX INFO: compiled from: MergingSettableBeanProperty.java */
/* JADX INFO: loaded from: classes4.dex */
public class n extends u.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final yo.k f81452p;

    protected n(uo.u uVar, yo.k kVar) {
        super(uVar);
        this.f81452p = kVar;
    }

    public static n Q(uo.u uVar, yo.k kVar) {
        return new n(uVar, kVar);
    }

    @Override // uo.u.a, uo.u
    public void E(Object obj, Object obj2) throws IOException {
        if (obj2 != null) {
            this.f76459o.E(obj, obj2);
        }
    }

    @Override // uo.u.a, uo.u
    public Object F(Object obj, Object obj2) throws IOException {
        return obj2 != null ? this.f76459o.F(obj, obj2) : obj;
    }

    @Override // uo.u.a
    protected uo.u P(uo.u uVar) {
        return new n(uVar, this.f81452p);
    }

    @Override // uo.u
    public void l(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        Object objN = this.f81452p.n(obj);
        Object objK = objN == null ? this.f76459o.k(gVar, gVar2) : this.f76459o.n(gVar, gVar2, objN);
        if (objK != objN) {
            this.f76459o.E(obj, objK);
        }
    }

    @Override // uo.u
    public Object m(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        Object objN = this.f81452p.n(obj);
        Object objK = objN == null ? this.f76459o.k(gVar, gVar2) : this.f76459o.n(gVar, gVar2, objN);
        return (objK == objN || objK == null) ? obj : this.f76459o.F(obj, objK);
    }
}
