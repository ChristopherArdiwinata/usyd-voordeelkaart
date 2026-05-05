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
public class w extends RecyclerView.h<a> implements m.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m.a f70261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f70262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f70263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f70264g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f70265h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f.c0 f70266i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList<n.b> f70267j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public s.b0 f70268k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public s.a0 f70269l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f70270m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public OTConfiguration f70271n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public s.x f70272o;

    public static class a extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public TextView f70273u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public TextView f70274v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public LinearLayout f70275w;

        public a(View view) {
            super(view);
            this.f70274v = (TextView) view.findViewById(ry.d.f66458b2);
            this.f70273u = (TextView) view.findViewById(ry.d.f66450a2);
            this.f70275w = (LinearLayout) view.findViewById(ry.d.f66570p2);
        }
    }

    public w(@NonNull Context context, @NonNull ArrayList<n.b> arrayList, @NonNull String str, @NonNull String str2, s.x xVar, @NonNull String str3, @NonNull m.a aVar, @NonNull f.c0 c0Var, boolean z11, @NonNull OTConfiguration oTConfiguration) {
        this.f70263f = context;
        this.f70267j = arrayList;
        this.f70265h = str;
        this.f70264g = str2;
        this.f70262e = str3;
        this.f70272o = xVar;
        this.f70261d = aVar;
        this.f70266i = c0Var;
        this.f70270m = z11;
        try {
            this.f70268k = new s.b0(context);
            this.f70269l = this.f70268k.c(this.f70266i, o.j.b(this.f70263f, oTConfiguration));
        } catch (JSONException e11) {
            OTLogger.f("OneTrust", "error in parsing ucp data " + e11.getMessage());
        }
        this.f70271n = oTConfiguration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(k1 k1Var, a aVar, View view) {
        if (k1Var.isAdded()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("CUSTOM_PREF_ARRAY", this.f70267j);
        bundle.putString("ITEM_LABEL", this.f70265h);
        bundle.putString("ITEM_DESC", this.f70264g);
        bundle.putInt("ITEM_POSITION", aVar.k());
        bundle.putString("DESC_TEXT_COLOR", this.f70262e);
        bundle.putString("TITLE_TEXT_COLOR", null);
        bundle.putBoolean("PURPOSE_TOGGLE_STATE", this.f70270m);
        k1Var.setArguments(bundle);
        k1Var.f76839x = this.f70266i;
        k1Var.f76832l = this.f70261d;
        androidx.fragment.app.u uVar = (androidx.fragment.app.u) this.f70263f;
        Objects.requireNonNull(uVar);
        k1Var.show(uVar.getSupportFragmentManager(), OTFragmentTags.OT_CONSENT_PREF_OPTION_FRAGMENT_TAG);
    }

    public void C(final a aVar) {
        n.b bVar = this.f70267j.get(aVar.k());
        String str = this.f70272o.f66875t.f66730c;
        String str2 = this.f70262e;
        if (c.b.n(str)) {
            str = str2;
        }
        TextView textView = aVar.f70274v;
        String str3 = bVar.f50163b;
        if (str3 != null) {
            textView.setText(str3);
        }
        if (str != null) {
            textView.setTextColor(Color.parseColor(str));
        }
        TextView textView2 = aVar.f70274v;
        s.c cVar = this.f70272o.f66867l;
        if (!c.b.n(cVar.f66728a.f66789b)) {
            textView2.setTextSize(Float.parseFloat(cVar.f66728a.f66789b));
        }
        TextView textView3 = aVar.f70273u;
        String str4 = this.f70269l.f66714b;
        if (str4 != null) {
            textView3.setText(str4);
        }
        if (str != null) {
            textView3.setTextColor(Color.parseColor(str));
        }
        TextView textView4 = aVar.f70273u;
        s.c cVar2 = this.f70272o.f66867l;
        if (!c.b.n(cVar2.f66728a.f66789b)) {
            textView4.setTextSize(Float.parseFloat(cVar2.f66728a.f66789b));
        }
        String str5 = this.f70272o.f66862g;
        String str6 = this.f70262e;
        if (c.b.n(str5)) {
            str5 = str6;
        }
        if (str5 != null) {
            o.d.e(aVar.f70273u, str5);
        }
        OTConfiguration oTConfiguration = this.f70271n;
        final k1 k1Var = new k1();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_CONSENT_PREF_OPTION_FRAGMENT_TAG);
        k1Var.setArguments(bundle);
        k1Var.D = oTConfiguration;
        aVar.f70275w.setOnClickListener(new View.OnClickListener() { // from class: t.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f70258a.D(k1Var, aVar, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.f70267j.size();
    }

    @Override // m.a
    public void m(int i11) {
        m.a aVar = this.f70261d;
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
