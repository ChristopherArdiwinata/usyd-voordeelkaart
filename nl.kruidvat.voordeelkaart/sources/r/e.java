package r;

import android.R;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p.i;

/* JADX INFO: loaded from: classes.dex */
public class e extends Fragment implements i.a, View.OnKeyListener, View.OnFocusChangeListener {
    public JSONObject A;
    public LinearLayout B;
    public e.a C;
    public a D;
    public boolean E;
    public p.i F;
    public View H;
    public q.c L;
    public CardView M;
    public CardView N;
    public CardView Q;
    public RelativeLayout W1;
    public CardView X;
    public TextView X1;
    public LinearLayout Y;
    public CheckBox Y1;
    public LinearLayout Z;
    public CheckBox Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f64071a;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    public CheckBox f64072a2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f64073b;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public CheckBox f64074b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f64075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f64077d;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public LinearLayout f64078d1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f64080e;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    public String f64081e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RecyclerView f64082f;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    public ImageView f64083f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Context f64084g;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    public LinearLayout f64085g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public LinearLayout f64086h;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    public TextView f64087h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f64088i;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public View f64089i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView f64090j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public OTPublishersHeadlessSDK f64091k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TextView f64092l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public TextView f64093m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TextView f64094n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TextView f64095o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public TextView f64096p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public View f64097q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Button f64098r;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public LinearLayout f64099s1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Button f64100x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public TextView f64101x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public TextView f64102y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public TextView f64103y1;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    public boolean f64076c2 = true;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    public boolean f64079d2 = true;

    public interface a {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(CompoundButton compoundButton, boolean z11) {
        String strOptString = this.A.optString("CustomGroupId");
        this.f64091k.updatePurposeLegitInterest(strOptString, z11);
        A(z11, strOptString, 11);
        if (this.A.has("SubGroups") && c.b.n(this.A.optString("Parent")) && this.f64079d2) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f64091k;
            JSONObject jSONObject = this.A;
            for (int i11 = 0; i11 < jSONObject.getJSONArray("SubGroups").length(); i11++) {
                try {
                    oTPublishersHeadlessSDK.updatePurposeLegitInterest(jSONObject.getJSONArray("SubGroups").getJSONObject(i11).optString("CustomGroupId"), z11);
                } catch (Exception e11) {
                    OTLogger.a(6, "OneTrust", "error while updating subgroup LI status on TV, err : " + e11.getMessage());
                }
            }
        }
        p.i iVar = this.F;
        if (iVar != null) {
            iVar.j();
        }
        this.f64079d2 = true;
    }

