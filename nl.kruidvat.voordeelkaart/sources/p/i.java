package p;

import android.content.Context;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class i extends RecyclerView.h<b> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f59137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public JSONArray f59138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f59139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public OTPublishersHeadlessSDK f59140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q.b f59141h = q.b.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public q.c f59142i = q.c.o();

    public interface a {
        void a();

        void k(JSONObject jSONObject, boolean z11);
    }

    public static class b extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public TextView f59143u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public TextView f59144v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public TextView f59145w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public ImageView f59146x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public LinearLayout f59147y;

        public b(View view) {
            super(view);
            this.f59144v = (TextView) view.findViewById(ry.d.f66597s5);
            this.f59145w = (TextView) view.findViewById(ry.d.H);
            this.f59143u = (TextView) view.findViewById(ry.d.U1);
            this.f59146x = (ImageView) view.findViewById(ry.d.P1);
            this.f59147y = (LinearLayout) view.findViewById(ry.d.f66581q5);
        }
    }

    public i(@NonNull JSONArray jSONArray, @NonNull Context context, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, a aVar) {
        this.f59139f = context;
        this.f59138e = jSONArray;
        this.f59140g = oTPublishersHeadlessSDK;
        this.f59137d = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(b bVar, String str, View view, boolean z11) {
        String strR;
        if (z11) {
            s.q qVar = this.f59142i.f62139i.B;
            strR = qVar.f66804d;
            str = qVar.f66803c;
        } else {
            strR = this.f59142i.r();
        }
        F(bVar, strR, str);
    }

    public static void F(@NonNull b bVar, @NonNull String str, @NonNull String str2) {
        bVar.f59147y.setBackgroundColor(Color.parseColor(str2));
        bVar.f59144v.setTextColor(Color.parseColor(str));
        bVar.f59143u.setTextColor(Color.parseColor(str));
        bVar.f59145w.setTextColor(Color.parseColor(str));
        bVar.f59146x.getDrawable().setTint(Color.parseColor(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean G(b bVar, View view, int i11, KeyEvent keyEvent) {
        if (o.d.a(i11, keyEvent) == 22 || o.d.a(i11, keyEvent) == 21) {
            try {
                this.f59137d.k(this.f59138e.getJSONObject(bVar.k()), true);
            } catch (JSONException e11) {
                OTLogger.a(6, "OneTrust", "Error in navigating to subgroups : " + e11.getMessage());
            }
        }
        if (o.d.a(i11, keyEvent) != 24) {
            return false;
        }
        this.f59137d.a();
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public void q(@NonNull final b bVar, int i11) {
        String str = "GroupNameOTT";
        try {
            if (this.f59138e.getJSONObject(bVar.k()).getString("Status").contains("always") || this.f59138e.getJSONObject(bVar.k()).getString("Type").equals("IAB2_SPL_PURPOSE") || this.f59138e.getJSONObject(bVar.k()).getString("Type").equals("IAB2_FEATURE")) {
                bVar.f59145w.setVisibility(0);
                bVar.f59145w.setText(q.c.o().b());
                bVar.f59143u.setVisibility(8);
            } else {
                bVar.f59145w.setVisibility(8);
                bVar.f59143u.setVisibility(0);
            }
            o.j jVar = new o.j();
            Context context = this.f59139f;
            TextView textView = bVar.f59144v;
            JSONObject jSONObject = this.f59138e.getJSONObject(bVar.k());
            if (c.b.n(jSONObject.optString("GroupNameOTT"))) {
                str = "GroupName";
            }
            jVar.i(context, textView, jSONObject.optString(str));
            bVar.f59146x.setVisibility(0);
            bVar.f59143u.setText(this.f59140g.getPurposeConsentLocal(this.f59138e.getJSONObject(i11).optString("CustomGroupId", "")) == 1 ? this.f59141h.f62109b : this.f59141h.f62110c);
            final String strC = new o.d().c(this.f59142i.k());
            F(bVar, this.f59142i.r(), strC);
            bVar.f8100a.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: p.g
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z11) {
                    this.f59132a.E(bVar, strC, view, z11);
                }
            });
        } catch (JSONException e11) {
            OTLogger.a(6, "OneTrust", "Error while rendering subgroup " + e11.getMessage());
        }
        bVar.f8100a.setOnKeyListener(new View.OnKeyListener() { // from class: p.h
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i12, KeyEvent keyEvent) {
                return this.f59135a.G(bVar, view, i12, keyEvent);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        JSONArray jSONArray = this.f59138e;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @NonNull
    public RecyclerView.g0 s(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(this.f59139f).inflate(ry.e.f66668n, viewGroup, false));
    }
}
