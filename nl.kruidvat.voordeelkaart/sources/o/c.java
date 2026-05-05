package o;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.appcompat.app.o;
import androidx.fragment.app.u;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import f.x;
import v.g0;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public boolean a(@NonNull u uVar, @NonNull e.a aVar, OTConfiguration oTConfiguration, @NonNull OTUIDisplayReason oTUIDisplayReason) {
        i.f fVar;
        boolean z11;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        o oVarZ;
        i.f fVar2;
        boolean z12;
        boolean z13;
        String str = OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG;
        if (c.b.j(uVar, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
            return false;
        }
        OTLogger.a(4, "OneTrust", "Showing Preference Center");
        OTLogger.a(4, "OneTrust", oTUIDisplayReason.logReason());
        e.b bVar = new e.b(5);
        bVar.f24617f = oTUIDisplayReason;
        SharedPreferences sharedPreferences3 = uVar.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        SharedPreferences sharedPreferencesA = new i.d(uVar, "OTT_DEFAULT_USER", false).a();
        Boolean bool = Boolean.FALSE;
        i.f fVar3 = null;
        if (x.v(sharedPreferencesA.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            fVar = new i.f(uVar, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
            z11 = true;
        } else {
            fVar = null;
            z11 = false;
        }
        StringBuilder sb2 = new StringBuilder();
        i.f fVar4 = fVar;
        sb2.append("ui type ");
        if (z11) {
            sharedPreferences2 = sharedPreferences3;
            sharedPreferences = fVar4;
        } else {
            sharedPreferences = sharedPreferences3;
            sharedPreferences2 = sharedPreferences;
        }
        boolean z14 = z11;
        sb2.append(sharedPreferences.getInt("OT_UI_MODE_TYPE", 102));
        OTLogger.a(4, "OneTrust", sb2.toString());
        if ((z14 ? fVar4 : sharedPreferences2).getInt("OT_UI_MODE_TYPE", 102) == 101) {
            str = OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG;
            oVarZ = r.i.B(OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG, aVar, 1, oTConfiguration);
        } else {
            oVarZ = g0.z(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG, aVar, oTConfiguration);
        }
        w.b.f(uVar, oVarZ, str);
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
        SharedPreferences sharedPreferences4 = uVar.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(uVar.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            fVar2 = new i.f(uVar, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
            z12 = true;
        } else {
            fVar2 = null;
            z12 = false;
        }
        if (z12) {
            sharedPreferences4 = fVar2;
        }
        if (sharedPreferences4.getInt("OneTrustBannerShownToUser", -1) >= 1) {
            return true;
        }
        SharedPreferences sharedPreferences5 = uVar.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(uVar.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            fVar3 = new i.f(uVar, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
            z13 = true;
        } else {
            z13 = false;
        }
        if (z13) {
            sharedPreferences5 = fVar3;
        }
        sharedPreferences5.edit().putInt("OneTrustBannerShownToUser", 1).apply();
        return true;
    }
}
