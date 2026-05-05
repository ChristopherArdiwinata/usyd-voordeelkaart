package f20;

import java.util.List;

/* JADX INFO: compiled from: SetWordSpacing.java */
/* JADX INFO: loaded from: classes5.dex */
public class l extends e20.c {
    @Override // e20.c
    public String b() {
        return "Tw";
    }

    @Override // e20.c
    public void c(e20.b bVar, List<g20.b> list) {
        if (list.isEmpty()) {
            return;
        }
        g20.b bVar2 = list.get(0);
        if (bVar2 instanceof g20.k) {
            this.f24709a.h().c().t(((g20.k) bVar2).r0());
        }
    }
}
