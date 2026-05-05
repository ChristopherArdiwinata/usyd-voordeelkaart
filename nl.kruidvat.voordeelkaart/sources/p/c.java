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
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c extends RecyclerView.h<C0915c> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f59096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OTPublishersHeadlessSDK f59097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public OTVendorUtils f59098f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q.c f59099g = q.c.o();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f59100h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public JSONObject f59101i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public List<JSONObject> f59102j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList<String> f59103k;

    public class a implements Comparator<JSONObject> {
        public a(c cVar) {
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
                    OTLogger.a(6, "TVGoogleVendors", "error while sorting VL json object lists,err : " + e.toString());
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

    /* JADX INFO: renamed from: p.c$c, reason: collision with other inner class name */
    public static class C0915c extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final TextView f59104u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final LinearLayout f59105v;

        public C0915c(View view) {
            super(view);
            this.f59104u = (TextView) view.findViewById(ry.d.f66597s5);
            this.f59105v = (LinearLayout) view.findViewById(ry.d.f66581q5);
        }
    }

    public c(@NonNull OTVendorUtils oTVendorUtils, @NonNull b bVar, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        this.f59098f = oTVendorUtils;
        this.f59096d = bVar;
        this.f59097e = oTPublishersHeadlessSDK;
        oTVendorUtils.refreshList("google");
        oTVendorUtils.setVendorsListObject("google", D(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(String str, C0915c c0915c, View view, boolean z11) {
        if (!z11) {
            c0915c.f59104u.setTextColor(Color.parseColor(this.f59099g.f62139i.B.f66802b));
            c0915c.f59105v.setBackgroundColor(Color.parseColor(this.f59099g.f62139i.B.f66801a));
            return;
        }
        r.c0 c0Var = (r.c0) this.f59096d;
        c0Var.f64052d1 = false;
        c0Var.z(str);
        c0915c.f59104u.setTextColor(Color.parseColor(this.f59099g.f62139i.B.f66804d));
        c0915c.f59105v.setBackgroundColor(Color.parseColor(this.f59099g.f62139i.B.f66803c));
        if (c0915c.k() == -1 || c0915c.k() == this.f59100h) {
            return;
        }
        this.f59100h = c0915c.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean H(C0915c c0915c, View view, int i11, KeyEvent keyEvent) {
        if (o.d.a(i11, keyEvent) == 22) {
            this.f59100h = c0915c.k();
            ((r.c0) this.f59096d).K();
            c0915c.f59104u.setTextColor(Color.parseColor(this.f59099g.f62139i.B.f66806f));
            c0915c.f59105v.setBackgroundColor(Color.parseColor(this.f59099g.f62139i.B.f66805e));
            return true;
        }
        if (c0915c.k() != 0 || o.d.a(i11, keyEvent) != 25) {
            return false;
        }
        ((r.c0) this.f59096d).H();
        return true;
    }

    @NonNull
    public final JSONObject D() {
        JSONObject jSONObject = new JSONObject();
        JSONObject vendorListUI = this.f59097e.getVendorListUI("google");
        if (vendorListUI != null) {
            jSONObject = vendorListUI;
        }
        OTLogger.a(3, "TVGoogleVendors", "Total Google vendors count: " + jSONObject.length());
        return jSONObject;
    }

    public final void F(@NonNull List<JSONObject> list, @NonNull JSONObject jSONObject) {
        String lowerCase = jSONObject.getString("name").toLowerCase(Locale.ENGLISH);
        if (this.f59103k.contains("A_F") && lowerCase.matches("(a|b|c|d|e|f]).*")) {
            list.add(jSONObject);
        }
        if (this.f59103k.contains("G_L") && lowerCase.matches("(g|h|i|j|k|l]).*")) {
            list.add(jSONObject);
        }
        if (this.f59103k.contains("M_R") && lowerCase.matches("(m|n|o|p|q|r]).*")) {
            list.add(jSONObject);
        }
        if (this.f59103k.contains("S_Z") && lowerCase.matches("(s|t|u|v|w|x|y|z]).*")) {
            list.add(jSONObject);
        }
    }

    public void G(@NonNull final C0915c c0915c) {
        int iK = c0915c.k();
        final String string = "";
        if (this.f59101i.names() != null) {
            try {
                c0915c.I(false);
                JSONObject jSONObject = this.f59102j.get(iK);
                string = jSONObject.getString("id");
                c0915c.f59104u.setText(jSONObject.getString("name"));
            } catch (JSONException e11) {
                OTLogger.a(6, "OneTrust", "exception thrown when rendering vendors, err : " + e11.getMessage());
            }
        }
        c0915c.f59104u.setTextColor(Color.parseColor(this.f59099g.f62139i.B.f66802b));
        c0915c.f59105v.setBackgroundColor(Color.parseColor(this.f59099g.f62139i.B.f66801a));
        c0915c.f8100a.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: p.a
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                this.f59086a.E(string, c0915c, view, z11);
            }
        });
        c0915c.f8100a.setOnKeyListener(new View.OnKeyListener() { // from class: p.b
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i11, KeyEvent keyEvent) {
                return this.f59092a.H(c0915c, view, i11, keyEvent);
            }
        });
    }

    public void I() {
        this.f59098f.setVendorsListObject("google", D(), false);
        this.f59101i = new JSONObject();
        this.f59101i = this.f59098f.getVendorsListObject("google");
        this.f59102j = new ArrayList();
        if (this.f59103k == null) {
            this.f59103k = new ArrayList<>();
        }
        if (c.a.d(this.f59101i)) {
            OTLogger.a(6, "TVGoogleVendors", "setVendorListObject: Empty data found for Vendors");
            return;
        }
        JSONArray jSONArrayNames = this.f59101i.names();
        if (jSONArrayNames == null) {
            OTLogger.a(6, "TVGoogleVendors", "setVendorListObject: Vendor data is empty");
            return;
        }
        for (int i11 = 0; i11 < this.f59101i.length(); i11++) {
            try {
                JSONObject jSONObject = this.f59101i.getJSONObject(jSONArrayNames.get(i11).toString());
                if (this.f59103k.isEmpty()) {
                    this.f59102j.add(jSONObject);
                } else {
                    F(this.f59102j, jSONObject);
                }
            } catch (JSONException e11) {
                OTLogger.a(6, "TVGoogleVendors", "error while constructing VL json object lists,err : " + e11.toString());
            }
        }
        Collections.sort(this.f59102j, new a(this));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.f59102j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public /* bridge */ /* synthetic */ void q(@NonNull RecyclerView.g0 g0Var, int i11) {
        G((C0915c) g0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @NonNull
    public RecyclerView.g0 s(ViewGroup viewGroup, int i11) {
        return new C0915c(LayoutInflater.from(viewGroup.getContext()).inflate(ry.e.f66669o, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void v(@NonNull RecyclerView.g0 g0Var) {
        C0915c c0915c = (C0915c) g0Var;
        super.v(c0915c);
        if (c0915c.k() == this.f59100h) {
            c0915c.f8100a.requestFocus();
        }
    }
}
