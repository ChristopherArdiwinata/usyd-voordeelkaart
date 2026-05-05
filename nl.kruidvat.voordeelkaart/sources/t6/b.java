package t6;

import androidx.annotation.NonNull;
import androidx.constraintlayout.core.parser.CLParsingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import r6.p;
import t6.g;

/* JADX INFO: compiled from: ConstraintSetParser.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: compiled from: ConstraintSetParser.java */
    static class a implements InterfaceC1085b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f71222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f71223b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f71224c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f71226e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f71227f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float f71229h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float f71230i;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f71225d = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f71228g = 0.0f;

        a(float f11, float f12, float f13, String str, String str2) {
            this.f71222a = f11;
            this.f71223b = f12;
            this.f71224c = f13;
            this.f71226e = str == null ? "" : str;
            this.f71227f = str2 == null ? "" : str2;
            this.f71230i = f12;
            this.f71229h = f11;
        }

        public ArrayList<String> a() {
            ArrayList<String> arrayList = new ArrayList<>();
            int i11 = (int) this.f71229h;
            int i12 = (int) this.f71230i;
            int i13 = i11;
            while (i11 <= i12) {
                arrayList.add(this.f71226e + i13 + this.f71227f);
                i13 += (int) this.f71224c;
                i11++;
            }
            return arrayList;
        }

        @Override // t6.b.InterfaceC1085b
        public float value() {
            float f11 = this.f71228g;
            if (f11 >= this.f71230i) {
                this.f71225d = true;
            }
            if (!this.f71225d) {
                this.f71228g = f11 + this.f71224c;
            }
            return this.f71228g;
        }
    }

    /* JADX INFO: renamed from: t6.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstraintSetParser.java */
    interface InterfaceC1085b {
        float value();
    }

    /* JADX INFO: compiled from: ConstraintSetParser.java */
    static class c implements InterfaceC1085b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f71231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f71232b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f71233c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f71234d = false;

        c(float f11, float f12) {
            this.f71231a = f11;
            this.f71232b = f12;
            this.f71233c = f11;
        }

        @Override // t6.b.InterfaceC1085b
        public float value() {
            if (!this.f71234d) {
                this.f71233c += this.f71232b;
            }
            return this.f71233c;
        }
    }

    /* JADX INFO: compiled from: ConstraintSetParser.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        HashMap<String, Integer> f71235a = new HashMap<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        HashMap<String, InterfaceC1085b> f71236b = new HashMap<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        HashMap<String, ArrayList<String>> f71237c = new HashMap<>();

        float a(Object obj) {
            if (!(obj instanceof s6.c)) {
                if (obj instanceof s6.b) {
                    return ((s6.b) obj).c();
                }
                return 0.0f;
            }
            String strB = ((s6.c) obj).b();
            if (this.f71236b.containsKey(strB)) {
                return this.f71236b.get(strB).value();
            }
            if (this.f71235a.containsKey(strB)) {
                return this.f71235a.get(strB).floatValue();
            }
            return 0.0f;
        }

        ArrayList<String> b(String str) {
            if (this.f71237c.containsKey(str)) {
                return this.f71237c.get(str);
            }
            return null;
        }

        void c(String str, float f11, float f12) {
            if (this.f71236b.containsKey(str)) {
                this.f71236b.get(str);
            }
            this.f71236b.put(str, new c(f11, f12));
        }

        void d(String str, float f11, float f12, float f13, String str2, String str3) {
            if (this.f71236b.containsKey(str)) {
                this.f71236b.get(str);
            }
            a aVar = new a(f11, f12, f13, str2, str3);
            this.f71236b.put(str, aVar);
            this.f71237c.put(str, aVar.a());
        }

        void e(String str, int i11) {
            this.f71235a.put(str, Integer.valueOf(i11));
        }

        void f(String str, ArrayList<String> arrayList) {
            this.f71237c.put(str, arrayList);
        }
    }

    static void a(g gVar, d dVar, t6.a aVar, androidx.constraintlayout.core.parser.d dVar2, String str) throws CLParsingException {
        str.getClass();
        switch (str) {
            case "centerVertically":
                String strJ = dVar2.J(str);
                boolean zEquals = strJ.equals("parent");
                Object obj = strJ;
                if (zEquals) {
                    obj = g.f71256k;
                }
                t6.a aVarD = gVar.d(obj);
                aVar.m0(aVarD);
                aVar.p(aVarD);
                break;
            case "center":
                String strJ2 = dVar2.J(str);
                t6.a aVarD2 = strJ2.equals("parent") ? gVar.d(g.f71256k) : gVar.d(strJ2);
                aVar.i0(aVarD2);
                aVar.z(aVarD2);
                aVar.m0(aVarD2);
                aVar.p(aVarD2);
                break;
            case "custom":
                i(dVar2, aVar, str);
                break;
            case "rotationX":
                aVar.S(dVar.a(dVar2.t(str)));
                break;
            case "rotationY":
                aVar.T(dVar.a(dVar2.t(str)));
                break;
            case "rotationZ":
                aVar.U(dVar.a(dVar2.t(str)));
                break;
            case "translationX":
                aVar.n0(w(gVar, dVar.a(dVar2.t(str))));
                break;
            case "translationY":
                aVar.o0(w(gVar, dVar.a(dVar2.t(str))));
                break;
            case "translationZ":
                aVar.p0(w(gVar, dVar.a(dVar2.t(str))));
                break;
            case "height":
                aVar.Y(j(dVar2, str, gVar, gVar.h()));
                break;
            case "motion":
                r(dVar2.t(str), aVar);
                break;
            case "pivotX":
                aVar.N(dVar.a(dVar2.t(str)));
                break;
            case "pivotY":
                aVar.O(dVar.a(dVar2.t(str)));
                break;
            case "scaleX":
                aVar.V(dVar.a(dVar2.t(str)));
                break;
            case "scaleY":
                aVar.W(dVar.a(dVar2.t(str)));
                break;
            case "hRtlBias":
                float fA = dVar.a(dVar2.t(str));
                if (gVar.r()) {
                    fA = 1.0f - fA;
                }
                aVar.F(fA);
                break;
            case "vWeight":
                aVar.d0(dVar.a(dVar2.t(str)));
                break;
            case "alpha":
                aVar.g(dVar.a(dVar2.t(str)));
                break;
            case "hBias":
                aVar.F(dVar.a(dVar2.t(str)));
                break;
            case "vBias":
                aVar.q0(dVar.a(dVar2.t(str)));
                break;
            case "width":
                aVar.f0(j(dVar2, str, gVar, gVar.h()));
                break;
            case "hWeight":
                aVar.a0(dVar.a(dVar2.t(str)));
                break;
            case "centerHorizontally":
                String strJ3 = dVar2.J(str);
                boolean zEquals2 = strJ3.equals("parent");
                Object obj2 = strJ3;
                if (zEquals2) {
                    obj2 = g.f71256k;
                }
                t6.a aVarD3 = gVar.d(obj2);
                aVar.i0(aVarD3);
                aVar.z(aVarD3);
                break;
            case "visibility":
                String strJ4 = dVar2.J(str);
                strJ4.getClass();
                switch (strJ4) {
                    case "invisible":
                        aVar.r0(4);
                        aVar.g(0.0f);
                        break;
                    case "gone":
                        aVar.r0(8);
                        break;
                    case "visible":
                        aVar.r0(0);
                        break;
                }
                break;
            default:
                h(gVar, dVar, dVar2, aVar, str);
                break;
        }
    }

    private static int b(String str, String... strArr) {
        for (int i11 = 0; i11 < strArr.length; i11++) {
            if (strArr[i11].equals(str)) {
                return i11;
            }
        }
        return -1;
    }

    static String c(androidx.constraintlayout.core.parser.d dVar) throws CLParsingException {
        Iterator<String> it = dVar.N().iterator();
        while (it.hasNext()) {
            if (it.next().equals("type")) {
                return dVar.J("type");
            }
        }
        return null;
    }

    static void d(g gVar, String str, androidx.constraintlayout.core.parser.d dVar) throws CLParsingException {
        int i11;
        boolean zR = gVar.r();
        u6.c cVarB = gVar.b(str, g.c.END);
        ArrayList<String> arrayListN = dVar.N();
        if (arrayListN == null) {
            return;
        }
        for (String str2 : arrayListN) {
            str2.getClass();
            switch (str2) {
                case "margin":
                    float fY = dVar.y(str2);
                    if (Float.isNaN(fY)) {
                        break;
                    } else {
                        cVarB.K(Float.valueOf(w(gVar, fY)));
                        break;
                    }
                    break;
                case "direction":
                    String strJ = dVar.J(str2);
                    strJ.getClass();
                    switch (strJ) {
                        case "bottom":
                            cVarB.w0(g.c.BOTTOM);
                            break;
                        case "end":
                            if (zR) {
                                cVarB.w0(g.c.LEFT);
                                break;
                            } else {
                                cVarB.w0(g.c.RIGHT);
                                break;
                            }
                            break;
                        case "top":
                            cVarB.w0(g.c.TOP);
                            break;
                        case "left":
                            cVarB.w0(g.c.LEFT);
                            break;
                        case "right":
                            cVarB.w0(g.c.RIGHT);
                            break;
                        case "start":
                            if (zR) {
                                cVarB.w0(g.c.RIGHT);
                                break;
                            } else {
                                cVarB.w0(g.c.LEFT);
                                break;
                            }
                            break;
                    }
                    break;
                case "contains":
                    s6.a aVarW = dVar.w(str2);
                    if (aVarW != null) {
                        for (i11 = 0; i11 < aVarW.size(); i11++) {
                            cVarB.s0(gVar.d(aVarW.r(i11).b()));
                        }
                        break;
                    } else {
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static void e(int r6, t6.g r7, t6.b.d r8, s6.a r9) throws androidx.constraintlayout.core.parser.CLParsingException {
        /*
            if (r6 != 0) goto L7
            u6.i r6 = r7.o()
            goto Lb
        L7:
            u6.j r6 = r7.A()
        Lb:
            r0 = 1
            androidx.constraintlayout.core.parser.b r1 = r9.r(r0)
            boolean r2 = r1 instanceof s6.a
            if (r2 == 0) goto Laf
            s6.a r1 = (s6.a) r1
            int r2 = r1.size()
            if (r2 >= r0) goto L1e
            goto Laf
        L1e:
            r2 = 0
            r3 = r2
        L20:
            int r4 = r1.size()
            if (r3 >= r4) goto L34
            java.lang.String r4 = r1.H(r3)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            r6.s0(r4)
            int r3 = r3 + 1
            goto L20
        L34:
            int r1 = r9.size()
            r3 = 2
            if (r1 <= r3) goto Laf
            androidx.constraintlayout.core.parser.b r9 = r9.r(r3)
            boolean r1 = r9 instanceof androidx.constraintlayout.core.parser.d
            if (r1 != 0) goto L44
            goto Laf
        L44:
            androidx.constraintlayout.core.parser.d r9 = (androidx.constraintlayout.core.parser.d) r9
            java.util.ArrayList r1 = r9.N()
            java.util.Iterator r1 = r1.iterator()
        L4e:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto Laf
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            r3.getClass()
            java.lang.String r4 = "style"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L69
            h(r7, r8, r9, r6, r3)
            goto L4e
        L69:
            androidx.constraintlayout.core.parser.b r3 = r9.t(r3)
            boolean r4 = r3 instanceof s6.a
            if (r4 == 0) goto L86
            r4 = r3
            s6.a r4 = (s6.a) r4
            int r5 = r4.size()
            if (r5 <= r0) goto L86
            java.lang.String r3 = r4.H(r2)
            float r4 = r4.getFloat(r0)
            r6.x0(r4)
            goto L8a
        L86:
            java.lang.String r3 = r3.b()
        L8a:
            r3.getClass()
            java.lang.String r4 = "packed"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto La9
            java.lang.String r4 = "spread_inside"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto La3
            t6.g$a r3 = t6.g.a.SPREAD
            r6.D0(r3)
            goto L4e
        La3:
            t6.g$a r3 = t6.g.a.SPREAD_INSIDE
            r6.D0(r3)
            goto L4e
        La9:
            t6.g$a r3 = t6.g.a.PACKED
            r6.D0(r3)
            goto L4e
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: t6.b.e(int, t6.g, t6.b$d, s6.a):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x020a  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void f(java.lang.String r18, t6.g r19, java.lang.String r20, t6.b.d r21, androidx.constraintlayout.core.parser.d r22) throws androidx.constraintlayout.core.parser.CLParsingException {
        /*
            Method dump skipped, instruction units count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t6.b.f(java.lang.String, t6.g, java.lang.String, t6.b$d, androidx.constraintlayout.core.parser.d):void");
    }

    static long g(String str) {
        if (!str.startsWith("#")) {
            return -1L;
        }
        String strSubstring = str.substring(1);
        if (strSubstring.length() == 6) {
            strSubstring = "FF" + strSubstring;
        }
        return Long.parseLong(strSubstring, 16);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:53:0x00d0. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012d  */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static void h(t6.g r22, t6.b.d r23, androidx.constraintlayout.core.parser.d r24, t6.a r25, java.lang.String r26) throws androidx.constraintlayout.core.parser.CLParsingException {
        /*
            Method dump skipped, instruction units count: 904
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t6.b.h(t6.g, t6.b$d, androidx.constraintlayout.core.parser.d, t6.a, java.lang.String):void");
    }

    static void i(androidx.constraintlayout.core.parser.d dVar, t6.a aVar, String str) throws CLParsingException {
        ArrayList<String> arrayListN;
        androidx.constraintlayout.core.parser.d dVarD = dVar.D(str);
        if (dVarD == null || (arrayListN = dVarD.N()) == null) {
            return;
        }
        for (String str2 : arrayListN) {
            androidx.constraintlayout.core.parser.b bVarT = dVarD.t(str2);
            if (bVarT instanceof s6.b) {
                aVar.f(str2, bVarT.c());
            } else if (bVarT instanceof s6.c) {
                long jG = g(bVarT.b());
                if (jG != -1) {
                    aVar.e(str2, (int) jG);
                }
            }
        }
    }

    static t6.d j(androidx.constraintlayout.core.parser.d dVar, String str, g gVar, t6.c cVar) throws CLParsingException {
        androidx.constraintlayout.core.parser.b bVarT = dVar.t(str);
        t6.d dVarB = t6.d.b(0);
        if (bVarT instanceof s6.c) {
            return k(bVarT.b());
        }
        if (bVarT instanceof s6.b) {
            return t6.d.b(gVar.e(Float.valueOf(cVar.a(dVar.x(str)))));
        }
        if (bVarT instanceof androidx.constraintlayout.core.parser.d) {
            androidx.constraintlayout.core.parser.d dVar2 = (androidx.constraintlayout.core.parser.d) bVarT;
            String strL = dVar2.L("value");
            if (strL != null) {
                dVarB = k(strL);
            }
            androidx.constraintlayout.core.parser.b bVarG = dVar2.G("min");
            if (bVarG != null) {
                if (bVarG instanceof s6.b) {
                    dVarB.n(gVar.e(Float.valueOf(cVar.a(((s6.b) bVarG).c()))));
                } else if (bVarG instanceof s6.c) {
                    dVarB.o(t6.d.f71239j);
                }
            }
            androidx.constraintlayout.core.parser.b bVarG2 = dVar2.G("max");
            if (bVarG2 != null) {
                if (bVarG2 instanceof s6.b) {
                    dVarB.l(gVar.e(Float.valueOf(cVar.a(((s6.b) bVarG2).c()))));
                    return dVarB;
                }
                if (bVarG2 instanceof s6.c) {
                    dVarB.m(t6.d.f71239j);
                }
            }
        }
        return dVarB;
    }

    static t6.d k(String str) {
        t6.d dVarB;
        dVarB = t6.d.b(0);
        str.getClass();
        switch (str) {
            case "preferWrap":
                return t6.d.g(t6.d.f71239j);
            case "parent":
                return t6.d.d();
            case "spread":
                return t6.d.g(t6.d.f71240k);
            case "wrap":
                return t6.d.h();
            default:
                return str.endsWith("%") ? t6.d.e(0, Float.parseFloat(str.substring(0, str.indexOf(37))) / 100.0f).r(0) : str.contains(":") ? t6.d.f(str).s(t6.d.f71240k) : dVarB;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:111:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0403  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void l(java.lang.String r18, t6.g r19, java.lang.String r20, t6.b.d r21, androidx.constraintlayout.core.parser.d r22) throws androidx.constraintlayout.core.parser.CLParsingException {
        /*
            Method dump skipped, instruction units count: 1232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t6.b.l(java.lang.String, t6.g, java.lang.String, t6.b$d, androidx.constraintlayout.core.parser.d):void");
    }

    static void m(g gVar, d dVar, androidx.constraintlayout.core.parser.d dVar2) throws CLParsingException {
        ArrayList<String> arrayListN = dVar2.N();
        if (arrayListN == null) {
            return;
        }
        for (String str : arrayListN) {
            androidx.constraintlayout.core.parser.b bVarT = dVar2.t(str);
            ArrayList<String> arrayListB = dVar.b(str);
            if (arrayListB != null && (bVarT instanceof androidx.constraintlayout.core.parser.d)) {
                Iterator<String> it = arrayListB.iterator();
                while (it.hasNext()) {
                    t(gVar, dVar, it.next(), (androidx.constraintlayout.core.parser.d) bVarT);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x01ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void n(java.lang.String r9, t6.g r10, java.lang.String r11, t6.b.d r12, androidx.constraintlayout.core.parser.d r13) throws androidx.constraintlayout.core.parser.CLParsingException {
        /*
            Method dump skipped, instruction units count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t6.b.n(java.lang.String, t6.g, java.lang.String, t6.b$d, androidx.constraintlayout.core.parser.d):void");
    }

    static void o(int i11, g gVar, s6.a aVar) throws CLParsingException {
        androidx.constraintlayout.core.parser.d dVar;
        String strL;
        androidx.constraintlayout.core.parser.b bVarR = aVar.r(1);
        if ((bVarR instanceof androidx.constraintlayout.core.parser.d) && (strL = (dVar = (androidx.constraintlayout.core.parser.d) bVarR).L("id")) != null) {
            p(i11, gVar, strL, dVar);
        }
    }

    static void p(int i11, g gVar, String str, androidx.constraintlayout.core.parser.d dVar) throws CLParsingException {
        String next;
        float f11;
        ArrayList<String> arrayListN = dVar.N();
        if (arrayListN == null) {
            return;
        }
        t6.a aVarD = gVar.d(str);
        if (i11 == 0) {
            gVar.p(str);
        } else {
            gVar.B(str);
        }
        boolean z11 = !gVar.r() || i11 == 0;
        u6.h hVar = (u6.h) aVarD.d();
        Iterator<String> it = arrayListN.iterator();
        float fX = 0.0f;
        boolean z12 = false;
        while (true) {
            boolean z13 = true;
            while (it.hasNext()) {
                next = it.next();
                next.getClass();
                switch (next) {
                    case "percent":
                        s6.a aVarW = dVar.w(next);
                        if (aVarW != null) {
                            if (aVarW.size() > 1) {
                                String strH = aVarW.H(0);
                                f11 = aVarW.getFloat(1);
                                strH.getClass();
                                switch (strH) {
                                    case "end":
                                        z13 = !z11;
                                        fX = f11;
                                        break;
                                    case "left":
                                        z13 = true;
                                        fX = f11;
                                        z12 = true;
                                        break;
                                    case "right":
                                        z13 = false;
                                        fX = f11;
                                        break;
                                    case "start":
                                        z13 = z11;
                                        fX = f11;
                                        break;
                                    default:
                                        fX = f11;
                                        break;
                                }
                            }
                            z12 = true;
                            break;
                        } else {
                            fX = dVar.x(next);
                            z12 = true;
                            z13 = true;
                            break;
                        }
                        break;
                    case "end":
                        fX = w(gVar, dVar.x(next));
                        z13 = !z11;
                        break;
                    case "right":
                        fX = w(gVar, dVar.x(next));
                        z13 = false;
                        break;
                    case "start":
                        fX = w(gVar, dVar.x(next));
                        z13 = z11;
                        break;
                }
            }
            if (z12) {
                if (z13) {
                    hVar.f(fX);
                    return;
                } else {
                    hVar.f(1.0f - fX);
                    return;
                }
            }
            if (z13) {
                hVar.h(Float.valueOf(fX));
                return;
            } else {
                hVar.e(Float.valueOf(fX));
                return;
            }
            fX = w(gVar, dVar.x(next));
        }
    }

    static void q(g gVar, d dVar, s6.a aVar) throws CLParsingException {
        for (int i11 = 0; i11 < aVar.size(); i11++) {
            androidx.constraintlayout.core.parser.b bVarR = aVar.r(i11);
            if (bVarR instanceof s6.a) {
                s6.a aVar2 = (s6.a) bVarR;
                if (aVar2.size() > 1) {
                    String strH = aVar2.H(0);
                    strH.getClass();
                    switch (strH) {
                        case "vGuideline":
                            o(1, gVar, aVar2);
                            break;
                        case "hChain":
                            e(0, gVar, dVar, aVar2);
                            break;
                        case "vChain":
                            e(1, gVar, dVar, aVar2);
                            break;
                        case "hGuideline":
                            o(0, gVar, aVar2);
                            break;
                    }
                }
            }
        }
    }

    private static void r(androidx.constraintlayout.core.parser.b bVar, t6.a aVar) throws CLParsingException {
        if (bVar instanceof androidx.constraintlayout.core.parser.d) {
            androidx.constraintlayout.core.parser.d dVar = (androidx.constraintlayout.core.parser.d) bVar;
            p pVar = new p();
            ArrayList<String> arrayListN = dVar.N();
            if (arrayListN == null) {
                return;
            }
            for (String str : arrayListN) {
                str.getClass();
                switch (str) {
                    case "stagger":
                        pVar.a(600, dVar.x(str));
                        break;
                    case "easing":
                        pVar.c(603, dVar.J(str));
                        break;
                    case "quantize":
                        androidx.constraintlayout.core.parser.b bVarT = dVar.t(str);
                        if (!(bVarT instanceof s6.a)) {
                            pVar.b(610, dVar.B(str));
                            break;
                        } else {
                            s6.a aVar2 = (s6.a) bVarT;
                            int size = aVar2.size();
                            if (size > 0) {
                                pVar.b(610, aVar2.getInt(0));
                                if (size > 1) {
                                    pVar.c(611, aVar2.H(1));
                                    if (size > 2) {
                                        pVar.a(602, aVar2.getFloat(2));
                                    }
                                }
                            }
                            break;
                        }
                        break;
                    case "pathArc":
                        String strJ = dVar.J(str);
                        int iB = b(strJ, "none", "startVertical", "startHorizontal", "flip", "below", "above");
                        if (iB != -1) {
                            pVar.b(607, iB);
                            break;
                        } else {
                            System.err.println(dVar.i() + " pathArc = '" + strJ + "'");
                            break;
                        }
                        break;
                    case "relativeTo":
                        pVar.c(605, dVar.J(str));
                        break;
                }
            }
            aVar.f71206l0 = pVar;
        }
    }

    private static void s(g gVar, d dVar, androidx.constraintlayout.core.parser.d dVar2) throws CLParsingException {
        ArrayList<String> arrayListN = dVar2.N();
        if (arrayListN == null) {
            return;
        }
        for (String str : arrayListN) {
            androidx.constraintlayout.core.parser.b bVarT = dVar2.t(str);
            if (bVarT instanceof s6.b) {
                dVar.e(str, bVarT.d());
            } else if (bVarT instanceof androidx.constraintlayout.core.parser.d) {
                androidx.constraintlayout.core.parser.d dVar3 = (androidx.constraintlayout.core.parser.d) bVarT;
                if (dVar3.M("from") && dVar3.M("to")) {
                    dVar.d(str, dVar.a(dVar3.t("from")), dVar.a(dVar3.t("to")), 1.0f, dVar3.L("prefix"), dVar3.L("postfix"));
                } else if (dVar3.M("from") && dVar3.M("step")) {
                    dVar.c(str, dVar.a(dVar3.t("from")), dVar.a(dVar3.t("step")));
                } else if (dVar3.M("ids")) {
                    s6.a aVarV = dVar3.v("ids");
                    ArrayList<String> arrayList = new ArrayList<>();
                    for (int i11 = 0; i11 < aVarV.size(); i11++) {
                        arrayList.add(aVarV.H(i11));
                    }
                    dVar.f(str, arrayList);
                } else if (dVar3.M("tag")) {
                    dVar.f(str, gVar.k(dVar3.J("tag")));
                }
            }
        }
    }

    static void t(g gVar, d dVar, String str, androidx.constraintlayout.core.parser.d dVar2) throws CLParsingException {
        u(gVar, dVar, gVar.d(str), dVar2);
    }

    static void u(g gVar, d dVar, t6.a aVar, androidx.constraintlayout.core.parser.d dVar2) throws CLParsingException {
        if (aVar.E() == null) {
            aVar.f0(t6.d.h());
        }
        if (aVar.C() == null) {
            aVar.Y(t6.d.h());
        }
        ArrayList<String> arrayListN = dVar2.N();
        if (arrayListN == null) {
            return;
        }
        Iterator<String> it = arrayListN.iterator();
        while (it.hasNext()) {
            a(gVar, dVar, aVar, dVar2, it.next());
        }
    }

    public static void v(@NonNull androidx.constraintlayout.core.parser.d dVar, @NonNull g gVar, @NonNull d dVar2) throws CLParsingException {
        androidx.constraintlayout.core.parser.b bVarT;
        ArrayList<String> arrayListN = dVar.N();
        if (arrayListN == null) {
            return;
        }
        for (String str : arrayListN) {
            bVarT = dVar.t(str);
            str.getClass();
            switch (str) {
                case "Helpers":
                    if (!(bVarT instanceof s6.a)) {
                        break;
                    } else {
                        q(gVar, dVar2, (s6.a) bVarT);
                        break;
                    }
                    break;
                case "Generate":
                    if (!(bVarT instanceof androidx.constraintlayout.core.parser.d)) {
                        break;
                    } else {
                        m(gVar, dVar2, (androidx.constraintlayout.core.parser.d) bVarT);
                        break;
                    }
                    break;
                case "Variables":
                    if (!(bVarT instanceof androidx.constraintlayout.core.parser.d)) {
                        break;
                    } else {
                        s(gVar, dVar2, (androidx.constraintlayout.core.parser.d) bVarT);
                        break;
                    }
                    break;
                default:
                    if (!(bVarT instanceof androidx.constraintlayout.core.parser.d)) {
                        if (bVarT instanceof s6.b) {
                            dVar2.e(str, bVarT.d());
                        }
                        break;
                    } else {
                        androidx.constraintlayout.core.parser.d dVar3 = (androidx.constraintlayout.core.parser.d) bVarT;
                        String strC = c(dVar3);
                        if (strC == null) {
                            t(gVar, dVar2, str, dVar3);
                            break;
                        } else {
                            switch (strC) {
                                case "vGuideline":
                                    p(1, gVar, str, dVar3);
                                    break;
                                case "column":
                                case "row":
                                case "grid":
                                    n(strC, gVar, str, dVar2, dVar3);
                                    break;
                                case "hChain":
                                case "vChain":
                                    f(strC, gVar, str, dVar2, dVar3);
                                    break;
                                case "barrier":
                                    d(gVar, str, dVar3);
                                    break;
                                case "hFlow":
                                case "vFlow":
                                    l(strC, gVar, str, dVar2, dVar3);
                                    break;
                                case "hGuideline":
                                    p(0, gVar, str, dVar3);
                                    break;
                            }
                        }
                    }
                    break;
            }
        }
    }

    private static float w(g gVar, float f11) {
        return gVar.h().a(f11);
    }
}
