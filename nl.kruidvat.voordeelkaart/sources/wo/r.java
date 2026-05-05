package wo;

import uo.w;

/* JADX INFO: compiled from: JsonLocationInstantiator.java */
/* JADX INFO: loaded from: classes4.dex */
public class r extends w.a {
    public r() {
        super((Class<?>) com.fasterxml.jackson.core.f.class);
    }

    private static final int I(Object obj) {
        if (obj == null) {
            return 0;
        }
        return ((Number) obj).intValue();
    }

    private static final long J(Object obj) {
        if (obj == null) {
            return 0L;
        }
        return ((Number) obj).longValue();
    }

    private static uo.k K(String str, ro.k kVar, int i11) {
        return uo.k.Q(ro.w.a(str), kVar, null, null, null, null, i11, null, ro.v.f66171h);
    }

    @Override // uo.w
    public uo.u[] G(ro.f fVar) {
        ro.k kVarE = fVar.e(Integer.TYPE);
        ro.k kVarE2 = fVar.e(Long.TYPE);
        return new uo.u[]{K("sourceRef", fVar.e(Object.class), 0), K("byteOffset", kVarE2, 1), K("charOffset", kVarE2, 2), K("lineNr", kVarE, 3), K("columnNr", kVarE, 4)};
    }

    @Override // uo.w
    public boolean g() {
        return true;
    }

    @Override // uo.w
    public Object t(ro.g gVar, Object[] objArr) {
        return new com.fasterxml.jackson.core.f(ko.e.o(objArr[0]), J(objArr[1]), J(objArr[2]), I(objArr[3]), I(objArr[4]));
    }
}
