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
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p.i;

/* JADX INFO: loaded from: classes.dex */
public class l extends Fragment implements i.a, View.OnKeyListener, View.OnFocusChangeListener {
    public CardView A;
    public TextView B;
    public CheckBox C;
    public CheckBox D;
    public CheckBox E;
    public CheckBox F;
    public ImageView H;
    public int L;
    public CardView M;
    public LinearLayout N;
    public TextView Q;
    public CardView X;
    public LinearLayout Y;
    public TextView Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f64122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f64123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f64124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f64125d;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public String f64126d1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f64127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RecyclerView f64128f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Context f64129g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public LinearLayout f64130h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f64131i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView f64132j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public OTPublishersHeadlessSDK f64133k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public JSONObject f64134l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LinearLayout f64135m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public e.a f64136n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f64137o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f64138p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public p.i f64139q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f64140r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public q.c f64141x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public CardView f64142y;

    public interface a {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(CompoundButton compoundButton, boolean z11) {
        String strOptString = this.f64134l.optString("CustomGroupId");
        this.f64133k.updatePurposeLegitInterest(strOptString, z11);
        z(z11, strOptString, 11);
        if (this.f64134l.has("SubGroups") && c.b.n(this.f64134l.optString("Parent"))) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f64133k;
            JSONObject jSONObject = this.f64134l;
            for (int i11 = 0; i11 < jSONObject.getJSONArray("SubGroups").length(); i11++) {
                try {
                    oTPublishersHeadlessSDK.updatePurposeLegitInterest(jSONObject.getJSONArray("SubGroups").getJSONObject(i11).optString("CustomGroupId"), z11);
                } catch (Exception e11) {
                    OTLogger.a(6, "OneTrust", "error while updating subgroup LI status on TV, err : " + e11.getMessage());
                }
            }
        } else if (!this.f64134l.has("SubGroups") && !c.b.n(this.f64134l.optString("Parent"))) {
            String strOptString2 = this.f64134l.optString("Parent");
            if (z11) {
                try {
                    if (q.c.o().i(strOptString2, this.f64133k)) {
                        this.f64133k.updatePurposeLegitInterest(strOptString2, true);
                    }
                } catch (JSONException e12) {
                    OTLogger.a(6, "OneTrust", "error while updating parent LI status on TV, err: " + e12.getMessage());
                }
            } else {
                this.f64133k.updatePurposeLegitInterest(strOptString2, false);
            }
        }
        p.i iVar = this.f64139q;
        if (iVar != null) {
            iVar.j();
        }
        int i12 = this.L;
        int i13 = 2;
        if (i12 != 0 && i12 != 2) {
            i13 = 3;
        }
        this.L = i13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(CompoundButton compoundButton, boolean z11) {
        this.L = this.L > 1 ? 3 : 1;
    }

    public final void A(boolean z11, s.f fVar, CardView cardView, LinearLayout linearLayout, TextView textView) {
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
            linearLayout.setBackgroundColor(Color.parseColor(this.f64126d1));
            strR = this.f64141x.r();
        }
        textView.setTextColor(Color.parseColor(strR));
    }

