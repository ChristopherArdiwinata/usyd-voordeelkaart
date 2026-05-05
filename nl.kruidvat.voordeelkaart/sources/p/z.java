package p;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class z extends RecyclerView.h<RecyclerView.g0> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSONObject f59211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q.d f59212e = q.d.d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f59213f;

    public static class a extends RecyclerView.g0 {
        public TextView A;
        public TextView B;
        public TextView C;
        public RecyclerView D;
        public LinearLayout E;
        public LinearLayout F;
        public LinearLayout G;
        public LinearLayout H;
        public LinearLayout I;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public TextView f59214u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public TextView f59215v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public TextView f59216w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public TextView f59217x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public TextView f59218y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public TextView f59219z;

        public a(View view) {
            super(view);
            this.f59214u = (TextView) view.findViewById(ry.d.f66473d1);
            this.f59215v = (TextView) view.findViewById(ry.d.f66545m1);
            this.f59216w = (TextView) view.findViewById(ry.d.f66497g1);
            this.f59217x = (TextView) view.findViewById(ry.d.f66449a1);
            this.f59218y = (TextView) view.findViewById(ry.d.f66521j1);
            this.f59219z = (TextView) view.findViewById(ry.d.f66489f1);
            this.A = (TextView) view.findViewById(ry.d.f66561o1);
            this.B = (TextView) view.findViewById(ry.d.f66513i1);
            this.C = (TextView) view.findViewById(ry.d.f66465c1);
            this.D = (RecyclerView) view.findViewById(ry.d.f66529k1);
            this.E = (LinearLayout) view.findViewById(ry.d.f66481e1);
            this.F = (LinearLayout) view.findViewById(ry.d.f66553n1);
            this.G = (LinearLayout) view.findViewById(ry.d.f66505h1);
            this.H = (LinearLayout) view.findViewById(ry.d.f66457b1);
            this.I = (LinearLayout) view.findViewById(ry.d.f66537l1);
        }
    }

    public static class b extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public TextView f59220u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public TextView f59221v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public TextView f59222w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public TextView f59223x;

        public b(View view) {
            super(view);
            this.f59220u = (TextView) view.findViewById(ry.d.f66569p1);
            this.f59221v = (TextView) view.findViewById(ry.d.f66577q1);
            this.f59222w = (TextView) view.findViewById(ry.d.f66470c6);
            this.f59223x = (TextView) view.findViewById(ry.d.f66478d6);
        }
    }

    public interface c {
    }

    public static class d extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public TextView f59224u;

        public d(View view) {
            super(view);
            this.f59224u = (TextView) view.findViewById(ry.d.W5);
        }
    }

    public static class e extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public TextView f59225u;

        public e(View view) {
            super(view);
            this.f59225u = (TextView) view.findViewById(ry.d.X5);
        }
    }

    public z(@NonNull JSONObject jSONObject, c cVar) {
        this.f59211d = jSONObject;
        this.f59213f = cVar;
    }

    public static void G(@NonNull TextView textView, @NonNull String str, @NonNull TextView textView2, @NonNull String str2, @NonNull LinearLayout linearLayout) {
        if (c.b.n(str2)) {
            linearLayout.setVisibility(8);
        } else {
            textView.setText(str);
            textView2.setText(str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean L(a aVar, View view, int i11, KeyEvent keyEvent) {
        if (o.d.a(i11, keyEvent) != 24) {
            return false;
        }
        ((r.x) this.f59213f).C();
        aVar.f8100a.setFocusable(false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean M(b bVar, View view, int i11, KeyEvent keyEvent) {
        if (o.d.a(i11, keyEvent) != 24) {
            return false;
        }
        ((r.x) this.f59213f).C();
        bVar.f8100a.setFocusable(false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean N(d dVar, View view, int i11, KeyEvent keyEvent) {
        if (o.d.a(i11, keyEvent) != 24) {
            return false;
        }
        ((r.x) this.f59213f).C();
        dVar.f8100a.setFocusable(false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean O(e eVar, View view, int i11, KeyEvent keyEvent) {
        if (o.d.a(i11, keyEvent) != 24) {
            return false;
        }
        ((r.x) this.f59213f).C();
        eVar.f8100a.setFocusable(false);
        return true;
    }

    public final void F(@NonNull TextView textView, String str) {
        String str2 = this.f59212e.f62146b;
        if (!c.b.n(str)) {
            textView.setText(str);
        }
        textView.setTextColor(Color.parseColor(str2));
    }

    public final void H(final a aVar, int i11) {
        boolean z11;
        i.f fVar;
        JSONArray jSONArrayNames = this.f59211d.names();
        if (jSONArrayNames == null) {
            return;
        }
        String strOptString = jSONArrayNames.optString(i11);
        q.e eVarA = q.e.a();
        String str = this.f59212e.f62146b;
        aVar.f8100a.setFocusable(true);
        try {
            JSONObject jSONObject = new JSONObject(strOptString);
            long jOptLong = jSONObject.optLong("maxAgeSeconds");
            Context context = aVar.D.getContext();
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (f.x.v(new i.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z11 = true;
            } else {
                z11 = false;
                fVar = null;
            }
            if (z11) {
                sharedPreferences = fVar;
            }
            String string = sharedPreferences.getString("OT_IAB_PURPOSES_TRANSLATED", "");
            if (c.b.n(string)) {
                aVar.I.setVisibility(8);
            } else {
                JSONObject jSONObject2 = new JSONObject(string);
                JSONObject jSONObject3 = jSONObject2.has("purposes") ? jSONObject2.getJSONObject("purposes") : null;
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("purposes");
                if (!c.a.c(jSONArrayOptJSONArray) && !c.a.d(jSONObject3)) {
                    JSONArray jSONArray = new JSONArray();
                    for (int i12 = 0; i12 < jSONArrayOptJSONArray.length(); i12++) {
                        jSONArray.put(jSONObject3.getJSONObject(jSONArrayOptJSONArray.get(i12).toString()));
                    }
                    u uVar = new u(jSONArray, str);
                    aVar.f59218y.setText(eVarA.f62172t);
                    aVar.f59218y.setTextColor(Color.parseColor(str));
                    RecyclerView recyclerView = aVar.D;
                    recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
                    aVar.D.setAdapter(uVar);
                }
            }
            G(aVar.f59214u, eVarA.f62168p, aVar.f59219z, (jSONObject.has("identifier") || jSONObject.has("name")) ? jSONObject.optString("identifier").isEmpty() ? jSONObject.optString("name") : jSONObject.optString("identifier") : "", aVar.E);
            G(aVar.f59215v, eVarA.f62169q, aVar.A, jSONObject.optString("type"), aVar.F);
            G(aVar.f59217x, eVarA.f62171s, aVar.C, jSONObject.optString("domain"), aVar.H);
            G(aVar.f59216w, eVarA.f62170r, aVar.B, new o.j().d(jOptLong, this.f59212e.b(aVar.f8100a.getContext())), aVar.G);
            aVar.f59218y.setTextColor(Color.parseColor(str));
            aVar.f59214u.setTextColor(Color.parseColor(str));
            aVar.f59217x.setTextColor(Color.parseColor(str));
            aVar.f59216w.setTextColor(Color.parseColor(str));
            aVar.f59215v.setTextColor(Color.parseColor(str));
            aVar.f59219z.setTextColor(Color.parseColor(str));
            aVar.C.setTextColor(Color.parseColor(str));
            aVar.B.setTextColor(Color.parseColor(str));
            aVar.A.setTextColor(Color.parseColor(str));
            aVar.f8100a.setOnKeyListener(new View.OnKeyListener() { // from class: p.w
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i13, KeyEvent keyEvent) {
                    return this.f59205a.L(aVar, view, i13, keyEvent);
                }
            });
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "exception thrown while populating disclosure items, err : " + e11.toString());
        }
    }

    public final void I(final b bVar, int i11) {
        JSONArray jSONArrayNames = this.f59211d.names();
        if (jSONArrayNames == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(jSONArrayNames.optString(i11));
            q.e eVarA = q.e.a();
            if (!c.a.d(jSONObject)) {
                if (!jSONObject.has("domain") || c.b.n(jSONObject.optString("domain"))) {
                    bVar.f59220u.setVisibility(8);
                    bVar.f59221v.setVisibility(8);
                } else {
                    F(bVar.f59220u, eVarA.f62171s);
                    F(bVar.f59221v, jSONObject.optString("domain"));
                }
                if (!jSONObject.has("use") || c.b.n(jSONObject.optString("use"))) {
                    bVar.f59222w.setVisibility(8);
                    bVar.f59223x.setVisibility(8);
                } else {
                    F(bVar.f59222w, eVarA.f62174v);
                    F(bVar.f59223x, jSONObject.optString("use"));
                }
            }
            bVar.f8100a.setFocusable(true);
            bVar.f8100a.setOnKeyListener(new View.OnKeyListener() { // from class: p.v
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i12, KeyEvent keyEvent) {
                    return this.f59203a.M(bVar, view, i12, keyEvent);
                }
            });
        } catch (Exception e11) {
            OTLogger.a(6, "OneTrust", "Error on populating disclosures, err : " + e11.getMessage());
        }
    }

    public final void J(final d dVar, int i11) {
        JSONArray jSONArrayNames = this.f59211d.names();
        if (jSONArrayNames == null) {
            return;
        }
        dVar.f59224u.setText(jSONArrayNames.optString(i11));
        dVar.f59224u.setTextColor(Color.parseColor(this.f59212e.f62146b));
        o.d.e(dVar.f59224u, this.f59212e.f62146b);
        dVar.f8100a.setFocusable(true);
        dVar.f8100a.setOnKeyListener(new View.OnKeyListener() { // from class: p.x
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i12, KeyEvent keyEvent) {
                return this.f59207a.N(dVar, view, i12, keyEvent);
            }
        });
    }

    public final void K(final e eVar, int i11) {
        JSONArray jSONArrayNames = this.f59211d.names();
        if (jSONArrayNames == null) {
            return;
        }
        eVar.f59225u.setText(jSONArrayNames.optString(i11));
        eVar.f59225u.setTextColor(Color.parseColor(this.f59212e.f62146b));
        eVar.f8100a.setFocusable(true);
        eVar.f8100a.setOnKeyListener(new View.OnKeyListener() { // from class: p.y
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i12, KeyEvent keyEvent) {
                return this.f59209a.O(eVar, view, i12, keyEvent);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        JSONObject jSONObject = this.f59211d;
        if (jSONObject == null) {
            return 0;
        }
        return jSONObject.length();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int g(int i11) {
        try {
            JSONArray jSONArrayNames = this.f59211d.names();
            if (jSONArrayNames != null) {
                return this.f59211d.getInt(jSONArrayNames.get(i11).toString());
            }
            return 0;
        } catch (Exception e11) {
            OTLogger.a(6, "OneTrust", "error while getting view type " + e11.getMessage());
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void q(RecyclerView.g0 g0Var, int i11) {
        int iN = g0Var.n();
        if (iN == 1) {
            K((e) g0Var, i11);
            return;
        }
        if (iN == 2) {
            J((d) g0Var, i11);
        } else if (iN == 3) {
            H((a) g0Var, i11);
        } else {
            if (iN != 4) {
                return;
            }
            I((b) g0Var, i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @NonNull
    public RecyclerView.g0 s(@NonNull ViewGroup viewGroup, int i11) {
        if (i11 == 1) {
            return new e(LayoutInflater.from(viewGroup.getContext()).inflate(ry.e.F, viewGroup, false));
        }
        if (i11 == 2) {
            return new d(LayoutInflater.from(viewGroup.getContext()).inflate(ry.e.E, viewGroup, false));
        }
        if (i11 == 3) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(ry.e.G, viewGroup, false));
        }
        if (i11 == 4) {
            return new b(LayoutInflater.from(viewGroup.getContext()).inflate(ry.e.H, viewGroup, false));
        }
        throw new RuntimeException("Invalid view type found");
    }
}
