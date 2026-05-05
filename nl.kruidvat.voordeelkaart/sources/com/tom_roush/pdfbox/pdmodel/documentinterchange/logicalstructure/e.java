package com.tom_roush.pdfbox.pdmodel.documentinterchange.logicalstructure;

import g20.n;
import java.io.IOException;

/* JADX INFO: compiled from: PDObjectReference.java */
/* JADX INFO: loaded from: classes5.dex */
public class e implements l20.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f21643b = "OBJR";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g20.d f21644a;

    public e() {
        g20.d dVar = new g20.d();
        this.f21644a = dVar;
        dVar.C2(g20.i.Oa, f21643b);
    }

    @Override // l20.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public g20.d d0() {
        return this.f21644a;
    }

    public l20.c b() {
        q20.d dVarE;
        g20.b bVarU1 = d0().U1(g20.i.J7);
        if (!(bVarU1 instanceof g20.d)) {
            return null;
        }
        try {
            if ((bVarU1 instanceof n) && (dVarE = q20.d.e(bVarU1, null)) != null) {
                return dVarE;
            }
            g20.d dVar = (g20.d) bVarU1;
            x20.a aVarA = x20.a.a(bVarU1);
            if (aVarA instanceof x20.k) {
                if (g20.i.F.equals(dVar.U1(g20.i.Oa))) {
                }
            }
            return aVarA;
        } catch (IOException unused) {
        }
        return null;
    }

    public void c(q20.d dVar) {
        d0().y2(g20.i.J7, dVar);
    }

    public void d(x20.a aVar) {
        d0().y2(g20.i.J7, aVar);
    }

    public e(g20.d dVar) {
        this.f21644a = dVar;
    }
}
