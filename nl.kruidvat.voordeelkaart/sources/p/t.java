package p;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class t extends RecyclerView.h<b> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f59192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public JSONArray f59193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f59194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<String, String> f59195g;

    public interface a {
    }

    public static class b extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final TextView f59196u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final CheckBox f59197v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final LinearLayout f59198w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public CardView f59199x;

        public b(View view) {
            super(view);
            this.f59196u = (TextView) view.findViewById(ry.d.f66531k3);
            this.f59197v = (CheckBox) view.findViewById(ry.d.f66507h3);
            this.f59198w = (LinearLayout) view.findViewById(ry.d.f66515i3);
            this.f59199x = (CardView) view.findViewById(ry.d.f66499g3);
        }
    }

    public t(@NonNull JSONArray jSONArray, @NonNull String str, @NonNull Map<String, String> map, @NonNull a aVar) {
        this.f59195g = new HashMap();
        this.f59193e = jSONArray;
        this.f59194f = str;
        this.f59192d = aVar;
        this.f59195g = new HashMap(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(b bVar, String str, String str2, CompoundButton compoundButton, boolean z11) {
        String str3;
        if (!bVar.f59197v.isChecked()) {
            this.f59195g.remove(str);
            ((r.y) this.f59192d).f64245g = this.f59195g;
            str3 = "Purposes Removed : " + str;
        } else {
            if (this.f59195g.containsKey(str)) {
                return;
            }
            this.f59195g.put(str, str2);
            ((r.y) this.f59192d).f64245g = this.f59195g;
            str3 = "Purposes Added : " + str;
        }
        OTLogger.a(4, "OneTrust", str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(b bVar, q.c cVar, String str, View view, boolean z11) {
        if (z11) {
            bVar.f59198w.setBackgroundColor(Color.parseColor(cVar.f62139i.f66880y.f66774i));
            bVar.f59196u.setTextColor(Color.parseColor(cVar.f62139i.f66880y.f66775j));
            E(bVar.f59197v, Color.parseColor(cVar.f62139i.f66880y.f66775j));
            bVar.f59199x.setCardElevation(6.0f);
            return;
        }
        bVar.f59198w.setBackgroundColor(Color.parseColor(str));
        bVar.f59196u.setTextColor(Color.parseColor(this.f59194f));
        E(bVar.f59197v, Color.parseColor(this.f59194f));
        bVar.f59199x.setCardElevation(1.0f);
    }

    public static /* synthetic */ boolean I(b bVar, View view, int i11, KeyEvent keyEvent) {
        if (o.d.a(i11, keyEvent) != 21) {
            return false;
        }
        bVar.f59197v.setChecked(!r0.isChecked());
        return false;
    }

    public Map<String, String> D() {
        OTLogger.a(4, "OneTrust", "Purposes to pass on apply filters : " + this.f59195g);
        return this.f59195g;
    }

    public void E(@NonNull CheckBox checkBox, int i11) {
        checkBox.setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{i11, i11}));
    }

    public void F(final b bVar) {
        bVar.I(false);
        try {
            final q.c cVarO = q.c.o();
            JSONObject jSONObject = this.f59193e.getJSONObject(bVar.k());
            bVar.f59196u.setText(jSONObject.getString("GroupName"));
            final String strOptString = jSONObject.optString("CustomGroupId", "");
            bVar.f59197v.setChecked(D() != null ? D().containsKey(strOptString) : false);
            final String strC = new o.d().c(cVarO.k());
            bVar.f59198w.setBackgroundColor(Color.parseColor(strC));
            bVar.f59196u.setTextColor(Color.parseColor(this.f59194f));
            E(bVar.f59197v, Color.parseColor(this.f59194f));
            bVar.f59199x.setCardElevation(1.0f);
            bVar.f8100a.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: p.q
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z11) {
                    this.f59183a.H(bVar, cVarO, strC, view, z11);
                }
            });
            bVar.f59199x.setOnKeyListener(new View.OnKeyListener() { // from class: p.r
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i11, KeyEvent keyEvent) {
                    return t.I(bVar, view, i11, keyEvent);
                }
            });
            final String string = jSONObject.getString("Type");
            bVar.f59197v.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: p.s
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    this.f59188a.G(bVar, strOptString, string, compoundButton, z11);
                }
            });
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "error while parsing " + e11.getMessage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.f59193e.length();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public /* bridge */ /* synthetic */ void q(RecyclerView.g0 g0Var, int i11) {
        F((b) g0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @NonNull
    public RecyclerView.g0 s(ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(ry.e.C, viewGroup, false));
    }
}
