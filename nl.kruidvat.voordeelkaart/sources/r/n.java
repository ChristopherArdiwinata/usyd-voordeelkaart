package r;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.InterfaceC1415v;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p.f;
import r.e;
import r.l;

/* JADX INFO: loaded from: classes.dex */
public class n extends Fragment implements f.a, View.OnKeyListener, View.OnFocusChangeListener, e.a, l.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f64144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public OTPublishersHeadlessSDK f64145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f64146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e.a f64147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Button f64148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Button f64149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Button f64150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RecyclerView f64151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public q.c f64152i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RelativeLayout f64153j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LinearLayout f64154k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ImageView f64155l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e f64156m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public l f64157n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f64158o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public p.f f64159p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f64160q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public OTConfiguration f64161r;

    public interface a {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(LifecycleOwner lifecycleOwner, Lifecycle.a aVar) {
        if (aVar.compareTo(Lifecycle.a.ON_RESUME) == 0) {
            this.f64150g.clearFocus();
            this.f64149f.clearFocus();
            this.f64148e.clearFocus();
            this.f64157n.E();
        }
    }

    public final void a() {
        if (!this.f64160q) {
            this.f64159p.j();
            return;
        }
        l lVar = this.f64157n;
        if (lVar != null) {
            lVar.E();
        }
        this.f64156m.F();
    }

    public void k(JSONObject jSONObject, boolean z11) {
        e.a aVar = this.f64147d;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f64145b;
        l lVar = new l();
        Bundle bundle = new Bundle();
        bundle.putString("GroupDetails", OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
        lVar.setArguments(bundle);
        boolean z12 = lVar.f64134l != null;
        lVar.f64134l = jSONObject;
        if (z12) {
            lVar.B();
        }
        lVar.f64136n = aVar;
        lVar.f64137o = this;
        lVar.f64138p = z11;
        lVar.f64133k = oTPublishersHeadlessSDK;
        this.f64157n = lVar;
        getChildFragmentManager().q().o(ry.d.G2, this.f64157n).g(null).h();
        this.f64157n.getLifecycle().a(new InterfaceC1415v() { // from class: r.m
            @Override // androidx.view.InterfaceC1415v
            public final void g(LifecycleOwner lifecycleOwner, Lifecycle.a aVar2) {
                this.f64143a.v(lifecycleOwner, aVar2);
            }
        });
    }

    public void m(int i11) {
        if (i11 == 24) {
            this.f64159p.j();
        }
        if (i11 == 26) {
            this.f64149f.requestFocus();
        }
        if (18 == i11) {
            ((i) this.f64146c).m(18);
        }
        if (17 == i11) {
            ((i) this.f64146c).m(17);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f64144a = getActivity();
        this.f64152i = q.c.o();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        StringBuilder sb2;
        String str;
        Context context = this.f64144a;
        int i11 = ry.e.f66672r;
        if (new c.b().w(context)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.c(context, ry.g.f66702b));
        }
        View viewInflate = layoutInflater.inflate(i11, viewGroup, false);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(ry.d.f66589r5);
        this.f64151h = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.f64151h.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f64148e = (Button) viewInflate.findViewById(ry.d.M4);
        this.f64149f = (Button) viewInflate.findViewById(ry.d.L4);
        this.f64150g = (Button) viewInflate.findViewById(ry.d.Q4);
        this.f64153j = (RelativeLayout) viewInflate.findViewById(ry.d.f66645y5);
        this.f64154k = (LinearLayout) viewInflate.findViewById(ry.d.P4);
        this.f64155l = (ImageView) viewInflate.findViewById(ry.d.f66563o3);
        this.f64158o = viewInflate.findViewById(ry.d.H2);
        this.f64148e.setOnKeyListener(this);
        this.f64149f.setOnKeyListener(this);
        this.f64150g.setOnKeyListener(this);
        this.f64148e.setOnFocusChangeListener(this);
        this.f64149f.setOnFocusChangeListener(this);
        this.f64150g.setOnFocusChangeListener(this);
        try {
            JSONObject jSONObjectM = this.f64152i.m(this.f64144a);
            this.f64153j.setBackgroundColor(Color.parseColor(this.f64152i.k()));
            this.f64154k.setBackgroundColor(Color.parseColor(this.f64152i.k()));
            this.f64158o.setBackgroundColor(Color.parseColor(this.f64152i.r()));
            this.f64151h.setBackgroundColor(Color.parseColor(this.f64152i.f62139i.B.f66801a));
            o.d.f(this.f64152i.f62139i.f66880y, this.f64148e);
            o.d.f(this.f64152i.f62139i.f66878w, this.f64149f);
            o.d.f(this.f64152i.f62139i.f66879x, this.f64150g);
            x();
            if (jSONObjectM != null) {
                JSONArray jSONArrayU = u(jSONObjectM.getJSONArray("Groups"));
                int i12 = (getArguments() == null || !getArguments().containsKey("OT_FOCUSED_PC_LIST_ITEM")) ? 0 : getArguments().getInt("OT_FOCUSED_PC_LIST_ITEM");
                p.f fVar = new p.f(jSONArrayU, this);
                this.f64159p = fVar;
                fVar.f59129g = i12;
                this.f64151h.setAdapter(fVar);
                y(jSONArrayU.getJSONObject(0), false);
            }
            return viewInflate;
        } catch (IndexOutOfBoundsException e11) {
            e = e11;
            sb2 = new StringBuilder();
            str = "error while populating PC list";
            sb2.append(str);
            sb2.append(e.getMessage());
            OTLogger.a(6, "TVPreferenceCenter", sb2.toString());
            return viewInflate;
        } catch (JSONException e12) {
            e = e12;
            sb2 = new StringBuilder();
            str = "JSON error while populating PC fields";
            sb2.append(str);
            sb2.append(e.getMessage());
            OTLogger.a(6, "TVPreferenceCenter", sb2.toString());
            return viewInflate;
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z11) {
        if (view.getId() == ry.d.M4) {
            o.d.l(z11, this.f64148e, this.f64152i.f62139i.f66880y);
        }
        if (view.getId() == ry.d.Q4) {
            o.d.l(z11, this.f64150g, this.f64152i.f62139i.f66879x);
        }
        if (view.getId() == ry.d.L4) {
            o.d.l(z11, this.f64149f, this.f64152i.f62139i.f66878w);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i11, KeyEvent keyEvent) {
        int id2 = view.getId();
        int i12 = ry.d.M4;
        if (id2 == i12 && o.d.a(i11, keyEvent) == 21) {
            ((i) this.f64146c).m(14);
        }
        if (view.getId() == i12 && o.d.a(i11, keyEvent) == 25) {
            a();
            return true;
        }
        int id3 = view.getId();
        int i13 = ry.d.L4;
        if (id3 == i13 && o.d.a(i11, keyEvent) == 25) {
            a();
            return true;
        }
        int id4 = view.getId();
        int i14 = ry.d.Q4;
        if (id4 == i14 && o.d.a(i11, keyEvent) == 25) {
            a();
            return true;
        }
        if (view.getId() == i13 && o.d.a(i11, keyEvent) == 21) {
            ((i) this.f64146c).m(21);
        }
        if (view.getId() == i14 && o.d.a(i11, keyEvent) == 21) {
            ((i) this.f64146c).m(22);
        }
        if (i11 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        ((i) this.f64146c).m(23);
        return false;
    }

    public final JSONArray u(JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray2 = new JSONArray();
        if (jSONArray != null) {
            try {
                String str = this.f64152i.f62139i.f66866k.f66732e;
                if (str == null) {
                    str = "";
                }
                jSONObject.put("GroupName", str);
                String str2 = this.f64152i.f62139i.f66867l.f66732e;
                if (str2 == null) {
                    str2 = "";
                }
                jSONObject.put("GroupDescription", str2);
                jSONObject.put("isAlertNotice", true);
                jSONArray2.put(jSONObject);
                if (this.f64152i.f62135e) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("GroupName", q.d.d().g());
                    jSONObject2.put("GroupDescription", "");
                    jSONObject2.put("IS_PARTNERS_LINK", true);
                    jSONArray2.put(jSONObject2);
                }
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    jSONArray2.put(jSONArray.getJSONObject(i11));
                }
            } catch (JSONException e11) {
                OTLogger.a(6, "OneTrust", "Exception while setting alert notice text, err : " + e11.toString());
                return jSONArray;
            }
        }
        return jSONArray2;
    }

    public void w(List<String> list) {
        i iVar = (i) this.f64146c;
        iVar.f64117j = 6;
        iVar.I(1);
        iVar.f64116i.s(new e.b(25), iVar.f64114g);
        e.a aVar = iVar.f64114g;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = iVar.f64113f;
        OTConfiguration oTConfiguration = iVar.f64119l;
        r rVar = new r();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        rVar.setArguments(bundle);
        rVar.f64194b = iVar;
        rVar.f64203k = list;
        rVar.F = oTPublishersHeadlessSDK;
        rVar.H = aVar;
        rVar.M = oTConfiguration;
        iVar.getChildFragmentManager().q().o(ry.d.f66629w5, rVar).g(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG).h();
    }

    public final void x() {
        if (this.f64152i.f62139i.A.b()) {
            if (new i.d(this.f64144a, "OTT_DEFAULT_USER").a().getBoolean("OTT_LOAD_OFFLINE_DATA", false)) {
                OTConfiguration oTConfiguration = this.f64161r;
                if (oTConfiguration == null || oTConfiguration.getPcLogo() == null) {
                    return;
                }
            } else {
                if (!new i.d(this.f64144a, "OTT_DEFAULT_USER").a().getBoolean("OTT_OFFLINE_DATA_SET_FLAG", false) || new h.j().a(this.f64144a)) {
                    com.bumptech.glide.b.v(this).s(this.f64152i.f62139i.A.a()).l().m0(10000).k(ry.c.f66444b).I0(this.f64155l);
                    return;
                }
                OTConfiguration oTConfiguration2 = this.f64161r;
                if (oTConfiguration2 == null || oTConfiguration2.getPcLogo() == null) {
                    return;
                }
            }
            this.f64155l.setImageDrawable(this.f64161r.getPcLogo());
        }
    }

    public final void y(JSONObject jSONObject, boolean z11) {
        if (jSONObject != null) {
            e.a aVar = this.f64147d;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f64145b;
            e eVar = new e();
            Bundle bundle = new Bundle();
            bundle.putString("GroupDetails", "GroupDetails");
            eVar.setArguments(bundle);
            boolean z12 = eVar.A != null;
            eVar.A = jSONObject;
            if (z12) {
                eVar.C();
            }
            eVar.C = aVar;
            eVar.D = this;
            eVar.E = z11;
            eVar.f64091k = oTPublishersHeadlessSDK;
            this.f64156m = eVar;
            getChildFragmentManager().q().o(ry.d.G2, this.f64156m).g(null).h();
        }
    }
}
