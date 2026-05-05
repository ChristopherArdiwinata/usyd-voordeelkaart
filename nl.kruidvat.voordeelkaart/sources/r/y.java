package r;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p.t;

/* JADX INFO: loaded from: classes.dex */
public class y extends Fragment implements t.a, View.OnKeyListener, View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f64239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f64240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f64241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RecyclerView f64242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q.c f64243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q.d f64244f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<String, String> f64245g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Button f64246h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Button f64247i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p.t f64248j;

    public interface a {
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f64240b = getActivity();
        this.f64243e = q.c.o();
        this.f64244f = q.d.d();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.f64240b;
        int i11 = ry.e.B;
        if (new c.b().w(context)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.c(context, ry.g.f66702b));
        }
        View viewInflate = layoutInflater.inflate(i11, viewGroup, false);
        this.f64239a = (TextView) viewInflate.findViewById(ry.d.f66539l3);
        this.f64242d = (RecyclerView) viewInflate.findViewById(ry.d.f66523j3);
        this.f64247i = (Button) viewInflate.findViewById(ry.d.f66491f3);
        this.f64246h = (Button) viewInflate.findViewById(ry.d.f66483e3);
        this.f64239a.requestFocus();
        this.f64246h.setOnKeyListener(this);
        this.f64247i.setOnKeyListener(this);
        this.f64246h.setOnFocusChangeListener(this);
        this.f64247i.setOnFocusChangeListener(this);
        String strR = this.f64243e.r();
        o.d.l(false, this.f64246h, this.f64243e.f62139i.f66880y);
        o.d.l(false, this.f64247i, this.f64243e.f62139i.f66880y);
        this.f64239a.setTextColor(Color.parseColor(strR));
        try {
            this.f64247i.setText(this.f64244f.f62148d);
            this.f64246h.setText(this.f64244f.f62147c);
            JSONObject jSONObjectM = this.f64243e.m(this.f64240b);
            if (this.f64245g == null) {
                this.f64245g = new HashMap();
            }
            if (jSONObjectM != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectM.optJSONArray("Groups");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                JSONArray jSONArray = new JSONArray();
                for (int i12 = 0; i12 < jSONArrayOptJSONArray.length(); i12++) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i12);
                        OTLogger.a(3, "UIUtils", "Individual Purpose List: " + jSONObject2.getString("Type") + "  " + jSONObject2.getString("GroupName"));
                        o.j.u(jSONArray, jSONObject, jSONObject2, jSONObject2.getString("Type").contains("IAB2_STACK"));
                        o.j.t(jSONArray, jSONObject2);
                    } catch (JSONException e11) {
                        OTLogger.a(6, "UIUtils", "getPurposeList: " + e11.getMessage());
                    }
                }
                this.f64248j = new p.t(jSONArray, this.f64243e.r(), this.f64245g, this);
                this.f64242d.setLayoutManager(new LinearLayoutManager(this.f64240b));
                this.f64242d.setAdapter(this.f64248j);
            }
        } catch (Exception e12) {
            OTLogger.a(6, "TVVendorListFilter", "error while populating VL fields" + e12.getMessage());
        }
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z11) {
        if (view.getId() == ry.d.f66491f3) {
            o.d.l(z11, this.f64247i, this.f64243e.f62139i.f66880y);
        }
        if (view.getId() == ry.d.f66483e3) {
            o.d.l(z11, this.f64246h, this.f64243e.f62139i.f66880y);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i11, KeyEvent keyEvent) {
        if (view.getId() == ry.d.f66491f3 && o.d.a(i11, keyEvent) == 21) {
            p.t tVar = this.f64248j;
            HashMap map = new HashMap();
            tVar.getClass();
            tVar.f59195g = new HashMap(map);
            this.f64248j.j();
            this.f64245g = new HashMap();
        }
        if (view.getId() == ry.d.f66483e3 && o.d.a(i11, keyEvent) == 21) {
            a aVar = this.f64241c;
            Map<String, String> map2 = this.f64245g;
            c0 c0Var = (c0) aVar;
            c0Var.getClass();
            c0Var.f64062n = !map2.isEmpty();
            c0Var.f64061m = map2;
            s.f fVar = c0Var.f64055g.f62151g;
            if (map2.isEmpty()) {
                c0Var.Q.getDrawable().setTint(Color.parseColor(fVar.f66767b));
            } else {
                c0Var.Q.getDrawable().setTint(Color.parseColor(fVar.c()));
            }
            c0Var.f64064p.f59110h = !map2.isEmpty();
            p.c0 c0Var2 = c0Var.f64064p;
            c0Var2.f59111i = map2;
            c0Var2.I();
            p.c0 c0Var3 = c0Var.f64064p;
            c0Var3.f59112j = 0;
            c0Var3.j();
            try {
                c0Var.M();
            } catch (JSONException e11) {
                OTLogger.a(6, "TVVendorList", "error while setting first vendor detail,err " + e11.toString());
            }
        }
        if (i11 == 4 && keyEvent.getAction() == 1) {
            ((c0) this.f64241c).m(23);
        }
        return false;
    }
}
