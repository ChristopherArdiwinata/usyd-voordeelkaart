package s;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f66721a;

    public b(@NonNull Context context) {
        this.f66721a = context;
    }

    public f a(@NonNull JSONObject jSONObject, @NonNull String str) {
        f fVar = new f();
        try {
            if (!jSONObject.has(str)) {
                return fVar;
            }
            fVar.f66772g = jSONObject.getString(str);
            return fVar;
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "Error in parsing button property :" + e11.getMessage());
            return fVar;
        }
    }
}
