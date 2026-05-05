package f;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i.d f26794a;

    public o(@NonNull Context context) {
        this.f26794a = new i.d(context, "OTT_DEFAULT_USER");
    }

    public OTGeolocationModel a(int i11) {
        SharedPreferences sharedPreferencesA;
        String str;
        String string = "";
        if (i11 == 1) {
            sharedPreferencesA = this.f26794a.a();
            str = "OTT_USER_CONSENT_LOCATION";
        } else {
            if (i11 != 2) {
                if (i11 == 3) {
                    sharedPreferencesA = this.f26794a.a();
                    str = "OT_CONSENTED_LOCATION";
                }
                return c(string);
            }
            sharedPreferencesA = this.f26794a.a();
            str = "OT_DATA_DOWNLOADED_GEO_LOCATION";
        }
        string = sharedPreferencesA.getString(str, "");
        return c(string);
    }

    public OTGeolocationModel b(int i11, @NonNull String str, @NonNull String str2) {
        SharedPreferences.Editor editorEdit;
        String string;
        String str3;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("country", str);
        jSONObject.put("state", str2);
        if (i11 == 1) {
            editorEdit = this.f26794a.a().edit();
            string = jSONObject.toString();
            str3 = "OTT_USER_CONSENT_LOCATION";
        } else {
            if (i11 != 2) {
                if (i11 == 3) {
                    editorEdit = this.f26794a.a().edit();
                    string = jSONObject.toString();
                    str3 = "OT_CONSENTED_LOCATION";
                }
                return c(jSONObject.toString());
            }
            editorEdit = this.f26794a.a().edit();
            string = jSONObject.toString();
            str3 = "OT_DATA_DOWNLOADED_GEO_LOCATION";
        }
        editorEdit.putString(str3, string).apply();
        return c(jSONObject.toString());
    }

    public OTGeolocationModel c(String str) {
        if (c.b.n(str)) {
            return null;
        }
        OTGeolocationModel oTGeolocationModel = new OTGeolocationModel();
        try {
            JSONObject jSONObject = new JSONObject(str);
            oTGeolocationModel.country = jSONObject.optString("country");
            oTGeolocationModel.state = jSONObject.optString("state");
            return oTGeolocationModel;
        } catch (JSONException e11) {
            OTLogger.a(6, "GLDataHandler", "error in formatting ott data with err = " + e11.getMessage());
            return oTGeolocationModel;
        }
    }
}
