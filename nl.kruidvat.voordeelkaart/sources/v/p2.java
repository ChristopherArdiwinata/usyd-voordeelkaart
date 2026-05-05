package v;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import gk0.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ve0.z;

/* JADX INFO: loaded from: classes.dex */
public class p2 extends com.google.android.material.bottomsheet.b implements View.OnClickListener {
    public ImageView A;
    public Context B;
    public OTPublishersHeadlessSDK C;
    public JSONObject D;
    public SwitchCompat E;
    public SwitchCompat F;
    public RecyclerView H;
    public RecyclerView L;
    public RecyclerView M;
    public RecyclerView N;
    public RecyclerView Q;
    public View W1;
    public RecyclerView X;
    public View X1;
    public RelativeLayout Y;
    public String Y1;
    public RelativeLayout Z;
    public String Z1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    public String f76867a2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f76868b;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public String f76869b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f76870c;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    public String f76871c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f76872d;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public LinearLayout f76873d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    public s.c0 f76874d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f76875e;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    public OTConfiguration f76876e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f76877f;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    public s.v f76878f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f76879g;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    public o.j f76880g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f76881h;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    public e.a f76882h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f76883i;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public TextView f76884i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView f76885j;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    public w.c f76886j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextView f76887k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TextView f76888l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public TextView f76889m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TextView f76890n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TextView f76891o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public TextView f76892p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public TextView f76893q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public RecyclerView f76894r;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public LinearLayout f76895s1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public RelativeLayout f76896x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public String f76897x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public com.google.android.material.bottomsheet.a f76898y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public b f76899y1;

    public interface a {
        void a(JSONObject jSONObject);
    }

