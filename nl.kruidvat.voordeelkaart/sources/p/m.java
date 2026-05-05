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
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class m extends RecyclerView.h<b> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f59156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public JSONArray f59157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f59158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List<String> f59159g;

    public interface a {
    }

    public static class b extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final TextView f59160u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final CheckBox f59161v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final LinearLayout f59162w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public CardView f59163x;

        public b(View view) {
            super(view);
            this.f59160u = (TextView) view.findViewById(ry.d.f66531k3);
            this.f59161v = (CheckBox) view.findViewById(ry.d.f66507h3);
            this.f59162w = (LinearLayout) view.findViewById(ry.d.f66515i3);
            this.f59163x = (CardView) view.findViewById(ry.d.f66499g3);
        }
    }

    public m(@NonNull JSONArray jSONArray, @NonNull String str, @NonNull List<String> list, @NonNull a aVar) {
        new ArrayList();
        this.f59157e = jSONArray;
        this.f59158f = str;
        this.f59156d = aVar;
        this.f59159g = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(b bVar, String str, CompoundButton compoundButton, boolean z11) {
        String str2;
        if (!bVar.f59161v.isChecked()) {
            this.f59159g.remove(str);
            ((r.p) this.f59156d).f64188g = this.f59159g;
            str2 = "Purposes Removed : " + str;
        } else {
            if (this.f59159g.contains(str)) {
                return;
            }
            this.f59159g.add(str);
            ((r.p) this.f59156d).f64188g = this.f59159g;
            str2 = "Purposes Added : " + str;
        }
        OTLogger.a(4, "OneTrust", str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(b bVar, q.c cVar, String str, View view, boolean z11) {
        if (z11) {
            bVar.f59162w.setBackgroundColor(Color.parseColor(cVar.f62139i.f66880y.f66774i));
            bVar.f59160u.setTextColor(Color.parseColor(cVar.f62139i.f66880y.f66775j));
            D(bVar.f59161v, Color.parseColor(cVar.f62139i.f66880y.f66775j));
            bVar.f59163x.setCardElevation(6.0f);
            return;
        }
        bVar.f59162w.setBackgroundColor(Color.parseColor(str));
        bVar.f59160u.setTextColor(Color.parseColor(this.f59158f));
        D(bVar.f59161v, Color.parseColor(this.f59158f));
        bVar.f59163x.setCardElevation(1.0f);
    }

    public static /* synthetic */ boolean H(b bVar, View view, int i11, KeyEvent keyEvent) {
        if (o.d.a(i11, keyEvent) != 21) {
            return false;
        }
        bVar.f59161v.setChecked(!r0.isChecked());
        return false;
    }

    public void D(@NonNull CheckBox checkBox, int i11) {
        checkBox.setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{i11, i11}));
    }

    public void E(final b bVar) {
        boolean z11 = false;
        bVar.I(false);
        try {
            final q.c cVarO = q.c.o();
            JSONObject jSONObject = this.f59157e.getJSONObject(bVar.k());
            bVar.f59160u.setText(jSONObject.getString("GroupName"));
            final String strOptString = jSONObject.optString("CustomGroupId", "");
            int i11 = 0;
            while (true) {
                if (i11 >= this.f59159g.size()) {
                    break;
                }
                if (this.f59159g.get(i11).trim().equals(strOptString)) {
                    z11 = true;
                    break;
                }
                i11++;
            }
            bVar.f59161v.setChecked(z11);
            final String strC = new o.d().c(cVarO.k());
            bVar.f59162w.setBackgroundColor(Color.parseColor(strC));
            bVar.f59160u.setTextColor(Color.parseColor(this.f59158f));
            D(bVar.f59161v, Color.parseColor(this.f59158f));
            bVar.f59163x.setCardElevation(1.0f);
            bVar.f8100a.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: p.j
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z12) {
                    this.f59148a.G(bVar, cVarO, strC, view, z12);
                }
            });
            bVar.f59163x.setOnKeyListener(new View.OnKeyListener() { // from class: p.k
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i12, KeyEvent keyEvent) {
                    return m.H(bVar, view, i12, keyEvent);
                }
            });
            bVar.f59161v.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: p.l
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z12) {
                    this.f59153a.F(bVar, strOptString, compoundButton, z12);
                }
            });
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "error while parsing " + e11.getMessage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.f59157e.length();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public /* bridge */ /* synthetic */ void q(RecyclerView.g0 g0Var, int i11) {
        E((b) g0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @NonNull
    public RecyclerView.g0 s(ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(ry.e.C, viewGroup, false));
    }
}
