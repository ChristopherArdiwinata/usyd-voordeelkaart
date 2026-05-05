package ro;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import ep.j;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.io.Writer;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import uo.l;
import yo.i0;
import yo.y;

/* JADX INFO: compiled from: ObjectMapper.java */
/* JADX INFO: loaded from: classes4.dex */
public class s extends com.fasterxml.jackson.core.j implements Serializable {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected static final b f66135m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected static final to.a f66136n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.fasterxml.jackson.core.d f66137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected hp.p f66138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected bp.d f66139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final to.h f66140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final to.d f66141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected i0 f66142f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected y f66143g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ep.j f66144h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected ep.q f66145i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected f f66146j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected uo.l f66147k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final ConcurrentHashMap<k, l<Object>> f66148l;

    static {
        yo.a0 a0Var = new yo.a0();
        f66135m = a0Var;
        f66136n = new to.a(null, a0Var, null, hp.p.J(), null, ip.a0.f39856m, null, Locale.getDefault(), null, com.fasterxml.jackson.core.b.a(), cp.m.f21794a, new y.b());
    }

    public s() {
        this(null, null, null);
    }

    private final void j(com.fasterxml.jackson.core.e eVar, Object obj, y yVar) throws IOException {
        Closeable closeable = (Closeable) obj;
        try {
            h(yVar).E0(eVar, obj);
        } catch (Exception e11) {
            e = e11;
        }
        try {
            closeable.close();
            eVar.close();
        } catch (Exception e12) {
            e = e12;
            closeable = null;
            ip.h.j(eVar, closeable, e);
        }
    }

    private final void k(com.fasterxml.jackson.core.e eVar, Object obj, y yVar) throws IOException {
        Closeable closeable = (Closeable) obj;
        try {
            h(yVar).E0(eVar, obj);
            if (yVar.f0(z.FLUSH_AFTER_WRITE_VALUE)) {
                eVar.flush();
            }
            closeable.close();
        } catch (Exception e11) {
            ip.h.j(null, closeable, e11);
        }
    }

    @Override // com.fasterxml.jackson.core.j
    public void a(com.fasterxml.jackson.core.e eVar, Object obj) throws IOException {
        b("g", eVar);
        y yVarR = r();
        if (yVarR.f0(z.INDENT_OUTPUT) && eVar.a0() == null) {
            eVar.p0(yVarR.a0());
        }
        if (yVarR.f0(z.CLOSE_CLOSEABLE) && (obj instanceof Closeable)) {
            k(eVar, obj, yVarR);
            return;
        }
        h(yVarR).E0(eVar, obj);
        if (yVarR.f0(z.FLUSH_AFTER_WRITE_VALUE)) {
            eVar.flush();
        }
    }