    public final void B() {
        ImageView imageView;
        int i11;
        o.j jVar = new o.j();
        this.f64141x = q.c.o();
        q.b bVarA = q.b.a();
        Context context = this.f64129g;
        TextView textView = this.f64122a;
        JSONObject jSONObject = this.f64134l;
        jVar.i(context, textView, jSONObject.optString(c.b.n(jSONObject.optString("GroupNameOTT")) ? "GroupName" : "GroupNameOTT"));
        this.f64125d.setText(bVarA.f62109b);
        this.f64127e.setText(bVarA.f62110c);
        this.f64132j.setVisibility(this.f64141x.q(this.f64134l));
        jVar.i(this.f64129g, this.f64132j, q.c.n(this.f64134l));
        this.Q.setText(this.f64141x.f62139i.E.f66793a.f66732e);
        this.H.setVisibility(0);
        if (c.b.n(q.c.l(this.f64134l))) {
            this.f64123b.setVisibility(8);
        } else {
            jVar.i(this.f64129g, this.f64123b, q.c.l(this.f64134l));
        }
        q.c cVar = this.f64141x;
        this.f64126d1 = new o.d().c(cVar.k());
        String strR = cVar.r();
        this.f64123b.setTextColor(Color.parseColor(strR));
        this.f64122a.setTextColor(Color.parseColor(strR));
        this.f64135m.setBackgroundColor(Color.parseColor(cVar.k()));
        this.f64140r.setBackgroundColor(Color.parseColor(strR));
        this.f64124c.setTextColor(Color.parseColor(strR));
        this.f64132j.setTextColor(Color.parseColor(strR));
        A(false, cVar.f62139i.f66880y, this.M, this.N, this.Q);
        x(strR, this.f64126d1);
        D(strR, this.f64126d1);
        this.f64142y.setCardElevation(1.0f);
        this.A.setCardElevation(1.0f);
        o.d.j(false, cVar.f62139i.f66880y, this.H);
        F();
        this.f64142y.setVisibility(this.f64141x.u(this.f64134l));
        this.A.setVisibility(this.f64141x.u(this.f64134l));
        if (this.f64134l.optBoolean("IsIabPurpose")) {
            this.f64142y.setVisibility(this.f64134l.optBoolean("HasConsentOptOut") ? 0 : 8);
            this.A.setVisibility(this.f64134l.optBoolean("HasLegIntOptOut") ? 0 : 8);
        }
        if (this.f64142y.getVisibility() == 0) {
            imageView = this.H;
            i11 = ry.d.M5;
        } else {
            imageView = this.H;
            i11 = ry.d.Z4;
        }
        imageView.setNextFocusDownId(i11);
        this.M.setVisibility(this.f64134l.optBoolean("IsIabPurpose") ? 0 : 8);
        this.X.setVisibility(this.f64141x.s(this.f64134l));
        this.Z.setText(this.f64141x.f62139i.F.f66793a.f66732e);
        A(false, this.f64141x.f62139i.f66880y, this.X, this.Y, this.Z);
        if (this.f64134l.optString("Status").contains("always")) {
            if (!this.f64134l.optBoolean("isAlertNotice")) {
                this.f64142y.setVisibility(0);
            }
            String strB = this.f64141x.b();
            if (this.f64141x.t()) {
                this.f64125d.setText(this.f64141x.c(true ^ this.f64134l.optBoolean("IsIabPurpose")));
                this.B.setVisibility(0);
                this.B.setText(strB);
            } else {
                this.f64125d.setText(strB);
                F();
            }
            this.E.setVisibility(8);
            if (c.b.n(strB)) {
                this.f64142y.setVisibility(8);
            }
        } else if (this.f64141x.t()) {
            OTLogger.a(3, "TVPCDetail", "Showing Consent Toggle UI");
            this.E.setVisibility(8);
            this.F.setVisibility(8);
            this.f64125d.setText(this.f64141x.c(!this.f64134l.optBoolean("IsIabPurpose")));
            this.f64127e.setText(this.f64141x.f62137g);
            int purposeLegitInterestLocal = this.f64133k.getPurposeLegitInterestLocal(this.f64134l.optString("CustomGroupId"));
            int iA = this.f64141x.a(purposeLegitInterestLocal);
            this.A.setVisibility(iA);
            this.D.setVisibility(iA);
            this.C.setVisibility(0);
            if (iA == 0) {
                this.D.setChecked(purposeLegitInterestLocal == 1);
            }
            this.C.setChecked(this.f64133k.getPurposeConsentLocal(this.f64134l.optString("CustomGroupId")) == 1);
        }
        this.f64124c.setVisibility(8);
        this.f64140r.setVisibility(this.M.getVisibility());
        if (this.f64138p || q.c.w(this.f64134l)) {
            return;
        }
        JSONArray jSONArrayOptJSONArray = this.f64134l.optJSONArray("SubGroups");
        Objects.requireNonNull(jSONArrayOptJSONArray);
        p.i iVar = new p.i(jSONArrayOptJSONArray, this.f64129g, this.f64133k, this);
        this.f64139q = iVar;
        this.f64128f.setAdapter(iVar);
        this.f64124c.setText(bVarA.f62111d);
        this.f64124c.setVisibility(0);
        this.f64140r.setVisibility(this.A.getVisibility());
    }

    public final void D(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        androidx.core.widget.c.d(this.D, new ColorStateList(iArr, iArr2));
        androidx.core.widget.c.d(this.F, new ColorStateList(iArr, iArr2));
        this.f64127e.setTextColor(Color.parseColor(str));
        this.f64131i.setBackgroundColor(Color.parseColor(str2));
        o.d.e(this.f64127e, str);
    }

    public void E() {
        CardView cardView;
        CardView cardView2 = this.f64142y;
        if (cardView2 == null || cardView2.getVisibility() != 0) {
            CardView cardView3 = this.A;
            if (cardView3 == null || cardView3.getVisibility() != 0) {
                TextView textView = this.f64123b;
                if (textView != null) {
                    textView.requestFocus();
                    return;
                }
                return;
            }
            cardView = this.A;
        } else {
            cardView = this.f64142y;
        }
        cardView.requestFocus();
    }

