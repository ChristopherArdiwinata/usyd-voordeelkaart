package t;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class u extends RecyclerView.h<a> implements m.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m.a f70242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f70243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f70244f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Context f70245g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f70246h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList<n.c> f70247i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public s.a0 f70248j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f.c0 f70249k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public OTConfiguration f70250l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public s.x f70251m;

    public static class a extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public TextView f70252u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public TextView f70253v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public SwitchCompat f70254w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public RecyclerView f70255x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public RecyclerView f70256y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public View f70257z;

        public a(View view) {
            super(view);
            this.f70253v = (TextView) view.findViewById(ry.d.M3);
            this.f70252u = (TextView) view.findViewById(ry.d.K3);
            this.f70256y = (RecyclerView) view.findViewById(ry.d.K0);
            this.f70255x = (RecyclerView) view.findViewById(ry.d.L0);
            this.f70254w = (SwitchCompat) view.findViewById(ry.d.P3);
            this.f70257z = view.findViewById(ry.d.L3);
        }
    }

    public u(@NonNull Context context, @NonNull s.a0 a0Var, s.x xVar, @NonNull String str, @NonNull m.a aVar, @NonNull f.c0 c0Var, @NonNull OTConfiguration oTConfiguration) {
        this.f70245g = context;
        this.f70248j = a0Var;
        this.f70251m = xVar;
        this.f70247i = a0Var.a();
        this.f70246h = str;
        this.f70242d = aVar;
        this.f70249k = c0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(n.c cVar, a aVar, int i11, View view) {
        this.f70249k.h(cVar.f50168a, aVar.f70254w.isChecked());
        if (aVar.f70254w.isChecked()) {
            H(aVar.f70254w);
            this.f70247i.get(i11).f50178k = "ACTIVE";
            G(aVar, cVar, true);
            return;
        }
        D(aVar.f70254w);
        this.f70247i.get(i11).f50178k = "OPT_OUT";
        G(aVar, cVar, false);
        ArrayList<n.e> arrayList = cVar.f50176i;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            ArrayList<n.d> arrayList2 = arrayList.get(i12).f50192b;
            for (int i13 = 0; i13 < arrayList2.size(); i13++) {
                arrayList2.get(i13).f50186h = "OPT_OUT";
            }
        }
        ArrayList<n.b> arrayList3 = cVar.f50177j;
        for (int i14 = 0; i14 < arrayList3.size(); i14++) {
            ArrayList<n.d> arrayList4 = arrayList3.get(i14).f50167f;
            for (int i15 = 0; i15 < arrayList4.size(); i15++) {
                arrayList4.get(i15).f50186h = "OPT_OUT";
            }
        }
    }

    public final void C(@NonNull TextView textView, @NonNull s.c cVar, @NonNull String str) {
        String str2 = cVar.f66730c;
        if (c.b.n(str2)) {
            str2 = this.f70246h;
        }
        textView.setTextColor(Color.parseColor(str2));
        textView.setText(str);
        if (c.b.n(cVar.f66728a.f66789b)) {
            return;
        }
        textView.setTextSize(Float.parseFloat(cVar.f66728a.f66789b));
    }

    public final void D(@NonNull SwitchCompat switchCompat) {
        Drawable thumbDrawable;
        int iD;
        switchCompat.getTrackDrawable().setTint(b7.a.d(this.f70245g, ry.a.f66434e));
        if (c.b.n(this.f70251m.f66859d)) {
            thumbDrawable = switchCompat.getThumbDrawable();
            iD = b7.a.d(this.f70245g, ry.a.f66432c);
        } else {
            thumbDrawable = switchCompat.getThumbDrawable();
            iD = Color.parseColor(this.f70251m.f66859d);
        }
        thumbDrawable.setTint(iD);
    }

    public void F(final a aVar) {
        final int iK = aVar.k();
        final n.c cVar = this.f70247i.get(iK);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(aVar.f70256y.getContext(), 1, false);
        linearLayoutManager.N2(cVar.f50177j.size());
        aVar.f70256y.setLayoutManager(linearLayoutManager);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(aVar.f70255x.getContext(), 1, false);
        linearLayoutManager2.N2(cVar.f50176i.size());
        aVar.f70255x.setLayoutManager(linearLayoutManager2);
        if (!c.b.n(cVar.f50169b)) {
            this.f70243e = cVar.f50169b;
        }
        if (!c.b.n(cVar.f50170c)) {
            this.f70244f = cVar.f50170c;
        }
        OTLogger.a(3, "OTConsentPreferencesAdapter", "error in setting subgroup consent parent " + cVar.f50176i.size());
        aVar.f70256y.setRecycledViewPool(null);
        aVar.f70255x.setRecycledViewPool(null);
        boolean z11 = this.f70249k.u(cVar.f50168a) == 1;
        aVar.f70254w.setChecked(z11);
        String str = this.f70251m.f66857b;
        if (!c.b.n(str)) {
            aVar.f70257z.setBackgroundColor(Color.parseColor(str));
        }
        if (z11) {
            H(aVar.f70254w);
        } else {
            D(aVar.f70254w);
        }
        C(aVar.f70253v, this.f70251m.f66875t, this.f70243e);
        C(aVar.f70252u, this.f70251m.f66875t, this.f70244f);
        TextView textView = aVar.f70252u;
        s.c cVar2 = this.f70251m.f66867l;
        if (!c.b.n(cVar2.f66728a.f66789b)) {
            textView.setTextSize(Float.parseFloat(cVar2.f66728a.f66789b));
        }
        aVar.f70254w.setOnClickListener(new View.OnClickListener() { // from class: t.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f70238a.E(cVar, aVar, iK, view);
            }
        });
        G(aVar, cVar, aVar.f70254w.isChecked());
    }

    public final void G(a aVar, n.c cVar, boolean z11) {
        c0 c0Var = new c0(this.f70245g, cVar.f50176i, this.f70243e, this.f70244f, this.f70251m, this.f70246h, this.f70242d, this.f70249k, z11, this.f70250l);
        w wVar = new w(this.f70245g, cVar.f50177j, this.f70243e, this.f70244f, this.f70251m, this.f70246h, this.f70242d, this.f70249k, z11, this.f70250l);
        aVar.f70255x.setAdapter(c0Var);
        aVar.f70256y.setAdapter(wVar);
    }

    public final void H(@NonNull SwitchCompat switchCompat) {
        Drawable thumbDrawable;
        int iD;
        switchCompat.getTrackDrawable().setTint(b7.a.d(this.f70245g, ry.a.f66434e));
        if (c.b.n(this.f70251m.f66858c)) {
            thumbDrawable = switchCompat.getThumbDrawable();
            iD = b7.a.d(this.f70245g, ry.a.f66431b);
        } else {
            thumbDrawable = switchCompat.getThumbDrawable();
            iD = Color.parseColor(this.f70251m.f66858c);
        }
        thumbDrawable.setTint(iD);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.f70247i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public long f(int i11) {
        return i11;
    }

    @Override // m.a
    public void m(int i11) {
        m.a aVar = this.f70242d;
        if (aVar != null) {
            aVar.m(i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public /* bridge */ /* synthetic */ void q(RecyclerView.g0 g0Var, int i11) {
        F((a) g0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @NonNull
    public RecyclerView.g0 s(ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(ry.e.K, viewGroup, false));
    }
}