    public final void A(boolean z11, @NonNull String str, int i11) {
        e.b bVar = new e.b(i11);
        bVar.f24613b = str;
        bVar.f24614c = z11 ? 1 : 0;
        e.a aVar = this.C;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public final void B(boolean z11, s.f fVar, CardView cardView, LinearLayout linearLayout, TextView textView) {
        String strR;
        if (z11) {
            cardView.setElevation(6.0f);
            if (c.b.n(fVar.f66774i) || c.b.n(fVar.f66775j)) {
                return;
            }
            linearLayout.setBackgroundColor(Color.parseColor(fVar.f66774i));
            strR = fVar.f66775j;
        } else {
            cardView.setElevation(1.0f);
            linearLayout.setBackgroundColor(Color.parseColor(this.f64081e2));
            strR = this.L.r();
        }
        textView.setTextColor(Color.parseColor(strR));
    }

    public final void C() {
        i.f fVar;
        boolean z11;
        o.j jVar = new o.j();
        this.L = q.c.o();
        q.b bVarA = q.b.a();
        Context context = this.f64084g;
        TextView textView = this.f64071a;
        JSONObject jSONObject = this.A;
        jVar.i(context, textView, jSONObject.optString(c.b.n(jSONObject.optString("GroupNameOTT")) ? "GroupName" : "GroupNameOTT"));
        this.f64077d.setText(bVarA.f62109b);
        this.f64080e.setText(bVarA.f62110c);
        this.f64090j.setVisibility(this.L.q(this.A));
        jVar.i(this.f64084g, this.f64090j, q.c.n(this.A));
        this.f64101x1.setText(this.L.f62139i.E.f66793a.f66732e);
        if (c.b.n(q.c.l(this.A))) {
            this.f64073b.setVisibility(8);
        } else {
            jVar.i(this.f64084g, this.f64073b, q.c.l(this.A));
        }
        q.c cVar = this.L;
        this.f64081e2 = new o.d().c(cVar.k());
        String strR = cVar.r();
        this.f64073b.setTextColor(Color.parseColor(strR));
        this.f64071a.setTextColor(Color.parseColor(strR));
        this.B.setBackgroundColor(Color.parseColor(cVar.k()));
        this.H.setBackgroundColor(Color.parseColor(strR));
        this.f64075c.setTextColor(Color.parseColor(strR));
        this.f64090j.setTextColor(Color.parseColor(strR));
        B(false, cVar.f62139i.f66880y, this.Q, this.Y, this.f64101x1);
        x(strR, this.f64081e2);
        D(strR, this.f64081e2);
        this.M.setCardElevation(1.0f);
        this.N.setCardElevation(1.0f);
        H();
        if (this.A.optBoolean("IS_PARTNERS_LINK")) {
            this.M.setVisibility(8);
            this.N.setVisibility(8);
            this.f64078d1.setVisibility(8);
            this.f64099s1.setVisibility(0);
            this.f64098r.setText(this.L.f62140j);
            o.j jVar2 = new o.j();
            Context context2 = getContext();
            TextView textView2 = this.f64102y;
            String str = this.L.f62142l;
            if (str == null) {
                str = "";
            }
            jVar2.i(context2, textView2, str);
            this.f64102y.setTextColor(Color.parseColor(this.L.r()));
            Context context3 = getContext();
            SharedPreferences sharedPreferences = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (f.x.v(context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar = new i.f(context3, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z11 = true;
            } else {
                fVar = null;
                z11 = false;
            }
            if (z11) {
                sharedPreferences = fVar;
            }
            if (sharedPreferences.getBoolean("OT_GOOGLE_VENDORS_ENABLED_STATE", false)) {
                this.f64100x.setVisibility(0);
                this.f64100x.setText(this.L.f62141k);
            }
            o.d.i(false, this.L.f62139i.f66880y, this.f64098r);
            o.d.i(false, this.L.f62139i.f66880y, this.f64100x);
            if (c.b.n(this.L.f62139i.f66880y.f66769d)) {
                this.f64098r.setMinHeight(70);
                this.f64098r.setMinimumHeight(70);
                this.f64100x.setMinHeight(70);
                this.f64100x.setMinimumHeight(70);
            } else {
                this.f64098r.setMinHeight(0);
                this.f64098r.setMinimumHeight(0);
                this.f64100x.setMinHeight(0);
                this.f64100x.setMinimumHeight(0);
                this.f64098r.setPadding(15, 5, 15, 5);
                this.f64100x.setPadding(15, 5, 15, 5);
            }
        } else if (this.A.optBoolean("isAlertNotice")) {
            this.M.setVisibility(8);
            this.N.setVisibility(8);
            s.x xVar = this.L.f62139i;
            if (Boolean.parseBoolean(xVar.I)) {
                w(this.f64092l, xVar.f66868m);
                w(this.f64093m, xVar.f66869n);
                w(this.f64094n, xVar.f66870o);
                w(this.f64095o, xVar.f66871p);
                w(this.f64096p, xVar.f66873r);
                this.f64097q.setBackgroundColor(Color.parseColor(this.L.r()));
            } else {
                this.f64078d1.setVisibility(8);
            }
            s.o oVar = this.L.f62139i.D;
            String str2 = oVar.f66794b;
            s.c cVar2 = oVar.f66793a;
            String str3 = cVar2.f66732e;
            boolean zA = cVar2.a();
            if (!c.b.n(str2) && zA && w.b.i(getActivity(), OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG)) {
                this.f64085g2.setVisibility(0);
                try {
                    f.x.s(str2, getActivity(), this.L.k(), this.L.r(), this.f64083f2, false);
                    this.f64087h2.setText(str3);
                    this.f64087h2.setTextColor(Color.parseColor(this.L.r()));
                    this.f64089i2.setBackgroundColor(Color.parseColor(this.L.r()));
                } catch (Exception e11) {
                    OTLogger.a(6, "OneTrust", "Exception while rendering QR code," + e11);
                }
            } else {
                this.f64085g2.setVisibility(8);
            }
        } else {
            this.f64078d1.setVisibility(8);
            this.M.setVisibility(this.L.u(this.A));
            this.N.setVisibility(this.L.u(this.A));
            if (this.A.optBoolean("IsIabPurpose")) {
                this.M.setVisibility(this.A.optBoolean("HasConsentOptOut") ? 0 : 8);
                this.N.setVisibility(this.A.optBoolean("HasLegIntOptOut") ? 0 : 8);
            }
            this.X.setVisibility(this.L.s(this.A));
            this.f64103y1.setText(this.L.f62139i.F.f66793a.f66732e);
            B(false, this.L.f62139i.f66880y, this.X, this.Z, this.f64103y1);
        }
        this.Q.setVisibility(this.A.optBoolean("IsIabPurpose") ? 0 : 8);
        if (this.A.optString("Status").contains("always")) {
            if (!this.A.optBoolean("isAlertNotice")) {
                this.M.setVisibility(0);
            }
            String strB = this.L.b();
            if (this.L.t()) {
                this.f64077d.setText(this.L.c(!this.A.optBoolean("IsIabPurpose")));
                this.X1.setVisibility(0);
                this.X1.setText(strB);
            } else {
                this.f64077d.setText(strB);
                H();
            }
            this.f64072a2.setVisibility(8);
            if (c.b.n(strB)) {
                this.M.setVisibility(8);
            }
        } else if (this.L.t() && !this.A.optBoolean("isAlertNotice")) {
            OTLogger.a(3, "TVPCDetail", "Showing Consent Toggle UI");
            this.f64072a2.setVisibility(8);
            this.f64074b2.setVisibility(8);
            this.f64077d.setText(this.L.c(!this.A.optBoolean("IsIabPurpose")));
            this.f64080e.setText(this.L.f62137g);
            int purposeLegitInterestLocal = this.f64091k.getPurposeLegitInterestLocal(this.A.optString("CustomGroupId"));
            int iA = this.L.a(purposeLegitInterestLocal);
            this.N.setVisibility(iA);
            this.Z1.setVisibility(iA);
            this.Y1.setVisibility(0);
            if (iA == 0) {
                this.Z1.setChecked(purposeLegitInterestLocal == 1);
            }
            this.Y1.setChecked(this.f64091k.getPurposeConsentLocal(this.A.optString("CustomGroupId")) == 1);
        }
        this.f64075c.setVisibility(8);
        this.H.setVisibility(this.Q.getVisibility());
        if (this.E || q.c.w(this.A)) {
            return;
        }
        JSONArray jSONArrayOptJSONArray = this.A.optJSONArray("SubGroups");
        Objects.requireNonNull(jSONArrayOptJSONArray);
        p.i iVar = new p.i(jSONArrayOptJSONArray, this.f64084g, this.f64091k, this);
        this.F = iVar;
        this.f64082f.setAdapter(iVar);
        this.f64075c.setText(bVarA.f62111d);
        this.f64075c.setVisibility(0);
        this.H.setVisibility(0);
    }

    public final void D(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        androidx.core.widget.c.d(this.Z1, new ColorStateList(iArr, iArr2));
        androidx.core.widget.c.d(this.f64074b2, new ColorStateList(iArr, iArr2));
        this.f64080e.setTextColor(Color.parseColor(str));
        this.f64088i.setBackgroundColor(Color.parseColor(str2));
        o.d.e(this.f64080e, str);
    }

    public void E(boolean z11) {
        if (c.b.n(this.A.optString("CustomGroupId"))) {
            return;
        }
        String strOptString = this.A.optString("CustomGroupId");
        this.f64079d2 = false;
        if (z11) {
            try {
                if (q.c.o().i(strOptString, this.f64091k)) {
                    this.f64091k.updatePurposeLegitInterest(strOptString, true);
                }
            } catch (JSONException e11) {
                OTLogger.a(6, "OneTrust", "error while updating parent LI status on TV, err: " + e11.getMessage());
            }
        } else {
            this.f64091k.updatePurposeLegitInterest(strOptString, false);
        }
        this.Z1.setChecked(this.f64091k.getPurposeLegitInterestLocal(strOptString) == 1);
    }

    public void F() {
        View view;
        if (this.A.optBoolean("IS_PARTNERS_LINK")) {
            view = this.f64098r;
        } else if (this.M.getVisibility() == 0) {
            view = this.M;
        } else if (this.N.getVisibility() == 0) {
            view = this.N;
        } else if (this.f64073b.getVisibility() != 0) {
            return;
        } else {
            view = this.f64073b;
        }
        view.requestFocus();
    }

    public final void G(boolean z11) {
        String strOptString = this.A.optString("CustomGroupId");
        this.f64091k.updatePurposeConsent(strOptString, z11);
        A(z11, strOptString, 7);
        z(z11, strOptString);
        if (this.A.has("SubGroups") && c.b.n(this.A.optString("Parent")) && this.f64076c2) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f64091k;
            JSONObject jSONObject = this.A;
            for (int i11 = 0; i11 < jSONObject.getJSONArray("SubGroups").length(); i11++) {
                try {
                    String strOptString2 = jSONObject.getJSONArray("SubGroups").getJSONObject(i11).optString("CustomGroupId");
                    oTPublishersHeadlessSDK.updatePurposeConsent(strOptString2, z11);
                    z(z11, strOptString2);
                } catch (Exception e11) {
                    OTLogger.a(6, "OneTrust", "error while updating subgroup status on TV, err : " + e11.getMessage());
                }
            }
        }
        p.i iVar = this.F;
        if (iVar != null) {
            iVar.j();
        }
        this.f64076c2 = true;
    }

    public final void H() {
        CheckBox checkBox;
        if (this.f64091k.getPurposeConsentLocal(this.A.optString("CustomGroupId")) == 1) {
            this.f64072a2.setChecked(true);
            checkBox = this.f64074b2;
        } else {
            this.f64074b2.setChecked(true);
            checkBox = this.f64072a2;
        }
        checkBox.setChecked(false);
    }

    @Override // p.i.a
    public void a() {
        ((n) this.D).m(24);
    }

    @Override // p.i.a
    public void k(JSONObject jSONObject, boolean z11) {
        ((n) this.D).k(jSONObject, z11);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f64084g = getContext();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.f64084g;
        int i11 = ry.e.f66667m;
        if (new c.b().w(context)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.c(context, ry.g.f66702b));
        }
        View viewInflate = layoutInflater.inflate(i11, viewGroup, false);
        u(viewInflate);
        C();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z11) {
        e eVar;
        boolean z12;
        if (view.getId() == ry.d.M5) {
            if (z11) {
                s.f fVar = this.L.f62139i.f66880y;
                x(fVar.f66775j, fVar.f66774i);
                this.M.setCardElevation(6.0f);
            } else {
                x(this.L.r(), this.f64081e2);
                this.M.setCardElevation(1.0f);
            }
        }
        if (view.getId() == ry.d.L5) {
            if (z11) {
                s.f fVar2 = this.L.f62139i.f66880y;
                D(fVar2.f66775j, fVar2.f66774i);
                this.N.setCardElevation(6.0f);
            } else {
                D(this.L.r(), this.f64081e2);
                this.N.setCardElevation(1.0f);
            }
        }
        if (view.getId() == ry.d.f66624w0) {
            eVar = this;
            z12 = z11;
            eVar.B(z12, this.L.f62139i.f66880y, this.Q, this.Y, this.f64101x1);
        } else {
            eVar = this;
            z12 = z11;
        }
        if (view.getId() == ry.d.f66632x0) {
            eVar.B(z12, eVar.L.f62139i.f66880y, eVar.X, eVar.Z, eVar.f64103y1);
        }
        if (view.getId() == ry.d.N4) {
            o.d.l(z12, eVar.f64100x, eVar.L.f62139i.f66880y);
        }
        if (view.getId() == ry.d.O4) {
            o.d.l(z12, eVar.f64098r, eVar.L.f62139i.f66880y);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i11, KeyEvent keyEvent) {
        if (this.L.t()) {
            if (view.getId() == ry.d.M5 && o.d.a(i11, keyEvent) == 21) {
                boolean z11 = !this.Y1.isChecked();
                this.Y1.setChecked(z11);
                G(z11);
            } else if (view.getId() == ry.d.L5 && o.d.a(i11, keyEvent) == 21) {
                this.Z1.setChecked(!r0.isChecked());
            }
        } else if (view.getId() == ry.d.M5 && o.d.a(i11, keyEvent) == 21) {
            if (!this.f64072a2.isChecked()) {
                G(true);
                this.f64072a2.setChecked(true);
                this.f64074b2.setChecked(false);
            }
        } else if (view.getId() == ry.d.L5 && o.d.a(i11, keyEvent) == 21 && !this.f64074b2.isChecked()) {
            G(false);
            this.f64072a2.setChecked(false);
            this.f64074b2.setChecked(true);
        }
        if (view.getId() == ry.d.f66624w0 && o.d.a(i11, keyEvent) == 21) {
            HashMap map = new HashMap();
            if (!this.A.optString("Type").equals("IAB2_STACK")) {
                map.put(this.A.optString("CustomGroupId"), this.A.optString("Type"));
            }
            JSONArray jSONArrayV = q.c.v(this.A);
            if (jSONArrayV != null) {
                for (int i12 = 0; i12 < jSONArrayV.length(); i12++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayV.optJSONObject(i12);
                    if (jSONObjectOptJSONObject.optBoolean("IsIabPurpose")) {
                        map.put(jSONObjectOptJSONObject.optString("CustomGroupId"), jSONObjectOptJSONObject.optString("Type"));
                    }
                }
            }
            i iVar = (i) ((n) this.D).f64146c;
            iVar.f64117j = 4;
            iVar.I(1);
            iVar.F(map, true, false);
        }
        if (i11 == 4 && keyEvent.getAction() == 1) {
            ((n) this.D).m(1);
        }
        if (o.d.a(i11, keyEvent) == 24 || (view.getId() == ry.d.Q3 && o.d.a(i11, keyEvent) == 24)) {
            ((n) this.D).m(24);
            return true;
        }
        if (view.getId() == ry.d.f66634x2 && o.d.a(i11, keyEvent) == 24) {
            ((n) this.D).m(24);
        }
        if (view.getId() == ry.d.Z4 && o.d.a(i11, keyEvent) == 24) {
            ((n) this.D).m(24);
        }
        if (view.getId() == ry.d.f66453a5 && o.d.a(i11, keyEvent) == 24) {
            ((n) this.D).m(24);
        }
        if (view.getId() == ry.d.N4 && o.d.a(i11, keyEvent) == 21) {
            ((n) this.D).m(18);
        }
        if (view.getId() == ry.d.O4 && o.d.a(i11, keyEvent) == 21) {
            ((n) this.D).m(17);
        }
        if (view.getId() == ry.d.f66632x0 && o.d.a(i11, keyEvent) == 21) {
            ArrayList arrayList = new ArrayList();
            if (!c.a.c(this.A.optJSONArray("FirstPartyCookies"))) {
                arrayList.add(this.A.optString("CustomGroupId"));
            }
            JSONArray jSONArrayV2 = q.c.v(this.A);
            if (jSONArrayV2 != null) {
                for (int i13 = 0; i13 < jSONArrayV2.length(); i13++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayV2.optJSONObject(i13);
                    if (!jSONObjectOptJSONObject2.optBoolean("IsIabPurpose") && jSONObjectOptJSONObject2.optBoolean("ShowSDKListLink")) {
                        arrayList.add(jSONObjectOptJSONObject2.optString("CustomGroupId"));
                    }
                }
            }
            ((n) this.D).w(arrayList);
        }
        return false;
    }

    public final void u(@NonNull View view) {
        this.f64071a = (TextView) view.findViewById(ry.d.f66453a5);
        this.f64073b = (TextView) view.findViewById(ry.d.Z4);
        this.f64086h = (LinearLayout) view.findViewById(ry.d.S1);
        this.f64088i = (LinearLayout) view.findViewById(ry.d.Q1);
        this.f64102y = (TextView) view.findViewById(ry.d.Y5);
        this.f64082f = (RecyclerView) view.findViewById(ry.d.O5);
        this.f64075c = (TextView) view.findViewById(ry.d.E4);
        this.H = view.findViewById(ry.d.f66626w2);
        this.B = (LinearLayout) view.findViewById(ry.d.f66573p5);
        this.M = (CardView) view.findViewById(ry.d.M5);
        this.N = (CardView) view.findViewById(ry.d.L5);
        this.f64072a2 = (CheckBox) view.findViewById(ry.d.f66509h5);
        this.f64074b2 = (CheckBox) view.findViewById(ry.d.f66493f5);
        this.f64082f.setHasFixedSize(true);
        this.f64082f.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.M.setOnKeyListener(this);
        this.N.setOnKeyListener(this);
        this.M.setOnFocusChangeListener(this);
        this.N.setOnFocusChangeListener(this);
        this.f64077d = (TextView) view.findViewById(ry.d.T1);
        this.f64080e = (TextView) view.findViewById(ry.d.R1);
        this.f64090j = (TextView) view.findViewById(ry.d.f66634x2);
        this.X1 = (TextView) view.findViewById(ry.d.G);
        this.Y1 = (CheckBox) view.findViewById(ry.d.f66485e5);
        this.Z1 = (CheckBox) view.findViewById(ry.d.f66621v5);
        this.f64078d1 = (LinearLayout) view.findViewById(ry.d.f66549m5);
        this.f64092l = (TextView) view.findViewById(ry.d.f66557n5);
        this.f64093m = (TextView) view.findViewById(ry.d.f66525j5);
        this.f64094n = (TextView) view.findViewById(ry.d.Q5);
        this.f64095o = (TextView) view.findViewById(ry.d.P5);
        this.f64096p = (TextView) view.findViewById(ry.d.f66533k5);
        this.f64097q = view.findViewById(ry.d.f66541l5);
        this.f64099s1 = (LinearLayout) view.findViewById(ry.d.f66637x5);
        this.f64098r = (Button) view.findViewById(ry.d.O4);
        this.f64100x = (Button) view.findViewById(ry.d.N4);
        this.Z1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: r.d
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                this.f64070a.v(compoundButton, z11);
            }
        });
        this.Q = (CardView) view.findViewById(ry.d.f66624w0);
        this.Y = (LinearLayout) view.findViewById(ry.d.f66506h2);
        this.f64101x1 = (TextView) view.findViewById(ry.d.f66514i2);
        this.X = (CardView) view.findViewById(ry.d.f66632x0);
        this.Z = (LinearLayout) view.findViewById(ry.d.f66522j2);
        this.f64103y1 = (TextView) view.findViewById(ry.d.f66546m2);
        this.W1 = (RelativeLayout) view.findViewById(ry.d.f66555n3);
        this.Q.setOnKeyListener(this);
        this.Q.setOnFocusChangeListener(this);
        this.X.setOnKeyListener(this);
        this.X.setOnFocusChangeListener(this);
        this.f64090j.setOnKeyListener(this);
        this.f64073b.setOnKeyListener(this);
        this.f64071a.setOnKeyListener(this);
        this.f64098r.setOnKeyListener(this);
        this.f64098r.setOnFocusChangeListener(this);
        this.f64100x.setOnFocusChangeListener(this);
        this.f64100x.setOnKeyListener(this);
        this.f64102y.setOnKeyListener(this);
        this.f64085g2 = (LinearLayout) view.findViewById(ry.d.f66653z5);
        this.f64083f2 = (ImageView) view.findViewById(ry.d.Q3);
        this.f64087h2 = (TextView) view.findViewById(ry.d.B5);
        this.f64089i2 = view.findViewById(ry.d.O2);
        this.f64083f2.setOnKeyListener(this);
        this.f64087h2.setOnKeyListener(this);
    }

    public final void w(@NonNull TextView textView, @NonNull s.c cVar) {
        textView.setText(cVar.f66732e);
        textView.setTextColor(Color.parseColor(this.L.r()));
        textView.setVisibility(cVar.f66733f);
    }

    public final void x(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        androidx.core.widget.c.d(this.Y1, new ColorStateList(iArr, iArr2));
        androidx.core.widget.c.d(this.f64072a2, new ColorStateList(iArr, iArr2));
        this.X1.setTextColor(Color.parseColor(str));
        this.f64077d.setTextColor(Color.parseColor(str));
        this.f64086h.setBackgroundColor(Color.parseColor(str2));
        o.d.e(this.f64077d, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
    
        r6.f64091k.updatePurposeConsent(r0, true);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void y(boolean r7) {
        /*
            r6 = this;
            org.json.JSONObject r0 = r6.A
            java.lang.String r1 = "CustomGroupId"
            java.lang.String r0 = r0.optString(r1)
            boolean r0 = c.b.n(r0)
            if (r0 != 0) goto L8c
            org.json.JSONObject r0 = r6.A
            java.lang.String r0 = r0.optString(r1)
            r1 = 0
            r6.f64076c2 = r1
            r2 = 1
            if (r7 != 0) goto L20
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r7 = r6.f64091k
            r7.updatePurposeConsent(r0, r1)
            goto L72
        L20:
            q.c r7 = q.c.o()     // Catch: org.json.JSONException -> L4f
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r3 = r6.f64091k     // Catch: org.json.JSONException -> L4f
            org.json.JSONObject r7 = r7.f62133c     // Catch: org.json.JSONException -> L4f
            org.json.JSONArray r4 = r7.names()     // Catch: org.json.JSONException -> L4f
            java.lang.String r4 = r4.toString()     // Catch: org.json.JSONException -> L4f
            boolean r4 = r4.contains(r0)     // Catch: org.json.JSONException -> L4f
            if (r4 == 0) goto L72
            org.json.JSONArray r7 = r7.optJSONArray(r0)     // Catch: org.json.JSONException -> L4f
            r4 = r1
        L3b:
            int r5 = r7.length()     // Catch: org.json.JSONException -> L4f
            if (r4 >= r5) goto L51
            java.lang.String r5 = r7.getString(r4)     // Catch: org.json.JSONException -> L4f
            int r5 = r3.getPurposeConsentLocal(r5)     // Catch: org.json.JSONException -> L4f
            if (r5 != 0) goto L4c
            goto L72
        L4c:
            int r4 = r4 + 1
            goto L3b
        L4f:
            r7 = move-exception
            goto L57
        L51:
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r7 = r6.f64091k     // Catch: org.json.JSONException -> L4f
            r7.updatePurposeConsent(r0, r2)     // Catch: org.json.JSONException -> L4f
            goto L72
        L57:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "error while updating parent category status on TV, err: "
            r3.append(r4)
            java.lang.String r7 = r7.getMessage()
            r3.append(r7)
            java.lang.String r7 = r3.toString()
            r3 = 6
            java.lang.String r4 = "OneTrust"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r4, r7)
        L72:
            q.c r7 = r6.L
            boolean r7 = r7.t()
            if (r7 == 0) goto L89
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r7 = r6.f64091k
            int r7 = r7.getPurposeConsentLocal(r0)
            if (r7 != r2) goto L83
            r1 = r2
        L83:
            android.widget.CheckBox r7 = r6.Y1
            r7.setChecked(r1)
            goto L8c
        L89:
            r6.H()
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r.e.y(boolean):void");
    }

    public final void z(boolean z11, @NonNull String str) {
        i.f fVar;
        boolean z12;
        if (this.A.optBoolean("IsIabPurpose")) {
            return;
        }
        Context contextRequireContext = requireContext();
        new JSONObject();
        SharedPreferences sharedPreferences = contextRequireContext.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (f.x.v(new i.d(contextRequireContext, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new i.f(contextRequireContext, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z12 = true;
        } else {
            fVar = null;
            z12 = false;
        }
        if (z12) {
            sharedPreferences = fVar;
        }
        new i.e(contextRequireContext);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f64091k;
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
                oTPublishersHeadlessSDK.updateSDKConsentStatus(jSONArray.get(i11).toString(), z11);
            } catch (JSONException e12) {
                OTLogger.a(6, "SdkListHelper", "Error while Updating consent of SDK " + e12.getMessage());
            }
        }
    }
}
