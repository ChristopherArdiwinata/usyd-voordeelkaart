package u0;

/* JADX INFO: compiled from: LensFacingUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class g4 {
    public static int a(int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = 1;
        if (i11 != 1) {
            i12 = 2;
            if (i11 != 2) {
                b1.y0.l("LensFacingUtil", "The given lens facing integer: " + i11 + " can not be recognized.");
                return -1;
            }
        }
        return i12;
    }
}
