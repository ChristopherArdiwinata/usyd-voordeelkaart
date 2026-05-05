package r;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import gk0.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p.z;
import ve0.z;

/* JADX INFO: loaded from: classes.dex */
public class x extends Fragment implements z.c, View.OnKeyListener, View.OnFocusChangeListener {
    public CheckBox A;
    public JSONObject B;
    public p.z C;
    public e.a D;
    public ScrollView H;
    public String L;
    public q.e M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f64219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f64220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f64221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f64222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f64223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f64224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f64225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RelativeLayout f64226h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CardView f64227i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CardView f64228j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LinearLayout f64229k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LinearLayout f64230l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f64231m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public RecyclerView f64232n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Context f64233o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public OTPublishersHeadlessSDK f64234p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public JSONObject f64235q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public a f64236r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public q.c f64237x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public CheckBox f64238y;
    public boolean E = true;
    public boolean F = true;
    public int N = -1;

    public interface a {
    }

    public static void A(JSONArray jSONArray, @NonNull String str, @NonNull JSONObject jSONObject, boolean z11, boolean z12) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    jSONObject.put(str, 1);
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                        if (!c.a.d(jSONObjectOptJSONObject)) {
                            jSONObject.put(z12 ? jSONObjectOptJSONObject.toString() : jSONObjectOptJSONObject.optString("name"), z12 ? z11 ? 4 : 3 : 2);
                        }
                    }
                }
            } catch (JSONException e11) {
                OTLogger.a(6, "OneTrust", "exception thrown while constructing vendor purpose data, err: " + e11);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(CompoundButton compoundButton, boolean z11) {
        String strTrim = this.f64235q.optString("id").trim();
        this.f64234p.updateVendorLegitInterest(strTrim, z11);
        if (this.F) {
            B(z11, strTrim, 16);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a() {
        p.z zVar = this.C;
        if (zVar != null) {
            zVar.j();
            this.N = 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(CompoundButton compoundButton, boolean z11) {
        String strTrim = this.f64235q.optString("id").trim();
        this.f64234p.updateVendorConsent(strTrim, z11);
        if (this.E) {
            B(z11, strTrim, 15);
        }
        ((c0) this.f64236r).getClass();
    }

    public final void B(boolean z11, @NonNull String str, int i11) {
        e.b bVar = new e.b(i11);
        bVar.f24613b = str;
        bVar.f24614c = z11 ? 1 : 0;
        e.a aVar = this.D;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public void C() {
        ((c0) this.f64236r).m(24);
    }

    public final void E(String str, String str2) {
        androidx.core.widget.c.d(this.A, new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{Color.parseColor(str), Color.parseColor(str)}));
        this.f64224f.setTextColor(Color.parseColor(str));
        this.f64230l.setBackgroundColor(Color.parseColor(str2));
    }

    public void F() {
        View view;
        q.e eVar = this.M;
        if (eVar != null && !c.b.n(eVar.f62167o)) {
            String str = this.M.f62167o;
            OTLogger.a(3, "TV Vendor", "IAB Vendor Disclosure API called ");
            ((h.a) new z.b().b("https://geolocation.1trust.app/").a(ik0.k.f()).f(new z.a().c()).d().b(h.a.class)).c(str).r0(new t(this));
        }
        TextView textView = this.f64220b;
        if (textView == null || c.b.n(textView.getText().toString())) {
            CardView cardView = this.f64227i;
            if (cardView == null || cardView.getVisibility() != 0) {
                CardView cardView2 = this.f64228j;
                if (cardView2 == null || cardView2.getVisibility() != 0) {
                    return;
                } else {
                    view = this.f64228j;
                }
            } else {
                view = this.f64227i;
            }
        } else {
            view = this.f64220b;
        }
        view.requestFocus();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f64233o = getContext();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.f64233o;
        int i11 = ry.e.N;
        if (new c.b().w(context)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.c(context, ry.g.f66702b));
        }
        View viewInflate = layoutInflater.inflate(i11, viewGroup, false);
        this.B = new JSONObject();
        this.M = q.e.a();
        x(viewInflate);
        this.M.b(this.f64235q);
        this.f64237x = q.c.o();
        this.C = new p.z(w(this.M, this.B), this);
        this.f64232n.setLayoutManager(new LinearLayoutManager(this.f64233o));
        this.f64232n.setAdapter(this.C);
        this.H.setSmoothScrollingEnabled(true);
        this.f64219a.setText(this.M.f62155c);
        this.f64220b.setText(this.M.f62157e);
        this.f64221c.setText(this.M.f62158f);
        this.f64222d.setText(this.M.f62159g);
        this.f64223e.setText(this.f64237x.c(false));
        this.f64224f.setText(this.f64237x.f62137g);
        this.f64225g.setText(this.M.f62166n);
        JSONObject jSONObject = this.f64235q;
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE);
            this.E = false;
            this.F = false;
            this.A.setChecked(iOptInt == 1);
            this.f64238y.setChecked(this.f64235q.optInt(OTVendorUtils.CONSENT_TYPE) == 1);
            this.f64228j.setVisibility(this.f64237x.a(this.f64235q.optInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE)));
            this.f64227i.setVisibility(this.f64235q.optInt(OTVendorUtils.CONSENT_TYPE) > -1 ? 0 : 8);
        }
        this.L = new o.d().c(this.f64237x.k());
        String strR = this.f64237x.r();
        this.f64219a.setTextColor(Color.parseColor(strR));
        this.f64220b.setTextColor(Color.parseColor(strR));
        this.f64225g.setTextColor(Color.parseColor(strR));
        this.f64221c.setTextColor(Color.parseColor(strR));
        this.f64222d.setTextColor(Color.parseColor(strR));
        this.f64226h.setBackgroundColor(Color.parseColor(this.f64237x.k()));
        this.f64231m.setBackgroundColor(Color.parseColor(strR));
        this.f64227i.setCardElevation(1.0f);
        this.f64228j.setCardElevation(1.0f);
        z(strR, this.L);
        E(strR, this.L);
        this.N = 0;
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z11) {
        TextView textView;
        String strR;
        if (view.getId() == ry.d.R5) {
            if (z11) {
                s.f fVar = this.f64237x.f62139i.f66880y;
                z(fVar.f66775j, fVar.f66774i);
                this.f64227i.setCardElevation(6.0f);
            } else {
                z(this.f64237x.r(), this.L);
                this.f64227i.setCardElevation(1.0f);
            }
        }
        if (view.getId() == ry.d.S5) {
            if (z11) {
                s.f fVar2 = this.f64237x.f62139i.f66880y;
                E(fVar2.f66775j, fVar2.f66774i);
                this.f64228j.setCardElevation(6.0f);
            } else {
                E(this.f64237x.r(), this.L);
                this.f64228j.setCardElevation(1.0f);
            }
        }
        if (view.getId() == ry.d.D6) {
            if (z11) {
                this.f64220b.setBackgroundColor(Color.parseColor(this.f64237x.f62139i.f66880y.f66774i));
                textView = this.f64220b;
                strR = this.f64237x.f62139i.f66880y.f66775j;
            } else {
                this.f64220b.setBackgroundColor(Color.parseColor(this.L));
                textView = this.f64220b;
                strR = this.f64237x.r();
            }
            textView.setTextColor(Color.parseColor(strR));
        }
        if (view.getId() == ry.d.f66490f2 && z11 && this.N <= 1) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: r.u
                @Override // java.lang.Runnable
                public final void run() {
                    this.f64216a.a();
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0079 A[RETURN] */
    @Override // android.view.View.OnKeyListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onKey(android.view.View r6, int r7, android.view.KeyEvent r8) {
        /*
            r5 = this;
            int r0 = r6.getId()
            int r1 = ry.d.R5
            r2 = 21
            r3 = 1
            if (r0 != r1) goto L1a
            int r0 = o.d.a(r7, r8)
            if (r0 != r2) goto L1a
            r5.E = r3
            android.widget.CheckBox r0 = r5.f64238y
        L15:
            boolean r1 = r0.isChecked()
            goto L2d
        L1a:
            int r0 = r6.getId()
            int r1 = ry.d.S5
            if (r0 != r1) goto L31
            int r0 = o.d.a(r7, r8)
            if (r0 != r2) goto L31
            r5.F = r3
            android.widget.CheckBox r0 = r5.A
            goto L15
        L2d:
            r1 = r1 ^ r3
            r0.setChecked(r1)
        L31:
            int r6 = r6.getId()
            int r0 = ry.d.D6
            if (r6 != r0) goto L57
            int r6 = o.d.a(r7, r8)
            if (r6 != r2) goto L57
            o.d r6 = new o.d
            r6.<init>()
            androidx.fragment.app.u r0 = r5.getActivity()
            q.e r1 = r5.M
            java.lang.String r2 = r1.f62156d
            java.lang.String r1 = r1.f62157e
            q.c r4 = r5.f64237x
            s.x r4 = r4.f62139i
            s.f r4 = r4.f66880y
            r6.d(r0, r2, r1, r4)
        L57:
            r6 = 4
            if (r7 != r6) goto L69
            int r6 = r8.getAction()
            if (r6 != r3) goto L69
            r.x$a r6 = r5.f64236r
            r.c0 r6 = (r.c0) r6
            r0 = 23
            r6.m(r0)
        L69:
            int r6 = o.d.a(r7, r8)
            r7 = 24
            if (r6 != r7) goto L79
            r.x$a r6 = r5.f64236r
            r.c0 r6 = (r.c0) r6
            r6.m(r7)
            return r3
        L79:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: r.x.onKey(android.view.View, int, android.view.KeyEvent):boolean");
    }

    @NonNull
    public final JSONObject w(@NonNull q.e eVar, @NonNull JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = this.f64235q;
        if (jSONObject3 != null) {
            A(jSONObject3.optJSONArray("purposes"), eVar.f62161i, jSONObject2, false, false);
            A(this.f64235q.optJSONArray("legIntPurposes"), eVar.f62162j, jSONObject2, false, false);
            A(jSONObject.optJSONArray("disclosures"), eVar.f62160h, jSONObject2, false, true);
            A(jSONObject.optJSONArray("domains"), eVar.f62173u, jSONObject2, true, true);
            A(this.f64235q.optJSONArray("specialFeatures"), eVar.f62165m, jSONObject2, false, false);
            A(this.f64235q.optJSONArray("specialPurposes"), eVar.f62164l, jSONObject2, false, false);
            A(this.f64235q.optJSONArray("features"), eVar.f62163k, jSONObject2, false, false);
            OTLogger.a(2, "OneTrust", "vendor purposes:" + jSONObject2);
        }
        return jSONObject2;
    }

    public final void x(@NonNull View view) {
        CardView cardView;
        this.f64219a = (TextView) view.findViewById(ry.d.f66622v6);
        this.f64220b = (TextView) view.findViewById(ry.d.D6);
        this.f64221c = (TextView) view.findViewById(ry.d.f66498g2);
        this.f64222d = (TextView) view.findViewById(ry.d.f66559o);
        this.f64226h = (RelativeLayout) view.findViewById(ry.d.f66550m6);
        this.f64227i = (CardView) view.findViewById(ry.d.R5);
        this.f64228j = (CardView) view.findViewById(ry.d.S5);
        this.f64229k = (LinearLayout) view.findViewById(ry.d.f66502g6);
        this.f64230l = (LinearLayout) view.findViewById(ry.d.f66534k6);
        this.f64223e = (TextView) view.findViewById(ry.d.f66494f6);
        this.f64224f = (TextView) view.findViewById(ry.d.f66526j6);
        int i11 = ry.d.f66490f2;
        this.f64225g = (TextView) view.findViewById(i11);
        this.f64231m = view.findViewById(ry.d.T5);
        this.f64232n = (RecyclerView) view.findViewById(ry.d.f66566o6);
        this.f64238y = (CheckBox) view.findViewById(ry.d.U5);
        this.A = (CheckBox) view.findViewById(ry.d.V5);
        this.H = (ScrollView) view.findViewById(ry.d.f66464c0);
        this.f64238y.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: r.v
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                this.f64217a.y(compoundButton, z11);
            }
        });
        this.A.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: r.w
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                this.f64218a.D(compoundButton, z11);
            }
        });
        this.f64227i.setOnKeyListener(this);
        this.f64228j.setOnKeyListener(this);
        this.f64227i.setOnFocusChangeListener(this);
        this.f64228j.setOnFocusChangeListener(this);
        this.f64220b.setOnKeyListener(this);
        this.f64220b.setOnFocusChangeListener(this);
        this.f64225g.setOnFocusChangeListener(this);
        if (this.f64228j.getVisibility() == 8 && this.f64227i.getVisibility() == 0) {
            cardView = this.f64227i;
        } else if (this.f64228j.getVisibility() != 0) {
            return;
        } else {
            cardView = this.f64228j;
        }
        cardView.setNextFocusDownId(i11);
    }

    public final void z(String str, String str2) {
        androidx.core.widget.c.d(this.f64238y, new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{Color.parseColor(str), Color.parseColor(str)}));
        this.f64223e.setTextColor(Color.parseColor(str));
        this.f64229k.setBackgroundColor(Color.parseColor(str2));
    }
}