    public final void F() {
        (this.f64133k.getPurposeConsentLocal(this.f64134l.optString("CustomGroupId")) == 1 ? this.E : this.F).setChecked(true);
    }

    @Override // p.i.a
    public void k(JSONObject jSONObject, boolean z11) {
        ((n) this.f64137o).k(jSONObject, z11);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f64129g = getContext();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.f64129g;
        int i11 = ry.e.f66671q;
        if (new c.b().w(context)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.c(context, ry.g.f66702b));
        }
        View viewInflate = layoutInflater.inflate(i11, viewGroup, false);
        v(viewInflate);
        B();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z11) {
        l lVar;
        boolean z12;
        if (view.getId() == ry.d.M5) {
            if (z11) {
                s.f fVar = this.f64141x.f62139i.f66880y;
                x(fVar.f66775j, fVar.f66774i);
                this.f64142y.setCardElevation(6.0f);
            } else {
                x(this.f64141x.r(), this.f64126d1);
                this.f64142y.setCardElevation(1.0f);
            }
        }
        if (view.getId() == ry.d.L5) {
            if (z11) {
                s.f fVar2 = this.f64141x.f62139i.f66880y;
                D(fVar2.f66775j, fVar2.f66774i);
                this.A.setCardElevation(6.0f);
            } else {
                D(this.f64141x.r(), this.f64126d1);
                this.A.setCardElevation(1.0f);
            }
        }
        if (view.getId() == ry.d.f66624w0) {
            lVar = this;
            z12 = z11;
            lVar.A(z12, this.f64141x.f62139i.f66880y, this.M, this.N, this.Q);
        } else {
            lVar = this;
            z12 = z11;
        }
        if (view.getId() == ry.d.f66640y0) {
            lVar.A(z12, lVar.f64141x.f62139i.f66880y, lVar.X, lVar.Y, lVar.Z);
        }
        if (view.getId() == ry.d.N5) {
            o.d.j(z12, lVar.f64141x.f62139i.f66880y, lVar.H);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i11, KeyEvent keyEvent) {
        Button button;
        if (this.f64141x.t()) {
            if (view.getId() == ry.d.M5 && o.d.a(i11, keyEvent) == 21) {
                boolean z11 = !this.C.isChecked();
                this.C.setChecked(z11);
                y(z11);
            } else if (view.getId() == ry.d.L5 && o.d.a(i11, keyEvent) == 21) {
                this.D.setChecked(!r0.isChecked());
            }
        } else if (view.getId() == ry.d.M5 && o.d.a(i11, keyEvent) == 21) {
            if (!this.E.isChecked()) {
                y(true);
                this.E.setChecked(true);
                this.F.setChecked(false);
                this.L = 1;
            }
        } else if (view.getId() == ry.d.L5 && o.d.a(i11, keyEvent) == 21 && !this.F.isChecked()) {
            y(false);
            this.E.setChecked(false);
            this.F.setChecked(true);
            this.L = 1;
        }
        if (view.getId() == ry.d.f66624w0 && o.d.a(i11, keyEvent) == 21) {
            HashMap map = new HashMap();
            map.put(this.f64134l.optString("CustomGroupId"), this.f64134l.optString("Type"));
            i iVar = (i) ((n) this.f64137o).f64146c;
            iVar.f64117j = 4;
            iVar.I(1);
            iVar.F(map, true, false);
        }
        if (view.getId() == ry.d.N5 && o.d.a(i11, keyEvent) == 21) {
            boolean z12 = this.f64133k.getPurposeConsentLocal(this.f64134l.optString("CustomGroupId")) == 1;
            boolean z13 = this.f64133k.getPurposeLegitInterestLocal(this.f64134l.optString("CustomGroupId")) == 1;
            a aVar = this.f64137o;
            int i12 = this.L;
            n nVar = (n) aVar;
            nVar.getChildFragmentManager().e1();
            e eVar = nVar.f64156m;
            if (eVar != null) {
                eVar.W1.requestFocus();
                if (i12 == 1) {
                    nVar.f64156m.y(z12);
                } else if (i12 == 2) {
                    nVar.f64156m.E(z13);
                } else if (i12 == 3) {
                    nVar.f64156m.y(z12);
                    nVar.f64156m.E(z13);
                }
            }
        }
        if (view.getId() != ry.d.f66634x2 || keyEvent.getKeyCode() != 20) {
            if (view.getId() == ry.d.f66640y0 && o.d.a(i11, keyEvent) == 21) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.f64134l.optString("CustomGroupId"));
                ((n) this.f64137o).w(arrayList);
            }
            return false;
        }
        n nVar2 = (n) this.f64137o;
        if (nVar2.f64149f.getVisibility() == 0) {
            button = nVar2.f64149f;
        } else {
            if (nVar2.f64150g.getVisibility() != 0) {
                if (nVar2.f64148e.getVisibility() == 0) {
                    button = nVar2.f64148e;
                }
                return true;
            }
            button = nVar2.f64150g;
        }
        button.requestFocus();
        return true;
    }

    public final void v(@NonNull View view) {
        this.f64122a = (TextView) view.findViewById(ry.d.f66453a5);
        this.f64123b = (TextView) view.findViewById(ry.d.Z4);
        this.f64130h = (LinearLayout) view.findViewById(ry.d.S1);
        this.f64131i = (LinearLayout) view.findViewById(ry.d.Q1);
        this.f64128f = (RecyclerView) view.findViewById(ry.d.O5);
        this.f64124c = (TextView) view.findViewById(ry.d.E4);
        this.f64140r = view.findViewById(ry.d.f66626w2);
        this.f64135m = (LinearLayout) view.findViewById(ry.d.f66573p5);
        this.f64142y = (CardView) view.findViewById(ry.d.M5);
        this.A = (CardView) view.findViewById(ry.d.L5);
        this.E = (CheckBox) view.findViewById(ry.d.f66517i5);
        this.F = (CheckBox) view.findViewById(ry.d.f66501g5);
        this.f64125d = (TextView) view.findViewById(ry.d.T1);
        this.f64127e = (TextView) view.findViewById(ry.d.R1);
        this.f64132j = (TextView) view.findViewById(ry.d.f66634x2);
        this.B = (TextView) view.findViewById(ry.d.G);
        this.C = (CheckBox) view.findViewById(ry.d.f66485e5);
        this.D = (CheckBox) view.findViewById(ry.d.f66621v5);
        this.H = (ImageView) view.findViewById(ry.d.N5);
        this.f64128f.setHasFixedSize(true);
        this.f64128f.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f64142y.setOnKeyListener(this);
        this.A.setOnKeyListener(this);
        this.f64142y.setOnFocusChangeListener(this);
        this.A.setOnFocusChangeListener(this);
        this.H.setOnKeyListener(this);
        this.f64132j.setOnKeyListener(this);
        this.H.setOnFocusChangeListener(this);
        this.X = (CardView) view.findViewById(ry.d.f66640y0);
        this.Y = (LinearLayout) view.findViewById(ry.d.f66530k2);
        this.Z = (TextView) view.findViewById(ry.d.f66538l2);
        this.C.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: r.j
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                this.f64120a.w(compoundButton, z11);
            }
        });
        this.D.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: r.k
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                this.f64121a.C(compoundButton, z11);
            }
        });
        this.M = (CardView) view.findViewById(ry.d.f66624w0);
        this.N = (LinearLayout) view.findViewById(ry.d.f66506h2);
        this.Q = (TextView) view.findViewById(ry.d.f66514i2);
        this.M.setOnKeyListener(this);
        this.M.setOnFocusChangeListener(this);
        this.X.setOnKeyListener(this);
        this.X.setOnFocusChangeListener(this);
    }

    public final void x(String str, String str2) {
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        androidx.core.widget.c.d(this.C, new ColorStateList(iArr, iArr2));
        androidx.core.widget.c.d(this.E, new ColorStateList(iArr, iArr2));
        this.B.setTextColor(Color.parseColor(str));
        this.f64125d.setTextColor(Color.parseColor(str));
        this.f64130h.setBackgroundColor(Color.parseColor(str2));
        o.d.e(this.f64125d, str);
    }

    public final void y(boolean z11) {
        i.f fVar;
        boolean z12;
        String strOptString = this.f64134l.optString("CustomGroupId");
        z(z11, strOptString, 7);
        this.f64133k.updatePurposeConsent(strOptString, z11);
        if (this.f64134l.optBoolean("IsIabPurpose")) {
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
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f64133k;
        String string = sharedPreferences.getString("OTT_INTERNAL_SDK_GROUP_MAP", "");
        JSONArray jSONArray = new JSONArray();
        if (!c.b.n(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                if (jSONObject.has(strOptString)) {
                    jSONArray = new JSONArray(jSONObject.get(strOptString).toString());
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

    public final void z(boolean z11, @NonNull String str, int i11) {
        e.b bVar = new e.b(i11);
        bVar.f24613b = str;
        bVar.f24614c = z11 ? 1 : 0;
        e.a aVar = this.f64136n;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    @Override // p.i.a
    public void a() {
    }
}
