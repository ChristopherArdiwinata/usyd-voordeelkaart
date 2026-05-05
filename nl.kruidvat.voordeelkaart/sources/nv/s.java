package nv;

import java.util.ArrayList;
import java.util.List;
import nv.i;

/* JADX INFO: compiled from: KeyFieldInFilter.java */
/* JADX INFO: loaded from: classes4.dex */
public class s extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<pv.k> f55362d;

    /* JADX WARN: Illegal instructions before constructor call */
    s(pv.q qVar, cx.x xVar) {
        i.a aVar = i.a.IN;
        super(qVar, aVar, xVar);
        ArrayList arrayList = new ArrayList();
        this.f55362d = arrayList;
        arrayList.addAll(h(aVar, xVar));
    }

    static List<pv.k> h(i.a aVar, cx.x xVar) {
        vv.b.c(aVar == i.a.IN || aVar == i.a.NOT_IN, "extractDocumentKeysFromArrayValue requires IN or NOT_IN operators", new Object[0]);
        vv.b.c(pv.w.O(xVar), "KeyFieldInFilter/KeyFieldNotInFilter expects an ArrayValue", new Object[0]);
        ArrayList arrayList = new ArrayList();
        for (cx.x xVar2 : xVar.n0().getValuesList()) {
            vv.b.c(pv.w.W(xVar2), "Comparing on key with " + aVar.toString() + ", but an array value was not a ReferenceValue", new Object[0]);
            arrayList.add(pv.k.h(xVar2.x0()));
        }
        return arrayList;
    }
}
