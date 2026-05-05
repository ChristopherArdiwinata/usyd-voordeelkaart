package f20;

import android.util.Log;
import com.tom_roush.pdfbox.contentstream.operator.MissingOperandException;
import java.io.IOException;
import java.util.List;
import o20.q;

/* JADX INFO: compiled from: SetFontAndSize.java */
/* JADX INFO: loaded from: classes5.dex */
public class g extends e20.c {
    @Override // e20.c
    public String b() {
        return "Tf";
    }

    @Override // e20.c
    public void c(e20.b bVar, List<g20.b> list) throws IOException {
        if (list.size() < 2) {
            throw new MissingOperandException(bVar, list);
        }
        g20.b bVar2 = list.get(0);
        g20.b bVar3 = list.get(1);
        if ((bVar2 instanceof g20.i) && (bVar3 instanceof g20.k)) {
            g20.i iVar = (g20.i) bVar2;
            this.f24709a.h().c().n(((g20.k) bVar3).r0());
            q qVarD = this.f24709a.j().d(iVar);
            if (qVarD == null) {
                Log.w("PdfBox-Android", "font '" + iVar.A0() + "' not found in resources");
            }
            this.f24709a.h().c().m(qVarD);
        }
    }
}
