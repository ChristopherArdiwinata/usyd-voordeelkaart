package p;

import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c0 extends RecyclerView.h<c> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f59106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OTPublishersHeadlessSDK f59107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public OTVendorUtils f59108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q.c f59109g = q.c.o();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f59110h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<String, String> f59111i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f59112j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public JSONObject f59113k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List<JSONObject> f59114l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList<String> f59115m;

    public class a implements Comparator<JSONObject> {
        public a(c0 c0Var) {
        }

        @Override // java.util.Comparator
        public int compare(JSONObject jSONObject, JSONObject jSONObject2) {
            String lowerCase;
            JSONObject jSONObject3 = jSONObject2;
            String lowerCase2 = "";
            try {
                String string = jSONObject.getString("name");
                Locale locale = Locale.ENGLISH;
                lowerCase = string.toLowerCase(locale);
                try {
                    lowerCase2 = jSONObject3.getString("name").toLowerCase(locale);
                } catch (JSONException e11) {
                    e = e11;
                    OTLogger.a(6, "TVVendorlist", "error while sorting VL json object lists,err : " + e.toString());
                }
            } catch (JSONException e12) {
                e = e12;
                lowerCase = "";
            }
            return lowerCase.compareTo(lowerCase2);
        }
    }

    public interface b {
    }

    public static class c extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final TextView f59116u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final LinearLayout f59117v;

        public c(View view) {
            super(view);
            this.f59116u = (TextView) view.findViewById(ry.d.f66597s5);
            this.f59117v = (LinearLayout) view.findViewById(ry.d.f66581q5);
        }
    }

    public c0(@NonNull OTVendorUtils oTVendorUtils, @NonNull b bVar, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, boolean z11, Map<String, String> map) {
        this.f59111i = new HashMap();
        this.f59108f = oTVendorUtils;
        this.f59106d = bVar;
        this.f59107e = oTPublishersHeadlessSDK;
        this.f59110h = z11;
        this.f59111i = map;
        oTVendorUtils.refreshList(OTVendorListMode.IAB);
        oTVendorUtils.setVendorsListObject(OTVendorListMode.IAB, D(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(String str, c cVar, View view, boolean z11) {
        if (!z11) {
            cVar.f59116u.setTextColor(Color.parseColor(this.f59109g.f62139i.B.f66802b));
            cVar.f59117v.setBackgroundColor(Color.parseColor(this.f59109g.f62139i.B.f66801a));
            return;
        }
        r.c0 c0Var = (r.c0) this.f59106d;
        c0Var.f64052d1 = false;
        c0Var.z(str);
        cVar.f59116u.setTextColor(Color.parseColor(this.f59109g.f62139i.B.f66804d));
        cVar.f59117v.setBackgroundColor(Color.parseColor(this.f59109g.f62139i.B.f66803c));
        if (cVar.k() == -1 || cVar.k() == this.f59112j) {
            return;
        }
        this.f59112j = cVar.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean H(c cVar, View view, int i11, KeyEvent keyEvent) {
        if (o.d.a(i11, keyEvent) == 22) {
            this.f59112j = cVar.k();
            ((r.c0) this.f59106d).K();
            cVar.f59116u.setTextColor(Color.parseColor(this.f59109g.f62139i.B.f66806f));
            cVar.f59117v.setBackgroundColor(Color.parseColor(this.f59109g.f62139i.B.f66805e));
            return true;
        }
        if (cVar.k() != 0 || o.d.a(i11, keyEvent) != 25) {
            return false;
        }
        ((r.c0) this.f59106d).H();
        return true;
    }

    @NonNull
    public final JSONObject D() {
        JSONObject jSONObject = new JSONObject();
        if (this.f59110h) {
            JSONObject vendorsByPurpose = this.f59108f.getVendorsByPurpose(this.f59111i, this.f59107e.getVendorListUI(OTVendorListMode.IAB));
            OTLogger.a(3, "TVVendorlist", "Total vendors count with filtered purpose : " + vendorsByPurpose.length());
            return vendorsByPurpose;
        }
        JSONObject vendorListUI = this.f59107e.getVendorListUI(OTVendorListMode.IAB);
        if (vendorListUI != null) {
            jSONObject = vendorListUI;
        }
        OTLogger.a(3, "TVVendorlist", "Total IAB vendors count without filter : " + jSONObject.length());
        return jSONObject;
    }

    public final void F(@NonNull List<JSONObject> list, @NonNull JSONObject jSONObject) {
        String lowerCase = jSONObject.getString("name").toLowerCase(Locale.ENGLISH);
        if (this.f59115m.contains("A_F") && lowerCase.matches("(a|b|c|d|e|f).*")) {
            list.add(jSONObject);
        }
        if (this.f59115m.contains("G_L") && lowerCase.matches("(g|h|i|j|k|l).*")) {
            list.add(jSONObject);
        }
        if (this.f59115m.contains("M_R") && lowerCase.matches("(m|n|o|p|q|r).*")) {
            list.add(jSONObject);
        }
        if (this.f59115m.contains("S_Z") && lowerCase.matches("(s|t|u|v|w|x|y|z).*")) {
            list.add(jSONObject);
        }
    }

    public void G(@NonNull final c cVar) {
        int iK = cVar.k();
        OTLogger.a(2, "TVVendorlist", "filtered vendors count " + this.f59114l.size());
        final String string = "";
        if (this.f59113k.names() != null) {
            try {
                cVar.I(false);
                JSONObject jSONObject = this.f59114l.get(iK);
                string = jSONObject.getString("id");
                cVar.f59116u.setText(jSONObject.getString("name"));
            } catch (JSONException e11) {
                OTLogger.a(6, "OneTrust", "exception thrown when rendering vendors, err : " + e11.getMessage());
            }
        }
        cVar.f59116u.setTextColor(Color.parseColor(this.f59109g.f62139i.B.f66802b));
        cVar.f59117v.setBackgroundColor(Color.parseColor(this.f59109g.f62139i.B.f66801a));
        cVar.f8100a.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: p.a0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                this.f59089a.E(string, cVar, view, z11);
            }
        });
        cVar.f8100a.setOnKeyListener(new View.OnKeyListener() { // from class: p.b0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i11, KeyEvent keyEvent) {
                return this.f59094a.H(cVar, view, i11, keyEvent);
            }
        });
    }

    public void I() {
        this.f59108f.setVendorsListObject(OTVendorListMode.IAB, D(), false);
        this.f59113k = new JSONObject();
        this.f59113k = this.f59108f.getVendorsListObject(OTVendorListMode.IAB);
        this.f59114l = new ArrayList();
        if (this.f59115m == null) {
            this.f59115m = new ArrayList<>();
        }
        if (c.a.d(this.f59113k)) {
            OTLogger.a(6, "TVVendorlist", "setVendorListObject: Empty data found for Vendors");
            return;
        }
        JSONArray jSONArrayNames = this.f59113k.names();
        if (jSONArrayNames == null) {
            OTLogger.a(6, "TVVendorlist", "setVendorListObject: Vendor data is empty");
            return;
        }
        for (int i11 = 0; i11 < this.f59113k.length(); i11++) {
            try {
                JSONObject jSONObject = this.f59113k.getJSONObject(jSONArrayNames.get(i11).toString());
                if (this.f59115m.isEmpty()) {
                    this.f59114l.add(jSONObject);
                } else {
                    F(this.f59114l, jSONObject);
                }
            } catch (JSONException e11) {
                OTLogger.a(6, "TVVendorlist", "error while constructing VL json object lists,err : " + e11.toString());
            }
        }
        Collections.sort(this.f59114l, new a(this));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.f59114l.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public /* bridge */ /* synthetic */ void q(@NonNull RecyclerView.g0 g0Var, int i11) {
        G((c) g0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @NonNull
    public RecyclerView.g0 s(ViewGroup viewGroup, int i11) {
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(ry.e.f66669o, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void v(@NonNull RecyclerView.g0 g0Var) {
        c cVar = (c) g0Var;
        super.v(cVar);
        if (cVar.k() == this.f59112j) {
            cVar.f8100a.requestFocus();
        }
    }
}
