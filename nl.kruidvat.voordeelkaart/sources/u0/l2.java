package u0;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Camera2EncoderProfilesProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class l2 implements i1.c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f74526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f74527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f74528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Integer, Object> f74529d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i1.d2 f74530e;

    public l2(String str, i1.d2 d2Var) {
        boolean z11;
        int i11;
        this.f74527b = str;
        try {
            i11 = Integer.parseInt(str);
            z11 = true;
        } catch (NumberFormatException unused) {
            b1.y0.l("Camera2EncoderProfilesProvider", "Camera id is not an integer: " + str + ", unable to create Camera2EncoderProfilesProvider");
            z11 = false;
            i11 = -1;
        }
        this.f74526a = z11;
        this.f74528c = i11;
        this.f74530e = d2Var;
    }
}
