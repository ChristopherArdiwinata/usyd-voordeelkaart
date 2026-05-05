package f20;

import com.tom_roush.pdfbox.contentstream.operator.MissingOperandException;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: ShowTextLineAndSpace.java */
/* JADX INFO: loaded from: classes5.dex */
public class p extends e20.c {
    @Override // e20.c
    public String b() {
        return "\"";
    }

    @Override // e20.c
    public void c(e20.b bVar, List<g20.b> list) throws IOException {
        if (list.size() < 3) {
            throw new MissingOperandException(bVar, list);
        }
        this.f24709a.r("Tw", list.subList(0, 1));
        this.f24709a.r("Tc", list.subList(1, 2));
        this.f24709a.r("'", list.subList(2, 3));
    }
}
