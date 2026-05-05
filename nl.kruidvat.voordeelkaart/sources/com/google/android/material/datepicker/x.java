package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.i;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: YearGridAdapter.java */
/* JADX INFO: loaded from: classes4.dex */
class x extends RecyclerView.h<b> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i<?> f17662d;

    /* JADX INFO: compiled from: YearGridAdapter.java */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f17663a;

        a(int i11) {
            this.f17663a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            x.this.f17662d.Q(x.this.f17662d.G().k(p.i(this.f17663a, x.this.f17662d.I().f17633b)));
            x.this.f17662d.R(i.l.DAY);
            x.this.f17662d.P();
        }
    }

    /* JADX INFO: compiled from: YearGridAdapter.java */
    public static class b extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final TextView f17665u;

        b(TextView textView) {
            super(textView);
            this.f17665u = textView;
        }
    }

    x(i<?> iVar) {
        this.f17662d = iVar;
    }

    @NonNull
    private View.OnClickListener C(int i11) {
        return new a(i11);
    }

    int D(int i11) {
        return i11 - this.f17662d.G().A().f17634c;
    }

    int E(int i11) {
        return this.f17662d.G().A().f17634c + i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void q(@NonNull b bVar, int i11) {
        int iE = E(i11);
        bVar.f17665u.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iE)));
        TextView textView = bVar.f17665u;
        textView.setContentDescription(e.e(textView.getContext(), iE));
        c cVarH = this.f17662d.H();
        Calendar calendarG = w.g();
        com.google.android.material.datepicker.b bVar2 = calendarG.get(1) == iE ? cVarH.f17553f : cVarH.f17551d;
        Iterator<Long> it = this.f17662d.J().U().iterator();
        while (it.hasNext()) {
            calendarG.setTimeInMillis(it.next().longValue());
            if (calendarG.get(1) == iE) {
                bVar2 = cVarH.f17552e;
            }
        }
        bVar2.d(bVar.f17665u);
        bVar.f17665u.setSelected(bVar2 == cVarH.f17552e);
        bVar.f17665u.setOnClickListener(C(iE));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @NonNull
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public b s(@NonNull ViewGroup viewGroup, int i11) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(xr.i.f87995s, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.f17662d.G().C();
    }
}
