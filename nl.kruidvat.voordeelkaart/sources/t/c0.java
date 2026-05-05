package t;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import java.util.ArrayList;
import java.util.Objects;
import org.json.JSONException;
import v.k1;

/* JADX INFO: loaded from: classes.dex */
public class c0 extends RecyclerView.h<a> implements m.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f70060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f70061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f70062f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f70063g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList<n.e> f70064h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m.a f70065i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f.c0 f70066j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public s.b0 f70067k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public s.a0 f70068l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f70069m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public OTConfiguration f70070n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public s.x f70071o;

    public static class a extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public TextView f70072u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public TextView f70073v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public LinearLayout f70074w;

        public a(View view) {
            super(view);
            this.f70073v = (TextView) view.findViewById(ry.d.f66458b2);
            this.f70072u = (TextView) view.findViewById(ry.d.f66450a2);
            this.f70074w = (LinearLayout) view.findViewById(ry.d.f66570p2);
        }
    }

    public c0(@NonNull Context context, @NonNull ArrayList<n.e> arrayList, @NonNull String str, @NonNull String str2, s.x xVar, @NonNull String str3, @NonNull m.a aVar, @NonNull f.c0 c0Var, boolean z11, OTConfiguration oTConfiguration) {
        this.f70061e = context;
        this.f70064h = arrayList;
        this.f70063g = str;
        this.f70062f = str2;
        this.f70060d = str3;
        this.f70071o = xVar;
        this.f70065i = aVar;
        this.f70066j = c0Var;
        this.f70069m = z11;
        try {
            this.f70067k = new s.b0(context);
            this.f70068l = this.f70067k.c(this.f70066j, o.j.b(this.f70061e, oTConfiguration));
        } catch (JSONException e11) {
            OTLogger.f("OneTrust", "error in parsing ucp data " + e11.getMessage());
        }
        this.f70070n = oTConfiguration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(k1 k1Var, a aVar, View view) {
        if (k1Var.isAdded()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("TOPIC_PREF_ARRAY", this.f70064h);
        bundle.putString("ITEM_LABEL", this.f70063g);
        bundle.putString("ITEM_DESC", this.f70062f);
        bundle.putInt("ITEM_POSITION", aVar.k());
        bundle.putString("DESC_TEXT_COLOR", this.f70060d);
        bundle.putString("TITLE_TEXT_COLOR", this.f70060d);
        bundle.putBoolean("PURPOSE_TOGGLE_STATE", this.f70069m);
        k1Var.setArguments(bundle);
        k1Var.f76839x = this.f70066j;
        k1Var.f76832l = this.f70065i;
        androidx.fragment.app.u uVar = (androidx.fragment.app.u) this.f70061e;
        Objects.requireNonNull(uVar);
        k1Var.show(uVar.getSupportFragmentManager(), OTFragmentTags.OT_CONSENT_PREF_FRAGMENT_TAG);
    }

    public void C(final a aVar) {
        n.e eVar = this.f70064h.get(aVar.k());
        String str = this.f70071o.f66875t.f66730c;
        String str2 = this.f70060d;
        if (c.b.n(str)) {
            str = str2;
        }
        TextView textView = aVar.f70073v;
        String str3 = eVar.f50191a;
        if (str3 != null) {
            textView.setText(str3);
        }
        if (str != null) {
            textView.setTextColor(Color.parseColor(str));
        }
        TextView textView2 = aVar.f70073v;
        s.c cVar = this.f70071o.f66867l;
        if (!c.b.n(cVar.f66728a.f66789b)) {
            textView2.setTextSize(Float.parseFloat(cVar.f66728a.f66789b));
        }
        TextView textView3 = aVar.f70072u;
        String str4 = this.f70068l.f66714b;
        if (str4 != null) {
            textView3.setText(str4);
        }
        if (str != null) {
            textView3.setTextColor(Color.parseColor(str));
        }
        TextView textView4 = aVar.f70072u;
        s.c cVar2 = this.f70071o.f66867l;
        if (!c.b.n(cVar2.f66728a.f66789b)) {
            textView4.setTextSize(Float.parseFloat(cVar2.f66728a.f66789b));
        }
        String str5 = this.f70071o.f66862g;
        String str6 = this.f70060d;
        if (c.b.n(str5)) {
            str5 = str6;
        }
        if (str5 != null) {
            o.d.e(aVar.f70072u, str5);
        }
        OTConfiguration oTConfiguration = this.f70070n;
        final k1 k1Var = new k1();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_CONSENT_PREF_FRAGMENT_TAG);
        k1Var.setArguments(bundle);
        k1Var.D = oTConfiguration;
        aVar.f70074w.setOnClickListener(new View.OnClickListener() { // from class: t.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f70054a.D(k1Var, aVar, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.f70064h.size();
    }

    @Override // m.a
    public void m(int i11) {
        m.a aVar = this.f70065i;
        if (aVar != null) {
            aVar.m(i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public /* bridge */ /* synthetic */ void q(RecyclerView.g0 g0Var, int i11) {
        C((a) g0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @NonNull
    public RecyclerView.g0 s(ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(ry.e.J, viewGroup, false));
    }
}
