package ab;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: compiled from: PackageManagerHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1354a = ra.w.i("PackageManagerHelper");

    private static int a(Context context, String str) {
        return context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, str));
    }

    private static boolean b(int i11, boolean z11) {
        return i11 == 0 ? z11 : i11 == 1;
    }

    public static void c(Context context, Class<?> cls, boolean z11) {
        try {
            if (z11 == b(a(context, cls.getName()), false)) {
                ra.w.e().a(f1354a, "Skipping component enablement for " + cls.getName());
                return;
            }
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z11 ? 1 : 2, 1);
            ra.w wVarE = ra.w.e();
            String str = f1354a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cls.getName());
            sb2.append(" ");
            sb2.append(z11 ? "enabled" : "disabled");
            wVarE.a(str, sb2.toString());
        } catch (Exception e11) {
            ra.w wVarE2 = ra.w.e();
            String str2 = f1354a;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(cls.getName());
            sb3.append("could not be ");
            sb3.append(z11 ? "enabled" : "disabled");
            wVarE2.b(str2, sb3.toString(), e11);
        }
    }
}
