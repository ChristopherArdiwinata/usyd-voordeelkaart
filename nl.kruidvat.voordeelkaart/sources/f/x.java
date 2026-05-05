package f;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.Fragment;
import androidx.view.AbstractC1396f0;
import com.adjust.sdk.Constants;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import n.VendorItem;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class x {
    public static boolean A(boolean z11, @NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2, JSONObject jSONObject2, String str3) {
        if (!jSONObject2.has(str3)) {
            OTLogger.a(5, "UCPurposesDataHandler", "Invalid ID passed to update UCP Consent values");
            return false;
        }
        if (!z11) {
            str = str2;
        }
        jSONObject.put("userConsentStatus", str);
        return true;
    }

    public static final String B(JSONObject jSONObject, String key) {
        kotlin.jvm.internal.s.i(jSONObject, "<this>");
        kotlin.jvm.internal.s.i(key, "key");
        try {
            return jSONObject.getString(key);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void C(ImageView imageView, String str) {
        kotlin.jvm.internal.s.i(imageView, "<this>");
        if (str == null || str.length() == 0) {
            return;
        }
        imageView.setColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN);
    }

    public static int a(@NonNull JSONObject jSONObject, @NonNull String str) {
        if (!jSONObject.has(str)) {
            return -1;
        }
        String strOptString = jSONObject.optJSONObject(str).optString("userConsentStatus");
        return ("ACTIVE".equalsIgnoreCase(strOptString) || "OPT_IN".equalsIgnoreCase(strOptString)) ? 1 : 0;
    }

    public static gy.b b(@NonNull String str, int i11, int i12, boolean z11) {
        int i13 = z11 ? 1 : 2;
        try {
            EnumMap enumMap = new EnumMap(com.google.zxing.c.class);
            enumMap.put(com.google.zxing.c.CHARACTER_SET, Constants.ENCODING);
            enumMap.put(com.google.zxing.c.MARGIN, Integer.valueOf(i13));
            return new com.google.zxing.d().a(str, com.google.zxing.a.QR_CODE, i12, i11, enumMap);
        } catch (Exception e11) {
            OTLogger.a(6, "OTQRCodeUtils", "encodeToBitmap(): " + e11);
            return null;
        }
    }

    public static final <T> T c(AbstractC1396f0<T> abstractC1396f0) {
        kotlin.jvm.internal.s.i(abstractC1396f0, "<this>");
        if (abstractC1396f0.e() == null) {
            throw new IllegalStateException("LiveData does not have any value");
        }
        T tE = abstractC1396f0.e();
        kotlin.jvm.internal.s.f(tE);
        return tE;
    }

    public static String d(int i11) {
        ArrayList arrayList = new ArrayList();
        if (i11 >= 1) {
            arrayList.add(1);
            int i12 = 2;
            if (i11 >= 2) {
                arrayList.add(2);
                while (true) {
                    int i13 = i12 - 1;
                    int i14 = i12 - 2;
                    if (i11 < ((Integer) arrayList.get(i13)).intValue() + ((Integer) arrayList.get(i14)).intValue()) {
                        break;
                    }
                    arrayList.add(Integer.valueOf(((Integer) arrayList.get(i13)).intValue() + ((Integer) arrayList.get(i14)).intValue()));
                    i12++;
                }
            }
        }
        StringBuilder sb2 = new StringBuilder("1");
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            int iIntValue = ((Integer) arrayList.get(size)).intValue();
            if (i11 >= iIntValue) {
                sb2.insert(0, "1");
                i11 -= iIntValue;
            } else {
                sb2.insert(0, com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2);
            }
        }
        return sb2.toString();
    }

    @NonNull
    public static String e(@NonNull i.d dVar) {
        JSONObject jSONObject;
        String string;
        String string2;
        JSONObject jSONObject2 = new JSONObject();
        try {
            string2 = dVar.a().getString("OT_API_FETCH_STATUS_DATA", "");
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "error while getting status data json, err: " + e11.getMessage());
        }
        JSONObject jSONObject3 = !c.b.n(string2) ? new JSONObject(string2) : new JSONObject();
        String string3 = dVar.a().getString("OTT_DOMAIN_DATA", "");
        if (c.b.n(string3)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(string3);
            } catch (JSONException e12) {
                OTLogger.a(6, "OneTrust", "error while returning domain data, err: " + e12.getMessage());
                jSONObject = new JSONObject();
            }
        }
        try {
            string = dVar.a().getString("OT_CULTURE_DATA", "");
        } catch (JSONException e13) {
            OTLogger.a(6, "OneTrust", "Error while getting culture data json on getCultureData, err: " + e13.getMessage());
        }
        JSONObject jSONObject4 = !c.b.n(string) ? new JSONObject(string) : new JSONObject();
        u(jSONObject2, jSONObject3, "status");
        u(jSONObject2, jSONObject, "domain");
        u(jSONObject2, jSONObject4, "culture");
        return jSONObject2.toString();
    }

    public static final String f(JSONObject jSONObject, String key, String defaultValue) {
        String string;
        kotlin.jvm.internal.s.i(key, "key");
        kotlin.jvm.internal.s.i(defaultValue, "defaultValue");
        if (jSONObject != null) {
            try {
                string = jSONObject.getString(key);
            } catch (Exception unused) {
                string = defaultValue;
            }
        } else {
            string = null;
        }
        return string == null ? defaultValue : string;
    }

    public static /* synthetic */ String g(JSONObject jSONObject, String str, String str2, int i11) {
        return f(jSONObject, str, (i11 & 2) != 0 ? "" : null);
    }

    public static final List<VendorItem> h(JSONObject jSONObject, boolean z11) {
        JSONArray jSONArrayNames;
        VendorItem iVar;
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null && (jSONArrayNames = jSONObject.names()) != null) {
            int length = jSONArrayNames.length();
            for (int i11 = 0; i11 < length; i11++) {
                JSONObject itemJson = jSONObject.getJSONObject(jSONArrayNames.get(i11).toString());
                int i12 = -1;
                if (z11) {
                    kotlin.jvm.internal.s.h(itemJson, "itemJson");
                    String string = jSONArrayNames.get(i11).toString();
                    String strG = g(itemJson, "Name", null, 2);
                    kotlin.jvm.internal.s.i(itemJson, "<this>");
                    kotlin.jvm.internal.s.i(OTVendorUtils.CONSENT_TYPE, "key");
                    try {
                        i12 = itemJson.getInt(OTVendorUtils.CONSENT_TYPE);
                    } catch (Exception unused) {
                    }
                    iVar = new VendorItem(string, strG, i12 != 0 ? i12 != 1 ? n.j.NoToggle : n.j.Grant : n.j.Deny);
                } else {
                    kotlin.jvm.internal.s.h(itemJson, "itemJson");
                    String strF = f(itemJson, "id", "-1");
                    String strG2 = g(itemJson, "name", null, 2);
                    kotlin.jvm.internal.s.i(itemJson, "<this>");
                    kotlin.jvm.internal.s.i(OTVendorUtils.CONSENT_TYPE, "key");
                    try {
                        i12 = itemJson.getInt(OTVendorUtils.CONSENT_TYPE);
                    } catch (Exception unused2) {
                    }
                    iVar = new VendorItem(strF, strG2, i12 != 0 ? i12 != 1 ? n.j.NoToggle : n.j.Grant : n.j.Deny);
                }
                arrayList.add(iVar);
            }
        }
        return arrayList;
    }

    @NonNull
    public static JSONArray i(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("Groups");
        return jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray : new JSONArray();
    }

    public static final JSONObject j(JSONObject jSONObject, String searchQuery, JSONObject vendorObject, boolean z11) {
        JSONArray jSONArrayNames;
        kotlin.jvm.internal.s.i(jSONObject, "<this>");
        kotlin.jvm.internal.s.i(searchQuery, "searchQuery");
        kotlin.jvm.internal.s.i(vendorObject, "vendorObject");
        JSONObject jSONObject2 = new JSONObject();
        if (searchQuery.length() == 0 || (jSONArrayNames = vendorObject.names()) == null) {
            return vendorObject;
        }
        String str = z11 ? "Name" : "name";
        int length = jSONArrayNames.length();
        for (int i11 = 0; i11 < length; i11++) {
            String string = jSONArrayNames.getString(i11);
            JSONObject jSONObject3 = vendorObject.getJSONObject(string);
            String string2 = jSONObject3.getString(str);
            kotlin.jvm.internal.s.h(string2, "vendor.getString(nameKey)");
            Locale ENGLISH = Locale.ENGLISH;
            kotlin.jvm.internal.s.h(ENGLISH, "ENGLISH");
            String lowerCase = string2.toLowerCase(ENGLISH);
            kotlin.jvm.internal.s.h(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (x60.r.Z(lowerCase, searchQuery, true)) {
                jSONObject2.put(string, jSONObject3);
            }
        }
        return jSONObject2;
    }

    public static final <T extends na.a> sy.b<T> k(Fragment fragment, z30.l<? super View, ? extends T> viewBindingFactory) {
        kotlin.jvm.internal.s.i(fragment, "<this>");
        kotlin.jvm.internal.s.i(viewBindingFactory, "viewBindingFactory");
        return new sy.b<>(fragment, viewBindingFactory);
    }

    public static final void l(View view, String str) {
        kotlin.jvm.internal.s.i(view, "<this>");
        if (str == null || str.length() == 0) {
            return;
        }
        view.setBackgroundColor(Color.parseColor(str));
    }

    public static final void m(Button button, String str) {
        kotlin.jvm.internal.s.i(button, "<this>");
        if (str == null || str.length() == 0) {
            return;
        }
        button.setTextColor(Color.parseColor(str));
    }

    public static final void n(Button button, s.f buttonProperty, String str, String str2, String str3, OTConfiguration oTConfiguration) {
        kotlin.jvm.internal.s.i(button, "<this>");
        kotlin.jvm.internal.s.i(buttonProperty, "buttonProperty");
        s.m mVar = buttonProperty.f66766a;
        kotlin.jvm.internal.s.h(mVar, "buttonProperty.fontProperty");
        o(button, mVar, oTConfiguration);
        String str4 = mVar.f66789b;
        if (str4 != null && str4.length() != 0) {
            String str5 = mVar.f66789b;
            kotlin.jvm.internal.s.f(str5);
            button.setTextSize(Float.parseFloat(str5));
        }
        m(button, str2);
        o.j.h(button.getContext(), button, buttonProperty, str, str3);
    }

    public static final void o(Button button, s.m titleFontProperty, OTConfiguration oTConfiguration) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        kotlin.jvm.internal.s.i(button, "<this>");
        kotlin.jvm.internal.s.i(titleFontProperty, "titleFontProperty");
        String str = titleFontProperty.f66791d;
        if (str != null && str.length() != 0 && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            button.setTypeface(otTypeFaceMap);
            return;
        }
        int style = titleFontProperty.f66790c;
        if (style == -1 && (typeface = button.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        String str2 = titleFontProperty.f66788a;
        button.setTypeface((str2 == null || str2.length() == 0) ? Typeface.create(button.getTypeface(), style) : Typeface.create(titleFontProperty.f66788a, style));
    }

    public static final void p(ImageView imageView, String str) {
        kotlin.jvm.internal.s.i(imageView, "<this>");
        if (str == null || str.length() == 0) {
            return;
        }
        imageView.getDrawable().setTint(Color.parseColor(str));
    }

    public static final void q(SwitchCompat switchCompat, String str, String str2) {
        kotlin.jvm.internal.s.i(switchCompat, "<this>");
        if (str == null || str.length() == 0) {
            switchCompat.getTrackDrawable().setTint(b7.a.d(switchCompat.getContext(), ry.a.f66434e));
        } else {
            switchCompat.getTrackDrawable().setTint(Color.parseColor(str));
        }
        if (str2 == null || str2.length() == 0) {
            switchCompat.getThumbDrawable().setTint(b7.a.d(switchCompat.getContext(), ry.a.f66432c));
        } else {
            switchCompat.getThumbDrawable().setTint(Color.parseColor(str2));
        }
    }

    public static void r(i.d dVar, @NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull JSONObject jSONObject3) {
        SharedPreferences.Editor editorEdit = dVar.a().edit();
        editorEdit.putString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", String.valueOf(jSONObject));
        editorEdit.putString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", String.valueOf(jSONObject2));
        editorEdit.putString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", String.valueOf(jSONObject3));
        editorEdit.apply();
    }

    public static void s(@NonNull String str, @NonNull Activity activity, String str2, String str3, ImageView imageView, boolean z11) {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            int i11 = (int) (((double) displayMetrics.heightPixels) * 0.3d);
            int i12 = (int) (((double) displayMetrics.widthPixels) * 0.2d);
            gy.b bVarB = b(str, i11, i12, z11);
            if (bVarB == null) {
                OTLogger.a(6, "OTQRCodeUtils", "encodeToBitmap(): null bitMatrix");
                return;
            }
            int i13 = bVarB.i();
            int iE = bVarB.e();
            int[] iArr = new int[i13 * iE];
            if (c.b.n(str2) || c.b.n(str3)) {
                return;
            }
            int color = Color.parseColor(str2);
            int color2 = Color.parseColor(str3);
            for (int i14 = 0; i14 < iE; i14++) {
                int i15 = i14 * i13;
                for (int i16 = 0; i16 < i13; i16++) {
                    iArr[i15 + i16] = bVarB.d(i16, i14) ? color2 : color;
                }
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i13, iE, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setPixels(iArr, 0, i12, 0, 0, i13, iE);
            imageView.setImageBitmap(bitmapCreateBitmap);
        } catch (Exception e11) {
            OTLogger.a(6, "OTQRCodeUtils", "encodeToBitmap(): " + e11);
        }
    }

    public static void t(@NonNull JSONArray jSONArray, SharedPreferences sharedPreferences) {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObject = new JSONObject();
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                jSONObject.put(jSONArray.optJSONObject(i11).optString("CustomGroupId"), jSONArray.optJSONObject(i11).optString("Type"));
                if (jSONArray.optJSONObject(i11).has("SubGroups") && (jSONArrayOptJSONArray = jSONArray.optJSONObject(i11).optJSONArray("SubGroups")) != null) {
                    for (int i12 = 0; i12 < jSONArrayOptJSONArray.length(); i12++) {
                        jSONObject.put(jSONArrayOptJSONArray.optJSONObject(i12).optString("CustomGroupId"), jSONArrayOptJSONArray.optJSONObject(i12).optString("Type"));
                    }
                }
            }
            OTLogger.a(3, "OTTemplateUtils", "Groups configured: " + jSONObject);
            sharedPreferences.edit().putString("OT_GROUP_ID_OBJECT", jSONObject.toString()).apply();
        } catch (JSONException e11) {
            OTLogger.a(6, "OTTemplateUtils", "Error while saving groups in template,err: " + e11);
        }
    }

    public static void u(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str) {
        try {
            jSONObject.put(str, jSONObject2);
        } catch (JSONException e11) {
            OTLogger.a(3, "OTSharedPreferenceHelper", "Exception thrown while constructing ott data, err : " + e11.getMessage());
        }
    }

    public static boolean v(String str, boolean z11) {
        return c.b.n(str) ? z11 : "true".equalsIgnoreCase(str);
    }

    public static final boolean w(JSONObject jSONObject, String key, boolean z11) {
        kotlin.jvm.internal.s.i(key, "key");
        if (jSONObject != null) {
            try {
                return jSONObject.getBoolean(key);
            } catch (Exception unused) {
            }
        }
        return z11;
    }

    public static /* synthetic */ boolean x(JSONObject jSONObject, String str, boolean z11, int i11) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return w(jSONObject, str, z11);
    }

    public static final boolean y(s.c cVar) {
        String str;
        kotlin.jvm.internal.s.i(cVar, "<this>");
        return (!cVar.a() || (str = cVar.f66732e) == null || str.length() == 0) ? false : true;
    }

    public static boolean z(boolean z11, @NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2, String str3, String str4) {
        if (!str3.equalsIgnoreCase(str4)) {
            OTLogger.a(5, "UCPurposesDataHandler", "Invalid ID passed to update UCP Consent values");
            return false;
        }
        if (!z11) {
            str = str2;
        }
        jSONObject.put("userConsentStatus", str);
        return true;
    }
}
