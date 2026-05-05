package zx;

import java.util.ArrayList;
import zx.n;

/* JADX INFO: compiled from: Simplify.java */
/* JADX INFO: loaded from: classes4.dex */
class o {

    /* JADX INFO: compiled from: Simplify.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f93799a;

        static {
            int[] iArr = new int[n.b.values().length];
            f93799a = iArr;
            try {
                iArr[n.b.CAPTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93799a[n.b.CONCAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f93799a[n.b.ALTERNATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f93799a[n.b.STAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f93799a[n.b.PLUS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f93799a[n.b.QUEST.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f93799a[n.b.REPEAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    static n a(n nVar) {
        ArrayList arrayList;
        if (nVar == null) {
            return null;
        }
        int i11 = 0;
        switch (a.f93799a[nVar.f93789a.ordinal()]) {
            case 1:
            case 2:
            case 3:
                n nVar2 = nVar;
                int i12 = 0;
                while (true) {
                    n[] nVarArr = nVar.f93791c;
                    if (i12 >= nVarArr.length) {
                        return nVar2;
                    }
                    n nVar3 = nVarArr[i12];
                    n nVarA = a(nVar3);
                    if (nVar2 == nVar && nVarA != nVar3) {
                        nVar2 = new n(nVar);
                        nVar2.f93792d = null;
                        n[] nVarArr2 = nVar.f93791c;
                        nVar2.f93791c = j.M(nVarArr2, 0, nVarArr2.length);
                    }
                    if (nVar2 != nVar) {
                        nVar2.f93791c[i12] = nVarA;
                    }
                    i12++;
                }
                break;
            case 4:
            case 5:
            case 6:
                return b(nVar.f93789a, nVar.f93790b, a(nVar.f93791c[0]), nVar);
            case 7:
                if (nVar.f93793e == 0 && nVar.f93794f == 0) {
                    return new n(n.b.EMPTY_MATCH);
                }
                n nVarA2 = a(nVar.f93791c[0]);
                int i13 = nVar.f93794f;
                if (i13 == -1) {
                    int i14 = nVar.f93793e;
                    if (i14 == 0) {
                        return b(n.b.STAR, nVar.f93790b, nVarA2, null);
                    }
                    if (i14 == 1) {
                        return b(n.b.PLUS, nVar.f93790b, nVarA2, null);
                    }
                    n nVar4 = new n(n.b.CONCAT);
                    ArrayList arrayList2 = new ArrayList();
                    while (i11 < nVar.f93793e - 1) {
                        arrayList2.add(nVarA2);
                        i11++;
                    }
                    arrayList2.add(b(n.b.PLUS, nVar.f93790b, nVarA2, null));
                    nVar4.f93791c = (n[]) arrayList2.toArray(new n[arrayList2.size()]);
                    return nVar4;
                }
                int i15 = nVar.f93793e;
                if (i15 == 1 && i13 == 1) {
                    return nVarA2;
                }
                if (i15 > 0) {
                    arrayList = new ArrayList();
                    while (i11 < nVar.f93793e) {
                        arrayList.add(nVarA2);
                        i11++;
                    }
                } else {
                    arrayList = null;
                }
                if (nVar.f93794f > nVar.f93793e) {
                    n nVarB = b(n.b.QUEST, nVar.f93790b, nVarA2, null);
                    for (int i16 = nVar.f93793e + 1; i16 < nVar.f93794f; i16++) {
                        n nVar5 = new n(n.b.CONCAT);
                        nVar5.f93791c = new n[]{nVarA2, nVarB};
                        nVarB = b(n.b.QUEST, nVar.f93790b, nVar5, null);
                    }
                    if (arrayList == null) {
                        return nVarB;
                    }
                    arrayList.add(nVarB);
                }
                if (arrayList == null) {
                    return new n(n.b.NO_MATCH);
                }
                n nVar6 = new n(n.b.CONCAT);
                nVar6.f93791c = (n[]) arrayList.toArray(new n[arrayList.size()]);
                return nVar6;
            default:
                return nVar;
        }
    }

    private static n b(n.b bVar, int i11, n nVar, n nVar2) {
        n.b bVar2 = nVar.f93789a;
        if (bVar2 == n.b.EMPTY_MATCH || (bVar == bVar2 && (i11 & 32) == (nVar.f93790b & 32))) {
            return nVar;
        }
        if (nVar2 != null && nVar2.f93789a == bVar && (nVar2.f93790b & 32) == (i11 & 32) && nVar == nVar2.f93791c[0]) {
            return nVar2;
        }
        n nVar3 = new n(bVar);
        nVar3.f93790b = i11;
        nVar3.f93791c = new n[]{nVar};
        return nVar3;
    }
}
