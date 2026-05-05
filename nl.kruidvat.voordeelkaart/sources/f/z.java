package f;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTBroadcastServiceKeys;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f26807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i.e f26808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JSONObject f26809c = new JSONObject();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f26810d;

    public z(@NonNull Context context) {
        i.f fVar;
        this.f26810d = context;
        boolean z11 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(new i.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z11 = true;
            fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        this.f26807a = z11 ? fVar : sharedPreferences;
        this.f26808b = new i.e(this.f26810d);
    }

    public int a(@NonNull String str, boolean z11) {
        String string = this.f26807a.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        OTLogger.a(4, "SdkListHelper", "SDK Status Object - " + string);
        try {
            JSONObject jSONObject = this.f26809c;
            return (jSONObject == null || !jSONObject.has(str)) ? b(str, z11, string) : this.f26809c.getInt(str);
        } catch (JSONException e11) {
            OTLogger.a(6, "SdkListHelper", "Error while getting sdk status " + e11.getMessage());
            return -1;
        }
    }

    public final int b(@NonNull String str, boolean z11, @NonNull String str2) {
        Integer numValueOf;
        if (c.b.n(str2)) {
            String strC = c(str);
            numValueOf = strC != null ? Integer.valueOf(this.f26808b.a(strC)) : null;
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            return -1;
        }
        JSONObject jSONObject = new JSONObject(str2);
        if (str2.contains(str)) {
            if (jSONObject.getInt(str) == 2) {
                return z11 ? 2 : 1;
            }
            OTLogger.a(4, "SdkListHelper", "SDK_ID " + str + "  Status " + jSONObject.get(str));
            return jSONObject.getInt(str);
        }
        String strC2 = c(str);
        numValueOf = strC2 != null ? Integer.valueOf(this.f26808b.a(strC2)) : null;
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        OTLogger.a(4, "SdkListHelper", "Invalid SDK_ID passed - " + str);
        return -1;
    }

    public String c(@NonNull String str) {
        String str2 = "";
        try {
            JSONObject jSONObject = new JSONObject(this.f26807a.getString("OTT_INTERNAL_SDK_GROUP_MAP", ""));
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (jSONObject.get(next).toString().contains(str)) {
                    str2 = next;
                }
            }
            return str2;
        } catch (JSONException e11) {
            OTLogger.a(6, "SdkListHelper", "Error while fetching groupId by sdkId : " + e11.getMessage());
            return str2;
        }
    }

    public final void d(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) {
        i.f fVar;
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            int i11 = jSONObject.getInt(next);
            if (jSONObject2.has(next)) {
                int i12 = jSONObject2.getInt(next);
                Context context = this.f26810d;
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
                String string = sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2);
                if (0 == (c.b.n(string) ? 0L : Long.parseLong(string))) {
                    jSONObject2.put(next, i11);
                    Context context2 = this.f26810d;
                    OTLogger.a(4, "OTConsentChanges", "Sending " + next + " broadcast, value = " + i11);
                    Intent intent = new Intent(next);
                    intent.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i11);
                    intent.setPackage(context2.getApplicationContext().getPackageName());
                    context2.sendBroadcast(intent);
                } else if (i12 != i11) {
                    jSONObject2.put(next, i11);
                    Context context3 = this.f26810d;
                    OTLogger.a(4, "OTConsentChanges", "Sending " + next + " broadcast, value = " + i11);
                    Intent intent2 = new Intent(next);
                    intent2.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i11);
                    intent2.setPackage(context3.getApplicationContext().getPackageName());
                    context3.sendBroadcast(intent2);
                }
            }
        }
    }

    public JSONArray e(@NonNull String str) {
        String string = this.f26807a.getString("OTT_INTERNAL_SDK_GROUP_MAP", "");
        JSONArray jSONArray = new JSONArray();
        if (!c.b.n(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                if (jSONObject.has(str)) {
                    return new JSONArray(jSONObject.get(str).toString());
                }
            } catch (JSONException e11) {
                OTLogger.a(6, "SdkListHelper", "Error while fetching Sdks by group : " + e11.getMessage());
            }
        }
        return jSONArray;
    }

    public void f(@NonNull String str) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
            try {
                d(this.f26809c, jSONObject);
            } catch (JSONException e11) {
                e = e11;
                OTLogger.a(6, "SdkListHelper", "Error while Saving sdk status " + e.getMessage());
            }
        } catch (JSONException e12) {
            e = e12;
            jSONObject = null;
        }
        if (jSONObject != null) {
            this.f26807a.edit().putString("OT_INTERNAL_SDK_STATUS_MAP", jSONObject.toString()).apply();
        }
    }
}