    public interface b {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(DialogInterface dialogInterface) {
        JSONObject jSONObject;
        this.f76898y = (com.google.android.material.bottomsheet.a) dialogInterface;
        this.f76880g2.k(getActivity(), this.f76898y);
        this.f76898y.setCancelable(false);
        com.google.android.material.bottomsheet.a aVar = this.f76898y;
        if (aVar != null && (jSONObject = this.D) != null) {
            aVar.setTitle(jSONObject.optString("name"));
        }
        this.f76898y.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: v.o2
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i11, KeyEvent keyEvent) {
                return this.f76863a.K(dialogInterface2, i11, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(View view) {
        e.b bVar = new e.b(15);
        bVar.f24613b = this.f76897x1;
        bVar.f24614c = this.E.isChecked() ? 1 : 0;
        e.a aVar = this.f76882h2;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
        bVar.f24616e = OTVendorListMode.IAB;
        e.a aVar2 = this.f76882h2;
        if (aVar2 != null) {
            aVar2.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(CompoundButton compoundButton, boolean z11) {
        Context context;
        SwitchCompat switchCompat;
        String str;
        String str2;
        this.C.updateVendorConsent(OTVendorListMode.IAB, this.f76897x1, z11);
        o.j jVar = this.f76880g2;
        if (z11) {
            context = this.B;
            switchCompat = this.E;
            str = this.f76871c2;
            str2 = this.f76867a2;
        } else {
            context = this.B;
            switchCompat = this.E;
            str = this.f76871c2;
            str2 = this.f76869b2;
        }
        jVar.j(context, switchCompat, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        t.i0 i0Var = new t.i0(jSONObject3, this.C, this.f76874d2, jSONObject);
        try {
            if (c.a.d(jSONObject3)) {
                this.f76896x.setVisibility(8);
            }
            if (!c.a.d(jSONObject3) && jSONObject3.has("disclosures") && jSONObject3.getJSONArray("disclosures").length() > 0) {
                this.f76896x.setVisibility(0);
                this.f76892p.setVisibility(0);
                this.X.setLayoutManager(new LinearLayoutManager(this.B));
                this.X.setAdapter(i0Var);
            }
            JSONArray jSONArray = new JSONArray();
            if (jSONObject3.has("domains")) {
                jSONArray = jSONObject3.getJSONArray("domains");
            }
            if (c.a.c(jSONArray)) {
                return;
            }
            this.f76896x.setVisibility(0);
            this.f76893q.setVisibility(0);
            this.f76893q.setText(jSONObject2.optString("PCVLSDomainsUsed"));
            t.j0 j0Var = new t.j0(jSONArray, jSONObject2, this.f76874d2);
            this.f76894r.setLayoutManager(new LinearLayoutManager(this.B));
            this.f76894r.setAdapter(j0Var);
        } catch (JSONException e11) {
            OTLogger.a(6, "VendorDetail", "showVendorDisclosureDetails: " + e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean K(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i11 != 4) {
            return false;
        }
        dismiss();
        b bVar = this.f76899y1;
        if (bVar == null) {
            return false;
        }
        bVar.a();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(View view) {
        e.b bVar = new e.b(16);
        bVar.f24613b = this.f76897x1;
        bVar.f24614c = this.F.isChecked() ? 1 : 0;
        e.a aVar = this.f76882h2;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(CompoundButton compoundButton, boolean z11) {
        Context context;
        SwitchCompat switchCompat;
        String str;
        String str2;
        this.C.updateVendorLegitInterest(OTVendorListMode.IAB, this.f76897x1, z11);
        o.j jVar = this.f76880g2;
        if (z11) {
            context = this.B;
            switchCompat = this.F;
            str = this.f76871c2;
            str2 = this.f76867a2;
        } else {
            context = this.B;
            switchCompat = this.F;
            str = this.f76871c2;
            str2 = this.f76869b2;
        }
        jVar.j(context, switchCompat, str, str2);
    }

    public final void H(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, @NonNull String str5, @NonNull String str6) {
        this.f76870c.setTextColor(Color.parseColor(this.Z1));
        this.f76885j.setTextColor(Color.parseColor(this.Z1));
        this.f76887k.setTextColor(Color.parseColor(str2));
        this.f76888l.setTextColor(Color.parseColor(str3));
        this.Z.setBackgroundColor(Color.parseColor(str));
        this.Y.setBackgroundColor(Color.parseColor(str));
        this.f76895s1.setBackgroundColor(Color.parseColor(str));
        this.f76873d1.setBackgroundColor(Color.parseColor(str));
        this.A.setColorFilter(Color.parseColor(str5), PorterDuff.Mode.SRC_IN);
        this.f76872d.setTextColor(Color.parseColor(str6));
        this.f76875e.setTextColor(Color.parseColor(str4));
        this.f76881h.setTextColor(Color.parseColor(str4));
        this.f76883i.setTextColor(Color.parseColor(str4));
        this.f76879g.setTextColor(Color.parseColor(str4));
        this.f76877f.setTextColor(Color.parseColor(str4));
        this.f76889m.setTextColor(Color.parseColor(str4));
        this.f76891o.setTextColor(Color.parseColor(this.Y1));
        this.f76890n.setTextColor(Color.parseColor(this.Y1));
        this.f76892p.setTextColor(Color.parseColor(str4));
        this.f76893q.setTextColor(Color.parseColor(str4));
    }

    public final void I(@NonNull JSONObject jSONObject) {
        if (this.D.getJSONArray("purposes").length() > 0) {
            this.f76875e.setVisibility(0);
            TextView textView = this.f76875e;
            textView.setText(jSONObject.optString("BConsentPurposesText", getString(ry.f.f66689i)));
            ViewCompat.k0(textView, true);
            this.H.setVisibility(0);
            this.H.setLayoutManager(new LinearLayoutManager(this.B));
            this.H.setAdapter(new t.g0(this.D.getJSONArray("purposes"), this.Y1, this.f76874d2, this.f76876e2, OTVendorListMode.IAB));
            this.H.setNestedScrollingEnabled(false);
        }
        if (this.D.getJSONArray("legIntPurposes").length() > 0) {
            this.f76877f.setVisibility(0);
            TextView textView2 = this.f76877f;
            textView2.setText(jSONObject.optString("BLegitimateInterestPurposesText", getString(ry.f.f66685e)));
            ViewCompat.k0(textView2, true);
            this.L.setVisibility(0);
            this.L.setLayoutManager(new LinearLayoutManager(this.B));
            this.L.setAdapter(new t.g0(this.D.getJSONArray("legIntPurposes"), this.Y1, this.f76874d2, this.f76876e2, OTVendorListMode.IAB));
            this.L.setNestedScrollingEnabled(false);
        }
        if (this.D.getJSONArray("features").length() > 0) {
            this.f76879g.setVisibility(0);
            TextView textView3 = this.f76879g;
            textView3.setText(jSONObject.optString("BFeaturesText", getString(ry.f.f66688h)));
            ViewCompat.k0(textView3, true);
            this.M.setVisibility(0);
            this.M.setLayoutManager(new LinearLayoutManager(this.B));
            this.M.setAdapter(new t.g0(this.D.getJSONArray("features"), this.Y1, this.f76874d2, this.f76876e2, OTVendorListMode.IAB));
            this.M.setNestedScrollingEnabled(false);
        }
        if (this.D.getJSONArray("specialFeatures").length() > 0) {
            this.f76883i.setVisibility(0);
            TextView textView4 = this.f76883i;
            textView4.setText(jSONObject.optString("BSpecialFeaturesText", getString(ry.f.f66686f)));
            ViewCompat.k0(textView4, true);
            this.N.setVisibility(0);
            this.N.setLayoutManager(new LinearLayoutManager(this.B));
            this.N.setAdapter(new t.g0(this.D.getJSONArray("specialFeatures"), this.Y1, this.f76874d2, this.f76876e2, OTVendorListMode.IAB));
            this.N.setNestedScrollingEnabled(false);
        }
        if (this.D.getJSONArray("specialPurposes").length() > 0) {
            this.f76881h.setVisibility(0);
            TextView textView5 = this.f76881h;
            textView5.setText(jSONObject.optString("BSpecialPurposesText", getString(ry.f.f66687g)));
            ViewCompat.k0(textView5, true);
            this.Q.setVisibility(0);
            this.Q.setLayoutManager(new LinearLayoutManager(this.B));
            this.Q.setAdapter(new t.g0(this.D.getJSONArray("specialPurposes"), this.Y1, this.f76874d2, this.f76876e2, OTVendorListMode.IAB));
            this.Q.setNestedScrollingEnabled(false);
        }
    }

    public final void L() {
        if (!c.b.n(this.f76874d2.f66738e.f66729b)) {
            this.f76870c.setTextAlignment(Integer.parseInt(this.f76874d2.f66738e.f66729b));
        }
        if (!c.b.n(this.f76874d2.f66741h.f66729b)) {
            this.f76887k.setTextAlignment(Integer.parseInt(this.f76874d2.f66741h.f66729b));
        }
        if (!c.b.n(this.f76874d2.f66742i.f66729b)) {
            this.f76888l.setTextAlignment(Integer.parseInt(this.f76874d2.f66742i.f66729b));
        }
        if (!c.b.n(this.f76874d2.f66739f.f66729b)) {
            int i11 = Integer.parseInt(this.f76874d2.f66739f.f66729b);
            this.f76875e.setTextAlignment(i11);
            this.f76879g.setTextAlignment(i11);
            this.f76883i.setTextAlignment(i11);
            this.f76881h.setTextAlignment(i11);
            this.f76877f.setTextAlignment(i11);
            this.f76889m.setTextAlignment(i11);
            this.f76892p.setTextAlignment(i11);
            this.f76893q.setTextAlignment(i11);
        }
        if (c.b.n(this.f76874d2.f66740g.f66729b)) {
            return;
        }
        int i12 = Integer.parseInt(this.f76874d2.f66740g.f66729b);
        this.f76890n.setTextAlignment(i12);
        this.f76891o.setTextAlignment(i12);
    }

    public final void O(@NonNull JSONObject jSONObject) {
        s.c cVar = this.f76874d2.f66738e;
        this.Z1 = !c.b.n(cVar.f66730c) ? cVar.f66730c : jSONObject.optString("PcTextColor");
        s.c cVar2 = this.f76874d2.f66740g;
        this.Y1 = !c.b.n(cVar2.f66730c) ? cVar2.f66730c : jSONObject.optString("PcTextColor");
    }

    public final void P() {
        this.f76872d.setOnClickListener(this);
        this.A.setOnClickListener(this);
        this.E.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: v.i2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                this.f76799a.G(compoundButton, z11);
            }
        });
        this.F.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: v.j2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                this.f76819a.N(compoundButton, z11);
            }
        });
        this.E.setOnClickListener(new View.OnClickListener() { // from class: v.k2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f76841a.F(view);
            }
        });
        this.F.setOnClickListener(new View.OnClickListener() { // from class: v.l2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f76846a.M(view);
            }
        });
    }

    public final void Q(@NonNull JSONObject jSONObject) {
        try {
            int iB = o.j.b(this.B, this.f76876e2);
            s.b0 b0Var = new s.b0(this.B, iB);
            this.f76874d2 = b0Var.f();
            this.f76878f2 = b0Var.f66722a.d();
            O(jSONObject);
            String str = this.f76874d2.f66739f.f66730c;
            String strOptString = jSONObject.optString("PcTextColor");
            String str2 = "#696969";
            if (!c.b.n(str)) {
                strOptString = str;
            } else if (c.b.n(strOptString)) {
                strOptString = iB == 11 ? "#FFFFFF" : "#696969";
            }
            String str3 = this.f76874d2.f66741h.f66730c;
            String strOptString2 = jSONObject.optString("PcTextColor");
            if (c.b.n(str3)) {
                str3 = !c.b.n(strOptString2) ? strOptString2 : iB == 11 ? "#FFFFFF" : "#696969";
            }
            String str4 = this.f76874d2.f66742i.f66730c;
            String strOptString3 = jSONObject.optString("PcTextColor");
            if (c.b.n(str4)) {
                str4 = !c.b.n(strOptString3) ? strOptString3 : iB == 11 ? "#FFFFFF" : "#696969";
            }
            String str5 = this.f76874d2.f66734a;
            String strOptString4 = jSONObject.optString("PcBackgroundColor");
            if (c.b.n(str5)) {
                str5 = !c.b.n(strOptString4) ? strOptString4 : iB == 11 ? "#2F2F2F" : "#FFFFFF";
            }
            String str6 = this.f76874d2.f66744k;
            String strOptString5 = jSONObject.optString("PcTextColor");
            if (!c.b.n(str6)) {
                str2 = str6;
            } else if (!c.b.n(strOptString5)) {
                str2 = strOptString5;
            } else if (iB == 11) {
                str2 = "#FFFFFF";
            }
            T();
            String strG = this.f76880g2.g(this.f76874d2.f66743j.f66793a, jSONObject.optString("PcLinksTextColor"));
            s.v vVar = this.f76878f2;
            if (vVar == null || vVar.f66838a) {
                TextView textView = this.f76872d;
                textView.setPaintFlags(textView.getPaintFlags() | 8);
            }
            a();
            L();
            R();
            H(str5, str3, str4, strOptString, str2, strG);
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "Error while applying styles to Vendor details, err : " + e11.getMessage());
        }
    }

