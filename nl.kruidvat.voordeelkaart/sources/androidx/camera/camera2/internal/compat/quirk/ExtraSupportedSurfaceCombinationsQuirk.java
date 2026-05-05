package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import com.adjust.sdk.Constants;
import i1.SurfaceConfig;
import i1.l2;
import i1.z1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ExtraSupportedSurfaceCombinationsQuirk implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l2 f3791a = d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l2 f3792b = e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<String> f3793c = new HashSet(Arrays.asList("PIXEL 6", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO", "PIXEL 9", "PIXEL 9 PRO", "PIXEL 9 PRO XL", "PIXEL 9 PRO FOLD"));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<String> f3794d = new HashSet(Arrays.asList("SM-S921", "SC-51E", "SCG25", "SM-S926", "SM-S928", "SC-52E", "SCG26", "SM-S931", "SM-S936", "SM-S937", "SM-S938", "SCG31", "SCG32", "SC-51F", "SC-52F"));

    private static l2 d() {
        l2 l2Var = new l2();
        SurfaceConfig.d dVar = SurfaceConfig.d.YUV;
        l2Var.a(SurfaceConfig.c(dVar, SurfaceConfig.b.VGA));
        l2Var.a(SurfaceConfig.c(SurfaceConfig.d.PRIV, SurfaceConfig.b.PREVIEW));
        l2Var.a(SurfaceConfig.c(dVar, SurfaceConfig.b.MAXIMUM));
        return l2Var;
    }

    private static l2 e() {
        l2 l2Var = new l2();
        SurfaceConfig.d dVar = SurfaceConfig.d.PRIV;
        l2Var.a(SurfaceConfig.c(dVar, SurfaceConfig.b.PREVIEW));
        l2Var.a(SurfaceConfig.c(dVar, SurfaceConfig.b.VGA));
        l2Var.a(SurfaceConfig.c(SurfaceConfig.d.YUV, SurfaceConfig.b.MAXIMUM));
        return l2Var;
    }

    private List<l2> g(String str) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("1")) {
            arrayList.add(f3791a);
        }
        return arrayList;
    }

    private static boolean h() {
        String str = Build.DEVICE;
        return "heroqltevzw".equalsIgnoreCase(str) || "heroqltetmo".equalsIgnoreCase(str);
    }

    static boolean i() {
        return h() || j() || k();
    }

    private static boolean j() {
        if (!"google".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        return f3793c.contains(Build.MODEL.toUpperCase(Locale.US));
    }

    private static boolean k() {
        if (!Constants.REFERRER_API_SAMSUNG.equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        String upperCase = Build.MODEL.toUpperCase(Locale.US);
        Iterator<String> it = f3794d.iterator();
        while (it.hasNext()) {
            if (upperCase.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    public List<l2> f(String str) {
        return h() ? g(str) : (j() || k()) ? Collections.singletonList(f3792b) : Collections.EMPTY_LIST;
    }
}
