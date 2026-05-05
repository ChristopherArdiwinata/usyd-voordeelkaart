package o;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.u;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import f.x;
import kotlin.jvm.internal.s;
import l30.z;
import v.q;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public boolean a(@NonNull u uVar, @NonNull e.a eventListenerSetter, OTConfiguration oTConfiguration, @NonNull OTUIDisplayReason oTUIDisplayReason) {
        boolean z11;
        SharedPreferences fVar;
        boolean z12;
        i.f fVar2;
        i.f fVar3;
        if (c.b.j(uVar, OTFragmentTags.OT_BANNER_FRAGMENT_TAG)) {
            return false;
        }
        SharedPreferences sharedPreferences = uVar.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        SharedPreferences sharedPreferencesA = new i.d(uVar, "OTT_DEFAULT_USER", false).a();
        Boolean bool = Boolean.FALSE;
        if (x.v(sharedPreferencesA.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            fVar = new i.f(uVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z11 = true;
        } else {
            z11 = false;
            fVar = null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ui type ");
        sb2.append((z11 ? fVar : sharedPreferences).getInt("OT_UI_MODE_TYPE", 102));
        OTLogger.a(4, "OneTrust", sb2.toString());
        if (!z11) {
            fVar = sharedPreferences;
        }
        if (fVar.getInt("OT_UI_MODE_TYPE", 102) == 101) {
            w.b.f(uVar, r.i.B(OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG, eventListenerSetter, 0, oTConfiguration), OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
        } else {
            q.f76900l.getClass();
            s.i(OTFragmentTags.OT_BANNER_FRAGMENT_TAG, "fragmentTag");
            s.i(eventListenerSetter, "eventListenerSetter");
            Bundle bundleB = j7.c.b(z.a(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_BANNER_FRAGMENT_TAG));
            q qVar = new q();
            qVar.setArguments(bundleB);
            qVar.f76904d = eventListenerSetter;
            qVar.f76905e = oTConfiguration;
            w.b.f(uVar, qVar, OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
        }
        OTLogger.a(4, "OneTrust", "Showing Banner");
        OTLogger.a(4, "OneTrust", oTUIDisplayReason.logReason());
        e.b bVar = new e.b(1);
        bVar.f24617f = oTUIDisplayReason;
        if (eventListenerSetter != null) {
            eventListenerSetter.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
        SharedPreferences sharedPreferences2 = uVar.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(uVar.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            fVar2 = new i.f(uVar, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            z12 = true;
        } else {
            z12 = false;
            fVar2 = null;
        }
        if (z12) {
            sharedPreferences2 = fVar2;
        }
        if (sharedPreferences2.getInt("OneTrustBannerShownToUser", -1) >= 1) {
            return true;
        }
        boolean z13 = false;
        SharedPreferences sharedPreferences3 = uVar.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (x.v(uVar.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            fVar3 = new i.f(uVar, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
            z13 = true;
        } else {
            fVar3 = null;
        }
        if (z13) {
            sharedPreferences3 = fVar3;
        }
        sharedPreferences3.edit().putInt("OneTrustBannerShownToUser", 1).apply();
        return true;
    }
}
