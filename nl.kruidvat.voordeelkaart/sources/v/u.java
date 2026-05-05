package v;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class u extends com.google.android.material.bottomsheet.b implements View.OnClickListener {
    public View A;
    public String B;
    public String C;
    public String D;
    public String E;
    public s.c0 F;
    public OTConfiguration H;
    public s.v L;
    public o.j M;
    public String N;
    public String Q;
    public e.a X;
    public w.c Y;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f76933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f76934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f76935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f76936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f76937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f76938g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RecyclerView f76939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.material.bottomsheet.a f76940i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ImageView f76941j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextView f76942k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Context f76943l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public OTPublishersHeadlessSDK f76944m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public JSONObject f76945n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public SwitchCompat f76946o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public RelativeLayout f76947p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public RelativeLayout f76948q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public LinearLayout f76949r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f76950x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public a f76951y;

    public interface a {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(DialogInterface dialogInterface) {
        JSONObject jSONObject;
        this.f76940i = (com.google.android.material.bottomsheet.a) dialogInterface;
        this.M.k(getActivity(), this.f76940i);
        this.f76940i.setCancelable(false);
        com.google.android.material.bottomsheet.a aVar = this.f76940i;
        if (aVar != null && (jSONObject = this.f76945n) != null) {
            aVar.setTitle(jSONObject.optString("Name"));
        }
        this.f76940i.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: v.t
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i11, KeyEvent keyEvent) {
                return this.f76930a.E(dialogInterface2, i11, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(View view) {
        this.f76944m.updateVendorConsent(OTVendorListMode.GENERAL, this.f76950x, this.f76946o.isChecked());
        if (this.f76946o.isChecked()) {
            G(this.f76946o);
        } else {
            C(this.f76946o);
        }
        String strOptString = this.f76945n.optString("VendorCustomId");
        e.b bVar = new e.b(15);
        bVar.f24613b = strOptString;
        bVar.f24614c = this.f76946o.isChecked() ? 1 : 0;
        bVar.f24616e = OTVendorListMode.GENERAL;
        e.a aVar = this.X;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean E(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        if (!w.b.g(i11, keyEvent)) {
            return false;
        }
        dismiss();
        this.f76951y.a();
        return false;
    }

    public final void C(SwitchCompat switchCompat) {
        Drawable trackDrawable;
        int iD;
        if (this.E != null) {
            trackDrawable = switchCompat.getTrackDrawable();
            iD = Color.parseColor(this.E);
        } else {
            trackDrawable = switchCompat.getTrackDrawable();
            iD = b7.a.d(this.f76943l, ry.a.f66434e);
        }
        trackDrawable.setTint(iD);
        switchCompat.getThumbDrawable().setTint(this.D != null ? Color.parseColor(this.D) : b7.a.d(this.f76943l, ry.a.f66432c));
    }

    public final void D(@NonNull JSONObject jSONObject) {
        JSONObject jSONObject2 = this.f76945n;
        if (jSONObject2 != null) {
            this.f76934c.setText(jSONObject2.getString("Name"));
            ViewCompat.k0(this.f76934c, true);
            this.f76934c.setLabelFor(ry.d.B1);
            this.f76933b = this.f76945n.getString("PrivacyPolicyUrl");
            String string = this.f76945n.getString("Description");
            if (c.b.n(string)) {
                this.f76937f.setVisibility(8);
            } else {
                this.M.i(this.f76943l, this.f76937f, string);
            }
            JSONArray jSONArray = this.f76945n.getJSONArray("Sdks");
            if (c.a.c(jSONArray)) {
                this.f76938g.setVisibility(8);
                return;
            }
            this.f76938g.setText(jSONObject.optString("PCenterCookiesListText"));
            ViewCompat.k0(this.f76938g, true);
            this.f76938g.setTextColor(Color.parseColor(this.Q));
            this.f76939h.setLayoutManager(new LinearLayoutManager(this.f76943l));
            this.f76939h.setAdapter(new t.g0(jSONArray, this.N, this.F, this.H, OTVendorListMode.GENERAL));
        }
    }

    public final void F() {
        if (!c.b.n(this.F.f66738e.f66729b)) {
            this.f76934c.setTextAlignment(Integer.parseInt(this.F.f66738e.f66729b));
        }
        if (!c.b.n(this.F.f66741h.f66729b)) {
            this.f76936e.setTextAlignment(Integer.parseInt(this.F.f66741h.f66729b));
        }
        if (!c.b.n(this.F.f66740g.f66729b)) {
            this.f76937f.setTextAlignment(Integer.parseInt(this.F.f66740g.f66729b));
        }
        if (c.b.n(this.F.f66739f.f66729b)) {
            return;
        }
        this.f76938g.setTextAlignment(Integer.parseInt(this.F.f66739f.f66729b));
    }

    public final void G(SwitchCompat switchCompat) {
        Drawable trackDrawable;
        int iD;
        if (this.E != null) {
            trackDrawable = switchCompat.getTrackDrawable();
            iD = Color.parseColor(this.E);
        } else {
            trackDrawable = switchCompat.getTrackDrawable();
            iD = b7.a.d(this.f76943l, ry.a.f66434e);
        }
        trackDrawable.setTint(iD);
        switchCompat.getThumbDrawable().setTint(this.C != null ? Color.parseColor(this.C) : b7.a.d(this.f76943l, ry.a.f66431b));
    }

    public final void H(@NonNull JSONObject jSONObject) {
        try {
            int iB = o.j.b(this.f76943l, this.H);
            s.b0 b0Var = new s.b0(this.f76943l, iB);
            this.F = b0Var.f();
            this.L = b0Var.f66722a.d();
            s.c cVar = this.F.f66738e;
            this.B = !c.b.n(cVar.f66730c) ? cVar.f66730c : jSONObject.optString("PcTextColor");
            String str = this.F.f66740g.f66730c;
            String strOptString = jSONObject.optString("PcTextColor");
            String str2 = "#696969";
            if (c.b.n(str)) {
                str = !c.b.n(strOptString) ? strOptString : iB == 11 ? "#FFFFFF" : "#696969";
            }
            this.N = str;
            String str3 = this.F.f66739f.f66730c;
            String strOptString2 = jSONObject.optString("PcTextColor");
            if (c.b.n(str3)) {
                str3 = !c.b.n(strOptString2) ? strOptString2 : iB == 11 ? "#FFFFFF" : "#696969";
            }
            this.Q = str3;
            String str4 = this.F.f66741h.f66730c;
            String strOptString3 = jSONObject.optString("PcTextColor");
            if (c.b.n(str4)) {
                str4 = !c.b.n(strOptString3) ? strOptString3 : iB == 11 ? "#FFFFFF" : "#696969";
            }
            String str5 = this.F.f66734a;
            String strOptString4 = jSONObject.optString("PcBackgroundColor");
            if (c.b.n(str5)) {
                str5 = !c.b.n(strOptString4) ? strOptString4 : iB == 11 ? "#2F2F2F" : "#FFFFFF";
            }
            String str6 = this.F.f66744k;
            String strOptString5 = jSONObject.optString("PcTextColor");
            if (!c.b.n(str6)) {
                str2 = str6;
            } else if (!c.b.n(strOptString5)) {
                str2 = strOptString5;
            } else if (iB == 11) {
                str2 = "#FFFFFF";
            }
            J();
            String strG = this.M.g(this.F.f66743j.f66793a, jSONObject.optString("PcLinksTextColor"));
            s.v vVar = this.L;
            if (vVar == null || vVar.f66838a) {
                TextView textView = this.f76935d;
                textView.setPaintFlags(textView.getPaintFlags() | 8);
            }
            a();
            F();
            this.M.r(this.f76934c, this.F.f66738e.f66728a, this.H);
            this.M.r(this.f76935d, this.F.f66743j.f66793a.f66728a, this.H);
            this.M.r(this.f76936e, this.F.f66741h.f66728a, this.H);
            this.M.r(this.f76937f, this.F.f66740g.f66728a, this.H);
            this.M.r(this.f76938g, this.F.f66739f.f66728a, this.H);
            this.f76934c.setTextColor(Color.parseColor(this.B));
            this.f76936e.setTextColor(Color.parseColor(str4));
            this.f76948q.setBackgroundColor(Color.parseColor(str5));
            this.f76947p.setBackgroundColor(Color.parseColor(str5));
            this.f76949r.setBackgroundColor(Color.parseColor(str5));
            this.f76941j.setColorFilter(Color.parseColor(str2));
            this.f76935d.setTextColor(Color.parseColor(strG));
            this.f76937f.setTextColor(Color.parseColor(str));
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "Error while applying styles to Vendor details, err : " + e11.getMessage());
        }
    }

    public final void I() {
        this.f76935d.setOnClickListener(this);
        this.f76941j.setOnClickListener(this);
        this.f76946o.setOnClickListener(new View.OnClickListener() { // from class: v.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f76926a.B(view);
            }
        });
    }

    public final void J() {
        String str = this.F.f66736c;
        if (str != null && !c.b.n(str)) {
            this.D = this.F.f66736c;
        }
        String str2 = this.F.f66735b;
        if (str2 != null && !c.b.n(str2)) {
            this.C = this.F.f66735b;
        }
        String str3 = this.F.f66737d;
        if (str3 == null || c.b.n(str3)) {
            return;
        }
        this.E = this.F.f66737d;
    }

    public final void a() {
        if (!c.b.n(this.F.f66738e.f66728a.f66789b)) {
            this.f76934c.setTextSize(Float.parseFloat(this.F.f66738e.f66728a.f66789b));
        }
        if (!c.b.n(this.F.f66740g.f66728a.f66789b)) {
            this.f76937f.setTextSize(Float.parseFloat(this.F.f66740g.f66728a.f66789b));
        }
        if (!c.b.n(this.F.f66739f.f66728a.f66789b)) {
            this.f76938g.setTextSize(Float.parseFloat(this.F.f66739f.f66728a.f66789b));
        }
        if (!c.b.n(this.F.f66741h.f66728a.f66789b)) {
            this.f76936e.setTextSize(Float.parseFloat(this.F.f66741h.f66728a.f66789b));
        }
        String str = this.F.f66743j.f66793a.f66728a.f66789b;
        if (c.b.n(str)) {
            return;
        }
        this.f76935d.setTextSize(Float.parseFloat(str));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == ry.d.F1) {
            dismiss();
            this.f76951y.a();
        } else if (id2 == ry.d.L1) {
            c.b.m(this.f76943l, this.f76933b);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.M.k(getActivity(), this.f76940i);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        if (this.f76944m == null) {
            dismiss();
        }
        androidx.fragment.app.u activity = getActivity();
        if (w.b.i(activity, OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG)) {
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
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: v.r
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f76922a.A(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f76943l = getContext();
        this.Y = new w.c();
        if (!this.Y.m(this.f76944m, this.f76943l, o.j.b(this.f76943l, this.H))) {
            dismiss();
            return null;
        }
        Context context = this.f76943l;
        int i11 = ry.e.f66665k;
        if (new c.b().w(context)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.c(context, ry.g.f66702b));
        }
        View viewInflate = layoutInflater.inflate(i11, viewGroup, false);
        this.f76934c = (TextView) viewInflate.findViewById(ry.d.H1);
        this.f76935d = (TextView) viewInflate.findViewById(ry.d.L1);
        this.f76947p = (RelativeLayout) viewInflate.findViewById(ry.d.G1);
        this.f76948q = (RelativeLayout) viewInflate.findViewById(ry.d.E1);
        this.f76941j = (ImageView) viewInflate.findViewById(ry.d.F1);
        this.f76946o = (SwitchCompat) viewInflate.findViewById(ry.d.B1);
        this.f76949r = (LinearLayout) viewInflate.findViewById(ry.d.W1);
        this.f76936e = (TextView) viewInflate.findViewById(ry.d.C1);
        this.A = viewInflate.findViewById(ry.d.I1);
        this.f76937f = (TextView) viewInflate.findViewById(ry.d.D1);
        this.f76938g = (TextView) viewInflate.findViewById(ry.d.K1);
        this.f76939h = (RecyclerView) viewInflate.findViewById(ry.d.J1);
        this.f76942k = (TextView) viewInflate.findViewById(ry.d.O6);
        this.M = new o.j();
        try {
            JSONObject preferenceCenterData = this.f76944m.getPreferenceCenterData();
            if (preferenceCenterData != null) {
                H(preferenceCenterData);
                String strOptString = preferenceCenterData.optString("BConsentText");
                this.f76936e.setText(strOptString);
                this.f76946o.setContentDescription(strOptString);
                f.m mVarA = new f.m(this.f76943l).a();
                if (getArguments() != null) {
                    String string = getArguments().getString("vendorId");
                    this.f76950x = string;
                    this.f76945n = this.f76944m.getVendorDetails(OTVendorListMode.GENERAL, string);
                    D(preferenceCenterData);
                    if (c.b.n(mVarA.f26790c) || c.b.n(this.f76933b)) {
                        this.f76935d.setVisibility(8);
                    } else {
                        this.f76935d.setText(mVarA.f26790c);
                    }
                    if (preferenceCenterData.has("PCPrivacyLinkActionAriaLabel")) {
                        w.b.e(this.f76935d, preferenceCenterData.optString("PCPrivacyLinkActionAriaLabel"));
                    }
                    if (preferenceCenterData.has("PCenterBackText")) {
                        this.f76941j.setContentDescription(preferenceCenterData.optString("PCenterBackText"));
                    }
                }
                this.Y.d(this.f76942k, this.H);
            }
        } catch (Exception e11) {
            OTLogger.a(6, "VendorDetail", "error while populating Vendor Detail fields" + e11.getMessage());
        }
        I();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        i.f fVar;
        boolean z11;
        View view;
        super.onResume();
        try {
            Context context = this.f76943l;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (f.x.v(new i.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z11 = true;
            } else {
                fVar = null;
                z11 = false;
            }
            if (z11) {
                sharedPreferences = fVar;
            }
            if (sharedPreferences.getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false)) {
                int i11 = this.f76945n.getInt(OTVendorUtils.CONSENT_TYPE);
                if (i11 == 0) {
                    this.f76946o.setChecked(false);
                    C(this.f76946o);
                    return;
                } else if (i11 == 1) {
                    this.f76946o.setChecked(true);
                    G(this.f76946o);
                    return;
                } else {
                    this.f76946o.setVisibility(8);
                    this.f76936e.setVisibility(8);
                    view = this.A;
                }
            } else {
                this.f76946o.setVisibility(8);
                this.f76936e.setVisibility(8);
                view = this.A;
            }
            view.setVisibility(8);
        } catch (JSONException e11) {
            OTLogger.a(6, "VendorDetail", "error while setting toggle values" + e11.getMessage());
        }
    }
}
