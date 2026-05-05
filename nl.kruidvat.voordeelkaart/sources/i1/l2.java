package i1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: SurfaceCombination.java */
/* JADX INFO: loaded from: classes.dex */
public final class l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<SurfaceConfig> f35917a;

    public l2() {
        this.f35917a = new ArrayList();
    }

    private static void b(List<int[]> list, int i11, int[] iArr, int i12) {
        if (i12 >= iArr.length) {
            list.add((int[]) iArr.clone());
            return;
        }
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = 0;
            while (true) {
                if (i14 >= i12) {
                    iArr[i12] = i13;
                    b(list, i11, iArr, i12 + 1);
                    break;
                } else if (i13 == iArr[i14]) {
                    break;
                } else {
                    i14++;
                }
            }
        }
    }

    private List<int[]> c(int i11) {
        ArrayList arrayList = new ArrayList();
        b(arrayList, i11, new int[i11], 0);
        return arrayList;
    }

    public boolean a(SurfaceConfig surfaceConfig) {
        return this.f35917a.add(surfaceConfig);
    }

    public List<SurfaceConfig> d(List<SurfaceConfig> list) {
        int i11;
        if (list.isEmpty()) {
            return new ArrayList();
        }
        if (list.size() != this.f35917a.size()) {
            return null;
        }
        List<int[]> listC = c(this.f35917a.size());
        SurfaceConfig[] surfaceConfigArr = new SurfaceConfig[list.size()];
        Iterator<int[]> it = listC.iterator();
        while (true) {
            i11 = 0;
            if (!it.hasNext()) {
                break;
            }
            int[] next = it.next();
            boolean zJ = true;
            while (i11 < this.f35917a.size()) {
                if (next[i11] < list.size()) {
                    zJ &= this.f35917a.get(i11).j(list.get(next[i11]));
                    if (!zJ) {
                        break;
                    }
                    surfaceConfigArr[next[i11]] = this.f35917a.get(i11);
                }
                i11++;
            }
            if (zJ) {
                i11 = 1;
                break;
            }
        }
        if (i11 != 0) {
            return Arrays.asList(surfaceConfigArr);
        }
        return null;
    }

    public l2(SurfaceConfig... surfaceConfigArr) {
        ArrayList arrayList = new ArrayList();
        this.f35917a = arrayList;
        Collections.addAll(arrayList, surfaceConfigArr);
    }
}
