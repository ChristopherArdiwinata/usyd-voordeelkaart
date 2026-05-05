package t;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.checkout.components.core.Address;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class a0 extends RecyclerView.h<a> implements m.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f70040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f70041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f70042f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RadioButton f70043g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List<n.d> f70044h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f.c0 f70045i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f70046j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f70047k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public s.x f70048l;

    public static class a extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public CheckBox f70049u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public RadioButton f70050v;

        public a(View view) {
            super(view);
            this.f70049u = (CheckBox) view.findViewById(ry.d.f66594s2);
            this.f70050v = (RadioButton) view.findViewById(ry.d.f66636x4);
        }
    }

    public a0(@NonNull List<n.d> list, @NonNull String str, String str2, @NonNull f.c0 c0Var, boolean z11, String str3, s.x xVar) {
        this.f70044h = list;
        this.f70041e = str;
        this.f70040d = str2;
        this.f70045i = c0Var;
        this.f70046j = z11;
        this.f70048l = xVar;
        this.f70047k = str3;
    }

    public static void E(@NonNull s.c cVar, String str, @NonNull TextView textView) {
        if (!c.b.n(str)) {
            textView.setTextColor(Color.parseColor(str));
        }
        String str2 = cVar.f66728a.f66789b;
        if (c.b.n(str2)) {
            return;
        }
        textView.setTextSize(Float.parseFloat(str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(a aVar, int i11, View view) {
        n.d dVar;
        String str;
        if (aVar.f70049u.isChecked()) {
            f.c0 c0Var = this.f70045i;
            String str2 = this.f70044h.get(i11).f50190l;
            String str3 = this.f70044h.get(i11).f50179a;
            Objects.requireNonNull(str3);
            c0Var.t(str2, str3, true);
            dVar = this.f70044h.get(i11);
            str = "OPT_IN";
        } else {
            f.c0 c0Var2 = this.f70045i;
            String str4 = this.f70044h.get(i11).f50190l;
            String str5 = this.f70044h.get(i11).f50179a;
            Objects.requireNonNull(str5);
            c0Var2.t(str4, str5, false);
            dVar = this.f70044h.get(i11);
            str = "OPT_OUT";
        }
        dVar.f50186h = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(a aVar, View view) {
        RadioButton radioButton = this.f70043g;
        if (radioButton != null) {
            radioButton.setChecked(false);
        }
        aVar.f70050v.setChecked(true);
        this.f70043g = aVar.f70050v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(a aVar, int i11, View view) {
        n.d dVar;
        String str;
        if (aVar.f70049u.isChecked()) {
            this.f70045i.g(this.f70044h.get(i11).f50189k, this.f70044h.get(i11).f50187i, true, this.f70044h.get(i11).f50179a);
            dVar = this.f70044h.get(i11);
            str = "OPT_IN";
        } else {
            this.f70045i.g(this.f70044h.get(i11).f50189k, this.f70044h.get(i11).f50187i, false, this.f70044h.get(i11).f50179a);
            dVar = this.f70044h.get(i11);
            str = "OPT_OUT";
        }
        dVar.f50186h = str;
    }

    public void F(final a aVar) {
        final int iK = aVar.k();
        aVar.f70049u.setEnabled(this.f70046j);
        s.c cVar = this.f70048l.f66867l;
        E(cVar, this.f70047k, aVar.f70049u);
        E(cVar, this.f70047k, aVar.f70050v);
        if (this.f70046j) {
            w.b.d(aVar.f70049u, Color.parseColor(this.f70047k), Color.parseColor(this.f70047k));
        }
        w.b.d(aVar.f70050v, Color.parseColor(this.f70047k), Color.parseColor(this.f70047k));
        if (!this.f70041e.equals("customPrefOptionType")) {
            if (this.f70041e.equals("topicOptionType") && this.f70040d.equals(Address.ADDRESS_NULL_PLACEHOLDER)) {
                aVar.f70050v.setVisibility(8);
                aVar.f70049u.setVisibility(0);
                aVar.f70049u.setText(this.f70044h.get(iK).f50181c);
                aVar.f70049u.setChecked(this.f70045i.a(this.f70044h.get(iK).f50179a, this.f70044h.get(iK).f50188j) == 1);
                aVar.f70049u.setOnClickListener(new View.OnClickListener() { // from class: t.y
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f70278a.H(aVar, iK, view);
                    }
                });
                return;
            }
            return;
        }
        if ("MULTI_CHOICE".equals(this.f70040d)) {
            aVar.f70050v.setVisibility(8);
            aVar.f70049u.setVisibility(0);
            aVar.f70049u.setText(this.f70044h.get(iK).f50183e);
            aVar.f70049u.setChecked(this.f70045i.b(this.f70044h.get(iK).f50179a, this.f70044h.get(iK).f50188j, this.f70044h.get(iK).f50189k) == 1);
            G(aVar, iK);
        } else if ("SINGLE_CHOICE".equals(this.f70040d)) {
            aVar.f70050v.setText(this.f70044h.get(iK).f50183e);
            aVar.f70050v.setTag(Integer.valueOf(iK));
            aVar.f70050v.setChecked(iK == this.f70042f);
            aVar.f70049u.setVisibility(8);
            aVar.f70050v.setVisibility(0);
            if (this.f70043g == null) {
                aVar.f70050v.setChecked(this.f70044h.get(iK).f50186h.equals("OPT_IN"));
                this.f70043g = aVar.f70050v;
            }
        }
        aVar.f70050v.setOnClickListener(new View.OnClickListener() { // from class: t.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f70276a.I(aVar, view);
            }
        });
    }

    public final void G(final a aVar, final int i11) {
        aVar.f70049u.setOnClickListener(new View.OnClickListener() { // from class: t.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f70281a.J(aVar, i11, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.f70044h.size();
    }

    @Override // m.a
    public void m(int i11) {
        if (i11 == 4) {
            j();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public /* bridge */ /* synthetic */ void q(RecyclerView.g0 g0Var, int i11) {
        F((a) g0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @NonNull
    public RecyclerView.g0 s(ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(ry.e.L, viewGroup, false));
    }
}
