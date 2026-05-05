package f;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class q {
    @NonNull
    public static JSONArray b(@NonNull JSONObject jSONObject, @NonNull String str) {
        JSONArray jSONArray = new JSONArray();
        if (jSONObject.has("purposeID")) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("id", jSONObject.getString("purposeID"));
                jSONObject2.put("TransactionType", str);
                jSONArray.put(jSONObject2);
                return jSONArray;
            } catch (JSONException e11) {
                OTLogger.a(6, "GoogleAdInfo", "Error on getting Google Ad purposeID. Error = " + e11.getMessage());
            }
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Context context, JSONObject jSONObject) {
        OTLogger.a(4, "GoogleAdInfo", "Getting AdvertisingIdClient info in BG thread");
        try {
            boolean zIsLimitAdTrackingEnabled = AdvertisingIdClient.getAdvertisingIdInfo(context).isLimitAdTrackingEnabled();
            i.d dVar = new i.d(context, "OTT_DEFAULT_USER");
            String string = dVar.a().getString("OT_IS_LIMIT_AD_TRACKING_ENABLED", "");
            if (c.b.n(string)) {
                dVar.a().edit().putString("OT_IS_LIMIT_AD_TRACKING_ENABLED", Boolean.toString(zIsLimitAdTrackingEnabled)).apply();
                OTLogger.a(4, "GoogleAdInfo", "Saving Google Ad isLimitAdTrackingEnabled, value = " + zIsLimitAdTrackingEnabled);
            } else {
                if (Boolean.parseBoolean(string) == zIsLimitAdTrackingEnabled) {
                    OTLogger.a(4, "GoogleAdInfo", "Google Ad isLimitAdTrackingEnabled status not changed.");
                    return;
                }
                dVar.a().edit().putString("OT_IS_LIMIT_AD_TRACKING_ENABLED", Boolean.toString(zIsLimitAdTrackingEnabled)).apply();
                OTLogger.a(4, "GoogleAdInfo", "Updating Google Ad isLimitAdTrackingEnabled, value = " + zIsLimitAdTrackingEnabled);
            }
            d(context, jSONObject, zIsLimitAdTrackingEnabled);
        } catch (Exception e11) {
            OTLogger.a(6, "GoogleAdInfo", "Error on saveAndConsentLogGooglePermissionState. Error = " + e11.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(@androidx.annotation.NonNull android.content.Context r20, @androidx.annotation.NonNull org.json.JSONObject r21, boolean r22) {
        /*
            Method dump skipped, instruction units count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.q.d(android.content.Context, org.json.JSONObject, boolean):void");
    }

    public void e(@NonNull final Context context, @NonNull final JSONObject jSONObject) {
        new Thread(new Runnable() { // from class: f.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f26795a.c(context, jSONObject);
            }
        }).start();
    }
}
