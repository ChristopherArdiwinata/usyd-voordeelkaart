package v20;

import g20.d;
import g20.i;

/* JADX INFO: compiled from: PDOptionalContentMembershipDictionary.java */
/* JADX INFO: loaded from: classes5.dex */
public class b extends com.tom_roush.pdfbox.pdmodel.documentinterchange.markedcontent.b {
    public b(d dVar) {
        super(dVar);
        g20.b bVarF2 = dVar.f2(i.Oa);
        i iVar = i.O7;
        if (bVarF2.equals(iVar)) {
            return;
        }
        throw new IllegalArgumentException("Provided dictionary is not of type '" + iVar + "'");
    }
}
