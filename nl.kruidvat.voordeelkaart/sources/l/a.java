package l;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import c.b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ry.f;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f45669a;

    public a(@NonNull Context context) {
        this.f45669a = context;
    }

    public void a() {
        if (d()) {
            SharedPreferences sharedPreferences = this.f45669a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            JSONArray jSONArray = new JSONArray(sharedPreferences.getString("OT_MULTI_PROFILE_ID_MAP", null));
            JSONObject jSONObject = new JSONObject();
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                String string = jSONArray.getString(i11);
                try {
                    this.f45669a.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + string, 0);
                    jSONObject.put(string, string);
                } catch (IllegalArgumentException e11) {
                    OTLogger.a(6, "OneTrust", "Error on file creation, file name = " + string);
                    OTLogger.a(6, "OneTrust", "Error on file creation, error = " + e11.getMessage());
                    jSONObject.put(string, UUID.randomUUID().toString());
                }
            }
            sharedPreferences.edit().putString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", jSONObject.toString()).apply();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008b A[Catch: Exception -> 0x0064, TRY_LEAVE, TryCatch #1 {Exception -> 0x0064, blocks: (B:9:0x0052, B:11:0x005e, B:18:0x0085, B:20:0x008b, B:17:0x0080, B:16:0x0067), top: B:152:0x0052, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(@androidx.annotation.NonNull android.content.SharedPreferences r18) {
        /*
            Method dump skipped, instruction units count: 1083
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l.a.b(android.content.SharedPreferences):void");
    }

    public void c() {
        SharedPreferences sharedPreferences = this.f45669a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (!sharedPreferences.contains("OT_SDK_VERSION_CODE") || Long.parseLong(this.f45669a.getString(f.f66684d)) > sharedPreferences.getLong("OT_SDK_VERSION_CODE", 0L)) {
            try {
                SharedPreferences sharedPreferences2 = this.f45669a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                long j11 = Long.parseLong(this.f45669a.getString(f.f66684d));
                if (sharedPreferences2.getLong("OT_SDK_VERSION_CODE", 0L) < 63500) {
                    if (1 == sharedPreferences2.getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1)) {
                        String string = sharedPreferences2.getString("OTT_DATA_SUBJECT_IDENTIFIER", null);
                        if (!b.n(string) && !sharedPreferences2.contains("OT_GENERIC_PROFILE_IDENTIFIER")) {
                            this.f45669a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", string).apply();
                        }
                    }
                    b(sharedPreferences2);
                }
                OTLogger.a(3, "OTSDKUpgrade", "Setting SDK version code = " + j11);
                sharedPreferences2.edit().putLong("OT_SDK_VERSION_CODE", j11).apply();
            } catch (Exception e11) {
                OTLogger.a(6, "OTSDKExceptions", "Error on handleSDKUpgradeIfNeeded,Error = " + e11.getMessage());
            }
        }
        try {
            a();
        } catch (JSONException unused) {
            OTLogger.a(6, "OneTrust", "Error on handling upgrade case for multiprofile file name change.");
        }
    }

    public boolean d() {
        SharedPreferences sharedPreferences = this.f45669a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        return !b.n(sharedPreferences.getString("OT_MULTI_PROFILE_ID_MAP", null)) && b.n(sharedPreferences.getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", null));
    }
}
