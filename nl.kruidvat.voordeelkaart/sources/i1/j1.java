package i1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: LensFacingCameraFilter.java */
/* JADX INFO: loaded from: classes.dex */
public class j1 implements b1.n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f35886b;

    public j1(int i11) {
        this.f35886b = i11;
    }

    @Override // b1.n
    public List<b1.p> b(List<b1.p> list) {
        ArrayList arrayList = new ArrayList();
        for (b1.p pVar : list) {
            n7.g.b(pVar instanceof d0, "The camera info doesn't contain internal implementation.");
            if (pVar.h() == this.f35886b) {
                arrayList.add(pVar);
            }
        }
        return arrayList;
    }

    public int c() {
        return this.f35886b;
    }
}
