package com.onetrust.otpublishers.headless.Public.uiutils;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d;
import f.n;
import f.t;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class OTVendorUtils {
    public static final String CONSENT_TYPE = "consent";
    public static final String LEGITIMATE_CONSENT_TYPE = "legIntStatus";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ItemListener f21278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public JSONObject f21279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JSONObject f21280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSONObject f21281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public JSONObject f21282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public JSONObject f21283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public JSONObject f21284g;
    public n generalVendorStatus;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public JSONObject f21285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public JSONObject f21286i;

    public interface ItemListener {
        void onItemClick(@NonNull String str, boolean z11);
    }

    public OTVendorUtils(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.f21279b = new JSONObject();
        this.f21281d = new JSONObject();
        if (jSONObject != null) {
            this.f21279b = jSONObject;
        }
        if (jSONObject2 != null) {
            this.f21281d = jSONObject2;
        }
        if (jSONObject3 != null) {
            this.f21283f = jSONObject3;
            this.generalVendorStatus = new n(jSONObject3);
        }
    }

    public final JSONObject a(@NonNull String str) {
        if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            return this.f21284g;
        }
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            return this.f21285h;
        }
        if ("google".equalsIgnoreCase(str)) {
            return this.f21286i;
        }
        return null;
    }

    public final JSONObject b(@NonNull String str) {
        JSONObject jSONObjectA = a(str);
        if (jSONObjectA == null) {
            if ("google".equalsIgnoreCase(str)) {
                return this.f21281d;
            }
            if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
                return this.f21279b;
            }
            if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
                return this.f21283f;
            }
        }
        return jSONObjectA;
    }

    public void clearValues(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        this.f21279b = jSONObject;
        this.f21280c = null;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        this.f21281d = jSONObject2;
        this.f21282e = null;
        if (this.f21283f == null) {
            this.f21283f = new JSONObject();
            this.generalVendorStatus.f26792a = new JSONObject();
        } else {
            this.f21283f = jSONObject3;
            this.generalVendorStatus.f26792a = jSONObject3;
        }
        this.generalVendorStatus.f26793b = null;
    }

    @NonNull
    public JSONObject getVendorListWithUserSelection(@NonNull String str) {
        if ("google".equalsIgnoreCase(str)) {
            JSONObject jSONObject = this.f21282e;
            return jSONObject == null ? this.f21281d : jSONObject;
        }
        if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            JSONObject jSONObject2 = this.f21280c;
            return jSONObject2 == null ? this.f21279b : jSONObject2;
        }
        n nVar = this.generalVendorStatus;
        JSONObject jSONObject3 = nVar.f26793b;
        return jSONObject3 == null ? nVar.f26792a : jSONObject3;
    }

    public JSONObject getVendorListWithUserSelectionWithoutFallback(@NonNull String str) {
        return "google".equalsIgnoreCase(str) ? this.f21282e : OTVendorListMode.IAB.equalsIgnoreCase(str) ? this.f21280c : this.generalVendorStatus.f26793b;
    }

    @NonNull
    public JSONObject getVendorsByPurpose(@NonNull Map<String, String> map, JSONObject jSONObject) {
        String str;
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String strP = t.p(entry.getKey());
                String value = entry.getValue();
                value.getClass();
                switch (value) {
                    case "IAB2_PURPOSE":
                        str = "purposes";
                        break;
                    case "IAB2_SPL_FEATURE":
                        str = "specialFeatures";
                        break;
                    case "IAB2_STACK":
                        str = "stacks";
                        break;
                    case "IAB2_SPL_PURPOSE":
                        str = "specialPurposes";
                        break;
                    case "IAB2_FEATURE":
                        str = "features";
                        break;
                    default:
                        str = null;
                        break;
                }
                try {
                    a(jSONObject, jSONObject2, strP, str);
                } catch (Exception e11) {
                    OTLogger.a(6, "VendorArray", "Vendors purpose list data error " + e11.getMessage());
                }
            }
        }
        return jSONObject2;
    }

    @NonNull
    public JSONObject getVendorsListObject(@NonNull String str) {
        return "google".equalsIgnoreCase(str) ? this.f21281d : OTVendorListMode.IAB.equalsIgnoreCase(str) ? this.f21279b : this.f21283f;
    }

    public boolean isAllVendorEnabled(@NonNull JSONObject jSONObject) {
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames == null) {
            return false;
        }
        for (int i11 = 0; i11 < jSONArrayNames.length(); i11++) {
            try {
                String string = jSONArrayNames.getString(i11);
                if (d.R2.equalsIgnoreCase(jSONObject.getJSONObject(string).getString(CONSENT_TYPE))) {
                    OTLogger.a(4, "VendorArray", "consent status 0 for vendorID = " + string);
                    return false;
                }
                continue;
            } catch (JSONException e11) {
                OTLogger.a(6, "OneTrust", "Vendor list data error " + e11.getMessage());
            }
        }
        return true;
    }

    public void refreshList(@NonNull String str) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if ("google".equalsIgnoreCase(str) && (jSONObject2 = this.f21282e) != null) {
            this.f21281d = jSONObject2;
        } else if (!OTVendorListMode.IAB.equalsIgnoreCase(str) || (jSONObject = this.f21280c) == null) {
            this.f21283f = this.generalVendorStatus.f26793b;
        } else {
            this.f21279b = jSONObject;
        }
    }

    public void saveVendorConsentStatus(@NonNull SharedPreferences sharedPreferences, JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null) {
            sharedPreferences.edit().putString("OT_IAB_ACTIVE_VENDORLIST", jSONObject.toString()).apply();
        }
        if (jSONObject2 != null) {
            sharedPreferences.edit().putString("OT_GOOGLE_ACTIVE_VENDOR_LIST", jSONObject2.toString()).apply();
        }
        n nVar = this.generalVendorStatus;
        nVar.getClass();
        OTLogger.a(4, "GeneralVendors", "General Vendors saved as " + nVar.f26792a);
        sharedPreferences.edit().putString("OT_GENERAL_VENDORS", nVar.f26792a.toString()).apply();
    }

    public void setFilteredList(String str, JSONObject jSONObject, boolean z11) {
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            this.f21285h = jSONObject;
        } else if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            this.f21284g = jSONObject;
        } else if ("google".equalsIgnoreCase(str)) {
            this.f21286i = jSONObject;
        }
        if (z11) {
            updateSelectAllButtonStatus(str);
        }
    }

    public void setSelectAllButtonListener(ItemListener itemListener) {
        this.f21278a = itemListener;
    }

    public void setVendorsListObject(@NonNull String str, @NonNull JSONObject jSONObject, boolean z11) {
        if ("google".equalsIgnoreCase(str)) {
            this.f21281d = jSONObject;
        } else if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            this.f21279b = jSONObject;
        } else {
            this.f21283f = jSONObject;
        }
        if (z11) {
            updateSelectAllButtonStatus(str);
        }
    }

    public void updateAllVendorState(boolean z11, @NonNull String str, @NonNull JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayNames;
        if (jSONObject2 == null || (jSONArrayNames = jSONObject2.names()) == null) {
            return;
        }
        for (int i11 = 0; i11 < jSONArrayNames.length(); i11++) {
            try {
                String string = jSONArrayNames.getString(i11);
                if (jSONObject.has(string)) {
                    JSONObject jSONObject3 = jSONObject.getJSONObject(string);
                    updateVendorsConsent(z11, str, jSONObject3);
                    jSONObject.put(string, jSONObject3);
                }
            } catch (JSONException e11) {
                OTLogger.a(6, "VendorArray", "error in reading string from JSONObject, error = " + e11.getMessage());
            }
        }
    }

    public void updateAllVendorsConsentLocal(@NonNull String str, boolean z11) {
        if ("google".equalsIgnoreCase(str)) {
            updateAllVendorState(z11, CONSENT_TYPE, this.f21281d, b(str));
            return;
        }
        boolean zEqualsIgnoreCase = OTVendorListMode.IAB.equalsIgnoreCase(str);
        JSONObject jSONObjectB = b(str);
        if (zEqualsIgnoreCase) {
            updateAllVendorState(z11, CONSENT_TYPE, this.f21279b, jSONObjectB);
        } else {
            updateAllVendorState(z11, CONSENT_TYPE, this.generalVendorStatus.f26792a, jSONObjectB);
        }
    }

    public void updateSelectAllButtonStatus(@NonNull String str) {
        JSONObject jSONObjectA = a(str);
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            if (jSONObjectA == null) {
                jSONObjectA = this.f21283f;
            }
        } else if ("google".equalsIgnoreCase(str)) {
            if (jSONObjectA == null) {
                jSONObjectA = this.f21281d;
            }
        } else if (jSONObjectA == null) {
            jSONObjectA = this.f21279b;
        }
        ItemListener itemListener = this.f21278a;
        if (itemListener != null) {
            itemListener.onItemClick(str, isAllVendorEnabled(jSONObjectA));
        }
    }

    public void updateVendorConsentStatus(@NonNull String str, @NonNull String str2, boolean z11) {
        try {
            if (!a(str, str2, false)) {
                OTLogger.a(6, "VendorArray", "Not updated consent for Vendor (" + str2 + "), Consent not configured for this vendor Id.");
                return;
            }
            OTLogger.a(4, "VendorArray", "Vendor (" + str2 + ") consent updated to " + z11 + ".");
            a(str, CONSENT_TYPE, str2, z11);
        } catch (JSONException e11) {
            OTLogger.a(6, "VendorArray", "JSON exception on category status map put call. Error msg = " + e11.getMessage());
        }
    }

    public void updateVendorLegitInterest(@NonNull String str, @NonNull String str2, boolean z11) {
        try {
            if (!a(str, str2, true)) {
                OTLogger.a(6, "VendorArray", "Not updated LI for Vendor (" + str2 + "), LI not configured for this vendor Id.");
                return;
            }
            a(str, LEGITIMATE_CONSENT_TYPE, str2, z11);
            OTLogger.a(4, "VendorArray", "Vendor (" + str2 + ")  legit interest updated to " + z11 + ".");
        } catch (JSONException e11) {
            OTLogger.a(6, "VendorArray", "JSON exception on category status map put call. Error msg = " + e11.getMessage());
        }
    }

    public void updateVendorsConsent(boolean z11, @NonNull String str, @NonNull JSONObject jSONObject) {
        if (jSONObject.getInt(str) > -1) {
            jSONObject.putOpt(str, z11 ? "1" : d.R2);
        }
    }

    public static void a(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull JSONObject jSONObject2, @NonNull JSONArray jSONArray) {
        if (jSONObject2.getJSONArray(str2).length() > 0) {
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                if (jSONArray.getString(i11).equals(str)) {
                    jSONObject.put(str3, jSONObject2);
                }
            }
        }
    }

    @NonNull
    public static JSONObject getVendorsListObject(@NonNull JSONObject jSONObject, @NonNull String str) {
        return jSONObject.has(str) ? jSONObject.getJSONObject(str) : new JSONObject();
    }

    public static void a(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2, boolean z11) {
        if (!jSONObject.has(str2)) {
            OTLogger.a(5, "VendorArray", "update state called for non rendered vendorId.");
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(str2);
        jSONObject2.putOpt(str, z11 ? "1" : d.R2);
        jSONObject.put(str2, jSONObject2);
    }

    public final boolean a(@NonNull String str, @NonNull String str2, boolean z11) {
        try {
            JSONObject vendorListWithUserSelection = getVendorListWithUserSelection(str);
            if (vendorListWithUserSelection.has(str2) && z11) {
                if (vendorListWithUserSelection.getJSONObject(str2).getInt(LEGITIMATE_CONSENT_TYPE) > -1) {
                    return true;
                }
            } else if (vendorListWithUserSelection.has(str2) && !z11 && vendorListWithUserSelection.getJSONObject(str2).getInt(CONSENT_TYPE) > -1) {
                return true;
            }
            return false;
        } catch (Exception e11) {
            OTLogger.a(6, "VendorArray", "unable to get vendor status " + e11.getMessage());
            return false;
        }
    }

    public static void a(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str, @NonNull String str2) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObject3 = jSONObject.getJSONObject(next);
            Objects.requireNonNull(str2);
            if (str2.equals("purposes")) {
                JSONObject jSONObject4 = jSONObject2;
                String str3 = str;
                String str4 = str2;
                a(jSONObject4, str3, str4, next, jSONObject3, jSONObject3.getJSONArray("purposes"));
                if (jSONObject3.getJSONArray("legIntPurposes").length() > 0 && jSONObject3.getInt(LEGITIMATE_CONSENT_TYPE) >= 0) {
                    for (int i11 = 0; i11 < jSONObject3.getJSONArray("legIntPurposes").length(); i11++) {
                        if (jSONObject3.getJSONArray("legIntPurposes").getString(i11).equals(str3)) {
                            jSONObject4.put(next, jSONObject3);
                        }
                    }
                }
                jSONObject2 = jSONObject4;
                str = str3;
                str2 = str4;
            } else {
                String str5 = str2;
                a(jSONObject2, str, str5, next, jSONObject3, jSONObject3.getJSONArray(str5));
            }
        }
    }

    public final void a(@NonNull String str, @NonNull String str2, @NonNull String str3, boolean z11) {
        JSONObject vendorsListObject = getVendorsListObject(str);
        if (vendorsListObject.has(str3)) {
            JSONObject jSONObject = vendorsListObject.getJSONObject(str3);
            jSONObject.putOpt(str2, z11 ? "1" : d.R2);
            vendorsListObject.put(str3, jSONObject);
        } else {
            OTLogger.a(5, "VendorArray", "update state called for non rendered vendorId.");
        }
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            if (getVendorListWithUserSelectionWithoutFallback(str) == null) {
                n nVar = this.generalVendorStatus;
                new JSONObject();
                nVar.f26793b = nVar.f26792a;
            }
            this.generalVendorStatus.a(str3, z11);
            return;
        }
        if ("google".equalsIgnoreCase(str)) {
            if (getVendorListWithUserSelectionWithoutFallback(str) == null) {
                this.f21282e = this.f21281d;
            }
            a(this.f21282e, str2, str3, z11);
        } else if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            if (getVendorListWithUserSelectionWithoutFallback(str) == null) {
                this.f21280c = this.f21279b;
            }
            a(this.f21280c, str2, str3, z11);
        }
    }
}
