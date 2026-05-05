package w50;

import java.util.Comparator;
import p40.k1;
import p40.y0;
import p40.z;

/* JADX INFO: compiled from: MemberComparator.java */
/* JADX INFO: loaded from: classes5.dex */
public class l implements Comparator<p40.m> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f83016a = new l();

    private l() {
    }

    private static Integer b(p40.m mVar, p40.m mVar2) {
        int iC = c(mVar2) - c(mVar);
        if (iC != 0) {
            return Integer.valueOf(iC);
        }
        if (i.B(mVar) && i.B(mVar2)) {
            return 0;
        }
        int iCompareTo = mVar.getName().compareTo(mVar2.getName());
        if (iCompareTo != 0) {
            return Integer.valueOf(iCompareTo);
        }
        return null;
    }

    private static int c(p40.m mVar) {
        if (i.B(mVar)) {
            return 8;
        }
        if (mVar instanceof p40.l) {
            return 7;
        }
        if (mVar instanceof y0) {
            return ((y0) mVar).M() == null ? 6 : 5;
        }
        if (mVar instanceof z) {
            return ((z) mVar).M() == null ? 4 : 3;
        }
        if (mVar instanceof p40.e) {
            return 2;
        }
        return mVar instanceof k1 ? 1 : 0;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(p40.m mVar, p40.m mVar2) {
        Integer numB = b(mVar, mVar2);
        if (numB != null) {
            return numB.intValue();
        }
        return 0;
    }
}
