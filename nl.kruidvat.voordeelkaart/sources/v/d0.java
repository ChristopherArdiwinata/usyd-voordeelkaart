package v;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.g;

/* JADX INFO: loaded from: classes.dex */
public class d0 extends com.google.android.material.bottomsheet.b implements View.OnClickListener, g.a, m.a, t.q {
    public TextView A;
    public TextView B;
    public TextView C;
    public TextView D;
    public TextView E;
    public TextView F;
    public TextView H;
    public com.google.android.material.bottomsheet.a L;
    public t.g M;
    public Context N;
    public OTPublishersHeadlessSDK Q;
    public RecyclerView W1;
    public m.a X;
    public RelativeLayout X1;
    public SwitchCompat Y;
    public RelativeLayout Y1;
    public SwitchCompat Z;
    public String Z1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    public String f76658a2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f76659b;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public String f76660b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f76661c;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    public FrameLayout f76662c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f76663d;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public SwitchCompat f76664d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    public int f76665d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f76666e;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    public ImageView f76667e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f76668f;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    public TextView f76669f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f76670g;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    public h2 f76671g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f76672h;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    public x0 f76673h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f76674i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView f76676j;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    public boolean f76677j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextView f76678k;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    public boolean f76679k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TextView f76680l;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    public boolean f76681l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public TextView f76682m;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    public boolean f76683m2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TextView f76684n;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    public JSONObject f76685n2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TextView f76686o;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    public JSONObject f76687o2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public TextView f76688p;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public String f76689p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public TextView f76690q;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    public o.j f76691q2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public TextView f76692r;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public SwitchCompat f76694s1;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    public String f76695s2;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    public s.w f76696t2;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    public OTConfiguration f76697u2;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    public s.v f76698v2;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    public w.c f76699w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public TextView f76700x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public SwitchCompat f76701x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public w.d f76702x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public TextView f76703y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public SwitchCompat f76704y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    public String f76705y2;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public e.a f76675i2 = new e.a();

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    public Map<String, String> f76693r2 = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(DialogInterface dialogInterface) {
        JSONObject jSONObject;
        this.L = (com.google.android.material.bottomsheet.a) dialogInterface;
        this.f76691q2.k(getActivity(), this.L);
        this.L.setCancelable(false);
        com.google.android.material.bottomsheet.a aVar = this.L;
        if (aVar != null && (jSONObject = this.f76685n2) != null) {
            aVar.setTitle(this.f76691q2.f(jSONObject));
        }
        this.L.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: v.c0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface2, int i11, KeyEvent keyEvent) {
                return this.f76639a.R(dialogInterface2, i11, keyEvent);
            }
        });
    }

    public static void G(@NonNull View view, int i11, View view2) {
        view.setVisibility(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(String str, View view) {
        try {
            M(str, this.Y.isChecked(), this.Y);
            SwitchCompat switchCompat = this.Y;
            JSONArray jSONArrayOptJSONArray = this.f76685n2.optJSONArray("FirstPartyCookies");
            if (!c.a.c(jSONArrayOptJSONArray) && jSONArrayOptJSONArray.length() > 0) {
                Q(switchCompat.isChecked(), str);
            }
            I(this.Y, false);
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "Error in setting subgroup consent parent for parentGroupConsentToggle " + e11.getMessage());
        }
    }

    public static void N(@NonNull List<String> list, @NonNull JSONObject jSONObject) {
        if (!jSONObject.optBoolean("ShowSubgroup", false) || jSONObject.getJSONArray("FirstPartyCookies").length() > 0) {
            list.add(jSONObject.getString("CustomGroupId"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean R(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i11 != 4) {
            return false;
        }
        T(4);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(String str, View view) {
        try {
            M(str, this.f76704y1.isChecked(), this.f76704y1);
            SwitchCompat switchCompat = this.f76704y1;
            JSONArray jSONArrayOptJSONArray = this.f76685n2.optJSONArray("FirstPartyCookies");
            if (!c.a.c(jSONArrayOptJSONArray) && jSONArrayOptJSONArray.length() > 0) {
                Q(switchCompat.isChecked(), str);
            }
            I(this.f76704y1, false);
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "Error in setting subgroup consent parent for parentGroupConsentToggleNonIab " + e11.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(String str, View view) {
        try {
            V(str, this.Z.isChecked(), this.Z);
            I(this.Z, true);
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "Error in setting subgroup consent parent for parentGroupLegitIntToggle " + e11.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(String str, View view) {
        M(str, this.f76664d1.isChecked(), this.f76664d1);
        Q(this.f76664d1.isChecked(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0(String str, View view) {
        M(str, this.f76701x1.isChecked(), this.f76701x1);
        Q(this.f76701x1.isChecked(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(String str, View view) {
        V(str, this.f76694s1.isChecked(), this.f76694s1);
    }

    public final void H(@NonNull TextView textView, s.c cVar) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        textView.setText(cVar.f66732e);
        textView.setTextColor(Color.parseColor(cVar.f66730c));
        s.m mVar = cVar.f66728a;
        OTConfiguration oTConfiguration = this.f76697u2;
        String str = mVar.f66791d;
        if (c.b.n(str) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) == null) {
            int style = mVar.f66790c;
            if (style == -1 && (typeface = textView.getTypeface()) != null) {
                style = typeface.getStyle();
            }
            textView.setTypeface(!c.b.n(mVar.f66788a) ? Typeface.create(mVar.f66788a, style) : Typeface.create(textView.getTypeface(), style));
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        if (!c.b.n(mVar.f66789b)) {
            textView.setTextSize(Float.parseFloat(mVar.f66789b));
        }
        if (c.b.n(cVar.f66729b)) {
            return;
        }
        o.j.q(textView, Integer.parseInt(cVar.f66729b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v2 */
    public final void I(SwitchCompat switchCompat, boolean z11) {
        JSONArray jSONArray;
        ?? r102;
        i.f fVar;
        boolean z12;
        if (this.f76685n2.has("SubGroups")) {
            w.d dVar = this.f76702x2;
            JSONArray jSONArray2 = this.f76685n2.getJSONArray("SubGroups");
            boolean zIsChecked = switchCompat.isChecked();
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.Q;
            dVar.getClass();
            ?? r62 = 0;
            int i11 = 0;
            while (i11 < jSONArray2.length()) {
                ?? jSONObject = jSONArray2.getJSONObject(i11);
                boolean zOptBoolean = jSONObject.optBoolean("HasConsentOptOut", r62);
                String string = jSONObject.getString("CustomGroupId");
                if (z11) {
                    jSONArray = jSONArray2;
                    r102 = r62;
                    if (oTPublishersHeadlessSDK.getPurposeLegitInterestLocal(string) >= 0) {
                        oTPublishersHeadlessSDK.updatePurposeLegitInterest(string, zIsChecked);
                    }
                } else if (zOptBoolean) {
                    oTPublishersHeadlessSDK.updatePurposeConsent(string, zIsChecked);
                    ?? r02 = dVar.f82113m;
                    new JSONObject();
                    SharedPreferences sharedPreferences = r02.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", r62);
                    SharedPreferences sharedPreferences2 = r02.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", r62);
                    Boolean bool = Boolean.FALSE;
                    if (f.x.v(sharedPreferences2.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), r62)) {
                        jSONArray = jSONArray2;
                        fVar = new i.f(r02, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z12 = true;
                    } else {
                        jSONArray = jSONArray2;
                        fVar = null;
                        z12 = false;
                    }
                    if (z12) {
                        sharedPreferences = fVar;
                    }
                    r102 = 0;
                    SharedPreferences sharedPreferences3 = r02.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    if (f.x.v(new i.d(r02, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                        new i.f(r02, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                    String string2 = sharedPreferences.getString("OTT_INTERNAL_SDK_GROUP_MAP", "");
                    JSONArray jSONArray3 = new JSONArray();
                    if (!c.b.n(string2)) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(string2);
                            if (jSONObject2.has(string)) {
                                jSONArray3 = new JSONArray(jSONObject2.get(string).toString());
                            }
                        } catch (JSONException e11) {
                            OTLogger.a(6, "SdkListHelper", "Error while fetching Sdks by group : " + e11.getMessage());
                        }
                    }
                    OTLogger.a(4, "PC Detail", "SDKs of group : " + string + " is " + jSONArray3);
                    for (int i12 = 0; i12 < jSONArray3.length(); i12++) {
                        try {
                            dVar.f82112l.updateSDKConsentStatus(jSONArray3.get(i12).toString(), zIsChecked);
                        } catch (JSONException e12) {
                            OTLogger.a(6, "OneTrust", "Error in setting group sdk status " + e12.getMessage());
                        }
                    }
                } else {
                    jSONArray = jSONArray2;
                    r102 = r62;
                }
                i11++;
                r62 = r102;
                jSONArray2 = jSONArray;
            }
            this.M.j();
        }
    }

    public final void J(String str) {
        TextView textView;
        int i11;
        if (str == null || c.b.n(str)) {
            textView = this.f76672h;
            i11 = 8;
        } else {
            this.f76691q2.i(this.N, this.f76672h, str);
            textView = this.f76672h;
            i11 = 0;
        }
        G(textView, i11, null);
    }

    public void K(String str, int i11, boolean z11, boolean z12) {
        SwitchCompat switchCompat;
        if (z12) {
            this.Z.setChecked(z11);
            this.Q.updatePurposeLegitInterest(str, z11);
            switchCompat = this.Z;
        } else if (this.f76659b) {
            this.Y.setChecked(z11);
            this.Q.updatePurposeConsent(str, z11);
            switchCompat = this.Y;
        } else {
            this.f76704y1.setChecked(z11);
            this.Q.updatePurposeConsent(str, z11);
            switchCompat = this.f76704y1;
        }
        P(z11, switchCompat);
    }

    public final void M(String str, boolean z11, SwitchCompat switchCompat) {
        OTLogger.a(3, "OTPCDetail", "Updating consent of parent :" + z11);
        this.Q.updatePurposeConsent(str, z11);
        e.b bVar = new e.b(7);
        bVar.f24613b = str;
        bVar.f24614c = z11 ? 1 : 0;
        this.f76691q2.s(bVar, this.f76675i2);
        P(z11, switchCompat);
    }

    public final void O(s.c cVar) {
        if (this.f76685n2.optString("Status").contains("always") && c.b.n(cVar.f66732e)) {
            G(this.f76663d, 8, null);
            G(this.f76684n, 8, null);
            G(this.f76682m, 8, null);
            G(this.f76666e, 8, null);
        }
    }

    public final void P(boolean z11, @NonNull SwitchCompat switchCompat) {
        o.j jVar;
        Context context;
        String str;
        String str2;
        if (z11) {
            jVar = this.f76691q2;
            context = this.N;
            s.w wVar = this.f76702x2.f82110j;
            str = wVar.f66844e;
            str2 = wVar.f66842c;
        } else {
            jVar = this.f76691q2;
            context = this.N;
            s.w wVar2 = this.f76702x2.f82110j;
            str = wVar2.f66844e;
            str2 = wVar2.f66843d;
        }
        jVar.j(context, switchCompat, str, str2);
    }

    public final void Q(boolean z11, @NonNull String str) {
        i.f fVar;
        boolean z12;
        Context context = this.N;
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
            try {
                this.Q.updateSDKConsentStatus(jSONArray.get(i11).toString(), z11);
            } catch (JSONException e12) {
                OTLogger.a(6, "OTPCDetail", "Error while Updating consent of SDK " + e12.getMessage());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void S() {
        /*
            Method dump skipped, instruction units count: 2075
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.d0.S():void");
    }

    public void T(int i11) {
        dismiss();
        m.a aVar = this.X;
        if (aVar != null) {
            aVar.m(i11);
        }
    }

    public final void V(String str, boolean z11, SwitchCompat switchCompat) {
        this.Q.updatePurposeLegitInterest(str, z11);
        e.b bVar = new e.b(11);
        bVar.f24613b = str;
        bVar.f24614c = z11 ? 1 : 0;
        this.f76691q2.s(bVar, this.f76675i2);
        P(z11, switchCompat);
    }

    public final void W() {
        String str = this.f76702x2.f82104d;
        boolean z11 = this.Q.getPurposeConsentLocal(str) == 1;
        if (!this.f76659b) {
            this.f76704y1.setChecked(z11);
            P(z11, this.f76704y1);
            this.f76701x1.setChecked(z11);
            P(z11, this.f76701x1);
            return;
        }
        boolean z12 = this.Q.getPurposeLegitInterestLocal(str) == 1;
        this.Y.setChecked(z11);
        this.Z.setChecked(z12);
        P(z11, this.Y);
        P(z12, this.Z);
        this.f76664d1.setChecked(z11);
        P(z11, this.f76664d1);
        this.f76694s1.setChecked(z12);
        P(z12, this.f76694s1);
    }

    public final void Y() {
        final String str = this.f76702x2.f82104d;
        this.Y.setOnClickListener(new View.OnClickListener() { // from class: v.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f76957a.L(str, view);
            }
        });
        this.f76704y1.setOnClickListener(new View.OnClickListener() { // from class: v.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f76962a.U(str, view);
            }
        });
        this.Z.setOnClickListener(new View.OnClickListener() { // from class: v.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f76981a.X(str, view);
            }
        });
        this.f76664d1.setOnClickListener(new View.OnClickListener() { // from class: v.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f76985a.Z(str, view);
            }
        });
        this.f76701x1.setOnClickListener(new View.OnClickListener() { // from class: v.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f76616a.b0(str, view);
            }
        });
        a0();
    }

    @Override // t.q
    public void a() {
        W();
        t.g gVar = this.M;
        if (gVar != null) {
            gVar.j();
        }
    }

    public final void a0() {
        o.j jVar;
        Context context;
        SwitchCompat switchCompat;
        String str;
        String str2;
        final String str3 = this.f76702x2.f82104d;
        this.f76694s1.setChecked(this.Q.getPurposeLegitInterestLocal(str3) == 1);
        if (this.Q.getPurposeLegitInterestLocal(str3) == 1) {
            jVar = this.f76691q2;
            context = this.N;
            switchCompat = this.f76694s1;
            s.w wVar = this.f76702x2.f82110j;
            str = wVar.f66844e;
            str2 = wVar.f66842c;
        } else {
            jVar = this.f76691q2;
            context = this.N;
            switchCompat = this.f76694s1;
            s.w wVar2 = this.f76702x2.f82110j;
            str = wVar2.f66844e;
            str2 = wVar2.f66843d;
        }
        jVar.j(context, switchCompat, str, str2);
        this.f76694s1.setOnClickListener(new View.OnClickListener() { // from class: v.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f76620a.d0(str3, view);
            }
        });
    }

    public final void c0() {
        TextView textView = this.f76680l;
        textView.setPaintFlags(textView.getPaintFlags() | 8);
        TextView textView2 = this.f76688p;
        textView2.setPaintFlags(textView2.getPaintFlags() | 8);
        TextView textView3 = this.f76692r;
        textView3.setPaintFlags(textView3.getPaintFlags() | 8);
        TextView textView4 = this.f76700x;
        textView4.setPaintFlags(textView4.getPaintFlags() | 8);
        this.C.setPaintFlags(this.f76700x.getPaintFlags() | 8);
        TextView textView5 = this.f76676j;
        textView5.setPaintFlags(textView5.getPaintFlags() | 8);
        TextView textView6 = this.f76686o;
        textView6.setPaintFlags(textView6.getPaintFlags() | 8);
        TextView textView7 = this.f76690q;
        textView7.setPaintFlags(textView7.getPaintFlags() | 8);
        TextView textView8 = this.B;
        textView8.setPaintFlags(textView8.getPaintFlags() | 8);
        TextView textView9 = this.A;
        textView9.setPaintFlags(textView9.getPaintFlags() | 8);
        TextView textView10 = this.f76703y;
        textView10.setPaintFlags(textView10.getPaintFlags() | 8);
        TextView textView11 = this.D;
        textView11.setPaintFlags(textView11.getPaintFlags() | 8);
        TextView textView12 = this.E;
        textView12.setPaintFlags(textView12.getPaintFlags() | 8);
    }

    public final void e0() {
        s.w wVar = this.f76696t2;
        String str = wVar.f66849j.f66732e;
        String str2 = wVar.f66850k.f66732e;
        this.Y.setContentDescription(str);
        this.f76664d1.setContentDescription(str);
        this.f76701x1.setContentDescription(str);
        this.f76704y1.setContentDescription(str);
        this.f76694s1.setContentDescription(str2);
        this.Z.setContentDescription(str2);
    }

    public void f0() {
        TextView textView;
        if (!this.f76683m2 || this.f76660b2 == null || !w.d.i(this.f76685n2)) {
            G(this.f76703y, 8, null);
            G(this.A, 8, null);
        } else {
            if (this.f76660b2.equals("bottom")) {
                G(this.E, 0, null);
                G(this.f76703y, 8, null);
                textView = this.A;
                G(textView, 8, null);
            }
            if (!this.f76660b2.equals("top")) {
                return;
            }
            G(this.f76703y, 0, null);
            G(this.A, 0, null);
        }
        G(this.D, 8, null);
        textView = this.E;
        G(textView, 8, null);
    }

    @Override // m.a
    public void m(int i11) {
        if (i11 == 1) {
            dismiss();
            m.a aVar = this.X;
            if (aVar != null) {
                aVar.m(i11);
            }
        }
        if (i11 == 3) {
            h2 h2VarA = h2.f76769o.a(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, this.f76675i2, this.f76697u2);
            this.f76671g2 = h2VarA;
            h2VarA.x(this.Q);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == ry.d.L) {
            T(4);
            return;
        }
        boolean z11 = false;
        z11 = false;
        if (id2 == ry.d.f66646y6 || id2 == ry.d.f66654z6 || id2 == ry.d.A6 || id2 == ry.d.B6) {
            if (this.f76671g2.isAdded() || getActivity() == null) {
                return;
            }
            try {
                if (!this.f76685n2.optBoolean("IsIabPurpose") && w.d.f(this.f76685n2)) {
                    z11 = true;
                }
                Bundle bundleA = z11 ? this.f76702x2.a(this.f76693r2) : this.f76702x2.g(this.f76693r2);
                bundleA.putBoolean("generalVendors", z11);
                this.f76671g2.setArguments(bundleA);
                h2 h2Var = this.f76671g2;
                h2Var.f76776g = this;
                h2Var.show(getActivity().getSupportFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
                this.f76691q2.s(new e.b(12), this.f76675i2);
                return;
            } catch (JSONException e11) {
                OTLogger.a(6, "OTPCDetail", "error thrown onClick: Vendor list link " + e11);
                return;
            }
        }
        if (id2 == ry.d.J6 || id2 == ry.d.K6 || id2 == ry.d.L6 || id2 == ry.d.N6 || id2 == ry.d.M6) {
            c.b.m(this.N, this.f76702x2.f82108h);
            return;
        }
        if ((id2 != ry.d.f66476d4 && id2 != ry.d.f66484e4 && id2 != ry.d.f66492f4 && id2 != ry.d.f66500g4) || this.f76673h2.isAdded() || getActivity() == null) {
            return;
        }
        Bundle bundle = new Bundle();
        try {
            ArrayList arrayList = new ArrayList();
            N(arrayList, this.f76685n2);
            if (this.f76685n2.has("SubGroups") && this.f76685n2.optBoolean("ShowSubgroup", false)) {
                JSONArray jSONArray = this.f76685n2.getJSONArray("SubGroups");
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    N(arrayList, jSONArray.getJSONObject(i11));
                }
            }
            bundle.putString("OT_GROUP_ID_LIST", arrayList.toString());
            bundle.putString("GroupName", this.f76685n2.getString("GroupName"));
            bundle.putString("CustomGroupId", this.f76685n2.getString("CustomGroupId"));
            bundle.putString("sdkLevelOptOutShow", this.f76705y2);
            bundle.putString("SDK_LIST_VIEW_TITLE", this.f76696t2.f66852m.f66793a.f66732e);
            bundle.putString("ALWAYS_ACTIVE_TEXT", this.f76696t2.f66851l.f66732e);
            bundle.putString("ALWAYS_ACTIVE_TEXT_COLOR", this.f76696t2.f66851l.f66730c);
        } catch (JSONException e12) {
            OTLogger.a(6, "OTPCDetail", "error in passing sdklist : " + e12.getMessage());
        }
        this.f76673h2.setArguments(bundle);
        this.f76673h2.show(getActivity().getSupportFragmentManager(), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f76691q2.k(getActivity(), this.L);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        Context applicationContext = getContext().getApplicationContext();
        if (applicationContext != null && this.Q == null) {
            this.Q = new OTPublishersHeadlessSDK(applicationContext);
        }
        androidx.fragment.app.u activity = getActivity();
        if (w.b.i(activity, OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG)) {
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
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: v.v
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f76954a.F(dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        this.N = getContext();
        h2 h2VarA = h2.f76769o.a(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, this.f76675i2, this.f76697u2);
        this.f76671g2 = h2VarA;
        h2VarA.x(this.Q);
        OTConfiguration oTConfiguration = this.f76697u2;
        kotlin.jvm.internal.s.i(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG, "fragmentTag");
        Bundle bundleB = j7.c.b(l30.z.a(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG));
        x0 x0Var = new x0();
        x0Var.setArguments(bundleB);
        x0Var.f76968e = oTConfiguration;
        this.f76673h2 = x0Var;
        kotlin.jvm.internal.s.i(this, "listener");
        x0Var.f76970g = this;
        x0 x0Var2 = this.f76673h2;
        OTPublishersHeadlessSDK otPublishersHeadlessSDK = this.Q;
        x0Var2.getClass();
        kotlin.jvm.internal.s.i(otPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        x0Var2.f76967d = otPublishersHeadlessSDK;
        this.f76691q2 = new o.j();
        Bundle arguments = getArguments();
        this.f76702x2 = new w.d();
        if (arguments != null) {
            string = arguments.getString("SUBGROUP_ARRAY");
            this.f76665d2 = arguments.getInt("PARENT_POSITION");
            this.f76705y2 = arguments.getString("sdkLevelOptOutShow");
        } else {
            string = "";
        }
        int iB = o.j.b(this.N, this.f76697u2);
        w.d dVar = this.f76702x2;
        Context context = this.N;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.Q;
        dVar.getClass();
        if (!c.b.n(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                dVar.f82101a = jSONObject;
                dVar.f82105e = jSONObject.optBoolean("ShowSubgroup", false);
                dVar.f82106f = dVar.f82101a.optBoolean("ShowSubgroupToggle", false);
                dVar.f82107g = dVar.f82101a.optBoolean("ShowSubGroupDescription", false);
                dVar.f82102b = dVar.f82101a.optString("Type", "");
                dVar.f82103c = dVar.f82101a.optString("Type").equalsIgnoreCase("IAB2_STACK");
                dVar.f82104d = dVar.f82101a.optString("CustomGroupId");
                s.b0 b0Var = new s.b0(context, iB);
                dVar.f82110j = b0Var.d();
                dVar.f82111k = b0Var.f66722a.d();
                JSONObject preferenceCenterData = oTPublishersHeadlessSDK.getPreferenceCenterData();
                if (preferenceCenterData != null) {
                    dVar.f82108h = preferenceCenterData.optString("IabLegalTextUrl");
                    dVar.f82112l = oTPublishersHeadlessSDK;
                    dVar.f82113m = context;
                    dVar.f82109i = preferenceCenterData.optString("PCGrpDescType", "");
                    s.c cVar = dVar.f82110j.f66851l;
                    if (c.b.n(cVar.f66732e)) {
                        cVar.f66732e = preferenceCenterData.optString("AlwaysActiveText", "");
                    }
                    if (c.b.n(cVar.f66730c)) {
                        String str = cVar.f66730c;
                        String strOptString = preferenceCenterData.optString("PcLinksTextColor");
                        if (c.b.n(str)) {
                            str = !c.b.n(strOptString) ? strOptString : "#3860BE";
                        }
                        cVar.f66730c = str;
                    }
                    s.w wVar = dVar.f82110j;
                    wVar.f66851l = cVar;
                    if (c.b.n(wVar.f66845f)) {
                        dVar.f82110j.f66845f = preferenceCenterData.getString("PcTextColor");
                    }
                    if (c.b.n(dVar.f82110j.f66840a)) {
                        dVar.f82110j.f66840a = preferenceCenterData.getString("PcBackgroundColor");
                    }
                    if (c.b.n(dVar.f82110j.f66844e)) {
                        dVar.f82110j.f66844e = "#d1d1d1";
                    }
                    if (c.b.n(dVar.f82110j.f66842c)) {
                        dVar.f82110j.f66842c = "#67B54B";
                    }
                    if (c.b.n(dVar.f82110j.f66843d)) {
                        dVar.f82110j.f66843d = "#788381";
                    }
                    w.d.d(dVar.f82110j.f66846g, dVar.f82101a, preferenceCenterData, "PcTextColor");
                    w.d.d(dVar.f82110j.f66847h, dVar.f82101a, preferenceCenterData, "PcTextColor");
                    s.c cVar2 = dVar.f82110j.f66849j;
                    String strOptString2 = preferenceCenterData.optString("BConsentText");
                    if (c.b.n(cVar2.f66730c)) {
                        cVar2.f66730c = preferenceCenterData.optString("PcTextColor");
                    }
                    cVar2.f66732e = strOptString2;
                    s.c cVar3 = dVar.f82110j.f66850k;
                    String strOptString3 = preferenceCenterData.optString("BLegitInterestText");
                    if (c.b.n(cVar3.f66730c)) {
                        cVar3.f66730c = preferenceCenterData.optString("PcTextColor");
                    }
                    cVar3.f66732e = strOptString3;
                    w.d.e(dVar.f82110j.f66852m, preferenceCenterData.optString("ThirdPartyCookieListText", "First Party Cookies"), preferenceCenterData, "PcLinksTextColor");
                    w.d.e(dVar.f82110j.f66853n, preferenceCenterData.getString("VendorListText"), preferenceCenterData, "PcLinksTextColor");
                    w.d.e(dVar.f82110j.f66854o, preferenceCenterData.optString("PCVendorFullLegalText", ""), preferenceCenterData, "PcLinksTextColor");
                    dVar.f82110j.f66855p.f66792a = preferenceCenterData.optString("PCenterBackText");
                    dVar.f82110j.f66854o.f66797e = preferenceCenterData.optString("PCPrivacyLinkActionAriaLabel");
                }
            } catch (JSONException e11) {
                OTLogger.a(6, "PC Detail", "No Data found to initialize PC Detail Config, " + e11);
            }
        }
        this.f76685n2 = this.f76702x2.f82101a;
        if (this.f76699w2 == null) {
            w.c cVar4 = new w.c();
            this.f76699w2 = cVar4;
            if (!cVar4.m(this.Q, this.N, iB)) {
                dismiss();
                return null;
            }
        }
        w.c cVar5 = this.f76699w2;
        if (cVar5 != null) {
            this.f76677j2 = cVar5.f82089o;
        }
        w.d dVar2 = this.f76702x2;
        this.f76696t2 = dVar2.f82110j;
        this.f76698v2 = dVar2.f82111k;
        View viewC = this.f76691q2.c(this.N, layoutInflater, viewGroup, ry.e.f66673s);
        this.Y1 = (RelativeLayout) viewC.findViewById(ry.d.f66578q2);
        this.f76661c = (TextView) viewC.findViewById(ry.d.B3);
        this.f76672h = (TextView) viewC.findViewById(ry.d.f66651z3);
        this.f76670g = (TextView) viewC.findViewById(ry.d.D4);
        this.f76674i = (TextView) viewC.findViewById(ry.d.C4);
        this.f76662c2 = (FrameLayout) viewC.findViewById(ry.d.M1);
        this.X1 = (RelativeLayout) viewC.findViewById(ry.d.E3);
        this.f76666e = (TextView) viewC.findViewById(ry.d.f66477d5);
        this.f76668f = (TextView) viewC.findViewById(ry.d.f66613u5);
        this.Y = (SwitchCompat) viewC.findViewById(ry.d.f66643y3);
        this.f76664d1 = (SwitchCompat) viewC.findViewById(ry.d.R0);
        this.f76694s1 = (SwitchCompat) viewC.findViewById(ry.d.f66474d2);
        this.f76667e2 = (ImageView) viewC.findViewById(ry.d.L);
        this.f76676j = (TextView) viewC.findViewById(ry.d.f66646y6);
        this.f76680l = (TextView) viewC.findViewById(ry.d.J6);
        this.f76663d = (TextView) viewC.findViewById(ry.d.C3);
        this.f76678k = (TextView) viewC.findViewById(ry.d.D3);
        this.Z = (SwitchCompat) viewC.findViewById(ry.d.A3);
        this.f76701x1 = (SwitchCompat) viewC.findViewById(ry.d.S0);
        this.f76704y1 = (SwitchCompat) viewC.findViewById(ry.d.f66635x3);
        this.W1 = (RecyclerView) viewC.findViewById(ry.d.S3);
        this.f76684n = (TextView) viewC.findViewById(ry.d.C);
        this.f76682m = (TextView) viewC.findViewById(ry.d.D);
        this.F = (TextView) viewC.findViewById(ry.d.F);
        this.f76686o = (TextView) viewC.findViewById(ry.d.f66654z6);
        this.f76688p = (TextView) viewC.findViewById(ry.d.K6);
        this.f76690q = (TextView) viewC.findViewById(ry.d.A6);
        this.f76692r = (TextView) viewC.findViewById(ry.d.L6);
        this.f76700x = (TextView) viewC.findViewById(ry.d.M6);
        this.f76703y = (TextView) viewC.findViewById(ry.d.f66476d4);
        this.A = (TextView) viewC.findViewById(ry.d.f66484e4);
        this.D = (TextView) viewC.findViewById(ry.d.f66500g4);
        this.E = (TextView) viewC.findViewById(ry.d.f66492f4);
        this.B = (TextView) viewC.findViewById(ry.d.B6);
        this.C = (TextView) viewC.findViewById(ry.d.N6);
        this.H = (TextView) viewC.findViewById(ry.d.f66627w3);
        this.f76669f2 = (TextView) viewC.findViewById(ry.d.O6);
        this.W1.setHasFixedSize(true);
        this.W1.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f76667e2.setOnClickListener(this);
        this.f76676j.setOnClickListener(this);
        this.f76680l.setOnClickListener(this);
        this.f76688p.setOnClickListener(this);
        this.f76686o.setOnClickListener(this);
        this.f76690q.setOnClickListener(this);
        this.f76692r.setOnClickListener(this);
        this.B.setOnClickListener(this);
        this.C.setOnClickListener(this);
        this.f76700x.setOnClickListener(this);
        this.f76703y.setOnClickListener(this);
        this.A.setOnClickListener(this);
        this.D.setOnClickListener(this);
        this.E.setOnClickListener(this);
        try {
            S();
        } catch (JSONException e12) {
            OTLogger.a(6, "OneTrust", "error in populating views with data " + e12.getMessage());
        }
        return viewC;
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f76675i2 = null;
        this.X = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        W();
    }
}
