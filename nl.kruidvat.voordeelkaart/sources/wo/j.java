package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: ContainerDeserializerBase.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j<T> extends c0<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ro.k f84427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final uo.r f84428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final boolean f84429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final Boolean f84430h;

    protected j(ro.k kVar, uo.r rVar, Boolean bool) {
        super(kVar);
        this.f84427e = kVar;
        this.f84430h = bool;
        this.f84428f = rVar;
        this.f84429g = vo.q.c(rVar);
    }

    @Override // wo.c0
    public ro.k M0() {
        return this.f84427e;
    }

    public abstract ro.l<Object> T0();

    protected <BOGUS> BOGUS U0(ro.g gVar, Throwable th2, Object obj, String str) throws IOException {
        while ((th2 instanceof InvocationTargetException) && th2.getCause() != null) {
            th2 = th2.getCause();
        }
        ip.h.i0(th2);
        if (gVar != null && !gVar.t0(ro.h.WRAP_EXCEPTIONS)) {
            ip.h.k0(th2);
        }
        if (!(th2 instanceof IOException) || (th2 instanceof JsonMappingException)) {
            throw JsonMappingException.t(th2, obj, (String) ip.h.Z(str, "N/A"));
        }
        throw ((IOException) th2);
    }

    @Override // ro.l
    public uo.u i(String str) {
        ro.l<Object> lVarT0 = T0();
        if (lVarT0 != null) {
            return lVarT0.i(str);
        }
        throw new IllegalArgumentException(String.format("Cannot handle managed/back reference '%s': type: container deserializer of type %s returned null for 'getContentDeserializer()'", str, getClass().getName()));
    }

    @Override // ro.l
    public ip.a j() {
        return ip.a.DYNAMIC;
    }

    @Override // ro.l
    public Object k(ro.g gVar) throws JsonMappingException {
        uo.w wVarL0 = L0();
        if (wVarL0 == null || !wVarL0.j()) {
            ro.k kVarM0 = M0();
            gVar.q(kVarM0, String.format("Cannot create empty instance of %s, no default Creator", kVarM0));
        }
        try {
            return wVarL0.y(gVar);
        } catch (IOException e11) {
            return ip.h.h0(gVar, e11);
        }
    }

    @Override // ro.l
    public Boolean r(ro.f fVar) {
        return Boolean.TRUE;
    }

    protected j(ro.k kVar) {
        this(kVar, (uo.r) null, (Boolean) null);
    }

    protected j(j<?> jVar) {
        this(jVar, jVar.f84428f, jVar.f84430h);
    }

    protected j(j<?> jVar, uo.r rVar, Boolean bool) {
        super(jVar.f84427e);
        this.f84427e = jVar.f84427e;
        this.f84428f = rVar;
        this.f84430h = bool;
        this.f84429g = vo.q.c(rVar);
    }
}
