package r;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.InterfaceC1415v;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p.p;
import r.o;
import r.p;

/* JADX INFO: loaded from: classes.dex */
public class r extends Fragment implements p.b, View.OnKeyListener, o.a, p.a, View.OnFocusChangeListener {
    public Button A;
    public Button B;
    public ImageView C;
    public ArrayList<String> D;
    public String E;
    public OTPublishersHeadlessSDK F;
    public e.a H;
    public boolean L;
    public OTConfiguration M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f64193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f64194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RecyclerView f64195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q.c f64196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q.d f64197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RelativeLayout f64198f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LinearLayout f64199g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f64200h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ImageView f64201i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f64202j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List<String> f64203k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p.p f64204l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f64205m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TextView f64206n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public o f64207o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Button f64208p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Button f64209q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Button f64210r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Button f64211x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Button f64212y;

    public interface a {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(LifecycleOwner lifecycleOwner, Lifecycle.a aVar) {
        if (aVar.compareTo(Lifecycle.a.ON_RESUME) == 0) {
            this.f64210r.clearFocus();
            this.f64209q.clearFocus();
            this.f64208p.clearFocus();
        }
    }

    public static void y(String str, String str2, @NonNull Button button) {
        if (str == null || str2 == null) {
            return;
        }
        button.getBackground().setTint(Color.parseColor(str));
        button.setTextColor(Color.parseColor(str2));
    }

    public final void A(JSONObject jSONObject) {
        e.a aVar = this.H;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.F;
        o oVar = new o();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_DETAIL_FRAGMENT);
        oVar.setArguments(bundle);
        oVar.f64177p = this;
        oVar.f64173l = jSONObject;
        oVar.A = aVar;
        oVar.B = oTPublishersHeadlessSDK;
        this.f64207o = oVar;
        v(oVar);
    }

    public final void B(boolean z11, Button button, s.f fVar) {
        if (z11) {
            button.setElevation(6.0f);
            if (!c.b.n(fVar.f66769d)) {
                o.d.g(true, button, this.f64196d, "300", 0, false);
                return;
            } else {
                if (c.b.n(fVar.f66774i) || c.b.n(fVar.f66775j)) {
                    return;
                }
                button.getBackground().setTint(Color.parseColor(fVar.f66774i));
                button.setTextColor(Color.parseColor(fVar.f66775j));
                return;
            }
        }
        button.setElevation(0.0f);
        if (D(button, "A_F", "A") || D(button, "G_L", "G") || D(button, "M_R", "M") || D(button, "S_Z", m20.a.f49005b)) {
            if (!c.b.n(fVar.f66769d)) {
                o.d.g(false, button, this.f64196d, "300", 0, true);
                return;
            } else {
                button.getBackground().setTint(Color.parseColor(this.f64196d.f62139i.B.f66805e));
                button.setTextColor(Color.parseColor(this.f64196d.f62139i.B.f66806f));
                return;
            }
        }
        if (!c.b.n(fVar.f66769d)) {
            o.d.g(false, button, this.f64196d, "300", 0, false);
        } else {
            button.getBackground().setTint(Color.parseColor(fVar.f66767b));
            button.setTextColor(Color.parseColor(fVar.c()));
        }
    }

    public final void C(boolean z11, @NonNull ImageView imageView) {
        Drawable drawable;
        String str;
        if (z11) {
            drawable = imageView.getDrawable();
            str = this.f64197e.f62151g.f66774i;
        } else {
            List<String> list = this.f64203k;
            if (list != null && !list.isEmpty()) {
                imageView.getDrawable().setTint(Color.parseColor(this.f64197e.f62151g.c()));
                return;
            } else {
                drawable = imageView.getDrawable();
                str = this.f64197e.f62151g.f66767b;
            }
        }
        drawable.setTint(Color.parseColor(str));
    }

    public final boolean D(@NonNull Button button, @NonNull String str, @NonNull String str2) {
        return this.D.contains(str) && button.getText().toString().startsWith(str2);
    }

