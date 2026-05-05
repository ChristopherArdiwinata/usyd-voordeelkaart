package r1;

import java.util.ArrayList;

/* JADX INFO: compiled from: TargetUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class z0 {
    public static String a(int i11) {
        ArrayList arrayList = new ArrayList();
        if ((i11 & 4) != 0) {
            arrayList.add("IMAGE_CAPTURE");
        }
        if ((i11 & 1) != 0) {
            arrayList.add("PREVIEW");
        }
        if ((i11 & 2) != 0) {
            arrayList.add("VIDEO_CAPTURE");
        }
        return a.p0.a("|", arrayList);
    }

    public static int b(int i11) {
        int i12 = 0;
        while (i11 != 0) {
            i12 += i11 & 1;
            i11 >>= 1;
        }
        return i12;
    }

    public static boolean c(int i11, int i12) {
        return (i11 & i12) == i12;
    }
}
