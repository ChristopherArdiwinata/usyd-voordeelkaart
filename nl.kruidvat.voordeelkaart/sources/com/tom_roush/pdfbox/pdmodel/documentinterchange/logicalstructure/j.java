package com.tom_roush.pdfbox.pdmodel.documentinterchange.logicalstructure;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: PDUserAttributeObject.java */
/* JADX INFO: loaded from: classes5.dex */
public class j extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f21649c = "UserProperties";

    public j() {
        k(f21649c);
    }

    public void m(k kVar) {
        ((g20.a) d0().U1(g20.i.f30998k8)).D0(kVar);
        i();
    }

    public List<k> n() {
        g20.a aVar = (g20.a) d0().U1(g20.i.f30998k8);
        ArrayList arrayList = new ArrayList(aVar.size());
        for (int i11 = 0; i11 < aVar.size(); i11++) {
            arrayList.add(new k((g20.d) aVar.R1(i11), this));
        }
        return arrayList;
    }

    public void o(k kVar) {
        if (kVar == null) {
            return;
        }
        ((g20.a) d0().U1(g20.i.f30998k8)).U1(kVar.d0());
        i();
    }

    public void p(List<k> list) {
        g20.a aVar = new g20.a();
        Iterator<k> it = list.iterator();
        while (it.hasNext()) {
            aVar.D0(it.next());
        }
        d0().x2(g20.i.f30998k8, aVar);
    }

    @Override // com.tom_roush.pdfbox.pdmodel.documentinterchange.logicalstructure.a
    public String toString() {
        return super.toString() + ", userProperties=" + n();
    }

    public j(g20.d dVar) {
        super(dVar);
    }

    public void q(k kVar) {
    }
}
