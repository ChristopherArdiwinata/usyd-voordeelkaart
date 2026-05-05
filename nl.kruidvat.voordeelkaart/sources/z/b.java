package z;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Integer f91289d = 10;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Integer f91290e = 30;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f91291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<String, Integer> f91292b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i.a f91293c;

    public b(@NonNull Context context) {
        this.f91293c = new i.a(context);
        this.f91291a = context;
        e();
    }

    public void a() {
        if (this.f91292b.isEmpty()) {
            e();
        }
        if (this.f91292b.keySet().isEmpty()) {
            return;
        }
        for (String str : this.f91292b.keySet()) {
            if (!c.b.n(str)) {
                this.f91293c.a(str);
            }
        }
    }

    public void b(@NonNull String str, @NonNull String str2, String str3) {
        OTLogger.a(3, "GppDataStorage", "Saving Gpp data to default Shared Preferences");
        OTLogger.a(3, "OneTrust", "Gpp string: " + str);
        this.f91293c.f35754a.edit().putString(OTGppKeys.IAB_GPP_HDR_GPP_STRING, str).apply();
        OTLogger.a(3, "GppDataStorage", "Gpp version: 1");
        this.f91293c.f35754a.edit().putInt(OTGppKeys.IAB_GPP_HDR_VERSION, 1).apply();
        OTLogger.a(3, "GppDataStorage", "Gpp Section Ids: " + str2);
        this.f91293c.f35754a.edit().putString(OTGppKeys.IAB_GPP_HDR_SECTIONS, str2).apply();
        OTLogger.a(3, "GppDataStorage", "Gpp current region section id: " + str3);
        this.f91293c.f35754a.edit().putString(OTGppKeys.IAB_GPP_GPP_SID, str3).apply();
    }

    public final void c(JSONObject jSONObject) {
        for (String str : this.f91292b.keySet()) {
            if (!c.b.n(str)) {
                Integer num = this.f91292b.get(str);
                if (f91289d.equals(num) && this.f91293c.f35754a.contains(str)) {
                    jSONObject.put(str, this.f91293c.d(str));
                }
                if (f91290e.equals(num) && this.f91293c.f35754a.contains(str)) {
                    jSONObject.put(str, this.f91293c.e(str));
                }
                this.f91293c.a(str);
            }
        }
    }

    public final void d(@NonNull JSONObject jSONObject, @NonNull String str) {
        if (jSONObject.has(str)) {
            i.a aVar = this.f91293c;
            aVar.f35754a.edit().putString(str, jSONObject.optString(str)).apply();
        }
    }

    public final void e() {
        Map<String, Integer> map = this.f91292b;
        Integer num = f91290e;
        map.put(OTGppKeys.IAB_GPP_HDR_GPP_STRING, num);
        Map<String, Integer> map2 = this.f91292b;
        Integer num2 = f91289d;
        map2.put(OTGppKeys.IAB_GPP_HDR_VERSION, num2);
        this.f91292b.put(OTGppKeys.IAB_GPP_HDR_SECTIONS, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_GPP_SID, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_TCFEU2_STRING, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_USP1_STRING, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_US_NAT_STRING, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_CALIFORNIA_STRING, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_USVA_STRING, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_USCO_STRING, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_USCT_STRING, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_USUT_STRING, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_CMPSDKID, num2);
        this.f91292b.put(OTGppKeys.IAB_GPP_CMPSDKVERSION, num2);
        this.f91292b.put(OTGppKeys.IAB_GPP_POLICYVERSION, num2);
        this.f91292b.put(OTGppKeys.IAB_GPP_GDPRAPPLIES, num2);
        this.f91292b.put(OTGppKeys.IAB_GPP_PUBLISHERCC, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_PURPOSEONETREATMENT, num2);
        this.f91292b.put(OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS, num2);
        this.f91292b.put(OTGppKeys.IAB_GPP_VENDORCONSENTS, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_PURPOSECONSENTS, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_PURPOSELEGITIMATEINTERESTS, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_SPECIALFEATURESOPTINS, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_PUBLISHERRESTRICTIONS, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_PUBLISHERCONSENT, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_PUBLISHERLEGITIMATEINTERESTS, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESCONSENTS, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_1, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_2, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_3, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_4, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_5, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_6, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_7, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_8, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_9, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_10, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_USP1_VERSION, num2);
        this.f91292b.put(OTGppKeys.IAB_GPP_USP1_NOTICE, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_USP1_OPT_OUT, num);
        this.f91292b.put(OTGppKeys.IAB_GPP_USP1_LSPA_COVERED, num);
    }
}
