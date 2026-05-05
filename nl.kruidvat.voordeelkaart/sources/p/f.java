package p;

import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f extends RecyclerView.h<b> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f59126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public JSONArray f59127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q.c f59128f = q.c.o();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f59129g;

    public interface a {
    }

    public static class b extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public TextView f59130u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public LinearLayout f59131v;

        public b(View view) {
            super(view);
            this.f59130u = (TextView) view.findViewById(ry.d.f66597s5);
            this.f59131v = (LinearLayout) view.findViewById(ry.d.f66581q5);
        }
    }

    public f(@NonNull JSONArray jSONArray, @NonNull a aVar) {
        this.f59127e = jSONArray;
        this.f59126d = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(JSONObject jSONObject, b bVar, s.q qVar, View view, boolean z11) {
        if (!z11) {
            bVar.f59131v.setBackgroundColor(Color.parseColor(qVar.f66801a));
            bVar.f59130u.setTextColor(Color.parseColor(qVar.f66802b));
            return;
        }
        a aVar = this.f59126d;
        int iK = bVar.k();
        r.n nVar = (r.n) aVar;
        nVar.y(jSONObject, false);
        if (iK != -1) {
            f fVar = nVar.f64159p;
            if (iK != fVar.f59129g) {
                fVar.f59129g = iK;
                nVar.f64160q = false;
            }
        }
        bVar.f59131v.setBackgroundColor(Color.parseColor(qVar.f66803c));
        bVar.f59130u.setTextColor(Color.parseColor(qVar.f66804d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean F(b bVar, s.q qVar, int i11, View view, int i12, KeyEvent keyEvent) {
        if (o.d.a(i12, keyEvent) == 22) {
            int iK = bVar.k();
            this.f59129g = iK;
            r.n nVar = (r.n) this.f59126d;
            nVar.f64160q = true;
            nVar.f64156m.F();
            Bundle bundle = new Bundle();
            bundle.putInt("OT_FOCUSED_PC_LIST_ITEM", iK);
            nVar.setArguments(bundle);
            bVar.f59131v.setBackgroundColor(Color.parseColor(qVar.f66805e));
            bVar.f59130u.setTextColor(Color.parseColor(qVar.f66806f));
            return true;
        }
        if (o.d.a(i12, keyEvent) == 24) {
            ((r.n) this.f59126d).f64159p.j();
        }
        if (bVar.k() == 0 && o.d.a(i12, keyEvent) == 25) {
            bVar.f59131v.requestFocus();
            return true;
        }
        if (i11 != this.f59127e.length() - 1 || o.d.a(i12, keyEvent) != 26) {
            return false;
        }
        r.n nVar2 = (r.n) this.f59126d;
        nVar2.f64160q = false;
        nVar2.f64148e.requestFocus();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void q(final b bVar, final int i11) {
        StringBuilder sb2;
        try {
            final s.q qVar = this.f59128f.f62139i.B;
            final JSONObject jSONObject = this.f59127e.getJSONObject(bVar.k());
            bVar.f59130u.setTextColor(Color.parseColor(this.f59128f.f62139i.B.f66802b));
            bVar.f59131v.setBackgroundColor(Color.parseColor(qVar.f66801a));
            new o.j().i(bVar.f59131v.getContext(), bVar.f59130u, jSONObject.optString(c.b.n(jSONObject.optString("GroupNameOTT")) ? "GroupName" : "GroupNameOTT"));
            bVar.f8100a.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: p.d
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z11) {
                    this.f59118a.D(jSONObject, bVar, qVar, view, z11);
                }
            });
            bVar.f8100a.setOnKeyListener(new View.OnKeyListener() { // from class: p.e
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i12, KeyEvent keyEvent) {
                    return this.f59122a.F(bVar, qVar, i11, view, i12, keyEvent);
                }
            });
        } catch (StringIndexOutOfBoundsException e11) {
            sb2 = new StringBuilder();
            sb2.append("TV PC: error in rendering groups due to corrupted data,  ");
            sb2.append(e11);
            OTLogger.a(6, "OneTrust", sb2.toString());
        } catch (JSONException e12) {
            sb2 = new StringBuilder();
            sb2.append("TV PC: error in rendering groups ");
            sb2.append(e12.getMessage());
            OTLogger.a(6, "OneTrust", sb2.toString());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.f59127e.length();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @NonNull
    public RecyclerView.g0 s(ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(ry.e.f66669o, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void v(@NonNull RecyclerView.g0 g0Var) {
        b bVar = (b) g0Var;
        super.v(bVar);
        if (bVar.k() == this.f59129g) {
            bVar.f8100a.requestFocus();
        }
    }
}
