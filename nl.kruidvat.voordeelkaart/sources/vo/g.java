package vo;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ExternalTypeHandler.java */
/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ro.k f81426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b[] f81427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Object> f81428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f81429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ip.b0[] f81430e;

    /* JADX INFO: compiled from: ExternalTypeHandler.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ro.k f81431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<b> f81432b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<String, Object> f81433c = new HashMap();

        protected a(ro.k kVar) {
            this.f81431a = kVar;
        }

        private void a(String str, Integer num) {
            Object obj = this.f81433c.get(str);
            if (obj == null) {
                this.f81433c.put(str, num);
                return;
            }
            if (obj instanceof List) {
                ((List) obj).add(num);
                return;
            }
            LinkedList linkedList = new LinkedList();
            linkedList.add(obj);
            linkedList.add(num);
            this.f81433c.put(str, linkedList);
        }

        public void b(uo.u uVar, bp.e eVar) {
            Integer numValueOf = Integer.valueOf(this.f81432b.size());
            this.f81432b.add(new b(uVar, eVar));
            a(uVar.getName(), numValueOf);
            a(eVar.i(), numValueOf);
        }

        public g c(c cVar) {
            int size = this.f81432b.size();
            b[] bVarArr = new b[size];
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = this.f81432b.get(i11);
                uo.u uVarM = cVar.m(bVar.d());
                if (uVarM != null) {
                    bVar.g(uVarM);
                }
                bVarArr[i11] = bVar;
            }
            return new g(this.f81431a, bVarArr, this.f81433c, null, null);
        }
    }

    /* JADX INFO: compiled from: ExternalTypeHandler.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final uo.u f81434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final bp.e f81435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f81436c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private uo.u f81437d;

        public b(uo.u uVar, bp.e eVar) {
            this.f81434a = uVar;
            this.f81435b = eVar;
            this.f81436c = eVar.i();
        }

        public String a() {
            Class<?> clsH = this.f81435b.h();
            if (clsH == null) {
                return null;
            }
            return this.f81435b.j().e(null, clsH);
        }

        public uo.u b() {
            return this.f81434a;
        }

        public uo.u c() {
            return this.f81437d;
        }

        public String d() {
            return this.f81436c;
        }

        public boolean e() {
            return this.f81435b.l();
        }

        public boolean f(String str) {
            return str.equals(this.f81436c);
        }

        public void g(uo.u uVar) {
            this.f81437d = uVar;
        }
    }

    protected g(ro.k kVar, b[] bVarArr, Map<String, Object> map, String[] strArr, ip.b0[] b0VarArr) {
        this.f81426a = kVar;
        this.f81427b = bVarArr;
        this.f81428c = map;
        this.f81429d = strArr;
        this.f81430e = b0VarArr;
    }

    private final boolean d(com.fasterxml.jackson.core.g gVar, ro.g gVar2, String str, Object obj, String str2, int i11) throws IOException {
        if (!this.f81427b[i11].f(str)) {
            return false;
        }
        if (obj == null || this.f81430e[i11] == null) {
            this.f81429d[i11] = str2;
            return true;
        }
        b(gVar, gVar2, obj, i11, str2);
        this.f81430e[i11] = null;
        return true;
    }

    public static a e(ro.k kVar) {
        return new a(kVar);
    }

    protected final Object a(com.fasterxml.jackson.core.g gVar, ro.g gVar2, int i11, String str) throws IOException {
        com.fasterxml.jackson.core.g gVarN2 = this.f81430e[i11].N2(gVar);
        if (gVarN2.p2() == com.fasterxml.jackson.core.i.VALUE_NULL) {
            return null;
        }
        ip.b0 b0VarY = gVar2.y(gVar);
        b0VarY.n2();
        b0VarY.v2(str);
        b0VarY.R2(gVarN2);
        b0VarY.d1();
        com.fasterxml.jackson.core.g gVarN22 = b0VarY.N2(gVar);
        gVarN22.p2();
        return this.f81427b[i11].b().k(gVarN22, gVar2);
    }

    protected final void b(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj, int i11, String str) throws IOException {
        if (str == null) {
            gVar2.H0(this.f81426a, "Internal error in external Type Id handling: `null` type id passed", new Object[0]);
        }
        com.fasterxml.jackson.core.g gVarN2 = this.f81430e[i11].N2(gVar);
        if (gVarN2.p2() == com.fasterxml.jackson.core.i.VALUE_NULL) {
            this.f81427b[i11].b().E(obj, null);
            return;
        }
        ip.b0 b0VarY = gVar2.y(gVar);
        b0VarY.n2();
        b0VarY.v2(str);
        b0VarY.R2(gVarN2);
        b0VarY.d1();
        com.fasterxml.jackson.core.g gVarN22 = b0VarY.N2(gVar);
        gVarN22.p2();
        this.f81427b[i11].b().l(gVarN22, gVar2, obj);
    }

    protected final Object c(com.fasterxml.jackson.core.g gVar, ro.g gVar2, int i11, String str) throws IOException {
        ip.b0 b0VarY = gVar2.y(gVar);
        b0VarY.n2();
        b0VarY.v2(str);
        b0VarY.d1();
        com.fasterxml.jackson.core.g gVarN2 = b0VarY.N2(gVar);
        gVarN2.p2();
        return this.f81427b[i11].b().k(gVarN2, gVar2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bf, code lost:
    
        return r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f(com.fasterxml.jackson.core.g r9, ro.g r10, java.lang.Object r11) throws java.io.IOException {
        /*
            r8 = this;
            vo.g$b[] r0 = r8.f81427b
            int r0 = r0.length
            r1 = 0
            r6 = r1
        L5:
            if (r6 >= r0) goto L99
            java.lang.String[] r1 = r8.f81429d
            r1 = r1[r6]
            vo.g$b[] r2 = r8.f81427b
            r2 = r2[r6]
            if (r1 != 0) goto L80
            ip.b0[] r3 = r8.f81430e
            r3 = r3[r6]
            if (r3 != 0) goto L1c
        L17:
            r3 = r9
            r4 = r10
            r5 = r11
            goto Lb8
        L1c:
            com.fasterxml.jackson.core.i r4 = r3.T2()
            boolean r4 = r4.h()
            if (r4 == 0) goto L3f
            com.fasterxml.jackson.core.g r3 = r3.N2(r9)
            r3.p2()
            uo.u r4 = r2.b()
            ro.k r5 = r4.getType()
            java.lang.Object r3 = bp.e.b(r3, r10, r5)
            if (r3 == 0) goto L3f
            r4.E(r11, r3)
            goto L17
        L3f:
            boolean r3 = r2.e()
            if (r3 != 0) goto L5d
            ro.k r3 = r8.f81426a
            uo.u r4 = r2.b()
            java.lang.String r4 = r4.getName()
            java.lang.String r2 = r2.d()
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r5 = "Missing external type id property '%s' (and no 'defaultImpl' specified)"
            r10.K0(r3, r4, r5, r2)
            goto L7a
        L5d:
            java.lang.String r1 = r2.a()
            if (r1 != 0) goto L7a
            ro.k r3 = r8.f81426a
            uo.u r4 = r2.b()
            java.lang.String r4 = r4.getName()
            java.lang.String r2 = r2.d()
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r5 = "Invalid default type id for property '%s': `null` returned by TypeIdResolver"
            r10.K0(r3, r4, r5, r2)
        L7a:
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r7 = r1
            goto Lb5
        L80:
            ip.b0[] r3 = r8.f81430e
            r3 = r3[r6]
            if (r3 != 0) goto L7a
            uo.u r9 = r2.b()
            boolean r0 = r9.e()
            if (r0 != 0) goto L9b
            ro.h r0 = ro.h.FAIL_ON_MISSING_EXTERNAL_TYPE_ID_PROPERTY
            boolean r0 = r10.t0(r0)
            if (r0 == 0) goto L99
            goto L9b
        L99:
            r5 = r11
            goto Lbf
        L9b:
            java.lang.Class r0 = r11.getClass()
            java.lang.String r1 = r9.getName()
            java.lang.String r9 = r9.getName()
            java.lang.String r2 = r2.d()
            java.lang.Object[] r9 = new java.lang.Object[]{r9, r2}
            java.lang.String r2 = "Missing property '%s' for external type id '%s'"
            r10.J0(r0, r1, r2, r9)
            return r11
        Lb5:
            r2.b(r3, r4, r5, r6, r7)
        Lb8:
            int r6 = r6 + 1
            r9 = r3
            r10 = r4
            r11 = r5
            goto L5
        Lbf:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vo.g.f(com.fasterxml.jackson.core.g, ro.g, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object g(com.fasterxml.jackson.core.g r11, ro.g r12, vo.y r13, vo.v r14) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vo.g.g(com.fasterxml.jackson.core.g, ro.g, vo.y, vo.v):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean h(com.fasterxml.jackson.core.g r10, ro.g r11, java.lang.String r12, java.lang.Object r13) throws java.io.IOException {
        /*
            r9 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r9.f81428c
            java.lang.Object r0 = r0.get(r12)
            if (r0 != 0) goto La
            r10 = 0
            return r10
        La:
            boolean r1 = r0 instanceof java.util.List
            r2 = 1
            if (r1 == 0) goto L6f
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r13 = r0.iterator()
            java.lang.Object r0 = r13.next()
            java.lang.Integer r0 = (java.lang.Integer) r0
            vo.g$b[] r1 = r9.f81427b
            int r3 = r0.intValue()
            r1 = r1[r3]
            boolean r12 = r1.f(r12)
            if (r12 == 0) goto L4d
            java.lang.String r11 = r10.R1()
            r10.w2()
            java.lang.String[] r10 = r9.f81429d
            int r12 = r0.intValue()
            r10[r12] = r11
        L38:
            boolean r10 = r13.hasNext()
            if (r10 == 0) goto L6e
            java.lang.String[] r10 = r9.f81429d
            java.lang.Object r12 = r13.next()
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r10[r12] = r11
            goto L38
        L4d:
            ip.b0 r10 = r11.v(r10)
            ip.b0[] r11 = r9.f81430e
            int r12 = r0.intValue()
            r11[r12] = r10
        L59:
            boolean r11 = r13.hasNext()
            if (r11 == 0) goto L6e
            ip.b0[] r11 = r9.f81430e
            java.lang.Object r12 = r13.next()
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r11[r12] = r10
            goto L59
        L6e:
            return r2
        L6f:
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r7 = r0.intValue()
            vo.g$b[] r0 = r9.f81427b
            r0 = r0[r7]
            boolean r12 = r0.f(r12)
            if (r12 == 0) goto L93
            java.lang.String[] r12 = r9.f81429d
            java.lang.String r0 = r10.b2()
            r12[r7] = r0
            r10.w2()
            if (r13 == 0) goto Lb6
            ip.b0[] r12 = r9.f81430e
            r12 = r12[r7]
            if (r12 == 0) goto Lb6
            goto La3
        L93:
            ip.b0 r12 = r11.v(r10)
            ip.b0[] r0 = r9.f81430e
            r0[r7] = r12
            if (r13 == 0) goto Lb6
            java.lang.String[] r12 = r9.f81429d
            r12 = r12[r7]
            if (r12 == 0) goto Lb6
        La3:
            java.lang.String[] r12 = r9.f81429d
            r8 = r12[r7]
            r0 = 0
            r12[r7] = r0
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r13
            r3.b(r4, r5, r6, r7, r8)
            ip.b0[] r10 = r3.f81430e
            r10[r7] = r0
            goto Lb7
        Lb6:
            r3 = r9
        Lb7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vo.g.h(com.fasterxml.jackson.core.g, ro.g, java.lang.String, java.lang.Object):boolean");
    }

    public boolean i(com.fasterxml.jackson.core.g gVar, ro.g gVar2, String str, Object obj) throws IOException {
        Object obj2 = this.f81428c.get(str);
        boolean z11 = false;
        if (obj2 == null) {
            return false;
        }
        String strR1 = gVar.R1();
        if (!(obj2 instanceof List)) {
            return d(gVar, gVar2, str, obj, strR1, ((Integer) obj2).intValue());
        }
        Iterator it = ((List) obj2).iterator();
        while (it.hasNext()) {
            com.fasterxml.jackson.core.g gVar3 = gVar;
            ro.g gVar4 = gVar2;
            String str2 = str;
            Object obj3 = obj;
            if (d(gVar3, gVar4, str2, obj3, strR1, ((Integer) it.next()).intValue())) {
                z11 = true;
            }
            gVar = gVar3;
            gVar2 = gVar4;
            str = str2;
            obj = obj3;
        }
        return z11;
    }

    public g j() {
        return new g(this);
    }

    protected g(g gVar) {
        this.f81426a = gVar.f81426a;
        b[] bVarArr = gVar.f81427b;
        this.f81427b = bVarArr;
        this.f81428c = gVar.f81428c;
        int length = bVarArr.length;
        this.f81429d = new String[length];
        this.f81430e = new ip.b0[length];
    }
}
