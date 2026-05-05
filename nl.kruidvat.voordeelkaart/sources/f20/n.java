package f20;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: ShowTextAdjusted.java */
/* JADX INFO: loaded from: classes5.dex */
public class n extends e20.c {
    @Override // e20.c
    public String b() {
        return "TJ";
    }

    @Override // e20.c
    public void c(e20.b bVar, List<g20.b> list) throws IOException {
        if (list.isEmpty()) {
            return;
        }
        g20.b bVar2 = list.get(0);
        if ((bVar2 instanceof g20.a) && this.f24709a.l() != null) {
            this.f24709a.I((g20.a) bVar2);
        }
    }
}
