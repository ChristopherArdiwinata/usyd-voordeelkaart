package t;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class m extends RecyclerView.h<b> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OTConfiguration f70179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f70180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public JSONArray f70181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<String, String> f70182g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public s.d0 f70183h;

    public interface a {
    }

    public static class b extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public TextView f70184u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public CheckBox f70185v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public View f70186w;

        public b(View view) {
            super(view);
            this.f70184u = (TextView) view.findViewById(ry.d.M3);
            this.f70185v = (CheckBox) view.findViewById(ry.d.O3);
            this.f70186w = view.findViewById(ry.d.N3);
        }
    }

    public m(@NonNull JSONArray jSONArray, @NonNull Map<String, String> map, @NonNull s.d0 d0Var, OTConfiguration oTConfiguration, @NonNull a aVar) {
        this.f70181f = jSONArray;
        this.f70183h = d0Var;
        this.f70179d = oTConfiguration;
        this.f70180e = aVar;
        E(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(b bVar, String str, String str2, View view) {
        String str3;
        boolean zIsChecked = bVar.f70185v.isChecked();
        s.d0 d0Var = this.f70183h;
        if (d0Var != null && !c.b.n(d0Var.f66753h) && !c.b.n(this.f70183h.f66758m.f66730c)) {
            w.b.d(bVar.f70185v, Color.parseColor(this.f70183h.f66753h), Color.parseColor(this.f70183h.f66758m.f66730c));
        }
        if (!zIsChecked) {
            this.f70182g.remove(str);
            ((v.j0) this.f70180e).f76812m = this.f70182g;
            str3 = "Purposes Removed : " + str;
        } else {
            if (this.f70182g.containsKey(str)) {
                return;
            }
            this.f70182g.put(str, str2);
            ((v.j0) this.f70180e).f76812m = this.f70182g;
            str3 = "Purposes Added : " + str;
        }
        OTLogger.a(4, "OneTrust", str3);
    }

    @NonNull
    public Map<String, String> C() {
        OTLogger.a(4, "OneTrust", "Purposes to pass on apply filters : " + this.f70182g);
        return this.f70182g;
    }

    public final void D(@NonNull TextView textView, @NonNull s.c cVar) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        s.m mVar = cVar.f66728a;
        OTConfiguration oTConfiguration = this.f70179d;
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
        if (!c.b.n(cVar.f66730c)) {
            textView.setTextColor(Color.parseColor(cVar.f66730c));
        }
        if (c.b.n(cVar.f66729b)) {
            return;
        }
        o.j.q(textView, Integer.parseInt(cVar.f66729b));
    }

    public final void E(@NonNull Map<String, String> map) {
        this.f70182g = new HashMap(map);
    }

    public void F(final b bVar) {
        bVar.I(false);
        try {
            JSONObject jSONObject = this.f70181f.getJSONObject(bVar.k());
            final String string = jSONObject.getString("Type");
            bVar.f70184u.setText(jSONObject.getString("GroupName"));
            final String string2 = jSONObject.getString("CustomGroupId");
            boolean zContainsKey = C().containsKey(string2);
            OTLogger.a(3, "OTPurposeListAdapter", "purpose status : " + zContainsKey);
            bVar.f70185v.setChecked(zContainsKey);
            bVar.f70185v.setContentDescription("Filter");
            bVar.f70184u.setLabelFor(ry.d.O3);
            s.d0 d0Var = this.f70183h;
            if (d0Var != null) {
                D(bVar.f70184u, d0Var.f66758m);
                if (!c.b.n(this.f70183h.f66753h) && !c.b.n(this.f70183h.f66758m.f66730c)) {
                    w.b.d(bVar.f70185v, Color.parseColor(this.f70183h.f66753h), Color.parseColor(this.f70183h.f66758m.f66730c));
                }
                String str = this.f70183h.f66747b;
                w.b.c(bVar.f70186w, str);
                if (bVar.k() == 0) {
                    OTLogger.a(3, "OT_Automation", "setLineBreakColor Vendor Filter List: " + str);
                }
            }
            bVar.f70185v.setOnClickListener(new View.OnClickListener() { // from class: t.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f70173a.G(bVar, string2, string, view);
                }
            });
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "error while parsing " + e11.getMessage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.f70181f.length();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public /* bridge */ /* synthetic */ void q(RecyclerView.g0 g0Var, int i11) {
        F((b) g0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @NonNull
    public RecyclerView.g0 s(ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(ry.e.f66676v, viewGroup, false));
    }
}
