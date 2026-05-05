package wo;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: UntypedObjectDeserializerNR.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
final class p0 extends c0<Object> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final Object[] f84480f = new Object[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p0 f84481g = new p0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final boolean f84482e;

    public p0() {
        this(false);
    }

    private Object T0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, int i11) throws IOException {
        switch (i11) {
            case 6:
                return gVar.R1();
            case 7:
                return gVar2.t0(ro.h.USE_BIG_INTEGER_FOR_INTS) ? gVar.E() : gVar.T0();
            case 8:
                return gVar2.t0(ro.h.USE_BIG_DECIMAL_FOR_FLOATS) ? gVar.p0() : gVar.T0();
            case 9:
                return Boolean.TRUE;
            case 10:
                return Boolean.FALSE;
            case 11:
                return null;
            case 12:
                return gVar.v0();
            default:
                return gVar2.i0(N0(gVar2), gVar);
        }
    }

    private Object U0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, a aVar) throws IOException {
        Object objR1;
        Object objR12;
        boolean zQ0 = gVar2.q0(c0.f84368c);
        boolean zT0 = gVar2.t0(ro.h.USE_JAVA_ARRAY_FOR_JSON_ARRAY);
        a aVarJ = aVar;
        while (true) {
            if (aVarJ.m()) {
                String strN2 = gVar.n2();
                while (true) {
                    if (strN2 != null) {
                        com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
                        if (iVarP2 == null) {
                            iVarP2 = com.fasterxml.jackson.core.i.NOT_AVAILABLE;
                        }
                        int iC = iVarP2.c();
                        if (iC == 1) {
                            aVarJ = aVarJ.f(strN2);
                        } else if (iC != 3) {
                            switch (iC) {
                                case 6:
                                    objR1 = gVar.R1();
                                    break;
                                case 7:
                                    objR1 = !zQ0 ? gVar.T0() : I(gVar, gVar2);
                                    break;
                                case 8:
                                    objR1 = !gVar2.t0(ro.h.USE_BIG_DECIMAL_FOR_FLOATS) ? gVar.T0() : gVar.p0();
                                    break;
                                case 9:
                                    objR1 = Boolean.TRUE;
                                    break;
                                case 10:
                                    objR1 = Boolean.FALSE;
                                    break;
                                case 11:
                                    objR1 = null;
                                    break;
                                case 12:
                                    objR1 = gVar.v0();
                                    break;
                                default:
                                    return gVar2.i0(N0(gVar2), gVar);
                            }
                            aVarJ.o(strN2, objR1);
                        } else {
                            aVarJ = aVarJ.d(strN2);
                        }
                        strN2 = gVar.n2();
                    } else {
                        if (aVarJ == aVar) {
                            return aVarJ.l();
                        }
                        aVarJ = aVarJ.j();
                    }
                }
            } else {
                while (true) {
                    com.fasterxml.jackson.core.i iVarP22 = gVar.p2();
                    if (iVarP22 == null) {
                        iVarP22 = com.fasterxml.jackson.core.i.NOT_AVAILABLE;
                    }
                    switch (iVarP22.c()) {
                        case 1:
                            aVarJ = aVarJ.e();
                            continue;
                        case 2:
                        case 5:
                        default:
                            return gVar2.i0(N0(gVar2), gVar);
                        case 3:
                            aVarJ = aVarJ.c();
                            continue;
                        case 4:
                            if (aVarJ == aVar) {
                                return aVarJ.k(zT0);
                            }
                            aVarJ = aVarJ.i(zT0);
                            continue;
                            break;
                        case 6:
                            objR12 = gVar.R1();
                            break;
                        case 7:
                            objR12 = !zQ0 ? gVar.T0() : I(gVar, gVar2);
                            break;
                        case 8:
                            objR12 = !gVar2.t0(ro.h.USE_BIG_DECIMAL_FOR_FLOATS) ? gVar.T0() : gVar.p0();
                            break;
                        case 9:
                            objR12 = Boolean.TRUE;
                            break;
                        case 10:
                            objR12 = Boolean.FALSE;
                            break;
                        case 11:
                            objR12 = null;
                            break;
                        case 12:
                            objR12 = gVar.v0();
                            break;
                    }
                    aVarJ.b(objR12);
                }
            }
        }
    }

    private Object V0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        Object objU0;
        a aVarS = a.s(gVar2.s0(com.fasterxml.jackson.core.m.DUPLICATE_PROPERTIES));
        String strU = gVar.u();
        while (strU != null) {
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            if (iVarP2 == null) {
                iVarP2 = com.fasterxml.jackson.core.i.NOT_AVAILABLE;
            }
            int iC = iVarP2.c();
            if (iC == 1) {
                objU0 = U0(gVar, gVar2, aVarS.e());
            } else {
                if (iC == 2) {
                    return aVarS.l();
                }
                objU0 = iC != 3 ? T0(gVar, gVar2, iVarP2.c()) : U0(gVar, gVar2, aVarS.c());
            }
            aVarS.o(strU, objU0);
            strU = gVar.n2();
        }
        return aVarS.l();
    }

    public static p0 W0(boolean z11) {
        return z11 ? new p0(true) : f84481g;
    }

    @Override // ro.l
    public Object e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        switch (gVar.A()) {
            case 1:
                return U0(gVar, gVar2, a.s(gVar2.s0(com.fasterxml.jackson.core.m.DUPLICATE_PROPERTIES)));
            case 2:
                return a.h();
            case 3:
                return U0(gVar, gVar2, a.r());
            case 4:
            default:
                return gVar2.i0(N0(gVar2), gVar);
            case 5:
                return V0(gVar, gVar2);
            case 6:
                return gVar.R1();
            case 7:
                return gVar2.q0(c0.f84368c) ? I(gVar, gVar2) : gVar.T0();
            case 8:
                return gVar2.t0(ro.h.USE_BIG_DECIMAL_FOR_FLOATS) ? gVar.p0() : gVar.T0();
            case 9:
                return Boolean.TRUE;
            case 10:
                return Boolean.FALSE;
            case 11:
                return null;
            case 12:
                return gVar.v0();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0043, code lost:
    
        if (r5.p2() == com.fasterxml.jackson.core.i.END_OBJECT) goto L28;
     */
    @Override // ro.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f(com.fasterxml.jackson.core.g r5, ro.g r6, java.lang.Object r7) throws java.io.IOException {
        /*
            r4 = this;
            boolean r0 = r4.f84482e
            if (r0 == 0) goto L9
            java.lang.Object r5 = r4.e(r5, r6)
            return r5
        L9:
            int r0 = r5.A()
            r1 = 1
            if (r0 == r1) goto L3d
            r1 = 2
            if (r0 == r1) goto L45
            r1 = 3
            if (r0 == r1) goto L1d
            r1 = 4
            if (r0 == r1) goto L45
            r1 = 5
            if (r0 == r1) goto L46
            goto L6f
        L1d:
            com.fasterxml.jackson.core.i r0 = r5.p2()
            com.fasterxml.jackson.core.i r1 = com.fasterxml.jackson.core.i.END_ARRAY
            if (r0 != r1) goto L26
            goto L45
        L26:
            boolean r0 = r7 instanceof java.util.Collection
            if (r0 == 0) goto L6f
            r0 = r7
            java.util.Collection r0 = (java.util.Collection) r0
        L2d:
            java.lang.Object r1 = r4.e(r5, r6)
            r0.add(r1)
            com.fasterxml.jackson.core.i r1 = r5.p2()
            com.fasterxml.jackson.core.i r2 = com.fasterxml.jackson.core.i.END_ARRAY
            if (r1 != r2) goto L2d
            return r7
        L3d:
            com.fasterxml.jackson.core.i r0 = r5.p2()
            com.fasterxml.jackson.core.i r1 = com.fasterxml.jackson.core.i.END_OBJECT
            if (r0 != r1) goto L46
        L45:
            return r7
        L46:
            boolean r0 = r7 instanceof java.util.Map
            if (r0 == 0) goto L6f
            r0 = r7
            java.util.Map r0 = (java.util.Map) r0
            java.lang.String r1 = r5.u()
        L51:
            r5.p2()
            java.lang.Object r2 = r0.get(r1)
            if (r2 == 0) goto L5f
            java.lang.Object r3 = r4.f(r5, r6, r2)
            goto L63
        L5f:
            java.lang.Object r3 = r4.e(r5, r6)
        L63:
            if (r3 == r2) goto L68
            r0.put(r1, r3)
        L68:
            java.lang.String r1 = r5.n2()
            if (r1 != 0) goto L51
            return r7
        L6f:
            java.lang.Object r5 = r4.e(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wo.p0.f(com.fasterxml.jackson.core.g, ro.g, java.lang.Object):java.lang.Object");
    }

    @Override // wo.c0, ro.l
    public Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        int iA = gVar.A();
        return (iA == 1 || iA == 3 || iA == 5) ? eVar.c(gVar, gVar2) : T0(gVar, gVar2, gVar.A());
    }

    @Override // ro.l
    public hp.g q() {
        return hp.g.Untyped;
    }

    @Override // ro.l
    public Boolean r(ro.f fVar) {
        if (this.f84482e) {
            return Boolean.FALSE;
        }
        return null;
    }

    protected p0(boolean z11) {
        super((Class<?>) Object.class);
        this.f84482e = z11;
    }

    /* JADX INFO: compiled from: UntypedObjectDeserializerNR.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f84483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private a f84484b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f84485c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f84486d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f84487e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Map<String, Object> f84488f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private List<Object> f84489g;

        private a(a aVar) {
            this.f84483a = aVar;
            this.f84485c = false;
            this.f84486d = false;
        }

        private void a(String str, Object obj) {
            Map<String, Object> map = this.f84488f;
            if (map == null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                this.f84488f = linkedHashMap;
                linkedHashMap.put(str, obj);
                return;
            }
            Object objPut = map.put(str, obj);
            if (objPut != null) {
                if (objPut instanceof List) {
                    ((List) objPut).add(obj);
                    this.f84488f.put(str, objPut);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(objPut);
                    arrayList.add(obj);
                    this.f84488f.put(str, arrayList);
                }
            }
        }

        public static List<Object> g() {
            return new ArrayList(2);
        }

        public static Map<String, Object> h() {
            return new LinkedHashMap(2);
        }

        private a p() {
            this.f84485c = false;
            return this;
        }

        private a q(boolean z11) {
            this.f84485c = true;
            this.f84486d = z11;
            return this;
        }

        public static a r() {
            return new a(null);
        }

        public static a s(boolean z11) {
            return new a(null, true, z11);
        }

        public void b(Object obj) {
            if (this.f84489g == null) {
                this.f84489g = new ArrayList();
            }
            this.f84489g.add(obj);
        }

        public a c() {
            a aVar = this.f84484b;
            return aVar == null ? new a(this) : aVar.p();
        }

        public a d(String str) {
            this.f84487e = str;
            a aVar = this.f84484b;
            return aVar == null ? new a(this) : aVar.p();
        }

        public a e() {
            a aVar = this.f84484b;
            return aVar == null ? new a(this, true, this.f84486d) : aVar.q(this.f84486d);
        }

        public a f(String str) {
            this.f84487e = str;
            a aVar = this.f84484b;
            return aVar == null ? new a(this, true, this.f84486d) : aVar.q(this.f84486d);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public a i(boolean z11) {
            Object objG;
            List<Object> list = this.f84489g;
            Object array = list;
            if (list == null) {
                objG = z11 ? p0.f84480f : g();
            } else {
                if (z11) {
                    array = list.toArray(p0.f84480f);
                }
                this.f84489g = null;
                objG = array;
            }
            if (this.f84483a.m()) {
                return this.f84483a.n(objG);
            }
            this.f84483a.b(objG);
            return this.f84483a;
        }

        public a j() {
            Object linkedHashMap = this.f84488f;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
            } else {
                this.f84488f = null;
            }
            if (this.f84483a.m()) {
                return this.f84483a.n(linkedHashMap);
            }
            this.f84483a.b(linkedHashMap);
            return this.f84483a;
        }

        public Object k(boolean z11) {
            List<Object> list = this.f84489g;
            return list == null ? z11 ? p0.f84480f : g() : z11 ? list.toArray(p0.f84480f) : list;
        }

        public Object l() {
            Map<String, Object> map = this.f84488f;
            return map == null ? h() : map;
        }

        public boolean m() {
            return this.f84485c;
        }

        public a n(Object obj) {
            String str = this.f84487e;
            Objects.requireNonNull(str);
            this.f84487e = null;
            if (this.f84486d) {
                a(str, obj);
                return this;
            }
            if (this.f84488f == null) {
                this.f84488f = new LinkedHashMap();
            }
            this.f84488f.put(str, obj);
            return this;
        }

        public void o(String str, Object obj) {
            if (this.f84486d) {
                a(str, obj);
                return;
            }
            if (this.f84488f == null) {
                this.f84488f = new LinkedHashMap();
            }
            this.f84488f.put(str, obj);
        }

        private a(a aVar, boolean z11, boolean z12) {
            this.f84483a = aVar;
            this.f84485c = z11;
            this.f84486d = z12;
        }
    }
}
