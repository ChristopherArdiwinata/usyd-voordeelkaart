package f20;

import com.tom_roush.pdfbox.contentstream.operator.MissingOperandException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MoveTextSetLeading.java */
/* JADX INFO: loaded from: classes5.dex */
public class d extends e20.c {
    @Override // e20.c
    public String b() {
        return com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.B;
    }

    @Override // e20.c
    public void c(e20.b bVar, List<g20.b> list) throws IOException {
        if (list.size() < 2) {
            throw new MissingOperandException(bVar, list);
        }
        g20.b bVar2 = list.get(1);
        if (bVar2 instanceof g20.k) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new g20.f(-((g20.k) bVar2).r0()));
            this.f24709a.r("TL", arrayList);
            this.f24709a.r("Td", list);
        }
    }
}
