package p20;

import java.util.Map;

/* JADX INFO: compiled from: Type1Encoding.java */
/* JADX INFO: loaded from: classes5.dex */
public class j extends c {
    public j() {
    }

    public static j h(v10.b bVar) {
        Map<Integer, String> mapB = bVar.b();
        j jVar = new j();
        for (Map.Entry<Integer, String> entry : mapB.entrySet()) {
            jVar.a(entry.getKey().intValue(), entry.getValue());
        }
        return jVar;
    }

    @Override // l20.c
    public g20.b d0() {
        return null;
    }

    public j(s10.e eVar) {
        for (s10.b bVar : eVar.j()) {
            a(bVar.b(), bVar.c());
        }
    }
}
