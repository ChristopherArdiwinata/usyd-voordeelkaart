package j;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.Locale;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i.d f40817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f40818b;

    public b(@NonNull Context context) {
        this.f40818b = context;
        this.f40817a = new i.d(context, "OTT_DEFAULT_USER", false);
    }

    public boolean a(String str) {
        if (str == null || c.b.n(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        this.f40817a.a().edit().putString("OT_ACTIVE_PROFILE_ID", lowerCase).apply();
        OTLogger.a(3, "MultiProfileFile", "Active profile set to = " + lowerCase);
        return true;
    }

    public boolean b(String str, String str2, boolean z11, boolean z12) {
        OTLogger.a(3, "MultiProfileFile", "setProfile called, currentActiveProfileId = " + str + " , newProfileID = " + str2 + " , backupDefaultSharedPreferenceData = " + z11 + ", restoreDefaultSharedPreferenceData = " + z12);
        if (str2 != null && !c.b.n(str2)) {
            String lowerCase = str2.toLowerCase(Locale.US);
            a aVar = new a(this.f40818b);
            if (lowerCase.equalsIgnoreCase(str)) {
                z11 = false;
                z12 = false;
            }
            aVar.e(str, z11, z11);
            a(lowerCase);
            try {
                if (d.g(str2, this.f40817a)) {
                    return true;
                }
                try {
                    aVar.b(lowerCase, z12);
                    return true;
                } catch (Exception e11) {
                    OTLogger.a(6, "OTSDKExceptions", "Error on restoreDataWithExceptionHandling,Error = " + e11.getMessage());
                    return true;
                }
            } catch (JSONException e12) {
                OTLogger.a(6, "MultiProfileFile", "Error on updating multi-profile id maps. Error = " + e12.getMessage());
            }
        }
        return false;
    }

    public b(Context context, @NonNull i.d dVar) {
        this.f40818b = context;
        this.f40817a = dVar;
    }
}
