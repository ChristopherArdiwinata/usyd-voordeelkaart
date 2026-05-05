package v20;

import g20.d;
import g20.i;

/* JADX INFO: compiled from: PDOptionalContentGroup.java */
/* JADX INFO: loaded from: classes5.dex */
public class a extends com.tom_roush.pdfbox.pdmodel.documentinterchange.markedcontent.b {
    public a(d dVar) {
        super(dVar);
        g20.b bVarF2 = dVar.f2(i.Oa);
        i iVar = i.M7;
        if (bVarF2.equals(iVar)) {
            return;
        }
        throw new IllegalArgumentException("Provided dictionary is not of type '" + iVar + "'");
    }

    public String c() {
        return this.f21656a.m2(i.f31125w7);
    }

    public String toString() {
        return super.toString() + " (" + c() + ")";
    }
}
