package f;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f26799a;

    public s(@NonNull Context context) {
        this.f26799a = context;
    }

    public static void f(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str) {
        JSONArray jSONArrayNames = jSONObject2.names();
        if (jSONArrayNames != null) {
            for (int i11 = 0; i11 < jSONArrayNames.length(); i11++) {
                String string = jSONArrayNames.getString(i11);
                JSONObject jSONObject3 = jSONObject2.getJSONObject(string);
                if (jSONObject.has(string)) {
                    jSONObject3.put(OTVendorUtils.CONSENT_TYPE, jSONObject.getJSONObject(string).getInt(OTVendorUtils.CONSENT_TYPE));
                } else {
                    jSONObject3.put(OTVendorUtils.CONSENT_TYPE, str);
                }
                jSONObject2.put(string, jSONObject3);
            }
        }
    }

    @NonNull
    public String a(@NonNull Context context) {
        String string;
        try {
            string = new i.d(context, "OTT_DEFAULT_USER").a().getString("OT_MOBILE_DATA", "");
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "error while getting mobile data json, err: " + e11.getMessage());
        }
        JSONObject jSONObject = !c.b.n(string) ? new JSONObject(string) : new JSONObject();
        if (jSONObject.has("preferenceCenterData")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("preferenceCenterData");
            if (jSONObject2.has("googleVendors")) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("googleVendors");
                if (jSONObject3.has(OTVendorListMode.GENERAL)) {
                    return jSONObject3.getJSONObject(OTVendorListMode.GENERAL).getString("text");
                }
            }
        }
        return "";
    }

    @NonNull
    public String b(@NonNull JSONObject jSONObject) {
        return jSONObject.has("PCIABVendorsText") ? jSONObject.getString("PCIABVendorsText") : jSONObject.has("PCenterVendorsListText") ? jSONObject.getString("PCenterVendorsListText") : "";
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00aa A[Catch: JSONException -> 0x0055, TryCatch #0 {JSONException -> 0x0055, blocks: (B:3:0x000b, B:5:0x0011, B:8:0x0048, B:14:0x005d, B:22:0x008f, B:24:0x009a, B:26:0x00a0, B:27:0x00a4, B:29:0x00aa, B:30:0x00ae, B:34:0x00bb, B:36:0x00c7, B:38:0x00cd, B:40:0x00d7, B:42:0x00e3, B:43:0x00e6, B:44:0x00e9, B:21:0x008a, B:20:0x0072, B:16:0x0069), top: B:50:0x000b, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c7 A[Catch: JSONException -> 0x0055, LOOP:0: B:36:0x00c7->B:43:0x00e6, LOOP_START, PHI: r6
      0x00c7: PHI (r6v3 int) = (r6v2 int), (r6v4 int) binds: [B:35:0x00c5, B:43:0x00e6] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {JSONException -> 0x0055, blocks: (B:3:0x000b, B:5:0x0011, B:8:0x0048, B:14:0x005d, B:22:0x008f, B:24:0x009a, B:26:0x00a0, B:27:0x00a4, B:29:0x00aa, B:30:0x00ae, B:34:0x00bb, B:36:0x00c7, B:38:0x00cd, B:40:0x00d7, B:42:0x00e3, B:43:0x00e6, B:44:0x00e9, B:21:0x008a, B:20:0x0072, B:16:0x0069), top: B:50:0x000b, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(@androidx.annotation.NonNull android.content.Context r10, @androidx.annotation.NonNull i.d r11, @androidx.annotation.NonNull org.json.JSONObject r12, @androidx.annotation.NonNull org.json.JSONObject r13) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.s.c(android.content.Context, i.d, org.json.JSONObject, org.json.JSONObject):void");
    }

    public void d(@NonNull Context context, String str) {
        JSONObject jSONObject;
        OTLogger.a(3, "GoogleVendorHelper", "Parsing Google vendor list.");
        if (c.b.n(str)) {
            return;
        }
        i.d dVar = new i.d(context, "OTT_DEFAULT_USER");
        String string = dVar.a().getString("OT_GOOGLE_ACTIVE_VENDOR_LIST", null);
        JSONObject jSONObject2 = new JSONObject();
        if (!c.b.n(string)) {
            try {
                jSONObject2 = new JSONObject(string);
            } catch (JSONException e11) {
                OTLogger.a(6, "GoogleVendorHelper", "Error on parsing google vendors on savedGoogleActiveVendorList, error = " + e11.getMessage());
            }
        }
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject = new JSONObject(str);
            try {
                e(dVar.a(), jSONObject.toString(), "OT_GOOGLE_GVL_COMPLETE_OBJECT");
            } catch (JSONException e12) {
                e = e12;
                jSONObject3 = jSONObject;
                OTLogger.a(6, "GoogleVendorHelper", "Error on parsing google vendors on newGoogleActiveVendorList, error = " + e.getMessage());
                jSONObject = jSONObject3;
            }
        } catch (JSONException e13) {
            e = e13;
        }
        c(context, dVar, jSONObject2, jSONObject);
    }

    public void e(@NonNull SharedPreferences sharedPreferences, String str, @NonNull String str2) {
        sharedPreferences.edit().putString(str2, str).apply();
    }
}
