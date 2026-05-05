package f20;

import com.tom_roush.pdfbox.contentstream.operator.MissingOperandException;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: SetCharSpacing.java */
/* JADX INFO: loaded from: classes5.dex */
public class f extends e20.c {
    @Override // e20.c
    public String b() {
        return "Tc";
    }

    @Override // e20.c
    public void c(e20.b bVar, List<g20.b> list) throws IOException {
        if (list.isEmpty()) {
            throw new MissingOperandException(bVar, list);
        }
        g20.b bVar2 = list.get(list.size() - 1);
        if (bVar2 instanceof g20.k) {
            this.f24709a.h().c().l(((g20.k) bVar2).r0());
        }
    }
}
