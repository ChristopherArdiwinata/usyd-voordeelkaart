package com.tom_roush.pdfbox.pdmodel.documentinterchange.logicalstructure;

import android.util.Log;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: PDStructureTreeRoot.java */
/* JADX INFO: loaded from: classes5.dex */
public class i extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f21648b = "StructTreeRoot";

    public i() {
        super(f21648b);
    }

    public void A(Map<String, String> map) {
        g20.d dVar = new g20.d();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dVar.D2(entry.getKey(), entry.getValue());
        }
        d0().x2(g20.i.f31021m9, dVar);
    }

    public l20.e<g> q() {
        g20.b bVarU1 = d0().U1(g20.i.Z5);
        if (bVarU1 instanceof g20.d) {
            return new k20.g((g20.d) bVarU1);
        }
        return null;
    }

    public g20.b r() {
        return d0().U1(g20.i.f31136x6);
    }

    @Deprecated
    public g20.a s() {
        g20.d dVarD0 = d0();
        g20.i iVar = g20.i.f31136x6;
        g20.b bVarU1 = dVarD0.U1(iVar);
        if (!(bVarU1 instanceof g20.d)) {
            if (bVarU1 instanceof g20.a) {
                return (g20.a) bVarU1;
            }
            return null;
        }
        g20.b bVarU12 = ((g20.d) bVarU1).U1(iVar);
        if (bVarU12 instanceof g20.a) {
            return (g20.a) bVarU12;
        }
        return null;
    }

    public l20.f t() {
        g20.b bVarU1 = d0().U1(g20.i.f31106u8);
        if (bVarU1 instanceof g20.d) {
            return new l20.f((g20.d) bVarU1, f.class);
        }
        return null;
    }

    public int u() {
        return d0().b2(g20.i.f31116v8);
    }

    public Map<String, Object> v() {
        g20.b bVarU1 = d0().U1(g20.i.f31021m9);
        if (bVarU1 instanceof g20.d) {
            try {
                return l20.b.b((g20.d) bVarU1);
            } catch (IOException e11) {
                Log.e("PdfBox-Android", e11.getMessage(), e11);
            }
        }
        return new HashMap();
    }

    public void w(l20.e<g> eVar) {
        d0().y2(g20.i.Z5, eVar);
    }

    public void x(g20.b bVar) {
        d0().x2(g20.i.f31136x6, bVar);
    }

    public void y(l20.f fVar) {
        d0().y2(g20.i.f31106u8, fVar);
    }

    public void z(int i11) {
        d0().v2(g20.i.f31116v8, i11);
    }

    public i(g20.d dVar) {
        super(dVar);
    }
}
