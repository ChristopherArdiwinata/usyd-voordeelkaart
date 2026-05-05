package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.i;

/* JADX INFO: compiled from: MonthsPagerAdapter.java */
/* JADX INFO: loaded from: classes4.dex */
class r extends RecyclerView.h<b> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final com.google.android.material.datepicker.a f17647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d<?> f17648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g f17649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i.m f17650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f17651h;

    /* JADX INFO: compiled from: MonthsPagerAdapter.java */
    class a implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaterialCalendarGridView f17652a;

        a(MaterialCalendarGridView materialCalendarGridView) {
            this.f17652a = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            if (this.f17652a.getAdapter().r(i11)) {
                r.this.f17650g.a(this.f17652a.getAdapter().getItem(i11).longValue());
            }
        }
    }

    /* JADX INFO: compiled from: MonthsPagerAdapter.java */
    public static class b extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final TextView f17654u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final MaterialCalendarGridView f17655v;

        b(@NonNull LinearLayout linearLayout, boolean z11) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(xr.g.f87970w);
            this.f17654u = textView;
            ViewCompat.k0(textView, true);
            this.f17655v = (MaterialCalendarGridView) linearLayout.findViewById(xr.g.f87966s);
            if (z11) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    r(@NonNull Context context, d<?> dVar, @NonNull com.google.android.material.datepicker.a aVar, g gVar, i.m mVar) {
        p pVarA = aVar.A();
        p pVarU = aVar.u();
        p pVarZ = aVar.z();
        if (pVarA.compareTo(pVarZ) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (pVarZ.compareTo(pVarU) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f17651h = (q.f17639g * i.K(context)) + (m.G(context) ? i.K(context) : 0);
        this.f17647d = aVar;
        this.f17648e = dVar;
        this.f17649f = gVar;
        this.f17650g = mVar;
        z(true);
    }

    @NonNull
    p C(int i11) {
        return this.f17647d.A().D(i11);
    }

    @NonNull
    CharSequence D(int i11) {
        return C(i11).z();
    }

    int E(@NonNull p pVar) {
        return this.f17647d.A().E(pVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void q(@NonNull b bVar, int i11) {
        p pVarD = this.f17647d.A().D(i11);
        bVar.f17654u.setText(pVarD.z());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f17655v.findViewById(xr.g.f87966s);
        if (materialCalendarGridView.getAdapter() == null || !pVarD.equals(materialCalendarGridView.getAdapter().f17641a)) {
            q qVar = new q(pVarD, this.f17648e, this.f17647d, this.f17649f);
            materialCalendarGridView.setNumColumns(pVarD.f17635d);
            materialCalendarGridView.setAdapter((ListAdapter) qVar);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().q(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @NonNull
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public b s(@NonNull ViewGroup viewGroup, int i11) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(xr.i.f87993q, viewGroup, false);
        if (!m.G(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.r(-1, this.f17651h));
        return new b(linearLayout, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.f17647d.y();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public long f(int i11) {
        return this.f17647d.A().D(i11).C();
    }
}
