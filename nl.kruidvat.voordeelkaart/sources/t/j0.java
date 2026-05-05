package t;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class j0 extends RecyclerView.h<a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSONArray f70147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public s.c0 f70148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public JSONObject f70149f;

    public static class a extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public TextView f70150u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public TextView f70151v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public TextView f70152w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public TextView f70153x;

        public a(View view) {
            super(view);
            this.f70150u = (TextView) view.findViewById(ry.d.f66569p1);
            this.f70151v = (TextView) view.findViewById(ry.d.f66577q1);
            this.f70152w = (TextView) view.findViewById(ry.d.f66470c6);
            this.f70153x = (TextView) view.findViewById(ry.d.f66478d6);
        }
    }

    public j0(@NonNull JSONArray jSONArray, @NonNull JSONObject jSONObject, @NonNull s.c0 c0Var) {
        this.f70147d = jSONArray;
        this.f70149f = jSONObject;
        this.f70148e = c0Var;
    }

    public final void B(@NonNull TextView textView, String str) {
        Typeface typeface;
        s.c0 c0Var = this.f70148e;
        if (c0Var == null) {
            return;
        }
        s.c cVar = c0Var.f66740g;
        if (!c.b.n(str)) {
            textView.setText(str);
        }
        textView.setTextColor(Color.parseColor(!c.b.n(cVar.f66730c) ? cVar.f66730c : this.f70149f.optString("PcTextColor")));
        if (!c.b.n(cVar.f66729b)) {
            textView.setTextAlignment(Integer.parseInt(cVar.f66729b));
        }
        if (!c.b.n(cVar.f66728a.f66789b)) {
            textView.setTextSize(Float.parseFloat(cVar.f66728a.f66789b));
        }
        s.m mVar = cVar.f66728a;
        c.b.n(mVar.f66791d);
        int style = mVar.f66790c;
        if (style == -1 && (typeface = textView.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        textView.setTypeface(!c.b.n(mVar.f66788a) ? Typeface.create(mVar.f66788a, style) : Typeface.create(textView.getTypeface(), style));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        try {
            return this.f70147d.length();
        } catch (Exception unused) {
            OTLogger.a(6, "OneTrust", "Error on populating domains used");
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void q(@NonNull RecyclerView.g0 g0Var, int i11) {
        a aVar = (a) g0Var;
        try {
            JSONObject jSONObject = this.f70147d.getJSONObject(aVar.k());
            if (this.f70149f == null || c.a.d(jSONObject)) {
                return;
            }
            if (!jSONObject.has("domain") || c.b.n(jSONObject.optString("domain"))) {
                aVar.f70150u.setVisibility(8);
                aVar.f70151v.setVisibility(8);
            } else {
                B(aVar.f70150u, this.f70149f.optString("PCenterVendorListStorageDomain"));
                B(aVar.f70151v, jSONObject.optString("domain"));
            }
            if (!jSONObject.has("use") || c.b.n(jSONObject.optString("use"))) {
                aVar.f70152w.setVisibility(8);
                aVar.f70153x.setVisibility(8);
            } else {
                B(aVar.f70152w, this.f70149f.optString("PCVLSUse"));
                B(aVar.f70153x, jSONObject.optString("use"));
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "Error on populating disclosures, err : " + e11.getMessage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @NonNull
    public RecyclerView.g0 s(@NonNull ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(ry.e.P, viewGroup, false));
    }
}
