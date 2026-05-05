package gp;

import com.fasterxml.jackson.databind.JsonMappingException;
import io.k;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: EnumSerializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class m extends i0<Enum<?>> implements ep.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ip.l f32864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final Boolean f32865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ip.l f32866e;

    public m(ip.l lVar, Boolean bool) {
        super(lVar.e(), false);
        this.f32864c = lVar;
        this.f32865d = bool;
        this.f32866e = null;
    }

    protected static Boolean v(Class<?> cls, k.d dVar, boolean z11, Boolean bool) {
        k.c cVarI = dVar == null ? null : dVar.i();
        if (cVarI == null || cVarI == k.c.ANY || cVarI == k.c.SCALAR) {
            return bool;
        }
        if (cVarI == k.c.STRING || cVarI == k.c.NATURAL) {
            return Boolean.FALSE;
        }
        if (cVarI.a() || cVarI == k.c.ARRAY) {
            return Boolean.TRUE;
        }
        throw new IllegalArgumentException(String.format("Unsupported serialization shape (%s) for Enum %s, not supported as %s annotation", cVarI, cls.getName(), z11 ? "class" : "property"));
    }

    public static m y(Class<?> cls, ro.y yVar, ro.c cVar, k.d dVar) {
        return new m(ip.l.c(yVar, cls), v(cls, dVar, true, null), z(yVar, cls, cVar.s()));
    }

    protected static ip.l z(ro.y yVar, Class<Enum<?>> cls, yo.d dVar) {
        ro.i iVarA = yo.z.a(yVar.g().o(yVar, dVar), yVar.b());
        if (iVarA == null) {
            return null;
        }
        return ip.l.d(yVar, cls, iVarA);
    }

    @Override // gp.j0, ro.o
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final void f(Enum<?> r22, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        ip.l lVar = this.f32866e;
        if (lVar != null) {
            eVar.u2(lVar.f(r22));
            return;
        }
        if (x(a0Var)) {
            eVar.Y1(r22.ordinal());
        } else if (a0Var.n0(ro.z.WRITE_ENUMS_USING_TO_STRING)) {
            eVar.v2(r22.toString());
        } else {
            eVar.u2(this.f32864c.f(r22));
        }
    }

    @Override // ep.i
    public ro.o<?> a(ro.a0 a0Var, ro.d dVar) throws JsonMappingException {
        k.d dVarP = p(a0Var, dVar, c());
        if (dVarP != null) {
            Boolean boolV = v(c(), dVarP, false, this.f32865d);
            if (!Objects.equals(boolV, this.f32865d)) {
                return new m(this.f32864c, boolV);
            }
        }
        return this;
    }

    protected final boolean x(ro.a0 a0Var) {
        Boolean bool = this.f32865d;
        return bool != null ? bool.booleanValue() : a0Var.n0(ro.z.WRITE_ENUMS_USING_INDEX);
    }

    public m(ip.l lVar, Boolean bool, ip.l lVar2) {
        super(lVar.e(), false);
        this.f32864c = lVar;
        this.f32865d = bool;
        this.f32866e = lVar2;
    }
}
