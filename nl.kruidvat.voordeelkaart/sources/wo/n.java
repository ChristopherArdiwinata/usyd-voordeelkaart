package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import io.k;
import java.io.IOException;
import java.util.EnumSet;
import java.util.Objects;

/* JADX INFO: compiled from: EnumSetDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class n extends c0<EnumSet<?>> implements uo.i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ro.k f84458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected ro.l<Enum<?>> f84459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final uo.r f84460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final boolean f84461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final Boolean f84462i;

    /* JADX WARN: Multi-variable type inference failed */
    public n(ro.k kVar, ro.l<?> lVar) {
        super((Class<?>) EnumSet.class);
        this.f84458e = kVar;
        if (kVar.G()) {
            this.f84459f = lVar;
            this.f84462i = null;
            this.f84460g = null;
            this.f84461h = false;
            return;
        }
        throw new IllegalArgumentException("Type " + kVar + " not Java Enum type");
    }

    private EnumSet U0() {
        return EnumSet.noneOf(this.f84458e.q());
    }

    protected final EnumSet<?> T0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, EnumSet enumSet) throws IOException {
        Enum<?> enumE;
        while (true) {
            try {
                com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
                if (iVarP2 == com.fasterxml.jackson.core.i.END_ARRAY) {
                    return enumSet;
                }
                if (iVarP2 != com.fasterxml.jackson.core.i.VALUE_NULL) {
                    enumE = this.f84459f.e(gVar, gVar2);
                } else if (!this.f84461h) {
                    enumE = (Enum) this.f84460g.d(gVar2);
                }
                if (enumE != null) {
                    enumSet.add(enumE);
                }
            } catch (Exception e11) {
                throw JsonMappingException.s(e11, enumSet, enumSet.size());
            }
        }
    }

    @Override // ro.l
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public EnumSet<?> e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        EnumSet enumSetU0 = U0();
        return !gVar.k2() ? X0(gVar, gVar2, enumSetU0) : T0(gVar, gVar2, enumSetU0);
    }

    @Override // ro.l
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public EnumSet<?> f(com.fasterxml.jackson.core.g gVar, ro.g gVar2, EnumSet<?> enumSet) throws IOException {
        return !gVar.k2() ? X0(gVar, gVar2, enumSet) : T0(gVar, gVar2, enumSet);
    }

    protected EnumSet<?> X0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, EnumSet enumSet) throws IOException {
        Boolean bool = this.f84462i;
        if (bool != Boolean.TRUE && (bool != null || !gVar2.t0(ro.h.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            return (EnumSet) gVar2.g0(EnumSet.class, gVar);
        }
        if (gVar.f2(com.fasterxml.jackson.core.i.VALUE_NULL)) {
            return (EnumSet) gVar2.i0(this.f84458e, gVar);
        }
        try {
            Enum<?> enumE = this.f84459f.e(gVar, gVar2);
            if (enumE == null) {
                return enumSet;
            }
            enumSet.add(enumE);
            return enumSet;
        } catch (Exception e11) {
            throw JsonMappingException.s(e11, enumSet, enumSet.size());
        }
    }

    public n Y0(ro.l<?> lVar, uo.r rVar, Boolean bool) {
        return (Objects.equals(this.f84462i, bool) && this.f84459f == lVar && this.f84460g == lVar) ? this : new n(this, lVar, rVar, bool);
    }

    @Override // uo.i
    public ro.l<?> a(ro.g gVar, ro.d dVar) throws JsonMappingException {
        Boolean boolI0 = I0(gVar, dVar, EnumSet.class, k.a.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        ro.l<Enum<?>> lVar = this.f84459f;
        ro.l<?> lVarI = lVar == null ? gVar.I(this.f84458e, dVar) : gVar.f0(lVar, dVar, this.f84458e);
        return Y0(lVarI, E0(gVar, dVar, lVarI), boolI0);
    }

    @Override // wo.c0, ro.l
    public Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        return eVar.d(gVar, gVar2);
    }

    @Override // ro.l
    public ip.a j() {
        return ip.a.DYNAMIC;
    }

    @Override // ro.l
    public Object k(ro.g gVar) throws JsonMappingException {
        return U0();
    }

    @Override // ro.l
    public boolean p() {
        return this.f84458e.u() == null;
    }

    @Override // ro.l
    public hp.g q() {
        return hp.g.Collection;
    }

    @Override // ro.l
    public Boolean r(ro.f fVar) {
        return Boolean.TRUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected n(n nVar, ro.l<?> lVar, uo.r rVar, Boolean bool) {
        super(nVar);
        this.f84458e = nVar.f84458e;
        this.f84459f = lVar;
        this.f84460g = rVar;
        this.f84461h = vo.q.c(rVar);
        this.f84462i = bool;
    }
}