    protected final void b(String str, Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException(String.format("argument \"%s\" is null", str));
        }
    }

    protected l<Object> c(g gVar, k kVar) throws DatabindException {
        l<Object> lVar = this.f66148l.get(kVar);
        if (lVar != null) {
            return lVar;
        }
        l<Object> lVarN = gVar.N(kVar);
        if (lVarN != null) {
            this.f66148l.put(kVar, lVarN);
            return lVarN;
        }
        return (l) gVar.q(kVar, "Cannot find a deserializer for type " + kVar);
    }

    protected com.fasterxml.jackson.core.i d(com.fasterxml.jackson.core.g gVar, k kVar) throws IOException {
        this.f66146j.h0(gVar);
        com.fasterxml.jackson.core.i iVarZ = gVar.z();
        if (iVarZ != null) {
            return iVarZ;
        }
        com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
        if (iVarP2 != null) {
            return iVarP2;
        }
        throw MismatchedInputException.v(gVar, kVar, "No content to map due to end-of-input");
    }

    protected t e(f fVar, k kVar, Object obj, com.fasterxml.jackson.core.c cVar, j jVar) {
        return new t(this, fVar, kVar, obj, cVar, jVar);
    }

    protected u f(y yVar) {
        return new u(this, yVar);
    }

    protected Object g(com.fasterxml.jackson.core.g gVar, k kVar) throws IOException {
        Object objC1;
        try {
            f fVarQ = q();
            uo.l lVarN = n(gVar, fVarQ);
            com.fasterxml.jackson.core.i iVarD = d(gVar, kVar);
            if (iVarD == com.fasterxml.jackson.core.i.VALUE_NULL) {
                objC1 = c(lVarN, kVar).d(lVarN);
            } else if (iVarD == com.fasterxml.jackson.core.i.END_ARRAY || iVarD == com.fasterxml.jackson.core.i.END_OBJECT) {
                objC1 = null;
            } else {
                objC1 = lVarN.c1(gVar, kVar, c(lVarN, kVar), null);
                lVarN.Y0();
            }
            if (fVarQ.l0(h.FAIL_ON_TRAILING_TOKENS)) {
                i(gVar, lVarN, kVar);
            }
            if (gVar != null) {
                gVar.close();
            }
            return objC1;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                if (gVar != null) {
                    try {
                        gVar.close();
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        }
    }

    protected ep.j h(y yVar) {
        return this.f66144h.C0(yVar, this.f66145i);
    }

    protected final void i(com.fasterxml.jackson.core.g gVar, g gVar2, k kVar) throws IOException {
        com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
        if (iVarP2 != null) {
            gVar2.L0(ip.h.e0(kVar), gVar, iVarP2);
        }
    }

    protected final void l(com.fasterxml.jackson.core.e eVar, Object obj) throws IOException {
        y yVarR = r();
        if (yVarR.f0(z.CLOSE_CLOSEABLE) && (obj instanceof Closeable)) {
            j(eVar, obj, yVarR);
            return;
        }
        try {
            h(yVarR).E0(eVar, obj);
            eVar.close();
        } catch (Exception e11) {
            ip.h.k(eVar, e11);
        }
    }

    @Deprecated
    public s m(q qVar, boolean z11) {
        this.f66143g = z11 ? this.f66143g.X(qVar) : this.f66143g.Y(qVar);
        this.f66146j = z11 ? this.f66146j.X(qVar) : this.f66146j.Y(qVar);
        return this;
    }

    protected uo.l n(com.fasterxml.jackson.core.g gVar, f fVar) {
        return this.f66147k.a1(fVar, gVar, null);
    }

    public com.fasterxml.jackson.core.e o(Writer writer) throws IOException {
        b("w", writer);
        com.fasterxml.jackson.core.e eVarK = this.f66137a.k(writer);
        this.f66143g.d0(eVarK);
        return eVarK;
    }

    protected yo.v p() {
        return new yo.t();
    }

    public f q() {
        return this.f66146j;
    }

    public y r() {
        return this.f66143g;
    }

    public <T> T s(String str, Class<T> cls) throws JsonProcessingException {
        b("content", str);
        return (T) t(str, this.f66138b.I(cls));
    }

    public <T> T t(String str, k kVar) throws JsonProcessingException {
        b("content", str);
        try {
            return (T) g(this.f66137a.m(str), kVar);
        } catch (JsonProcessingException e11) {
            throw e11;
        } catch (IOException e12) {
            throw JsonMappingException.n(e12);
        }
    }

    public t u(Class<?> cls) {
        return e(q(), cls == null ? null : this.f66138b.I(cls), null, null, null);
    }

    public String v(Object obj) throws JsonProcessingException {
        ko.j jVar = new ko.j(this.f66137a.h());
        try {
            l(o(jVar), obj);
            return jVar.e();
        } catch (JsonProcessingException e11) {
            throw e11;
        } catch (IOException e12) {
            throw JsonMappingException.n(e12);
        }
    }

    public u x() {
        return f(r());
    }

    public s(com.fasterxml.jackson.core.d dVar) {
        this(dVar, null, null);
    }

    public s(com.fasterxml.jackson.core.d dVar, ep.j jVar, uo.l lVar) {
        this.f66148l = new ConcurrentHashMap<>(64, 0.6f, 2);
        if (dVar == null) {
            this.f66137a = new r(this);
        } else {
            this.f66137a = dVar;
            if (dVar.n() == null) {
                dVar.p(this);
            }
        }
        this.f66139c = new cp.o();
        ip.y yVar = new ip.y();
        this.f66138b = hp.p.J();
        i0 i0Var = new i0(null);
        this.f66142f = i0Var;
        to.a aVarM = f66136n.m(p());
        to.h hVar = new to.h();
        this.f66140d = hVar;
        to.d dVar2 = new to.d();
        this.f66141e = dVar2;
        this.f66143g = new y(aVarM, this.f66139c, i0Var, yVar, hVar, to.l.a());
        this.f66146j = new f(aVarM, this.f66139c, i0Var, yVar, hVar, dVar2, to.l.a());
        boolean zO = this.f66137a.o();
        y yVar2 = this.f66143g;
        q qVar = q.SORT_PROPERTIES_ALPHABETICALLY;
        if (yVar2.E(qVar) ^ zO) {
            m(qVar, zO);
        }
        this.f66144h = jVar == null ? new j.a() : jVar;
        this.f66147k = lVar == null ? new l.a(uo.f.f76422k) : lVar;
        this.f66145i = ep.f.f26683d;
    }
}
