package t;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class k extends RecyclerView.h<a> implements m.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m.a f70154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final OTConfiguration f70155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public OTPublishersHeadlessSDK f70156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public JSONArray f70157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Context f70158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e.a f70159i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public v.d0 f70160j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public s.x f70161k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f70162l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f70163m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f70164n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public w.c f70165o;

    public static class a extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public TextView f70166u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public TextView f70167v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public SwitchCompat f70168w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public ImageView f70169x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public View f70170y;

        public a(View view) {
            super(view);
            this.f70166u = (TextView) view.findViewById(ry.d.N1);
            this.f70168w = (SwitchCompat) view.findViewById(ry.d.O0);
            this.f70167v = (TextView) view.findViewById(ry.d.C);
            this.f70170y = view.findViewById(ry.d.G6);
            this.f70169x = (ImageView) view.findViewById(ry.d.f66620v4);
        }
    }

    public k(@NonNull Context context, @NonNull w.c cVar, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @NonNull e.a aVar, m.a aVar2, OTConfiguration oTConfiguration) {
        this.f70165o = cVar;
        this.f70157g = cVar.n();
        this.f70158h = context;
        this.f70156f = oTPublishersHeadlessSDK;
        this.f70159i = aVar;
        this.f70154d = aVar2;
        this.f70161k = cVar.a();
        this.f70155e = oTConfiguration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(int i11, JSONObject jSONObject, View view) {
        if (this.f70160j.isAdded()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("SUBGROUP_ARRAY", jSONObject.toString());
        if (jSONObject.has("SubGroups")) {
            bundle.putInt("PARENT_POSITION", i11);
        }
        bundle.putString("sdkLevelOptOutShow", this.f70165o.G);
        this.f70160j.setArguments(bundle);
        this.f70160j.show(((androidx.fragment.app.u) this.f70158h).getSupportFragmentManager(), OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(JSONObject jSONObject, a aVar, CompoundButton compoundButton, boolean z11) {
        try {
            String string = jSONObject.getString("CustomGroupId");
            this.f70156f.updatePurposeConsent(string, z11);
            OTLogger.a(3, "OTPCGroupsAdapter", "updated consent of group : " + string + ":" + this.f70156f.getPurposeConsentLocal(string));
            e.b bVar = new e.b(7);
            bVar.f24613b = string;
            bVar.f24614c = z11 ? 1 : 0;
            e.a aVar2 = this.f70159i;
            if (aVar2 != null) {
                aVar2.a(bVar);
            } else {
                OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
            if (z11) {
                L(aVar.f70168w);
            } else {
                G(aVar.f70168w);
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "error while updating parent " + e11.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(JSONObject jSONObject, a aVar, String str, View view) {
        try {
            if (jSONObject.has("SubGroups")) {
                JSONArray jSONArray = jSONObject.getJSONArray("SubGroups");
                boolean zIsChecked = aVar.f70168w.isChecked();
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                    String string = jSONObject2.getString("CustomGroupId");
                    if (jSONObject2.optBoolean("HasConsentOptOut", false)) {
                        K(zIsChecked, string);
                        this.f70156f.updatePurposeConsent(string, zIsChecked);
                    }
                }
            }
            K(aVar.f70168w.isChecked(), str);
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "error in setting subgroup consent parent " + e11.getMessage());
        }
    }

    public final void F(@NonNull TextView textView, String str, o.a aVar) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        textView.setText(str);
        textView.setTextColor(Color.parseColor(aVar.c()));
        if (!c.b.n(aVar.f55401o)) {
            textView.setTextSize(Float.parseFloat(aVar.f55401o));
        }
        o.j.q(textView, aVar.f55400n);
        textView.setVisibility(aVar.f55399m);
        s.m mVar = aVar.f66766a;
        OTConfiguration oTConfiguration = this.f70155e;
        String str2 = mVar.f66791d;
        if (!c.b.n(str2) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str2)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int style = mVar.f66790c;
        if (style == -1 && (typeface = textView.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        textView.setTypeface(!c.b.n(mVar.f66788a) ? Typeface.create(mVar.f66788a, style) : Typeface.create(textView.getTypeface(), style));
    }

    public final void G(@NonNull SwitchCompat switchCompat) {
        Context context = this.f70158h;
        String str = this.f70162l;
        String str2 = this.f70164n;
        if (c.b.n(str)) {
            switchCompat.getTrackDrawable().setTint(b7.a.d(context, ry.a.f66434e));
        } else {
            switchCompat.getTrackDrawable().setTint(Color.parseColor(str));
        }
        switchCompat.getThumbDrawable().setTint(!c.b.n(str2) ? Color.parseColor(str2) : b7.a.d(context, ry.a.f66432c));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void q(@NonNull final a aVar, int i11) {
        try {
            final int iK = aVar.k();
            final JSONObject jSONObject = this.f70157g.getJSONObject(iK);
            s.x xVar = this.f70161k;
            this.f70162l = xVar.f66860e;
            this.f70163m = xVar.f66858c;
            this.f70164n = xVar.f66859d;
            String str = this.f70165o.f82093s;
            if (!c.b.n(str)) {
                o.j.p(aVar.f70169x, str);
            }
            int i12 = 0;
            boolean zOptBoolean = jSONObject.optBoolean("HasConsentOptOut", false);
            final String string = jSONObject.getString("CustomGroupId");
            o.a aVar2 = this.f70165o.f82097w;
            F(aVar.f70167v, aVar2.a(), aVar2);
            o.a aVar3 = this.f70165o.f82098x;
            TextView textView = aVar.f70166u;
            String strOptString = jSONObject.optString("GroupNameMobile");
            if (c.b.n(strOptString)) {
                strOptString = jSONObject.optString("GroupName");
            }
            F(textView, strOptString, aVar3);
            w.b.c(aVar.f70170y, this.f70165o.f82094t);
            if (aVar.k() == 0) {
                OTLogger.a(3, "OT_Automation", "setLineBreakColor PC List: " + this.f70165o.f82094t);
            }
            if (this.f70157g.getJSONObject(iK).getString("Status").contains("always")) {
                aVar.f70168w.setVisibility(8);
                aVar.f70167v.setVisibility(0);
            } else {
                aVar.f70167v.setVisibility(4);
                if (zOptBoolean) {
                    aVar.f70168w.setVisibility(0);
                } else {
                    aVar.f70168w.setVisibility(8);
                }
            }
            aVar.f70168w.setOnCheckedChangeListener(null);
            aVar.f70168w.setOnClickListener(null);
            aVar.f70168w.setContentDescription(this.f70165o.H);
            aVar.f70166u.setLabelFor(ry.d.O0);
            aVar.f70168w.setChecked(this.f70156f.getPurposeConsentLocal(string) == 1);
            if (this.f70156f.getPurposeConsentLocal(string) == 1) {
                L(aVar.f70168w);
            } else {
                G(aVar.f70168w);
            }
            aVar.f70168w.setOnClickListener(new View.OnClickListener() { // from class: t.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f70127a.I(jSONObject, aVar, string, view);
                }
            });
            aVar.f70168w.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: t.i
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    this.f70131a.H(jSONObject, aVar, compoundButton, z11);
                }
            });
            e.a aVar4 = this.f70159i;
            OTConfiguration oTConfiguration = this.f70155e;
            w.c cVar = this.f70165o;
            v.d0 d0Var = new v.d0();
            Bundle bundle = new Bundle();
            bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
            d0Var.setArguments(bundle);
            d0Var.f76675i2 = aVar4;
            d0Var.f76697u2 = oTConfiguration;
            d0Var.f76699w2 = cVar;
            this.f70160j = d0Var;
            d0Var.X = this;
            d0Var.Q = this.f70156f;
            aVar.f8100a.setOnClickListener(new View.OnClickListener() { // from class: t.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f70144a.E(iK, jSONObject, view);
                }
            });
            View view = aVar.f70170y;
            if (i11 == this.f70157g.length() - 1) {
                i12 = 8;
            }
            view.setVisibility(i12);
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "error in rendering groups " + e11.getMessage());
        }
    }

    public final void K(boolean z11, @NonNull String str) {
        i.f fVar;
        boolean z12;
        Context context = this.f70158h;
        new JSONObject();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (f.x.v(new i.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z12 = true;
        } else {
            fVar = null;
            z12 = false;
        }
        if (z12) {
            sharedPreferences = fVar;
        }
        new i.e(context);
        String string = sharedPreferences.getString("OTT_INTERNAL_SDK_GROUP_MAP", "");
        JSONArray jSONArray = new JSONArray();
        if (!c.b.n(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                if (jSONObject.has(str)) {
                    jSONArray = new JSONArray(jSONObject.get(str).toString());
                }
            } catch (JSONException e11) {
                OTLogger.a(6, "SdkListHelper", "Error while fetching Sdks by group : " + e11.getMessage());
            }
        }
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            this.f70156f.updateSDKConsentStatus(jSONArray.get(i11).toString(), z11);
        }
    }

    public final void L(@NonNull SwitchCompat switchCompat) {
        Context context = this.f70158h;
        String str = this.f70162l;
        String str2 = this.f70163m;
        if (c.b.n(str)) {
            switchCompat.getTrackDrawable().setTint(b7.a.d(context, ry.a.f66434e));
        } else {
            switchCompat.getTrackDrawable().setTint(Color.parseColor(str));
        }
        switchCompat.getThumbDrawable().setTint(!c.b.n(str2) ? Color.parseColor(str2) : b7.a.d(context, ry.a.f66432c));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.f70157g.length();
    }

    @Override // m.a
    public void m(int i11) {
        if (i11 == 4) {
            j();
        }
        m.a aVar = this.f70154d;
        if (aVar != null) {
            aVar.m(i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @NonNull
    public RecyclerView.g0 s(ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(ry.e.f66675u, viewGroup, false));
    }
}
