package f20;

import android.util.Log;
import com.tom_roush.pdfbox.contentstream.operator.MissingOperandException;
import java.util.List;

/* JADX INFO: compiled from: MoveText.java */
/* JADX INFO: loaded from: classes5.dex */
public class c extends e20.c {
    @Override // e20.c
    public String b() {
        return "Td";
    }

    @Override // e20.c
    public void c(e20.b bVar, List<g20.b> list) throws MissingOperandException {
        if (list.size() < 2) {
            throw new MissingOperandException(bVar, list);
        }
        a30.c cVarK = this.f24709a.k();
        if (cVarK == null) {
            Log.w("PdfBox-Android", "TextLineMatrix is null, " + b() + " operator will be ignored");
            return;
        }
        g20.b bVar2 = list.get(0);
        g20.b bVar3 = list.get(1);
        if ((bVar2 instanceof g20.k) && (bVar3 instanceof g20.k)) {
            cVarK.c(new a30.c(1.0f, 0.0f, 0.0f, 1.0f, ((g20.k) bVar2).r0(), ((g20.k) bVar3).r0()));
            this.f24709a.C(cVarK.clone());
        }
    }
}