    public final void R() {
        this.f76880g2.r(this.f76870c, this.f76874d2.f66738e.f66728a, this.f76876e2);
        this.f76880g2.r(this.f76872d, this.f76874d2.f66743j.f66793a.f66728a, this.f76876e2);
        s.m mVar = this.f76874d2.f66739f.f66728a;
        this.f76880g2.r(this.f76875e, mVar, this.f76876e2);
        this.f76880g2.r(this.f76877f, mVar, this.f76876e2);
        this.f76880g2.r(this.f76881h, mVar, this.f76876e2);
        this.f76880g2.r(this.f76883i, mVar, this.f76876e2);
        this.f76880g2.r(this.f76879g, mVar, this.f76876e2);
        this.f76880g2.r(this.f76889m, mVar, this.f76876e2);
        this.f76880g2.r(this.f76892p, mVar, this.f76876e2);
        this.f76880g2.r(this.f76893q, mVar, this.f76876e2);
        s.m mVar2 = this.f76874d2.f66740g.f66728a;
        this.f76880g2.r(this.f76890n, mVar2, this.f76876e2);
        this.f76880g2.r(this.f76891o, mVar2, this.f76876e2);
        this.f76880g2.r(this.f76887k, this.f76874d2.f66741h.f66728a, this.f76876e2);
        this.f76880g2.r(this.f76888l, this.f76874d2.f66742i.f66728a, this.f76876e2);
    }

