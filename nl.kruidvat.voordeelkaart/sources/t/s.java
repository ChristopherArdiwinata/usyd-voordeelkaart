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
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import v.c1;

/* JADX INFO: loaded from: classes.dex */
public class s extends RecyclerView.h<b> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OTConfiguration f70230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public JSONArray f70231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<String> f70232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public s.z f70233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f70234h;

    public interface a {
    }

    public static class b extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public TextView f70235u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public CheckBox f70236v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public View f70237w;

        public b(View view) {
            super(view);
            this.f70235u = (TextView) view.findViewById(ry.d.f66648z0);
            this.f70236v = (CheckBox) view.findViewById(ry.d.A0);
            this.f70237w = view.findViewById(ry.d.f66532k4);
        }
    }

    public s(@NonNull JSONArray jSONArray, @NonNull List<String> list, OTConfiguration oTConfiguration, w.e eVar, a aVar) {
        this.f70231e = jSONArray;
        this.f70233g = eVar.b();
        this.f70230d = oTConfiguration;
        this.f70234h = aVar;
        D(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(b bVar, String str, String str2, String str3, View view) {
        String str4;
        boolean zIsChecked = bVar.f70236v.isChecked();
        w.b.d(bVar.f70236v, Color.parseColor(str), Color.parseColor(str2));
        if (!zIsChecked) {
            boolean zRemove = this.f70232f.remove(str3);
            a aVar = this.f70234h;
            List<String> list = this.f70232f;
            c1 c1Var = (c1) aVar;
            c1Var.getClass();
            c1Var.f76651m = Collections.unmodifiableList(list);
            str4 = "onClick remove:" + str3 + ", status : " + zRemove;
        } else {
            if (this.f70232f.contains(str3)) {
                return;
            }
            this.f70232f.add(str3);
            a aVar2 = this.f70234h;
            List<String> list2 = this.f70232f;
            c1 c1Var2 = (c1) aVar2;
            c1Var2.getClass();
            c1Var2.f76651m = Collections.unmodifiableList(list2);
            str4 = "onClick add:" + str3;
        }
        OTLogger.a(4, "OTPurposeListAdapter", str4);
    }

    public final void C(@NonNull TextView textView, @NonNull s.c cVar) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        s.m mVar = cVar.f66728a;
        OTConfiguration oTConfiguration = this.f70230d;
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

    public final void D(@NonNull List<String> list) {
        this.f70232f = new ArrayList(list);
    }

    public void E(final b bVar) {
        boolean z11 = false;
        bVar.I(false);
        try {
            JSONObject jSONObject = this.f70231e.getJSONObject(bVar.k());
            String string = jSONObject.getString("GroupName");
            bVar.f70235u.setText(string);
            if (this.f70233g == null) {
                return;
            }
            bVar.f70235u.setLabelFor(ry.d.A0);
            s.z zVar = this.f70233g;
            final String str = zVar.f66892j;
            final String str2 = zVar.f66894l.f66730c;
            final String string2 = jSONObject.getString("CustomGroupId");
            int i11 = 0;
            while (true) {
                if (i11 >= this.f70232f.size()) {
                    break;
                }
                if (this.f70232f.get(i11).trim().equals(string2)) {
                    z11 = true;
                    break;
                }
                i11++;
            }
            OTLogger.a(3, "OTPurposeListAdapter", "CategoryName : " + string + ", purpose status : " + z11);
            bVar.f70236v.setChecked(z11);
            C(bVar.f70235u, this.f70233g.f66894l);
            w.b.d(bVar.f70236v, Color.parseColor(str), Color.parseColor(str2));
            String str3 = this.f70233g.f66884b;
            w.b.c(bVar.f70237w, str3);
            if (bVar.k() == 0) {
                OTLogger.a(3, "OT_Automation", "setLineBreakColor SDK Filter List: " + str3);
            }
            bVar.f70236v.setContentDescription("Filter");
            bVar.f70236v.setOnClickListener(new View.OnClickListener() { // from class: t.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f70225a.F(bVar, str, str2, string2, view);
                }
            });
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "error while parsing " + e11.getMessage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.f70231e.length();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public /* bridge */ /* synthetic */ void q(RecyclerView.g0 g0Var, int i11) {
        E((b) g0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @NonNull
    public RecyclerView.g0 s(ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(ry.e.f66678x, viewGroup, false));
    }
}
