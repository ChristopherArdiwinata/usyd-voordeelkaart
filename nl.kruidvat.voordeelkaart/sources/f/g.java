package f;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTBroadcastServiceKeys;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f26773a;

    public g(Context context) {
        this.f26773a = context;
    }

    public void a(@NonNull String str, int i11) {
        OTLogger.a(4, "OTConsentChanges", "Sending " + str + " broadcast, value = " + i11);
        Intent intent = new Intent(str);
        intent.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i11);
        intent.setPackage(this.f26773a.getApplicationContext().getPackageName());
        this.f26773a.sendBroadcast(intent);
    }

    public void b(@NonNull JSONObject jSONObject) {
        i.f fVar;
        Context context = this.f26773a;
        boolean z11 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(new i.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z11 = true;
            fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z11) {
            sharedPreferences = fVar;
        }
        String string = sharedPreferences.getString("OT_GROUP_ID_OBJECT", "");
        if (c.b.n(string)) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(string);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                int i11 = jSONObject.getInt(next);
                if (jSONObject2.has(next)) {
                    a(next, i11);
                }
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "OTConsentChanges", "error in broadcasting status. err = " + e11.getMessage() + " changedConsents = " + jSONObject.toString());
        }
    }
}
