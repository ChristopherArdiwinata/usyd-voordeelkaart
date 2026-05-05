package a;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.cyberfend.cyfsecurity.CircleProgressBar;

/* JADX INFO: loaded from: classes.dex */
public class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f283a = "o0";

    public static void a(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(CircleProgressBar.h("zjr!LBMFCH\u000e}iPOBD\u0017HEK[YIW_SJE"), 0);
        if (sharedPreferences.contains(str)) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.remove(str);
            editorEdit.apply();
        }
    }

    public static String b() {
        return String.valueOf(System.currentTimeMillis());
    }

    public static String c(Application application) {
        String strH = CircleProgressBar.h("44");
        try {
            Context baseContext = application.getBaseContext();
            if (baseContext == null) {
                x.h(f283a, CircleProgressBar.h("Pkl{LE@JVHOq&PKNOJLVCM"), new Throwable[0]);
                return "";
            }
            SharedPreferences sharedPreferences = baseContext.getSharedPreferences(CircleProgressBar.h("zjr!LBMFCH\u000e}iPOBD\u0017HEK[YIW_SJE"), 0);
            if (sharedPreferences.getString(CircleProgressBar.h("pkl{LE@JVHOqYpKNOfl^CXOOS\\@"), "").isEmpty()) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(CircleProgressBar.h("pkl{LE@JVHOqYpKNOfl^CXOOS\\@"), n.b(b()));
                editorEdit.commit();
            }
            String strA = n.a(sharedPreferences.getString(CircleProgressBar.h("pkl{LE@JVHOqYpKNOfl^CXOOS\\@"), CircleProgressBar.h("44")));
            a(application, CircleProgressBar.h("pkl{LE@JVHOqYpKNOJLVCM"));
            return strA;
        } catch (Exception e11) {
            x.h(f283a, e11.getMessage(), new Throwable[0]);
            return strH;
        }
    }
}
