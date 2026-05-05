package i;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f35755a;

    public b(d dVar) {
        this.f35755a = dVar;
    }

    @NonNull
    public JSONObject a() {
        String string = this.f35755a.a().getString("OT_GENERAL_VENDORS", "");
        if (!c.b.n(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e11) {
                OTLogger.a(3, "GeneralVendors", "Something went wrong while parsing savedGeneral Vendors: " + e11);
            }
        }
        return new JSONObject();
    }

    public boolean b() {
        return this.f35755a.a().getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false);
    }

    public boolean c() {
        return this.f35755a.a().getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false);
    }
}