    public final void S(@NonNull final JSONObject jSONObject) {
        i.f fVar;
        if (!this.D.has("deviceStorageDisclosureUrl")) {
            this.f76896x.setVisibility(8);
            return;
        }
        this.f76892p.setVisibility(8);
        this.f76892p.setText(String.format("%s:", jSONObject.optString("PCenterVendorListDisclosure")));
        String string = this.D.getString("deviceStorageDisclosureUrl");
        Context context = this.B;
        boolean z11 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (f.x.v(new i.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z11 = true;
        } else {
            fVar = null;
        }
        if (z11) {
            sharedPreferences = fVar;
        }
        String string2 = sharedPreferences.getString("OT_IAB_PURPOSES_TRANSLATED", "");
        JSONObject jSONObject2 = new JSONObject();
        if (!c.b.n(string2)) {
            jSONObject2 = new JSONObject(string2);
        }
        final JSONObject jSONObject3 = new JSONObject();
        if (jSONObject2.has("purposes")) {
            jSONObject3 = jSONObject2.getJSONObject("purposes");
        }
        h.e eVar = new h.e(this.B);
        a aVar = new a() { // from class: v.n2
            @Override // v.p2.a
            public final void a(JSONObject jSONObject4) {
                this.f76856a.J(jSONObject3, jSONObject, jSONObject4);
            }
        };
        OTLogger.a(3, "NetworkRequestHandler", "IAB Vendor Disclosure API called ");
        ((h.a) new z.b().b("https://geolocation.1trust.app/").a(ik0.k.f()).f(new z.a().c()).d().b(h.a.class)).c(string).r0(new h.i(eVar, new JSONObject[1], aVar));
    }

    public final void T() {
        String str = this.f76874d2.f66736c;
        if (str != null && !c.b.n(str)) {
            this.f76869b2 = this.f76874d2.f66736c;
        }
        String str2 = this.f76874d2.f66735b;
        if (str2 != null && !c.b.n(str2)) {
            this.f76867a2 = this.f76874d2.f66735b;
        }
        String str3 = this.f76874d2.f66737d;
        if (str3 == null || c.b.n(str3)) {
            return;
        }
        this.f76871c2 = this.f76874d2.f66737d;
    }

    public final void a() {
        if (!c.b.n(this.f76874d2.f66738e.f66728a.f66789b)) {
            this.f76870c.setTextSize(Float.parseFloat(this.f76874d2.f66738e.f66728a.f66789b));
        }
        if (!c.b.n(this.f76874d2.f66741h.f66728a.f66789b)) {
            this.f76887k.setTextSize(Float.parseFloat(this.f76874d2.f66741h.f66728a.f66789b));
        }
        if (!c.b.n(this.f76874d2.f66742i.f66728a.f66789b)) {
            this.f76888l.setTextSize(Float.parseFloat(this.f76874d2.f66742i.f66728a.f66789b));
        }
        String str = this.f76874d2.f66743j.f66793a.f66728a.f66789b;
        if (!c.b.n(str)) {
            this.f76872d.setTextSize(Float.parseFloat(str));
        }
        if (!c.b.n(this.f76874d2.f66739f.f66728a.f66789b)) {
            float f11 = Float.parseFloat(this.f76874d2.f66739f.f66728a.f66789b);
            this.f76875e.setTextSize(f11);
            this.f76877f.setTextSize(f11);
            this.f76881h.setTextSize(f11);
            this.f76883i.setTextSize(f11);
            this.f76879g.setTextSize(f11);
            this.f76889m.setTextSize(f11);
            this.f76892p.setTextSize(f11);
            this.f76893q.setTextSize(f11);
        }
        if (c.b.n(this.f76874d2.f66740g.f66728a.f66789b)) {
            return;
        }
        float f12 = Float.parseFloat(this.f76874d2.f66740g.f66728a.f66789b);
        this.f76890n.setTextSize(f12);
        this.f76891o.setTextSize(f12);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != ry.d.f66598s6) {
            if (id2 == ry.d.f66591s) {
                c.b.m(this.B, this.f76868b);
            }
        } else {
            dismiss();
            b bVar = this.f76899y1;
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f76880g2.k(getActivity(), this.f76898y);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        if (this.C == null && getActivity() != null) {
            this.C = new OTPublishersHeadlessSDK(getActivity());
        }
        androidx.fragment.app.u activity = getActivity();
        if (w.b.i(activity, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG)) {
            SharedPreferences sharedPreferences = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
            if (c.b.n(string)) {
                string = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            }
            if (!string.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                String string2 = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", OTThemeConstants.NO_SDK_THEME_OVERRIDE);
                if (!c.b.n(string2)) {
                    str = string2;
                }
                if (!str.equals(OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR_LANDSCAPE_FULL_SCREEN)) {
                    return;
                }
            }
            OTLogger.a(3, "OneTrust", "set theme to OT defined theme ");
            setStyle(0, ry.g.f66701a);
        }
    }

    @Override // com.google.android.material.bottomsheet.b, androidx.appcompat.app.o, androidx.fragment.app.o
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: v.m2
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f76851a.E(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.B = getContext();
        this.f76886j2 = new w.c();
        if (!this.f76886j2.m(this.C, this.B, o.j.b(this.B, this.f76876e2))) {
            dismiss();
            return null;
        }
        Context context = this.B;
        int i11 = ry.e.R;
        if (new c.b().w(context)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.c(context, ry.g.f66702b));
        }
        View viewInflate = layoutInflater.inflate(i11, viewGroup, false);
        this.f76870c = (TextView) viewInflate.findViewById(ry.d.f66583r);
        this.f76872d = (TextView) viewInflate.findViewById(ry.d.f66591s);
        this.Y = (RelativeLayout) viewInflate.findViewById(ry.d.f66606t6);
        this.Z = (RelativeLayout) viewInflate.findViewById(ry.d.f66590r6);
        this.f76885j = (TextView) viewInflate.findViewById(ry.d.f66567p);
        this.A = (ImageView) viewInflate.findViewById(ry.d.f66598s6);
        int i12 = ry.d.f66495g;
        this.E = (SwitchCompat) viewInflate.findViewById(i12);
        int i13 = ry.d.f66471d;
        this.F = (SwitchCompat) viewInflate.findViewById(i13);
        this.f76873d1 = (LinearLayout) viewInflate.findViewById(ry.d.f66542l6);
        this.f76887k = (TextView) viewInflate.findViewById(ry.d.f66503h);
        this.f76888l = (TextView) viewInflate.findViewById(ry.d.f66463c);
        this.W1 = viewInflate.findViewById(ry.d.f66602t2);
        this.X1 = viewInflate.findViewById(ry.d.Q0);
        this.H = (RecyclerView) viewInflate.findViewById(ry.d.f66566o6);
        this.L = (RecyclerView) viewInflate.findViewById(ry.d.f66518i6);
        this.M = (RecyclerView) viewInflate.findViewById(ry.d.f66510h6);
        this.N = (RecyclerView) viewInflate.findViewById(ry.d.f66574p6);
        this.Q = (RecyclerView) viewInflate.findViewById(ry.d.f66486e6);
        this.f76875e = (TextView) viewInflate.findViewById(ry.d.f66575q);
        this.f76877f = (TextView) viewInflate.findViewById(ry.d.f66455b);
        this.f76879g = (TextView) viewInflate.findViewById(ry.d.f66447a);
        this.f76883i = (TextView) viewInflate.findViewById(ry.d.f66479e);
        this.f76881h = (TextView) viewInflate.findViewById(ry.d.f66487f);
        this.f76889m = (TextView) viewInflate.findViewById(ry.d.f66551n);
        this.f76890n = (TextView) viewInflate.findViewById(ry.d.f66559o);
        this.f76891o = (TextView) viewInflate.findViewById(ry.d.f66543m);
        this.f76896x = (RelativeLayout) viewInflate.findViewById(ry.d.Z0);
        this.f76892p = (TextView) viewInflate.findViewById(ry.d.f66519j);
        this.X = (RecyclerView) viewInflate.findViewById(ry.d.f66511i);
        this.f76895s1 = (LinearLayout) viewInflate.findViewById(ry.d.V3);
        this.f76884i2 = (TextView) viewInflate.findViewById(ry.d.O6);
        this.f76893q = (TextView) viewInflate.findViewById(ry.d.f66527k);
        this.f76894r = (RecyclerView) viewInflate.findViewById(ry.d.f66535l);
        this.f76880g2 = new o.j();
        P();
        try {
            JSONObject preferenceCenterData = this.C.getPreferenceCenterData();
            Q(preferenceCenterData);
            String strOptString = preferenceCenterData.optString("BConsentText");
            this.f76887k.setText(strOptString);
            this.E.setContentDescription(strOptString);
            String strOptString2 = preferenceCenterData.optString("BLegitInterestText");
            this.f76888l.setText(strOptString2);
            this.F.setContentDescription(strOptString2);
            if (preferenceCenterData.has("PCenterViewPrivacyPolicyText")) {
                this.f76872d.setText(preferenceCenterData.getString("PCenterViewPrivacyPolicyText"));
                if (preferenceCenterData.has("PCPrivacyLinkActionAriaLabel")) {
                    w.b.e(this.f76872d, preferenceCenterData.optString("PCPrivacyLinkActionAriaLabel"));
                }
            }
            if (preferenceCenterData.has("PCenterBackText")) {
                this.A.setContentDescription(preferenceCenterData.optString("PCenterBackText"));
            }
            if (getArguments() != null) {
                String string = getArguments().getString("vendorId");
                this.f76897x1 = string;
                JSONObject vendorDetails = this.C.getVendorDetails(OTVendorListMode.IAB, string);
                this.D = vendorDetails;
                if (vendorDetails != null) {
                    String string2 = vendorDetails.getString("name");
                    this.f76870c.setText(string2);
                    ViewCompat.k0(this.f76870c, true);
                    if (w.b.h(this.B)) {
                        w.b.b(this.B, string2, this.f76873d1, i12);
                        w.b.b(this.B, string2, this.f76873d1, i13);
                    }
                    this.f76868b = this.D.getString("policyUrl");
                    this.f76889m.setText(String.format("%s:", preferenceCenterData.optString("PCenterVendorListLifespan")));
                    this.f76891o.setText(preferenceCenterData.optString("PCenterVendorListNonCookieUsage"));
                    this.f76890n.setText(new o.j().d(this.D.optLong("cookieMaxAgeSeconds"), preferenceCenterData));
                    S(preferenceCenterData);
                    I(preferenceCenterData);
                }
            }
            this.f76886j2.d(this.f76884i2, this.f76876e2);
            return viewInflate;
        } catch (Exception e11) {
            OTLogger.a(6, "VendorDetail", "error while populating Vendor Detail fields" + e11.getMessage());
            return viewInflate;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0073 A[Catch: JSONException -> 0x002b, TryCatch #0 {JSONException -> 0x002b, blocks: (B:3:0x0003, B:6:0x001b, B:14:0x0053, B:16:0x0063, B:18:0x0082, B:17:0x0073, B:9:0x002d, B:11:0x004c, B:10:0x003d), top: B:22:0x0003 }] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onResume() {
        /*
            r9 = this;
            super.onResume()
            org.json.JSONObject r0 = r9.D     // Catch: org.json.JSONException -> L2b
            java.lang.String r1 = "consent"
            int r0 = r0.getInt(r1)     // Catch: org.json.JSONException -> L2b
            org.json.JSONObject r1 = r9.D     // Catch: org.json.JSONException -> L2b
            java.lang.String r2 = "legIntStatus"
            int r1 = r1.getInt(r2)     // Catch: org.json.JSONException -> L2b
            r2 = 0
            r3 = 1
            r4 = 8
            if (r0 == 0) goto L3d
            if (r0 == r3) goto L2d
            androidx.appcompat.widget.SwitchCompat r0 = r9.E     // Catch: org.json.JSONException -> L2b
            r0.setVisibility(r4)     // Catch: org.json.JSONException -> L2b
            android.widget.TextView r0 = r9.f76887k     // Catch: org.json.JSONException -> L2b
            r0.setVisibility(r4)     // Catch: org.json.JSONException -> L2b
            android.view.View r0 = r9.W1     // Catch: org.json.JSONException -> L2b
            r0.setVisibility(r4)     // Catch: org.json.JSONException -> L2b
            goto L4f
        L2b:
            r0 = move-exception
            goto L86
        L2d:
            androidx.appcompat.widget.SwitchCompat r0 = r9.E     // Catch: org.json.JSONException -> L2b
            r0.setChecked(r3)     // Catch: org.json.JSONException -> L2b
            o.j r0 = r9.f76880g2     // Catch: org.json.JSONException -> L2b
            android.content.Context r5 = r9.B     // Catch: org.json.JSONException -> L2b
            androidx.appcompat.widget.SwitchCompat r6 = r9.E     // Catch: org.json.JSONException -> L2b
            java.lang.String r7 = r9.f76871c2     // Catch: org.json.JSONException -> L2b
            java.lang.String r8 = r9.f76867a2     // Catch: org.json.JSONException -> L2b
            goto L4c
        L3d:
            androidx.appcompat.widget.SwitchCompat r0 = r9.E     // Catch: org.json.JSONException -> L2b
            r0.setChecked(r2)     // Catch: org.json.JSONException -> L2b
            o.j r0 = r9.f76880g2     // Catch: org.json.JSONException -> L2b
            android.content.Context r5 = r9.B     // Catch: org.json.JSONException -> L2b
            androidx.appcompat.widget.SwitchCompat r6 = r9.E     // Catch: org.json.JSONException -> L2b
            java.lang.String r7 = r9.f76871c2     // Catch: org.json.JSONException -> L2b
            java.lang.String r8 = r9.f76869b2     // Catch: org.json.JSONException -> L2b
        L4c:
            r0.j(r5, r6, r7, r8)     // Catch: org.json.JSONException -> L2b
        L4f:
            if (r1 == 0) goto L73
            if (r1 == r3) goto L63
            androidx.appcompat.widget.SwitchCompat r0 = r9.F     // Catch: org.json.JSONException -> L2b
            r0.setVisibility(r4)     // Catch: org.json.JSONException -> L2b
            android.widget.TextView r0 = r9.f76888l     // Catch: org.json.JSONException -> L2b
            r0.setVisibility(r4)     // Catch: org.json.JSONException -> L2b
            android.view.View r0 = r9.X1     // Catch: org.json.JSONException -> L2b
            r0.setVisibility(r4)     // Catch: org.json.JSONException -> L2b
            return
        L63:
            androidx.appcompat.widget.SwitchCompat r0 = r9.F     // Catch: org.json.JSONException -> L2b
            r0.setChecked(r3)     // Catch: org.json.JSONException -> L2b
            o.j r0 = r9.f76880g2     // Catch: org.json.JSONException -> L2b
            android.content.Context r1 = r9.B     // Catch: org.json.JSONException -> L2b
            androidx.appcompat.widget.SwitchCompat r2 = r9.F     // Catch: org.json.JSONException -> L2b
            java.lang.String r3 = r9.f76871c2     // Catch: org.json.JSONException -> L2b
            java.lang.String r4 = r9.f76867a2     // Catch: org.json.JSONException -> L2b
            goto L82
        L73:
            androidx.appcompat.widget.SwitchCompat r0 = r9.F     // Catch: org.json.JSONException -> L2b
            r0.setChecked(r2)     // Catch: org.json.JSONException -> L2b
            o.j r0 = r9.f76880g2     // Catch: org.json.JSONException -> L2b
            android.content.Context r1 = r9.B     // Catch: org.json.JSONException -> L2b
            androidx.appcompat.widget.SwitchCompat r2 = r9.F     // Catch: org.json.JSONException -> L2b
            java.lang.String r3 = r9.f76871c2     // Catch: org.json.JSONException -> L2b
            java.lang.String r4 = r9.f76869b2     // Catch: org.json.JSONException -> L2b
        L82:
            r0.j(r1, r2, r3, r4)     // Catch: org.json.JSONException -> L2b
            return
        L86:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "error while setting toggle values"
            r1.append(r2)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 6
            java.lang.String r2 = "VendorDetail"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v.p2.onResume():void");
    }
}
