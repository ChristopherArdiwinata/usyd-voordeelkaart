package e20;

import android.util.Log;
import com.tom_roush.pdfbox.contentstream.operator.MissingOperandException;
import g20.i;
import java.io.IOException;
import java.util.List;
import q20.d;

/* JADX INFO: compiled from: DrawObject.java */
/* JADX INFO: loaded from: classes5.dex */
public class a extends c {
    @Override // e20.c
    public String b() {
        return "Do";
    }

    @Override // e20.c
    public void c(b bVar, List<g20.b> list) throws IOException {
        if (list.isEmpty()) {
            throw new MissingOperandException(bVar, list);
        }
        g20.b bVar2 = list.get(0);
        if (bVar2 instanceof i) {
            i iVar = (i) bVar2;
            if (this.f24709a.j().j(iVar)) {
                return;
            }
            d dVarG = this.f24709a.j().g(iVar);
            if (dVarG instanceof t20.a) {
                try {
                    this.f24709a.m();
                    if (this.f24709a.i() > 50) {
                        Log.e("PdfBox-Android", "recursion is too deep, skipping form XObject");
                    } else if (dVarG instanceof t20.b) {
                        this.f24709a.J((t20.b) dVarG);
                    } else {
                        this.f24709a.D((t20.a) dVarG);
                    }
                } finally {
                    this.f24709a.e();
                }
            }
        }
    }
}