    public final void a() {
        List<String> list;
        i.f fVar;
        boolean z11;
        List<String> list2 = this.f64203k;
        if (list2 == null || list2.isEmpty()) {
            JSONArray jSONArrayA = q.d.d().a();
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < jSONArrayA.length(); i11++) {
                try {
                    arrayList.add(jSONArrayA.getJSONObject(i11).optString("CustomGroupId", ""));
                } catch (JSONException e11) {
                    OTLogger.a(6, "TVDataUtils", "addCategoriesToMapForClearFilter: " + e11);
                }
            }
            list = arrayList;
        } else {
            list = this.f64203k;
        }
        Context contextRequireContext = requireContext();
        new JSONObject();
        SharedPreferences sharedPreferences = contextRequireContext.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (f.x.v(new i.d(contextRequireContext, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new i.f(contextRequireContext, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z11 = true;
        } else {
            fVar = null;
            z11 = false;
        }
        if (z11) {
            sharedPreferences = fVar;
        }
        new i.e(contextRequireContext);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.F;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (String str : list) {
            String string = sharedPreferences.getString("OTT_INTERNAL_SDK_GROUP_MAP", "");
            JSONArray jSONArray = new JSONArray();
            if (!c.b.n(string)) {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    if (jSONObject.has(str)) {
                        jSONArray = new JSONArray(jSONObject.get(str).toString());
                    }
                } catch (JSONException e12) {
                    OTLogger.a(6, "SdkListHelper", "Error while fetching Sdks by group : " + e12.getMessage());
                }
            }
            int purposeConsentLocal = oTPublishersHeadlessSDK.getPurposeConsentLocal(str);
            int length = jSONArray.length();
            if (length == 1) {
                int consentStatusForSDKId = oTPublishersHeadlessSDK.getConsentStatusForSDKId(jSONArray.optString(0));
                if (purposeConsentLocal != consentStatusForSDKId) {
                    oTPublishersHeadlessSDK.updatePurposeConsent(str, consentStatusForSDKId == 1, true);
                }
            } else {
                for (int i12 = 1; i12 < length; i12++) {
                    int consentStatusForSDKId2 = oTPublishersHeadlessSDK.getConsentStatusForSDKId(jSONArray.optString(i12 - 1));
                    int consentStatusForSDKId3 = oTPublishersHeadlessSDK.getConsentStatusForSDKId(jSONArray.optString(i12));
                    if (consentStatusForSDKId2 != consentStatusForSDKId3) {
                        break;
                    }
                    if (i12 == length - 1) {
                        oTPublishersHeadlessSDK.updatePurposeConsent(str, consentStatusForSDKId3 == 1, true);
                    }
                }
            }
        }
    }

    public void m(int i11) {
        if (i11 != 24) {
            getChildFragmentManager().e1();
            return;
        }
        p.p pVar = this.f64204l;
        if (pVar != null) {
            pVar.j();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f64193a = getActivity();
        this.f64196d = q.c.o();
        this.f64197e = q.d.d();
        this.D = new ArrayList<>();
        this.E = "A_F";
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x02ec  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateView(@androidx.annotation.NonNull android.view.LayoutInflater r27, android.view.ViewGroup r28, android.os.Bundle r29) {
        /*
            Method dump skipped, instruction units count: 905
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r.r.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z11) {
        if (view.getId() == ry.d.S4) {
            o.d.l(z11, this.f64208p, this.f64196d.f62139i.f66880y);
        }
        if (view.getId() == ry.d.U4) {
            o.d.l(z11, this.f64210r, this.f64196d.f62139i.f66879x);
        }
        if (view.getId() == ry.d.R4) {
            o.d.l(z11, this.f64209q, this.f64196d.f62139i.f66878w);
        }
        if (view.getId() == ry.d.V2) {
            B(z11, this.f64211x, this.f64196d.f62139i.f66880y);
        }
        if (view.getId() == ry.d.X2) {
            B(z11, this.f64212y, this.f64196d.f62139i.f66880y);
        }
        if (view.getId() == ry.d.Z2) {
            B(z11, this.A, this.f64196d.f62139i.f66880y);
        }
        if (view.getId() == ry.d.f66459b3) {
            B(z11, this.B, this.f64196d.f62139i.f66880y);
        }
        if (view.getId() == ry.d.T2) {
            C(z11, this.C);
        }
        if (view.getId() == ry.d.P2) {
            o.d.j(z11, this.f64196d.f62139i.f66880y, this.f64201i);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i11, KeyEvent keyEvent) {
        if (view.getId() == ry.d.P2 && o.d.a(i11, keyEvent) == 21) {
            a();
            ((i) this.f64194b).m(23);
        }
        int id2 = view.getId();
        int i12 = ry.d.S4;
        if (id2 == i12 && o.d.a(i11, keyEvent) == 21) {
            a();
            ((i) this.f64194b).m(43);
        }
        int id3 = view.getId();
        int i13 = ry.d.R4;
        if ((id3 == i13 || view.getId() == ry.d.U4 || view.getId() == i12) && o.d.a(i11, keyEvent) == 25) {
            if (this.L) {
                this.f64207o.a();
                return true;
            }
            this.f64204l.j();
            return true;
        }
        if (view.getId() == i13 && o.d.a(i11, keyEvent) == 21) {
            ((i) this.f64194b).m(41);
        }
        if (view.getId() == ry.d.U4 && o.d.a(i11, keyEvent) == 21) {
            ((i) this.f64194b).m(42);
        }
        if (view.getId() == ry.d.T2 && o.d.a(i11, keyEvent) == 21) {
            List<String> list = this.f64203k;
            p pVar = new p();
            Bundle bundle = new Bundle();
            bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
            pVar.setArguments(bundle);
            pVar.f64188g = list;
            pVar.f64184c = this;
            getChildFragmentManager().q().o(ry.d.Q2, pVar).g(null).h();
        }
        if (view.getId() == ry.d.V2 && o.d.a(i11, keyEvent) == 21) {
            x("A_F", this.f64211x);
        }
        if (view.getId() == ry.d.X2 && o.d.a(i11, keyEvent) == 21) {
            x("G_L", this.f64212y);
        }
        if (view.getId() == ry.d.Z2 && o.d.a(i11, keyEvent) == 21) {
            x("M_R", this.A);
        }
        if (view.getId() != ry.d.f66459b3 || o.d.a(i11, keyEvent) != 21) {
            return false;
        }
        x("S_Z", this.B);
        return false;
    }

    public final void u(@NonNull Button button, boolean z11, String str, String str2) {
        if (c.b.n(this.f64196d.f62139i.f66880y.f66769d)) {
            y(str, str2, button);
        } else {
            o.d.g(false, button, this.f64196d, "300", 0, z11);
        }
    }

    public final void v(@NonNull Fragment fragment) {
        getChildFragmentManager().q().o(ry.d.Q2, fragment).g(null).h();
        fragment.getLifecycle().a(new InterfaceC1415v() { // from class: r.q
            @Override // androidx.view.InterfaceC1415v
            public final void g(LifecycleOwner lifecycleOwner, Lifecycle.a aVar) {
                this.f64192a.w(lifecycleOwner, aVar);
            }
        });
    }

    public final void x(@NonNull String str, @NonNull Button button) {
        String str2;
        button.setSelected(!button.isSelected());
        if (button.isSelected()) {
            this.E = str;
            this.D.add(str);
            s.q qVar = this.f64196d.f62139i.B;
            u(button, true, qVar.f66805e, qVar.f66806f);
        } else {
            this.D.remove(str);
            s.q qVar2 = this.f64196d.f62139i.B;
            u(button, false, qVar2.f66805e, qVar2.f66806f);
            if (this.D.size() == 0) {
                str2 = "A_F";
            } else if (!this.D.contains(this.E)) {
                ArrayList<String> arrayList = this.D;
                str2 = arrayList.get(arrayList.size() - 1);
            }
            this.E = str2;
        }
        p.p pVar = this.f64204l;
        pVar.f59179j = this.D;
        List<JSONObject> listD = pVar.D();
        p.p pVar2 = this.f64204l;
        pVar2.f59177h = 0;
        pVar2.j();
        z(listD);
    }

    public final void z(List<JSONObject> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        A(list.get(0));
    }
}
