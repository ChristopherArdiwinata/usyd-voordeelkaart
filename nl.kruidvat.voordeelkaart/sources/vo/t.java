package vo;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import java.io.IOException;
import vo.z;

/* JADX INFO: compiled from: ObjectIdReferenceProperty.java */
/* JADX INFO: loaded from: classes4.dex */
public class t extends uo.u {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final uo.u f81469o;

    /* JADX INFO: compiled from: ObjectIdReferenceProperty.java */
    public static final class a extends z.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final t f81470c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f81471d;

        public a(t tVar, UnresolvedForwardReference unresolvedForwardReference, Class<?> cls, Object obj) {
            super(unresolvedForwardReference, cls);
            this.f81470c = tVar;
            this.f81471d = obj;
        }

        @Override // vo.z.a
        public void c(Object obj, Object obj2) throws IOException {
            if (d(obj)) {
                this.f81470c.E(this.f81471d, obj2);
                return;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj + "] that wasn't previously seen as unresolved.");
        }
    }

    public t(uo.u uVar, yo.e0 e0Var) {
        super(uVar);
        this.f81469o = uVar;
        this.f76456k = e0Var;
    }

    @Override // uo.u
    public void E(Object obj, Object obj2) throws IOException {
        this.f81469o.E(obj, obj2);
    }

    @Override // uo.u
    public Object F(Object obj, Object obj2) throws IOException {
        return this.f81469o.F(obj, obj2);
    }

    @Override // uo.u
    public uo.u K(ro.w wVar) {
        return new t(this, wVar);
    }

    @Override // uo.u
    public uo.u L(uo.r rVar) {
        return new t(this, this.f76452g, rVar);
    }

    @Override // uo.u
    public uo.u N(ro.l<?> lVar) {
        ro.l<?> lVar2 = this.f76452g;
        if (lVar2 == lVar) {
            return this;
        }
        uo.r rVar = this.f76454i;
        if (lVar2 == rVar) {
            rVar = lVar;
        }
        return new t(this, lVar, rVar);
    }

    @Override // uo.u, ro.d
    public yo.k a() {
        return this.f81469o.a();
    }

    @Override // uo.u
    public void l(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        m(gVar, gVar2, obj);
    }

    @Override // uo.u
    public Object m(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        try {
            return F(obj, k(gVar, gVar2));
        } catch (UnresolvedForwardReference e11) {
            if (this.f76456k == null && this.f76452g.n() == null) {
                throw JsonMappingException.l(gVar, "Unresolved forward reference but no identity info", e11);
            }
            e11.x().a(new a(this, e11, this.f76449d.q(), obj));
            return null;
        }
    }

    @Override // uo.u
    public void o(ro.f fVar) {
        uo.u uVar = this.f81469o;
        if (uVar != null) {
            uVar.o(fVar);
        }
    }

    @Override // uo.u
    public int p() {
        return this.f81469o.p();
    }

    public t(t tVar, ro.l<?> lVar, uo.r rVar) {
        super(tVar, lVar, rVar);
        this.f81469o = tVar.f81469o;
        this.f76456k = tVar.f76456k;
    }

    public t(t tVar, ro.w wVar) {
        super(tVar, wVar);
        this.f81469o = tVar.f81469o;
        this.f76456k = tVar.f76456k;
    }
}
