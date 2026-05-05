package cp;

import ip.b0;
import java.io.IOException;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: AsDeductionTypeDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class c extends h {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final BitSet f21784n = new BitSet(0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map<String, Integer> f21785l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map<BitSet, String> f21786m;

    public c(ro.k kVar, bp.f fVar, ro.k kVar2, ro.f fVar2, Collection<bp.b> collection) {
        super(kVar, fVar, null, false, kVar2, null, true);
        this.f21785l = new HashMap();
        this.f21786m = z(fVar2, collection);
    }

    private static void A(List<BitSet> list, int i11) {
        Iterator<BitSet> it = list.iterator();
        while (it.hasNext()) {
            if (!it.next().get(i11)) {
                it.remove();
            }
        }
    }

    @Override // cp.h, cp.a, bp.e
    public Object e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        String str;
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        if (iVarZ == com.fasterxml.jackson.core.i.START_OBJECT) {
            iVarZ = gVar.p2();
        } else if (iVarZ != com.fasterxml.jackson.core.i.FIELD_NAME) {
            return y(gVar, gVar2, null, "Unexpected input");
        }
        if (iVarZ == com.fasterxml.jackson.core.i.END_OBJECT && (str = this.f21786m.get(f21784n)) != null) {
            return x(gVar, gVar2, null, str);
        }
        LinkedList linkedList = new LinkedList(this.f21786m.keySet());
        b0 b0VarY = gVar2.y(gVar);
        boolean zU0 = gVar2.u0(ro.q.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
        while (iVarZ == com.fasterxml.jackson.core.i.FIELD_NAME) {
            String strU = gVar.u();
            if (zU0) {
                strU = strU.toLowerCase();
            }
            b0VarY.R2(gVar);
            Integer num = this.f21785l.get(strU);
            if (num != null) {
                A(linkedList, num.intValue());
                if (linkedList.size() == 1) {
                    return x(gVar, gVar2, b0VarY, this.f21786m.get(linkedList.get(0)));
                }
            }
            iVarZ = gVar.p2();
        }
        return y(gVar, gVar2, b0VarY, String.format("Cannot deduce unique subtype of %s (%d candidates match)", ip.h.G(this.f21810b), Integer.valueOf(linkedList.size())));
    }

    @Override // cp.h, cp.a, bp.e
    public bp.e g(ro.d dVar) {
        return dVar == this.f21811c ? this : new c(this, dVar);
    }

    protected Map<BitSet, String> z(ro.f fVar, Collection<bp.b> collection) {
        boolean zE = fVar.E(ro.q.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
        HashMap map = new HashMap();
        int i11 = 0;
        for (bp.b bVar : collection) {
            List<yo.u> listN = fVar.i0(fVar.A().I(bVar.b())).n();
            BitSet bitSet = new BitSet(listN.size() + i11);
            Iterator<yo.u> it = listN.iterator();
            while (it.hasNext()) {
                String name = it.next().getName();
                if (zE) {
                    name = name.toLowerCase();
                }
                Integer numValueOf = this.f21785l.get(name);
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(i11);
                    this.f21785l.put(name, Integer.valueOf(i11));
                    i11++;
                }
                bitSet.set(numValueOf.intValue());
            }
            String str = (String) map.put(bitSet, bVar.b().getName());
            if (str != null) {
                throw new IllegalStateException(String.format("Subtypes %s and %s have the same signature and cannot be uniquely deduced.", str, bVar.b().getName()));
            }
        }
        return map;
    }

    public c(c cVar, ro.d dVar) {
        super(cVar, dVar);
        this.f21785l = cVar.f21785l;
        this.f21786m = cVar.f21786m;
    }
}
