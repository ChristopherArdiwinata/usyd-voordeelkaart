package com.tom_roush.pdfbox.contentstream.operator.state;

import android.util.Log;
import com.tom_roush.pdfbox.contentstream.operator.MissingOperandException;
import g20.i;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: SetGraphicsStateParameters.java */
/* JADX INFO: loaded from: classes5.dex */
public class d extends e20.c {
    @Override // e20.c
    public String b() {
        return "gs";
    }

    @Override // e20.c
    public void c(e20.b bVar, List<g20.b> list) throws IOException {
        if (list.isEmpty()) {
            throw new MissingOperandException(bVar, list);
        }
        g20.b bVar2 = list.get(0);
        if (bVar2 instanceof i) {
            i iVar = (i) bVar2;
            w20.a aVarC = this.f24709a.j().c(iVar);
            if (aVarC != null) {
                aVarC.a(this.f24709a.h());
                return;
            }
            Log.e("PdfBox-Android", "name for 'gs' operator not found in resources: /" + iVar.A0());
        }
    }
}
