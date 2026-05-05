package z;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import f.x;
import f.z;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f91297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i.d f91298b;

    public d(Context context) {
        this.f91297a = context;
        this.f91298b = new i.d(context, "OTT_DEFAULT_USER");
    }

    @NonNull
    public static StringBuilder d(@NonNull Map<String, Integer> map, @NonNull String[] strArr) {
        StringBuilder sb2 = new StringBuilder();
        for (String str : strArr) {
            Integer num = map.get(str);
            if (num != null) {
                sb2.append(f.a(num.intValue(), 2));
            }
        }
        return sb2;
    }

    public int a(String str) {
        int i11;
        if (!e(str)) {
            return 0;
        }
        Context context = this.f91297a;
        JSONObject jSONObject = new JSONObject();
        new JSONObject();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(new i.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        }
        i.e eVar = new i.e(context);
        new z(context);
        try {
            i11 = jSONObject.has(str) ? jSONObject.getInt(str) : eVar.a(str);
        } catch (JSONException e11) {
            OTLogger.a(6, "CustomGroupDetails", "Error while getting updated value of Purpose Consent " + e11.getMessage());
            i11 = -1;
        }
        return i11 == 1 ? 2 : 1;
    }

    public int b(String str, String str2) {
        return (e(str) || e(str2)) ? 1 : 0;
    }

    public int c(boolean z11) {
        return z11 ? 1 : 2;
    }

    public boolean e(@NonNull String str) {
        return !c.b.n(str) && c.b.o(str, this.f91298b.a().getString("OT_UI_VALID_GROUP_IDS", ""));
    }
}
