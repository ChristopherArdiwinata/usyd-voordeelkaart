package vo;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: UnwrappedPropertyHandler.java */
/* JADX INFO: loaded from: classes4.dex */
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final List<uo.u> f81413a;

    public d0() {
        this.f81413a = new ArrayList();
    }

    public void a(uo.u uVar) {
        this.f81413a.add(uVar);
    }

    public Object b(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj, ip.b0 b0Var) throws IOException {
        int size = this.f81413a.size();
        for (int i11 = 0; i11 < size; i11++) {
            uo.u uVar = this.f81413a.get(i11);
            com.fasterxml.jackson.core.g gVarP2 = b0Var.P2(gVar.x2());
            gVarP2.p2();
            uVar.l(gVarP2, gVar2, obj);
        }
        return obj;
    }

    public d0 c(ip.s sVar) {
        ro.l<Object> lVarS;
        ArrayList arrayList = new ArrayList(this.f81413a.size());
        for (uo.u uVar : this.f81413a) {
            uo.u uVarM = uVar.M(sVar.c(uVar.getName()));
            ro.l<Object> lVarV = uVarM.v();
            if (lVarV != null && (lVarS = lVarV.s(sVar)) != lVarV) {
                uVarM = uVarM.N(lVarS);
            }
            arrayList.add(uVarM);
        }
        return new d0(arrayList);
    }

    protected d0(List<uo.u> list) {
        this.f81413a = list;
    }
}
