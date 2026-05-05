package com.tom_roush.pdfbox.pdmodel.documentinterchange.logicalstructure;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: PDStructureNode.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h implements l20.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g20.d f21647a;

    protected h(String str) {
        g20.d dVar = new g20.d();
        this.f21647a = dVar;
        dVar.C2(g20.i.Oa, str);
    }

    public static h d(g20.d dVar) {
        String strI2 = dVar.i2(g20.i.Oa);
        if ("StructTreeRoot".equals(strI2)) {
            return new i(dVar);
        }
        if (strI2 == null || g.f21646b.equals(strI2)) {
            return new g(dVar);
        }
        throw new IllegalArgumentException("Dictionary must not include a Type entry with a value that is neither StructTreeRoot nor StructElem.");
    }

    private l20.c f(g20.d dVar) {
        String strI2 = dVar.i2(g20.i.Oa);
        if (strI2 == null || g.f21646b.equals(strI2)) {
            return new g(dVar);
        }
        if (e.f21643b.equals(strI2)) {
            return new e(dVar);
        }
        if (d.f21641b.equals(strI2)) {
            return new d(dVar);
        }
        return null;
    }

    public void a(g gVar) {
        c(gVar);
        gVar.c0(this);
    }

    protected void b(g20.b bVar) {
        if (bVar == null) {
            return;
        }
        g20.d dVarD0 = d0();
        g20.i iVar = g20.i.f31136x6;
        g20.b bVarU1 = dVarD0.U1(iVar);
        if (bVarU1 == null) {
            d0().x2(iVar, bVar);
            return;
        }
        if (bVarU1 instanceof g20.a) {
            ((g20.a) bVarU1).A0(bVar);
            return;
        }
        g20.a aVar = new g20.a();
        aVar.A0(bVarU1);
        aVar.A0(bVar);
        d0().x2(iVar, aVar);
    }

    protected void c(l20.c cVar) {
        if (cVar == null) {
            return;
        }
        b(cVar.d0());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected java.lang.Object e(g20.b r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof g20.d
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r4
            g20.d r0 = (g20.d) r0
            goto L1c
        L9:
            boolean r0 = r4 instanceof g20.l
            if (r0 == 0) goto L1b
            r0 = r4
            g20.l r0 = (g20.l) r0
            g20.b r0 = r0.W0()
            boolean r2 = r0 instanceof g20.d
            if (r2 == 0) goto L1b
            g20.d r0 = (g20.d) r0
            goto L1c
        L1b:
            r0 = r1
        L1c:
            if (r0 == 0) goto L23
            l20.c r4 = r3.f(r0)
            return r4
        L23:
            boolean r0 = r4 instanceof g20.h
            if (r0 == 0) goto L32
            g20.h r4 = (g20.h) r4
            int r4 = r4.D0()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            return r4
        L32:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tom_roush.pdfbox.pdmodel.documentinterchange.logicalstructure.h.e(g20.b):java.lang.Object");
    }

    @Override // l20.c
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public g20.d d0() {
        return this.f21647a;
    }

    public List<Object> h() {
        ArrayList arrayList = new ArrayList();
        g20.b bVarU1 = d0().U1(g20.i.f31136x6);
        if (bVarU1 instanceof g20.a) {
            Iterator<g20.b> it = ((g20.a) bVarU1).iterator();
            while (it.hasNext()) {
                Object objE = e(it.next());
                if (objE != null) {
                    arrayList.add(objE);
                }
            }
        } else {
            Object objE2 = e(bVarU1);
            if (objE2 != null) {
                arrayList.add(objE2);
            }
        }
        return arrayList;
    }

    public String i() {
        return d0().i2(g20.i.Oa);
    }

    public void j(g gVar, Object obj) {
        l(gVar, obj);
    }

    protected void k(g20.b bVar, Object obj) {
        if (bVar == null || obj == null) {
            return;
        }
        g20.d dVarD0 = d0();
        g20.i iVar = g20.i.f31136x6;
        g20.b bVarU1 = dVarD0.U1(iVar);
        if (bVarU1 == null) {
            return;
        }
        g20.b bVarD0 = obj instanceof l20.c ? ((l20.c) obj).d0() : null;
        if (bVarU1 instanceof g20.a) {
            g20.a aVar = (g20.a) bVarU1;
            aVar.r0(aVar.S1(bVarD0), bVar.d0());
            return;
        }
        boolean zEquals = bVarU1.equals(bVarD0);
        if (!zEquals && (bVarU1 instanceof g20.l)) {
            zEquals = ((g20.l) bVarU1).W0().equals(bVarD0);
        }
        if (zEquals) {
            g20.a aVar2 = new g20.a();
            aVar2.A0(bVar);
            aVar2.A0(bVarD0);
            d0().x2(iVar, aVar2);
        }
    }

    protected void l(l20.c cVar, Object obj) {
        if (cVar == null) {
            return;
        }
        k(cVar.d0(), obj);
    }

    public boolean m(g gVar) {
        boolean zO = o(gVar);
        if (zO) {
            gVar.c0(null);
        }
        return zO;
    }

    protected boolean n(g20.b bVar) {
        if (bVar == null) {
            return false;
        }
        g20.d dVarD0 = d0();
        g20.i iVar = g20.i.f31136x6;
        g20.b bVarU1 = dVarD0.U1(iVar);
        if (bVarU1 == null) {
            return false;
        }
        if (bVarU1 instanceof g20.a) {
            g20.a aVar = (g20.a) bVarU1;
            boolean zV1 = aVar.V1(bVar);
            if (aVar.size() == 1) {
                d0().x2(iVar, aVar.R1(0));
            }
            return zV1;
        }
        boolean zEquals = bVarU1.equals(bVar);
        if (!zEquals && (bVarU1 instanceof g20.l)) {
            zEquals = ((g20.l) bVarU1).W0().equals(bVar);
        }
        if (!zEquals) {
            return false;
        }
        d0().x2(iVar, null);
        return true;
    }

    protected boolean o(l20.c cVar) {
        if (cVar == null) {
            return false;
        }
        return n(cVar.d0());
    }

    public void p(List<Object> list) {
        d0().x2(g20.i.f31136x6, l20.a.b(list));
    }

    protected h(g20.d dVar) {
        this.f21647a = dVar;
    }
}
