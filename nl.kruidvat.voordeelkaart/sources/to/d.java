package to;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: compiled from: CoercionConfigs.java */
/* JADX INFO: loaded from: classes4.dex */
public class d implements Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f73986e = hp.g.values().length;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected b f73987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final s f73988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected s[] f73989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Map<Class<?>, s> f73990d;

    /* JADX INFO: compiled from: CoercionConfigs.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f73991a;

        static {
            int[] iArr = new int[e.values().length];
            f73991a = iArr;
            try {
                iArr[e.EmptyArray.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f73991a[e.Float.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f73991a[e.Integer.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public d() {
        this(b.TryConvert, new s(), null, null);
    }

    protected boolean a(hp.g gVar) {
        return gVar == hp.g.Float || gVar == hp.g.Integer || gVar == hp.g.Boolean || gVar == hp.g.DateTime;
    }

    public b b(ro.f fVar, hp.g gVar, Class<?> cls, e eVar) {
        s sVar;
        b bVarA;
        s sVar2;
        b bVarA2;
        Map<Class<?>, s> map = this.f73990d;
        if (map != null && cls != null && (sVar2 = map.get(cls)) != null && (bVarA2 = sVar2.a(eVar)) != null) {
            return bVarA2;
        }
        s[] sVarArr = this.f73989c;
        if (sVarArr != null && gVar != null && (sVar = sVarArr[gVar.ordinal()]) != null && (bVarA = sVar.a(eVar)) != null) {
            return bVarA;
        }
        b bVarA3 = this.f73988b.a(eVar);
        if (bVarA3 != null) {
            return bVarA3;
        }
        int i11 = a.f73991a[eVar.ordinal()];
        if (i11 == 1) {
            return fVar.l0(ro.h.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT) ? b.AsNull : b.Fail;
        }
        if (i11 != 2) {
            if (i11 == 3 && gVar == hp.g.Enum && fVar.l0(ro.h.FAIL_ON_NUMBERS_FOR_ENUMS)) {
                return b.Fail;
            }
        } else if (gVar == hp.g.Integer) {
            return fVar.l0(ro.h.ACCEPT_FLOAT_AS_INT) ? b.TryConvert : b.Fail;
        }
        boolean zA = a(gVar);
        return (!zA || fVar.E(ro.q.ALLOW_COERCION_OF_SCALARS) || (gVar == hp.g.Float && eVar == e.Integer)) ? eVar == e.EmptyString ? (zA || fVar.l0(ro.h.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT)) ? b.AsNull : gVar == hp.g.OtherScalar ? b.TryConvert : b.Fail : this.f73987a : b.Fail;
    }

    public b c(ro.f fVar, hp.g gVar, Class<?> cls, b bVar) {
        Boolean boolB;
        b bVarA;
        s sVar;
        s sVar2;
        Map<Class<?>, s> map = this.f73990d;
        if (map == null || cls == null || (sVar2 = map.get(cls)) == null) {
            boolB = null;
            bVarA = null;
        } else {
            boolB = sVar2.b();
            bVarA = sVar2.a(e.EmptyString);
        }
        s[] sVarArr = this.f73989c;
        if (sVarArr != null && gVar != null && (sVar = sVarArr[gVar.ordinal()]) != null) {
            if (boolB == null) {
                boolB = sVar.b();
            }
            if (bVarA == null) {
                bVarA = sVar.a(e.EmptyString);
            }
        }
        if (boolB == null) {
            boolB = this.f73988b.b();
        }
        if (bVarA == null) {
            bVarA = this.f73988b.a(e.EmptyString);
        }
        if (!Boolean.FALSE.equals(boolB)) {
            if (bVarA != null) {
                return bVarA;
            }
            if (a(gVar)) {
                return b.AsNull;
            }
            if (fVar.l0(ro.h.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT)) {
                return b.AsNull;
            }
        }
        return bVar;
    }

    protected d(b bVar, s sVar, s[] sVarArr, Map<Class<?>, s> map) {
        this.f73988b = sVar;
        this.f73987a = bVar;
        this.f73989c = sVarArr;
        this.f73990d = map;
    }
}
