package f20;

import com.tom_roush.pdfbox.contentstream.operator.MissingOperandException;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: SetTextRenderingMode.java */
/* JADX INFO: loaded from: classes5.dex */
public class j extends e20.c {
    @Override // e20.c
    public String b() {
        return "Tr";
    }

    @Override // e20.c
    public void c(e20.b bVar, List<g20.b> list) throws IOException {
        int iD0;
        if (list.isEmpty()) {
            throw new MissingOperandException(bVar, list);
        }
        g20.b bVar2 = list.get(0);
        if ((bVar2 instanceof g20.k) && (iD0 = ((g20.k) bVar2).D0()) >= 0 && iD0 < w20.f.values().length) {
            this.f24709a.h().c().r(w20.f.a(iD0));
        }
    }
}
