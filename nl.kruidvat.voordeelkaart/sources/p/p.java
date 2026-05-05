package p;

import android.content.Context;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class p extends RecyclerView.h<c> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f59169l = Pattern.compile("([a-f]).*");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f59170m = Pattern.compile("([g-l]).*");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Pattern f59171n = Pattern.compile("([m-r]).*");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Pattern f59172o = Pattern.compile("([s-z]).*");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f59173d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List<String> f59176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f59177h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List<JSONObject> f59178i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList<String> f59179j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Context f59180k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q.c f59175f = q.c.o();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public JSONArray f59174e = q.d.d().f();

    public class a implements Comparator<JSONObject> {
        public a(p pVar) {
        }

        @Override // java.util.Comparator
        public int compare(JSONObject jSONObject, JSONObject jSONObject2) {
            String lowerCase;
            JSONObject jSONObject3 = jSONObject2;
            String lowerCase2 = "";
            try {
                String string = jSONObject.getString("Name");
                Locale locale = Locale.ENGLISH;
                lowerCase = string.toLowerCase(locale);
                try {
                    lowerCase2 = jSONObject3.getString("Name").toLowerCase(locale);
                } catch (JSONException e11) {
                    e = e11;
                    OTLogger.a(6, "TVSdkList", "error while sorting VL json object lists,err : " + e.toString());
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
        public final TextView f59181u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final LinearLayout f59182v;

        public c(View view) {
            super(view);
            this.f59181u = (TextView) view.findViewById(ry.d.f66597s5);
            this.f59182v = (LinearLayout) view.findViewById(ry.d.f66581q5);
        }
    }

    public p(@NonNull Context context, @NonNull b bVar, List<String> list) {
        this.f59176g = new ArrayList();
        this.f59173d = bVar;
        this.f59176g = list;
        this.f59180k = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(JSONObject jSONObject, c cVar, View view, boolean z11) {
        if (!z11) {
            cVar.f59181u.setTextColor(Color.parseColor(this.f59175f.f62139i.B.f66802b));
            cVar.f59182v.setBackgroundColor(Color.parseColor(this.f59175f.f62139i.B.f66801a));
            return;
        }
        r.r rVar = (r.r) this.f59173d;
        rVar.L = false;
        rVar.A(jSONObject);
        cVar.f59181u.setTextColor(Color.parseColor(this.f59175f.f62139i.B.f66804d));
        cVar.f59182v.setBackgroundColor(Color.parseColor(this.f59175f.f62139i.B.f66803c));
        if (cVar.k() == -1 || cVar.k() == this.f59177h) {
            return;
        }
        this.f59177h = cVar.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean H(c cVar, View view, int i11, KeyEvent keyEvent) {
        Button button;
        if (o.d.a(i11, keyEvent) == 22) {
            this.f59177h = cVar.k();
            r.r rVar = (r.r) this.f59173d;
            rVar.L = true;
            rVar.f64207o.a();
            rVar.f64210r.clearFocus();
            rVar.f64209q.clearFocus();
            rVar.f64208p.clearFocus();
            cVar.f59181u.setTextColor(Color.parseColor(this.f59175f.f62139i.B.f66806f));
            cVar.f59182v.setBackgroundColor(Color.parseColor(this.f59175f.f62139i.B.f66805e));
            return true;
        }
        if (cVar.k() != 0 || o.d.a(i11, keyEvent) != 25) {
            return false;
        }
        r.r rVar2 = (r.r) this.f59173d;
        if (rVar2.E.equals("A_F")) {
            button = rVar2.f64211x;
        } else if (rVar2.E.equals("G_L")) {
            button = rVar2.f64212y;
        } else {
            if (!rVar2.E.equals("M_R")) {
                if (rVar2.E.equals("S_Z")) {
                    button = rVar2.B;
                }
                return true;
            }
            button = rVar2.A;
        }
        button.requestFocus();
        return true;
    }

    public List<JSONObject> D() {
        JSONArray jSONArrayB = new f.d(this.f59180k).b(this.f59176g, this.f59174e);
        this.f59178i = new ArrayList();
        if (this.f59179j == null) {
            this.f59179j = new ArrayList<>();
        }
        if (c.a.c(jSONArrayB)) {
            OTLogger.a(6, "TVSdkList", "setSDKListData: Empty data found for SDKs");
            return null;
        }
        for (int i11 = 0; i11 < jSONArrayB.length(); i11++) {
            try {
                JSONObject jSONObject = jSONArrayB.getJSONObject(i11);
                if (this.f59179j.isEmpty()) {
                    this.f59178i.add(jSONObject);
                } else {
                    E(this.f59178i, jSONObject);
                }
            } catch (JSONException e11) {
                OTLogger.a(6, "TVSdkList", "error while constructing SDK List json object lists,err : " + e11.toString());
            }
        }
        Collections.sort(this.f59178i, new a(this));
        return this.f59178i;
    }

    public final void E(@NonNull List<JSONObject> list, @NonNull JSONObject jSONObject) {
        String strTrim = jSONObject.getString("Name").toLowerCase(Locale.ENGLISH).trim();
        if (this.f59179j.contains("A_F") && f59169l.matcher(strTrim).matches()) {
            list.add(jSONObject);
        }
        if (this.f59179j.contains("G_L") && f59170m.matcher(strTrim).matches()) {
            list.add(jSONObject);
        }
        if (this.f59179j.contains("M_R") && f59171n.matcher(strTrim).matches()) {
            list.add(jSONObject);
        }
        if (this.f59179j.contains("S_Z") && f59172o.matcher(strTrim).matches()) {
            list.add(jSONObject);
        }
    }

    public void G(@NonNull final c cVar) {
        JSONException e11;
        JSONObject jSONObject;
        int iK = cVar.k();
        OTLogger.a(2, "TVSdkList", "filtered sdks count " + this.f59178i.size());
        final JSONObject jSONObject2 = new JSONObject();
        if (this.f59178i != null) {
            try {
                cVar.I(false);
                jSONObject = this.f59178i.get(iK);
                try {
                    new o.j().i(cVar.f59182v.getContext(), cVar.f59181u, jSONObject.getString("Name"));
                } catch (JSONException e12) {
                    e11 = e12;
                    OTLogger.a(6, "OneTrust", "exception thrown when rendering SDKs, err : " + e11.getMessage());
                }
            } catch (JSONException e13) {
                e11 = e13;
                jSONObject = jSONObject2;
            }
            jSONObject2 = jSONObject;
        }
        cVar.f59181u.setTextColor(Color.parseColor(this.f59175f.f62139i.B.f66802b));
        cVar.f59182v.setBackgroundColor(Color.parseColor(this.f59175f.f62139i.B.f66801a));
        cVar.f8100a.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: p.n
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                this.f59164a.F(jSONObject2, cVar, view, z11);
            }
        });
        cVar.f8100a.setOnKeyListener(new View.OnKeyListener() { // from class: p.o
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i11, KeyEvent keyEvent) {
                return this.f59167a.H(cVar, view, i11, keyEvent);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.f59178i.size();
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
        if (cVar.k() == this.f59177h) {
            cVar.f8100a.requestFocus();
        }
    }
}
