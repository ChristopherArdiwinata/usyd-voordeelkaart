package q;

import androidx.annotation.NonNull;
import o.j;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static e f62152w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f62153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public JSONObject f62154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f62155c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f62156d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f62157e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f62158f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f62159g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f62160h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f62161i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f62162j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f62163k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f62164l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f62165m = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f62166n = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f62167o = "";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f62168p = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f62169q = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f62170r = "";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f62171s = "";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f62172t = "";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f62173u = "";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f62174v = "";

    public static synchronized e a() {
        try {
            if (f62152w == null) {
                f62152w = new e();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f62152w;
    }

    public void b(@NonNull JSONObject jSONObject) {
        this.f62154b = jSONObject;
        if (this.f62153a == null || jSONObject == null) {
            return;
        }
        this.f62155c = jSONObject.optString("name");
        this.f62158f = this.f62153a.optString("PCenterVendorListLifespan") + " : ";
        this.f62160h = this.f62153a.optString("PCenterVendorListDisclosure");
        this.f62161i = this.f62153a.optString("BConsentPurposesText");
        this.f62162j = this.f62153a.optString("BLegitimateInterestPurposesText");
        this.f62165m = this.f62153a.optString("BSpecialFeaturesText");
        this.f62164l = this.f62153a.optString("BSpecialPurposesText");
        this.f62163k = this.f62153a.optString("BFeaturesText");
        this.f62156d = this.f62154b.optString("policyUrl");
        this.f62157e = this.f62153a.optString("PCenterViewPrivacyPolicyText");
        this.f62159g = new j().d(this.f62154b.optLong("cookieMaxAgeSeconds"), this.f62153a);
        this.f62166n = this.f62153a.optString("PCenterVendorListNonCookieUsage");
        this.f62167o = this.f62154b.optString("deviceStorageDisclosureUrl");
        this.f62168p = this.f62153a.optString("PCenterVendorListStorageIdentifier") + " : ";
        this.f62169q = this.f62153a.optString("PCenterVendorListStorageType") + " : ";
        this.f62170r = this.f62153a.optString("PCenterVendorListLifespan") + " : ";
        this.f62171s = this.f62153a.optString("PCenterVendorListStorageDomain") + " : ";
        this.f62172t = this.f62153a.optString("PCenterVendorListStoragePurposes") + " : ";
        this.f62173u = this.f62153a.optString("PCVLSDomainsUsed");
        this.f62174v = this.f62153a.optString("PCVLSUse") + " : ";
    }
}
