package u20;

import g20.g;
import g20.i;
import g20.n;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import k20.f;
import l20.c;
import l20.h;
import q20.d;
import s20.b;

/* JADX INFO: compiled from: PDImageXObject.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends d implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f74993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f74994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f74995d;

    public a(h hVar, f fVar) throws Throwable {
        g gVarA;
        super(hVar, i.f30952g6);
        this.f74994c = Integer.MAX_VALUE;
        this.f74995d = fVar;
        List<i> listC = hVar.c();
        if (listC == null || listC.isEmpty() || !i.f31114v6.equals(listC.get(listC.size() - 1))) {
            return;
        }
        List listAsList = Arrays.asList(i.f31078rb, i.P5, i.f31081s3);
        n nVarD0 = hVar.d0();
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            if (!nVarD0.A0((i) it.next())) {
                try {
                    gVarA = hVar.a();
                } catch (Throwable th2) {
                    th = th2;
                    gVarA = null;
                }
                try {
                    h20.i iVarF = gVarA.f();
                    hVar.d0().r0(iVarF.b());
                    this.f74993b = iVarF.a();
                    i20.a.b(gVarA);
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    i20.a.b(gVarA);
                    throw th;
                }
            }
        }
    }
}
