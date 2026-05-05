package ro;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.io.Writer;

/* JADX INFO: compiled from: ObjectWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public class u implements Serializable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected static final com.fasterxml.jackson.core.k f66157g = new qo.l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final y f66158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final ep.j f66159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ep.q f66160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final com.fasterxml.jackson.core.d f66161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final a f66162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final b f66163f;

    /* JADX INFO: compiled from: ObjectWriter.java */
    public static final class a implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f66164c = new a(null, null, null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.fasterxml.jackson.core.k f66165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.fasterxml.jackson.core.l f66166b;

        public a(com.fasterxml.jackson.core.k kVar, com.fasterxml.jackson.core.c cVar, ko.d dVar, com.fasterxml.jackson.core.l lVar) {
            this.f66165a = kVar;
            this.f66166b = lVar;
        }

        public void a(com.fasterxml.jackson.core.e eVar) {
            com.fasterxml.jackson.core.k kVar = this.f66165a;
            if (kVar != null) {
                if (kVar == u.f66157g) {
                    eVar.p0(null);
                } else {
                    if (kVar instanceof qo.f) {
                        kVar = (com.fasterxml.jackson.core.k) ((qo.f) kVar).i();
                    }
                    eVar.p0(kVar);
                }
            }
            com.fasterxml.jackson.core.l lVar = this.f66166b;
            if (lVar != null) {
                eVar.r0(lVar);
            }
        }

        public a b(com.fasterxml.jackson.core.k kVar) {
            if (kVar == null) {
                kVar = u.f66157g;
            }
            return kVar == this.f66165a ? this : new a(kVar, null, null, this.f66166b);
        }
    }

    /* JADX INFO: compiled from: ObjectWriter.java */
    public static final class b implements Serializable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f66167d = new b(null, null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k f66168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o<Object> f66169b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final bp.h f66170c;

        private b(k kVar, o<Object> oVar, bp.h hVar) {
            this.f66168a = kVar;
            this.f66169b = oVar;
            this.f66170c = hVar;
        }

        public void a(com.fasterxml.jackson.core.e eVar, Object obj, ep.j jVar) throws IOException {
            bp.h hVar = this.f66170c;
            if (hVar != null) {
                jVar.D0(eVar, obj, this.f66168a, this.f66169b, hVar);
                return;
            }
            o<Object> oVar = this.f66169b;
            if (oVar != null) {
                jVar.G0(eVar, obj, this.f66168a, oVar);
                return;
            }
            k kVar = this.f66168a;
            if (kVar != null) {
                jVar.F0(eVar, obj, kVar);
            } else {
                jVar.E0(eVar, obj);
            }
        }
    }

    protected u(s sVar, y yVar) {
        this.f66158a = yVar;
        this.f66159b = sVar.f66144h;
        this.f66160c = sVar.f66145i;
        this.f66161d = sVar.f66137a;
        this.f66162e = a.f66164c;
        this.f66163f = b.f66167d;
    }

    private final void e(com.fasterxml.jackson.core.e eVar, Object obj) throws IOException {
        Closeable closeable = (Closeable) obj;
        try {
            this.f66163f.a(eVar, obj, d());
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

    protected final void a(String str, Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException(String.format("argument \"%s\" is null", str));
        }
    }

    protected final com.fasterxml.jackson.core.e b(com.fasterxml.jackson.core.e eVar) {
        this.f66158a.d0(eVar);
        this.f66162e.a(eVar);
        return eVar;
    }

    protected u c(a aVar, b bVar) {
        return (this.f66162e == aVar && this.f66163f == bVar) ? this : new u(this, this.f66158a, aVar, bVar);
    }

    protected ep.j d() {
        return this.f66159b.C0(this.f66158a, this.f66160c);
    }

    protected final void f(com.fasterxml.jackson.core.e eVar, Object obj) throws IOException {
        if (this.f66158a.f0(z.CLOSE_CLOSEABLE) && (obj instanceof Closeable)) {
            e(eVar, obj);
            return;
        }
        try {
            this.f66163f.a(eVar, obj, d());
            eVar.close();
        } catch (Exception e11) {
            ip.h.k(eVar, e11);
        }
    }

    public com.fasterxml.jackson.core.e g(Writer writer) throws IOException {
        a("w", writer);
        return b(this.f66161d.k(writer));
    }

    public u h(com.fasterxml.jackson.core.k kVar) {
        return c(this.f66162e.b(kVar), this.f66163f);
    }

    public u i() {
        return h(this.f66158a.b0());
    }

    public String j(Object obj) throws JsonProcessingException {
        ko.j jVar = new ko.j(this.f66161d.h());
        try {
            f(g(jVar), obj);
            return jVar.e();
        } catch (JsonProcessingException e11) {
            throw e11;
        } catch (IOException e12) {
            throw JsonMappingException.n(e12);
        }
    }

    protected u(u uVar, y yVar, a aVar, b bVar) {
        this.f66158a = yVar;
        this.f66159b = uVar.f66159b;
        this.f66160c = uVar.f66160c;
        this.f66161d = uVar.f66161d;
        this.f66162e = aVar;
        this.f66163f = bVar;
    }
}
