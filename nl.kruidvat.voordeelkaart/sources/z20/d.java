package z20;

import java.util.Comparator;

/* JADX INFO: compiled from: TextPositionComparator.java */
/* JADX INFO: loaded from: classes5.dex */
public class d implements Comparator<c> {
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(c cVar, c cVar2) {
        int iCompare = Float.compare(cVar.d(), cVar2.d());
        if (iCompare != 0) {
            return iCompare;
        }
        float fP = cVar.p();
        float fP2 = cVar2.p();
        float fS = cVar.s();
        float fS2 = cVar2.s();
        return (((double) Math.abs(fS - fS2)) < 0.1d || (fS2 >= fS - cVar.h() && fS2 <= fS) || (fS >= fS2 - cVar2.h() && fS <= fS2)) ? Float.compare(fP, fP2) : fS < fS2 ? -1 : 1;
    }
}
