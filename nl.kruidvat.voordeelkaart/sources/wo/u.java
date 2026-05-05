package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: compiled from: MapEntryDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class u extends j<Map.Entry<Object, Object>> implements uo.i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final ro.p f84512i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final ro.l<Object> f84513j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final bp.e f84514k;

    public u(ro.k kVar, ro.p pVar, ro.l<Object> lVar, bp.e eVar) {
        super(kVar);
        if (kVar.g() == 2) {
            this.f84512i = pVar;
            this.f84513j = lVar;
            this.f84514k = eVar;
        } else {
            throw new IllegalArgumentException("Missing generic type information for " + kVar);
        }
    }

    @Override // wo.j
    public ro.l<Object> T0() {
        return this.f84513j;
    }

    @Override // ro.l
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public Map.Entry<Object, Object> e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        Object objD;
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        if (iVarZ == com.fasterxml.jackson.core.i.START_OBJECT) {
            iVarZ = gVar.p2();
        } else if (iVarZ != com.fasterxml.jackson.core.i.FIELD_NAME && iVarZ != com.fasterxml.jackson.core.i.END_OBJECT) {
            return iVarZ == com.fasterxml.jackson.core.i.START_ARRAY ? L(gVar, gVar2) : (Map.Entry) gVar2.i0(N0(gVar2), gVar);
        }
        if (iVarZ != com.fasterxml.jackson.core.i.FIELD_NAME) {
            return iVarZ == com.fasterxml.jackson.core.i.END_OBJECT ? (Map.Entry) gVar2.I0(this, "Cannot deserialize a Map.Entry out of empty JSON Object", new Object[0]) : (Map.Entry) gVar2.g0(o(), gVar);
        }
        ro.p pVar = this.f84512i;
        ro.l<Object> lVar = this.f84513j;
        bp.e eVar = this.f84514k;
        String strU = gVar.u();
        Object objA = pVar.a(strU, gVar2);
        try {
            objD = gVar.p2() == com.fasterxml.jackson.core.i.VALUE_NULL ? lVar.d(gVar2) : eVar == null ? lVar.e(gVar, gVar2) : lVar.g(gVar, gVar2, eVar);
        } catch (Exception e11) {
            U0(gVar2, e11, Map.Entry.class, strU);
            objD = null;
        }
        com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
        if (iVarP2 == com.fasterxml.jackson.core.i.END_OBJECT) {
            return new AbstractMap.SimpleEntry(objA, objD);
        }
        if (iVarP2 == com.fasterxml.jackson.core.i.FIELD_NAME) {
            gVar2.I0(this, "Problem binding JSON into Map.Entry: more than one entry in JSON (second field: '%s')", gVar.u());
        } else {
            gVar2.I0(this, "Problem binding JSON into Map.Entry: unexpected content after JSON Object entry: " + iVarP2, new Object[0]);
        }
        return null;
    }

    @Override // ro.l
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public Map.Entry<Object, Object> f(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Map.Entry<Object, Object> entry) throws IOException {
        throw new IllegalStateException("Cannot update Map.Entry values");
    }

    protected u X0(ro.p pVar, bp.e eVar, ro.l<?> lVar) {
        return (this.f84512i == pVar && this.f84513j == lVar && this.f84514k == eVar) ? this : new u(this, pVar, lVar, eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [ro.p] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r4v0, types: [wo.c0, wo.j, wo.u] */
    @Override // uo.i
    public ro.l<?> a(ro.g gVar, ro.d dVar) throws JsonMappingException {
        ?? A;
        Object obj = this.f84512i;
        if (obj == null) {
            A = gVar.K(this.f84427e.f(0), dVar);
        } else {
            boolean z11 = obj instanceof uo.j;
            A = obj;
            if (z11) {
                A = ((uo.j) obj).a(gVar, dVar);
            }
        }
        ro.l<?> lVarG0 = G0(gVar, dVar, this.f84513j);
        ro.k kVarF = this.f84427e.f(1);
        ro.l<?> lVarI = lVarG0 == null ? gVar.I(kVarF, dVar) : gVar.f0(lVarG0, dVar, kVarF);
        bp.e eVarG = this.f84514k;
        if (eVarG != null) {
            eVarG = eVarG.g(dVar);
        }
        return X0(A, eVarG, lVarI);
    }

    @Override // wo.c0, ro.l
    public Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        return eVar.e(gVar, gVar2);
    }

    @Override // ro.l
    public hp.g q() {
        return hp.g.Map;
    }

    protected u(u uVar, ro.p pVar, ro.l<Object> lVar, bp.e eVar) {
        super(uVar);
        this.f84512i = pVar;
        this.f84513j = lVar;
        this.f84514k = eVar;
    }
}
