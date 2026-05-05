package r;

import android.content.Context;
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
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p.c;
import p.c0;
import r.c;
import r.x;
import r.y;

/* JADX INFO: loaded from: classes.dex */
public class c0 extends Fragment implements c0.b, View.OnKeyListener, x.a, y.a, OTVendorUtils.ItemListener, View.OnFocusChangeListener, c.b, c.a {
    public c A;
    public Button B;
    public Button C;
    public Button D;
    public Button E;
    public Button F;
    public Button H;
    public Button L;
    public Button M;
    public Button N;
    public ImageView Q;
    public ArrayList<String> X;
    public String Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f64048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public OTPublishersHeadlessSDK f64049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f64050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e.a f64051d;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public boolean f64052d1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RecyclerView f64053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q.c f64054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q.d f64055g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RelativeLayout f64056h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f64057i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ImageView f64058j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageView f64059k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f64060l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f64062n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public OTVendorUtils f64063o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public p.c0 f64064p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public p.c f64065q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f64066r;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public OTConfiguration f64067s1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public TextView f64068x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public x f64069y;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Map<String, String> f64061m = new HashMap();
    public String Z = OTVendorListMode.IAB;

    public interface a {
    }

    public static void C(String str, String str2, @NonNull Button button) {
        if (str == null || str2 == null) {
            return;
        }
        button.getBackground().setTint(Color.parseColor(str));
        button.setTextColor(Color.parseColor(str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(LifecycleOwner lifecycleOwner, Lifecycle.a aVar) {
        if (aVar.compareTo(Lifecycle.a.ON_RESUME) == 0) {
            this.A.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(LifecycleOwner lifecycleOwner, Lifecycle.a aVar) {
        if (aVar.compareTo(Lifecycle.a.ON_RESUME) == 0) {
            this.D.clearFocus();
            this.C.clearFocus();
            this.B.clearFocus();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(LifecycleOwner lifecycleOwner, Lifecycle.a aVar) {
        if (aVar.compareTo(Lifecycle.a.ON_RESUME) == 0) {
            this.f64069y.F();
        }
    }

    public final void A(@NonNull String str, @NonNull Button button) {
        String str2;
        button.setSelected(!button.isSelected());
        if (button.isSelected()) {
            this.Y = str;
            this.X.add(str);
            s.q qVar = this.f64054f.f62139i.B;
            w(button, true, qVar.f66805e, qVar.f66806f);
        } else {
            this.X.remove(str);
            s.f fVar = this.f64054f.f62139i.f66880y;
            w(button, false, fVar.f66767b, fVar.c());
            if (this.X.isEmpty()) {
                str2 = "A_F";
            } else if (!this.X.contains(this.Y)) {
                ArrayList<String> arrayList = this.X;
                str2 = arrayList.get(arrayList.size() - 1);
            }
            this.Y = str2;
        }
        if (OTVendorListMode.IAB.equalsIgnoreCase(this.Z)) {
            p.c0 c0Var = this.f64064p;
            c0Var.f59115m = this.X;
            c0Var.I();
            p.c0 c0Var2 = this.f64064p;
            c0Var2.f59112j = 0;
            c0Var2.j();
            return;
        }
        if ("google".equalsIgnoreCase(this.Z)) {
            p.c cVar = this.f64065q;
            cVar.f59103k = this.X;
            cVar.I();
            p.c cVar2 = this.f64065q;
            cVar2.f59100h = 0;
            cVar2.j();
        }
    }

    public final void B(String str, String str2) {
        if (c.b.n(this.f64054f.f62139i.f66880y.f66769d)) {
            C(str, str2, this.E);
            C(str, str2, this.F);
            C(str, str2, this.H);
            C(str, str2, this.L);
            C(str, str2, this.M);
            C(str, str2, this.N);
            this.M.setMinHeight(70);
            this.M.setMinimumHeight(70);
            this.N.setMinHeight(70);
            this.N.setMinimumHeight(70);
            return;
        }
        o.d.g(false, this.E, this.f64054f, "300", 0, false);
        o.d.g(false, this.F, this.f64054f, "300", 0, false);
        o.d.g(false, this.H, this.f64054f, "300", 0, false);
        o.d.g(false, this.L, this.f64054f, "300", 0, false);
        o.d.g(false, this.M, this.f64054f, "3", 0, false);
        o.d.g(false, this.N, this.f64054f, "3", 0, false);
        this.M.setMinHeight(0);
        this.M.setMinimumHeight(0);
        this.N.setMinHeight(0);
        this.N.setMinimumHeight(0);
        this.M.setPadding(0, 5, 0, 5);
        this.N.setPadding(0, 5, 0, 5);
    }

    public final void D(boolean z11, Button button, s.f fVar) {
        if (!z11) {
            button.setElevation(0.0f);
            F(G(button, "A_F", "A") || G(button, "G_L", "G") || G(button, "M_R", "M") || G(button, "S_Z", m20.a.f49005b), fVar, button, "300");
            return;
        }
        button.setElevation(6.0f);
        if (!c.b.n(fVar.f66769d)) {
            o.d.g(true, button, this.f64054f, "300", 0, false);
        } else {
            if (c.b.n(fVar.f66774i) || c.b.n(fVar.f66775j)) {
                return;
            }
            button.getBackground().setTint(Color.parseColor(fVar.f66774i));
            button.setTextColor(Color.parseColor(fVar.f66775j));
        }
    }

    public final void E(boolean z11, @NonNull ImageView imageView) {
        Drawable drawable;
        String str;
        if (z11) {
            drawable = imageView.getDrawable();
            str = this.f64055g.f62151g.f66774i;
        } else {
            Map<String, String> map = this.f64061m;
            if (map != null && !map.isEmpty()) {
                imageView.getDrawable().setTint(Color.parseColor(this.f64055g.f62151g.c()));
                return;
            } else {
                drawable = imageView.getDrawable();
                str = this.f64055g.f62151g.f66767b;
            }
        }
        drawable.setTint(Color.parseColor(str));
    }

    public final void F(boolean z11, s.f fVar, Button button, String str) {
        if (z11) {
            if (!c.b.n(fVar.f66769d)) {
                o.d.g(false, button, this.f64054f, str, 0, true);
                return;
            } else {
                button.getBackground().setTint(Color.parseColor(this.f64054f.f62139i.B.f66805e));
                button.setTextColor(Color.parseColor(this.f64054f.f62139i.B.f66806f));
                return;
            }
        }
        if (!c.b.n(fVar.f66769d)) {
            o.d.g(false, button, this.f64054f, str, 0, false);
        } else {
            button.getBackground().setTint(Color.parseColor(fVar.f66767b));
            button.setTextColor(Color.parseColor(fVar.c()));
        }
    }

    public final boolean G(@NonNull Button button, @NonNull String str, @NonNull String str2) {
        return this.X.contains(str) && button.getText().toString().startsWith(str2);
    }

    public void H() {
        Button button;
        if (this.Y.equals("A_F")) {
            button = this.E;
        } else if (this.Y.equals("G_L")) {
            button = this.F;
        } else if (this.Y.equals("M_R")) {
            button = this.H;
        } else if (!this.Y.equals("S_Z")) {
            return;
        } else {
            button = this.L;
        }
        button.requestFocus();
    }

    public final void J(boolean z11, Button button, s.f fVar) {
        if (!z11) {
            button.setElevation(0.0f);
            F(button.isSelected(), fVar, button, "3");
            return;
        }
        button.setElevation(6.0f);
        if (!c.b.n(fVar.f66769d)) {
            o.d.i(true, fVar, button);
        } else {
            if (c.b.n(fVar.f66774i) || c.b.n(fVar.f66775j)) {
                return;
            }
            button.getBackground().setTint(Color.parseColor(fVar.f66774i));
            button.setTextColor(Color.parseColor(fVar.f66775j));
        }
    }

    public void K() {
        Lifecycle lifecycle;
        InterfaceC1415v interfaceC1415v;
        this.f64052d1 = true;
        if (!OTVendorListMode.IAB.equalsIgnoreCase(this.Z)) {
            if ("google".equalsIgnoreCase(this.Z)) {
                lifecycle = this.A.getLifecycle();
                interfaceC1415v = new InterfaceC1415v() { // from class: r.b0
                    @Override // androidx.view.InterfaceC1415v
                    public final void g(LifecycleOwner lifecycleOwner, Lifecycle.a aVar) {
                        this.f64029a.I(lifecycleOwner, aVar);
                    }
                };
            }
            this.D.clearFocus();
            this.C.clearFocus();
            this.B.clearFocus();
        }
        lifecycle = this.f64069y.getLifecycle();
        interfaceC1415v = new InterfaceC1415v() { // from class: r.a0
            @Override // androidx.view.InterfaceC1415v
            public final void g(LifecycleOwner lifecycleOwner, Lifecycle.a aVar) {
                this.f64027a.y(lifecycleOwner, aVar);
            }
        };
        lifecycle.a(interfaceC1415v);
        this.D.clearFocus();
        this.C.clearFocus();
        this.B.clearFocus();
    }

    public final void M() {
        JSONObject vendorsByPurpose = this.f64062n ? this.f64063o.getVendorsByPurpose(this.f64061m, this.f64049b.getVendorListUI(OTVendorListMode.IAB)) : this.f64049b.getVendorListUI(OTVendorListMode.IAB);
        if (vendorsByPurpose == null || vendorsByPurpose.length() <= 0) {
            return;
        }
        JSONArray jSONArrayNames = vendorsByPurpose.names();
        Objects.requireNonNull(jSONArrayNames);
        z(jSONArrayNames.getString(0));
    }

    public final void N() {
        p.c cVar = new p.c(this.f64063o, this, this.f64049b);
        this.f64065q = cVar;
        cVar.I();
        this.f64053e.setAdapter(this.f64065q);
        this.Q.setVisibility(4);
        this.f64068x.setText(this.f64054f.f62141k);
        this.M.setSelected(false);
        this.N.setSelected(true);
        J(false, this.N, this.f64054f.f62139i.f66880y);
        JSONObject vendorListUI = this.f64049b.getVendorListUI("google");
        if (vendorListUI == null || vendorListUI.length() <= 0) {
            return;
        }
        JSONArray jSONArrayNames = vendorListUI.names();
        Objects.requireNonNull(jSONArrayNames);
        z(jSONArrayNames.getString(0));
    }

    public final void O() {
        p.c0 c0Var = new p.c0(this.f64063o, this, this.f64049b, this.f64062n, this.f64061m);
        this.f64064p = c0Var;
        c0Var.I();
        this.f64053e.setAdapter(this.f64064p);
        if (8 == this.f64055g.f62151g.d()) {
            this.Q.setVisibility(4);
        } else {
            this.Q.setVisibility(0);
        }
        this.f64068x.setText(this.f64054f.f62140j);
        this.M.setSelected(true);
        this.N.setSelected(false);
        J(false, this.M, this.f64054f.f62139i.f66880y);
        M();
    }

    public final void a() {
        this.X.clear();
        this.L.setSelected(false);
        this.F.setSelected(false);
        this.H.setSelected(false);
        this.E.setSelected(false);
        s.f fVar = this.f64054f.f62139i.f66880y;
        C(fVar.f66767b, fVar.c(), this.E);
        C(fVar.f66767b, fVar.c(), this.F);
        C(fVar.f66767b, fVar.c(), this.H);
        C(fVar.f66767b, fVar.c(), this.L);
    }

    public void m(int i11) {
        p.c cVar;
        p.c0 c0Var;
        if (i11 != 24) {
            getChildFragmentManager().e1();
            return;
        }
        if (OTVendorListMode.IAB.equalsIgnoreCase(this.Z) && (c0Var = this.f64064p) != null) {
            c0Var.j();
        }
        if (!"google".equalsIgnoreCase(this.Z) || (cVar = this.f64065q) == null) {
            return;
        }
        cVar.j();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f64048a = getActivity();
        this.f64054f = q.c.o();
        this.f64055g = q.d.d();
        this.X = new ArrayList<>();
        this.Y = "A_F";
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x02a9  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateView(@androidx.annotation.NonNull android.view.LayoutInflater r19, android.view.ViewGroup r20, android.os.Bundle r21) {
        /*
            Method dump skipped, instruction units count: 957
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r.c0.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z11) {
        if (view.getId() == ry.d.W4) {
            o.d.l(z11, this.B, this.f64054f.f62139i.f66880y);
        }
        if (view.getId() == ry.d.Y4) {
            o.d.l(z11, this.D, this.f64054f.f62139i.f66879x);
        }
        if (view.getId() == ry.d.V4) {
            o.d.l(z11, this.C, this.f64054f.f62139i.f66878w);
        }
        if (view.getId() == ry.d.U2) {
            D(z11, this.E, this.f64054f.f62139i.f66880y);
        }
        if (view.getId() == ry.d.W2) {
            D(z11, this.F, this.f64054f.f62139i.f66880y);
        }
        if (view.getId() == ry.d.Y2) {
            D(z11, this.H, this.f64054f.f62139i.f66880y);
        }
        if (view.getId() == ry.d.f66451a3) {
            D(z11, this.L, this.f64054f.f62139i.f66880y);
        }
        if (view.getId() == ry.d.f66565o5) {
            J(z11, this.N, this.f64054f.f62139i.f66880y);
        }
        if (view.getId() == ry.d.f66605t5) {
            J(z11, this.M, this.f64054f.f62139i.f66880y);
        }
        if (view.getId() == ry.d.f66619v3) {
            E(z11, this.Q);
        }
        if (view.getId() == ry.d.f66587r3) {
            o.d.j(z11, this.f64054f.f62139i.f66880y, this.f64059k);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i11, KeyEvent keyEvent) {
        p.c cVar;
        c cVar2;
        x xVar;
        if (view.getId() == ry.d.f66587r3 && o.d.a(i11, keyEvent) == 21) {
            ((i) this.f64050c).m(23);
        }
        int id2 = view.getId();
        int i12 = ry.d.W4;
        if (id2 == i12 && o.d.a(i11, keyEvent) == 21) {
            ((i) this.f64050c).m(33);
        }
        int id3 = view.getId();
        int i13 = ry.d.V4;
        if ((id3 == i13 || view.getId() == ry.d.Y4 || view.getId() == i12) && o.d.a(i11, keyEvent) == 25) {
            if (!this.f64052d1) {
                if (OTVendorListMode.IAB.equalsIgnoreCase(this.Z)) {
                    this.f64064p.j();
                }
                if (!"google".equalsIgnoreCase(this.Z) || (cVar = this.f64065q) == null) {
                    return true;
                }
                cVar.j();
                return true;
            }
            if (OTVendorListMode.IAB.equalsIgnoreCase(this.Z) && (xVar = this.f64069y) != null) {
                xVar.F();
            }
            if (!"google".equalsIgnoreCase(this.Z) || (cVar2 = this.A) == null) {
                return true;
            }
            cVar2.a();
            return true;
        }
        if (view.getId() == i13 && o.d.a(i11, keyEvent) == 21) {
            ((i) this.f64050c).m(31);
        }
        if (view.getId() == ry.d.Y4 && o.d.a(i11, keyEvent) == 21) {
            ((i) this.f64050c).m(32);
        }
        if (view.getId() == ry.d.f66619v3 && o.d.a(i11, keyEvent) == 21) {
            Map<String, String> map = this.f64061m;
            y yVar = new y();
            Bundle bundle = new Bundle();
            bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
            yVar.setArguments(bundle);
            yVar.f64241c = this;
            yVar.f64245g = map;
            getChildFragmentManager().q().o(ry.d.f66595s3, yVar).g(null).h();
        }
        if (view.getId() == ry.d.U2 && o.d.a(i11, keyEvent) == 21) {
            A("A_F", this.E);
        }
        if (view.getId() == ry.d.W2 && o.d.a(i11, keyEvent) == 21) {
            A("G_L", this.F);
        }
        if (view.getId() == ry.d.Y2 && o.d.a(i11, keyEvent) == 21) {
            A("M_R", this.H);
        }
        if (view.getId() == ry.d.f66451a3 && o.d.a(i11, keyEvent) == 21) {
            A("S_Z", this.L);
        }
        if (view.getId() == ry.d.f66605t5 && o.d.a(i11, keyEvent) == 21) {
            try {
                this.Z = OTVendorListMode.IAB;
                a();
                O();
                J(false, this.N, this.f64054f.f62139i.f66880y);
                s.f fVar = this.f64054f.f62139i.f66880y;
                B(fVar.f66767b, fVar.c());
            } catch (JSONException e11) {
                OTLogger.a(6, "TVVendorList", "onKey: error on setIABVendorData , " + e11);
            }
        }
        if (view.getId() == ry.d.f66565o5 && o.d.a(i11, keyEvent) == 21) {
            try {
                this.Z = "google";
                a();
                N();
                J(false, this.M, this.f64054f.f62139i.f66880y);
                s.f fVar2 = this.f64054f.f62139i.f66880y;
                B(fVar2.f66767b, fVar2.c());
            } catch (JSONException e12) {
                OTLogger.a(6, "TVVendorList", "onKey: error on setGoogleVendorData , " + e12);
            }
        }
        return false;
    }

    public final void w(@NonNull Button button, boolean z11, String str, String str2) {
        if (c.b.n(this.f64054f.f62139i.f66880y.f66769d)) {
            C(str, str2, button);
        } else {
            o.d.g(false, button, this.f64054f, "300", 0, z11);
        }
    }

    public final void x(@NonNull Fragment fragment) {
        getChildFragmentManager().q().o(ry.d.f66595s3, fragment).g(null).h();
        fragment.getLifecycle().a(new InterfaceC1415v() { // from class: r.z
            @Override // androidx.view.InterfaceC1415v
            public final void g(LifecycleOwner lifecycleOwner, Lifecycle.a aVar) {
                this.f64249a.L(lifecycleOwner, aVar);
            }
        });
    }

    public final void z(@NonNull String str) {
        if (c.b.n(str)) {
            return;
        }
        if (OTVendorListMode.IAB.equalsIgnoreCase(this.Z)) {
            if (this.f64049b.getVendorDetails(OTVendorListMode.IAB, str) == null) {
                this.f64049b.reInitVendorArray();
            }
            e.a aVar = this.f64051d;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f64049b;
            x xVar = new x();
            Bundle bundle = new Bundle();
            bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
            xVar.setArguments(bundle);
            xVar.f64236r = this;
            xVar.f64234p = oTPublishersHeadlessSDK;
            xVar.f64235q = oTPublishersHeadlessSDK.getVendorDetails(Integer.parseInt(str));
            xVar.D = aVar;
            this.f64069y = xVar;
            x(xVar);
            return;
        }
        if ("google".equalsIgnoreCase(this.Z)) {
            if (this.f64049b.getVendorDetails("google", str) == null) {
                this.f64049b.reInitVendorArray();
            }
            e.a aVar2 = this.f64051d;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.f64049b;
            c cVar = new c();
            Bundle bundle2 = new Bundle();
            bundle2.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
            cVar.setArguments(bundle2);
            cVar.f64040k = this;
            cVar.f64038i = oTPublishersHeadlessSDK2;
            cVar.f64039j = oTPublishersHeadlessSDK2.getVendorDetails("google", str);
            cVar.f64043n = aVar2;
            this.A = cVar;
            x(cVar);
        }
    }

    @Override // com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils.ItemListener
    public void onItemClick(@NonNull String str, boolean z11) {
    }
}
