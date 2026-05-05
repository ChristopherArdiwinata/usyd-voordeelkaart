package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import vo.z;

/* JADX INFO: compiled from: CollectionDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class i extends j<Collection<Object>> implements uo.i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final ro.l<Object> f84412i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final bp.e f84413j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final uo.w f84414k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final ro.l<Object> f84415l;

    /* JADX INFO: compiled from: CollectionDeserializer.java */
    private static final class a extends z.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b f84416c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<Object> f84417d;

        a(b bVar, UnresolvedForwardReference unresolvedForwardReference, Class<?> cls) {
            super(unresolvedForwardReference, cls);
            this.f84417d = new ArrayList();
            this.f84416c = bVar;
        }

        @Override // vo.z.a
        public void c(Object obj, Object obj2) throws IOException {
            this.f84416c.c(obj, obj2);
        }
    }

    /* JADX INFO: compiled from: CollectionDeserializer.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<?> f84418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Collection<Object> f84419b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<a> f84420c = new ArrayList();

        public b(Class<?> cls, Collection<Object> collection) {
            this.f84418a = cls;
            this.f84419b = collection;
        }

        public void a(Object obj) {
            if (this.f84420c.isEmpty()) {
                this.f84419b.add(obj);
            } else {
                this.f84420c.get(r0.size() - 1).f84417d.add(obj);
            }
        }

        public z.a b(UnresolvedForwardReference unresolvedForwardReference) {
            a aVar = new a(this, unresolvedForwardReference, this.f84418a);
            this.f84420c.add(aVar);
            return aVar;
        }

        public void c(Object obj, Object obj2) throws IOException {
            Iterator<a> it = this.f84420c.iterator();
            Collection collection = this.f84419b;
            while (it.hasNext()) {
                a next = it.next();
                if (next.d(obj)) {
                    it.remove();
                    collection.add(obj2);
                    collection.addAll(next.f84417d);
                    return;
                }
                collection = next.f84417d;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj + "] that wasn't previously seen as unresolved.");
        }
    }

    public i(ro.k kVar, ro.l<Object> lVar, bp.e eVar, uo.w wVar) {
        this(kVar, lVar, eVar, wVar, null, null, null);
    }

    @Override // wo.c0
    public uo.w L0() {
        return this.f84414k;
    }

    @Override // wo.j
    public ro.l<Object> T0() {
        return this.f84412i;
    }

    protected Collection<Object> V0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Collection<Object> collection) throws IOException {
        Object objE;
        gVar.u2(collection);
        ro.l<Object> lVar = this.f84412i;
        if (lVar.n() != null) {
            return X0(gVar, gVar2, collection);
        }
        bp.e eVar = this.f84413j;
        while (true) {
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            if (iVarP2 == com.fasterxml.jackson.core.i.END_ARRAY) {
                return collection;
            }
            try {
                if (iVarP2 != com.fasterxml.jackson.core.i.VALUE_NULL) {
                    objE = eVar == null ? lVar.e(gVar, gVar2) : lVar.g(gVar, gVar2, eVar);
                } else if (!this.f84429g) {
                    objE = this.f84428f.d(gVar2);
                }
                collection.add(objE);
            } catch (Exception e11) {
                if (gVar2 != null && !gVar2.t0(ro.h.WRAP_EXCEPTIONS)) {
                    ip.h.k0(e11);
                }
                throw JsonMappingException.s(e11, collection, collection.size());
            }
        }
    }

    protected Collection<Object> W0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, String str) throws IOException {
        com.fasterxml.jackson.core.g gVar3;
        ro.g gVar4;
        Class<?> clsO = o();
        if (str.isEmpty()) {
            to.b bVarG = gVar2.G(q(), clsO, to.e.EmptyString);
            if (bVarG != null && bVarG != to.b.Fail) {
                return (Collection) M(gVar, gVar2, bVarG, clsO, "empty String (\"\")");
            }
            gVar3 = gVar;
            gVar4 = gVar2;
        } else {
            gVar3 = gVar;
            gVar4 = gVar2;
            if (c0.V(str)) {
                hp.g gVarQ = q();
                to.b bVar = to.b.Fail;
                to.b bVarH = gVar4.H(gVarQ, clsO, bVar);
                if (bVarH != bVar) {
                    return (Collection) M(gVar3, gVar4, bVarH, clsO, "blank String (all whitespace)");
                }
            }
        }
        return c1(gVar3, gVar4, Z0(gVar4));
    }

    protected Collection<Object> X0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Collection<Object> collection) throws IOException {
        Object objE;
        if (!gVar.k2()) {
            return c1(gVar, gVar2, collection);
        }
        gVar.u2(collection);
        ro.l<Object> lVar = this.f84412i;
        bp.e eVar = this.f84413j;
        b bVar = new b(this.f84427e.k().q(), collection);
        while (true) {
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            if (iVarP2 == com.fasterxml.jackson.core.i.END_ARRAY) {
                return collection;
            }
            try {
            } catch (UnresolvedForwardReference e11) {
                e11.x().a(bVar.b(e11));
            } catch (Exception e12) {
                if (gVar2 != null && !gVar2.t0(ro.h.WRAP_EXCEPTIONS)) {
                    ip.h.k0(e12);
                }
                throw JsonMappingException.s(e12, collection, collection.size());
            }
            if (iVarP2 != com.fasterxml.jackson.core.i.VALUE_NULL) {
                objE = eVar == null ? lVar.e(gVar, gVar2) : lVar.g(gVar, gVar2, eVar);
            } else if (!this.f84429g) {
                objE = this.f84428f.d(gVar2);
            }
            bVar.a(objE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    @Override // uo.i
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public wo.i a(ro.g r8, ro.d r9) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r7 = this;
            uo.w r0 = r7.f84414k
            if (r0 == 0) goto L67
            boolean r0 = r0.k()
            if (r0 == 0) goto L35
            uo.w r0 = r7.f84414k
            ro.f r1 = r8.k()
            ro.k r0 = r0.F(r1)
            if (r0 != 0) goto L2f
            ro.k r1 = r7.f84427e
            uo.w r2 = r7.f84414k
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getName()
            java.lang.Object[] r2 = new java.lang.Object[]{r1, r2}
            java.lang.String r3 = "Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            r8.q(r1, r2)
        L2f:
            ro.l r0 = r7.H0(r8, r0, r9)
        L33:
            r2 = r0
            goto L69
        L35:
            uo.w r0 = r7.f84414k
            boolean r0 = r0.i()
            if (r0 == 0) goto L67
            uo.w r0 = r7.f84414k
            ro.f r1 = r8.k()
            ro.k r0 = r0.C(r1)
            if (r0 != 0) goto L62
            ro.k r1 = r7.f84427e
            uo.w r2 = r7.f84414k
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getName()
            java.lang.Object[] r2 = new java.lang.Object[]{r1, r2}
            java.lang.String r3 = "Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            r8.q(r1, r2)
        L62:
            ro.l r0 = r7.H0(r8, r0, r9)
            goto L33
        L67:
            r0 = 0
            goto L33
        L69:
            java.lang.Class<java.util.Collection> r0 = java.util.Collection.class
            io.k$a r1 = io.k.a.ACCEPT_SINGLE_VALUE_AS_ARRAY
            java.lang.Boolean r6 = r7.I0(r8, r9, r0, r1)
            ro.l<java.lang.Object> r0 = r7.f84412i
            ro.l r0 = r7.G0(r8, r9, r0)
            ro.k r1 = r7.f84427e
            ro.k r1 = r1.k()
            if (r0 != 0) goto L85
            ro.l r0 = r8.I(r1, r9)
        L83:
            r3 = r0
            goto L8a
        L85:
            ro.l r0 = r8.f0(r0, r9, r1)
            goto L83
        L8a:
            bp.e r0 = r7.f84413j
            if (r0 == 0) goto L92
            bp.e r0 = r0.g(r9)
        L92:
            r4 = r0
            uo.r r5 = r7.E0(r8, r9, r3)
            java.lang.Boolean r8 = r7.f84430h
            boolean r8 = java.util.Objects.equals(r6, r8)
            if (r8 == 0) goto Laf
            uo.r r8 = r7.f84428f
            if (r5 != r8) goto Laf
            ro.l<java.lang.Object> r8 = r7.f84415l
            if (r2 != r8) goto Laf
            ro.l<java.lang.Object> r8 = r7.f84412i
            if (r3 != r8) goto Laf
            bp.e r8 = r7.f84413j
            if (r4 == r8) goto Lb1
        Laf:
            r1 = r7
            goto Lb2
        Lb1:
            return r7
        Lb2:
            wo.i r8 = r1.d1(r2, r3, r4, r5, r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: wo.i.a(ro.g, ro.d):wo.i");
    }

    protected Collection<Object> Z0(ro.g gVar) throws IOException {
        return (Collection) this.f84414k.y(gVar);
    }

    @Override // ro.l
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public Collection<Object> e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        ro.l<Object> lVar = this.f84415l;
        return lVar != null ? (Collection) this.f84414k.A(gVar2, lVar.e(gVar, gVar2)) : gVar.k2() ? V0(gVar, gVar2, Z0(gVar2)) : gVar.f2(com.fasterxml.jackson.core.i.VALUE_STRING) ? W0(gVar, gVar2, gVar.R1()) : c1(gVar, gVar2, Z0(gVar2));
    }

    @Override // ro.l
    /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
    public Collection<Object> f(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Collection<Object> collection) throws IOException {
        return gVar.k2() ? V0(gVar, gVar2, collection) : c1(gVar, gVar2, collection);
    }

    protected final Collection<Object> c1(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Collection<Object> collection) throws IOException {
        Object objE;
        Boolean bool = this.f84430h;
        if (bool != Boolean.TRUE && (bool != null || !gVar2.t0(ro.h.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            return (Collection) gVar2.i0(this.f84427e, gVar);
        }
        ro.l<Object> lVar = this.f84412i;
        bp.e eVar = this.f84413j;
        try {
            if (!gVar.f2(com.fasterxml.jackson.core.i.VALUE_NULL)) {
                objE = eVar == null ? lVar.e(gVar, gVar2) : lVar.g(gVar, gVar2, eVar);
            } else {
                if (this.f84429g) {
                    return collection;
                }
                objE = this.f84428f.d(gVar2);
            }
            collection.add(objE);
            return collection;
        } catch (Exception e11) {
            if (!gVar2.t0(ro.h.WRAP_EXCEPTIONS)) {
                ip.h.k0(e11);
            }
            throw JsonMappingException.s(e11, Object.class, collection.size());
        }
    }

    protected i d1(ro.l<?> lVar, ro.l<?> lVar2, bp.e eVar, uo.r rVar, Boolean bool) {
        return new i(this.f84427e, lVar2, eVar, this.f84414k, lVar, rVar, bool);
    }

    @Override // wo.c0, ro.l
    public Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        return eVar.d(gVar, gVar2);
    }

    @Override // ro.l
    public boolean p() {
        return this.f84412i == null && this.f84413j == null && this.f84415l == null;
    }

    @Override // ro.l
    public hp.g q() {
        return hp.g.Collection;
    }

    protected i(ro.k kVar, ro.l<Object> lVar, bp.e eVar, uo.w wVar, ro.l<Object> lVar2, uo.r rVar, Boolean bool) {
        super(kVar, rVar, bool);
        this.f84412i = lVar;
        this.f84413j = eVar;
        this.f84414k = wVar;
        this.f84415l = lVar2;
    }
}
