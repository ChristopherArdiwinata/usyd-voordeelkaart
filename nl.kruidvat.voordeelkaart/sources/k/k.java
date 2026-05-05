package k;

import android.content.Context;
import android.content.SharedPreferences;
import f.x;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f42925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42926d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f42923a = new JSONObject();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public JSONObject f42924b = new JSONObject();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f42927e = 10;

    public void a(Context context) {
        i.f fVar;
        if (w.b.i(context, "AppDataParser")) {
            boolean z11 = false;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (x.v(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z11 = true;
            } else {
                fVar = null;
            }
            if (z11) {
                sharedPreferences = fVar;
            }
            sharedPreferences.edit().putInt("OT_SHOW_SYNC_NOTIFICATION", 10).apply();
        }
    }
}
