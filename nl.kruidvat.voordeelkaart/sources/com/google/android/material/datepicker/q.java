package com.google.android.material.datepicker;

import android.content.Context;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: MonthAdapter.java */
/* JADX INFO: loaded from: classes4.dex */
class q extends BaseAdapter {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f17639g = w.i().getMaximum(4);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f17640h = (w.i().getMaximum(5) + w.i().getMaximum(7)) - 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final p f17641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final d<?> f17642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Collection<Long> f17643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    c f17644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final a f17645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final g f17646f;

    q(p pVar, d<?> dVar, a aVar, g gVar) {
        this.f17641a = pVar;
        this.f17642b = dVar;
        this.f17645e = aVar;
        this.f17646f = gVar;
        this.f17643c = dVar.U();
    }

    private String c(Context context, long j11) {
        return e.a(context, j11, l(j11), k(j11), g(j11));
    }

    private void f(Context context) {
        if (this.f17644d == null) {
            this.f17644d = new c(context);
        }
    }

    private boolean j(long j11) {
        Iterator<Long> it = this.f17642b.U().iterator();
        while (it.hasNext()) {
            if (w.a(j11) == w.a(it.next().longValue())) {
                return true;
            }
        }
        return false;
    }

    private boolean l(long j11) {
        return w.g().getTimeInMillis() == j11;
    }

    private void o(TextView textView, long j11, int i11) {
        boolean zJ;
        b bVar;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        String strC = c(context, j11);
        textView.setContentDescription(strC);
        boolean zT = this.f17645e.s().t(j11);
        if (zT) {
            textView.setEnabled(true);
            zJ = j(j11);
            textView.setSelected(zJ);
            bVar = zJ ? this.f17644d.f17549b : l(j11) ? this.f17644d.f17550c : this.f17644d.f17548a;
        } else {
            zJ = false;
            textView.setEnabled(false);
            bVar = this.f17644d.f17554g;
        }
        boolean z11 = zJ;
        g gVar = this.f17646f;
        if (gVar == null || i11 == -1) {
            bVar.d(textView);
            return;
        }
        p pVar = this.f17641a;
        int i12 = pVar.f17634c;
        int i13 = pVar.f17633b;
        bVar.e(textView, gVar.a(context, i12, i13, i11, zT, z11), this.f17646f.s(context, i12, i13, i11, zT, z11));
        textView.setCompoundDrawables(this.f17646f.f(context, i12, i13, i11, zT, z11), this.f17646f.i(context, i12, i13, i11, zT, z11), this.f17646f.g(context, i12, i13, i11, zT, z11), this.f17646f.e(context, i12, i13, i11, zT, z11));
        textView.setContentDescription(this.f17646f.k(context, i12, i13, i11, zT, z11, strC));
    }

    private void p(MaterialCalendarGridView materialCalendarGridView, long j11) {
        if (p.k(j11).equals(this.f17641a)) {
            int iY = this.f17641a.y(j11);
            o((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().a(iY) - materialCalendarGridView.getFirstVisiblePosition()), j11, iY);
        }
    }

    int a(int i11) {
        return b() + (i11 - 1);
    }

    int b() {
        return this.f17641a.u(this.f17645e.w());
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i11) {
        if (i11 < b() || i11 > m()) {
            return null;
        }
        return Long.valueOf(this.f17641a.w(n(i11)));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0054  */
    @Override // android.widget.Adapter
    @androidx.annotation.NonNull
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.widget.TextView getView(int r6, android.view.View r7, @androidx.annotation.NonNull android.view.ViewGroup r8) {
        /*
            r5 = this;
            android.content.Context r0 = r8.getContext()
            r5.f(r0)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            if (r7 != 0) goto L1e
            android.content.Context r7 = r8.getContext()
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            int r0 = xr.i.f87990n
            android.view.View r7 = r7.inflate(r0, r8, r1)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
        L1e:
            int r7 = r5.b()
            int r7 = r6 - r7
            if (r7 < 0) goto L54
            com.google.android.material.datepicker.p r8 = r5.f17641a
            int r2 = r8.f17636e
            if (r7 < r2) goto L2d
            goto L54
        L2d:
            r2 = 1
            int r7 = r7 + r2
            r0.setTag(r8)
            android.content.res.Resources r8 = r0.getResources()
            android.content.res.Configuration r8 = r8.getConfiguration()
            java.util.Locale r8 = r8.locale
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "%d"
            java.lang.String r8 = java.lang.String.format(r8, r4, r3)
            r0.setText(r8)
            r0.setVisibility(r1)
            r0.setEnabled(r2)
            goto L5d
        L54:
            r7 = 8
            r0.setVisibility(r7)
            r0.setEnabled(r1)
            r7 = -1
        L5d:
            java.lang.Long r6 = r5.getItem(r6)
            if (r6 != 0) goto L64
            return r0
        L64:
            long r1 = r6.longValue()
            r5.o(r0, r1, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.q.getView(int, android.view.View, android.view.ViewGroup):android.widget.TextView");
    }

    boolean g(long j11) {
        Iterator<n7.c<Long, Long>> it = this.f17642b.G().iterator();
        while (it.hasNext()) {
            Long l11 = it.next().f51499b;
            if (l11 != null && l11.longValue() == j11) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return f17640h;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return i11 / this.f17641a.f17635d;
    }

    boolean h(int i11) {
        return i11 % this.f17641a.f17635d == 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    boolean i(int i11) {
        return (i11 + 1) % this.f17641a.f17635d == 0;
    }

    boolean k(long j11) {
        Iterator<n7.c<Long, Long>> it = this.f17642b.G().iterator();
        while (it.hasNext()) {
            Long l11 = it.next().f51498a;
            if (l11 != null && l11.longValue() == j11) {
                return true;
            }
        }
        return false;
    }

    int m() {
        return (b() + this.f17641a.f17636e) - 1;
    }

    int n(int i11) {
        return (i11 - b()) + 1;
    }

    public void q(MaterialCalendarGridView materialCalendarGridView) {
        Iterator<Long> it = this.f17643c.iterator();
        while (it.hasNext()) {
            p(materialCalendarGridView, it.next().longValue());
        }
        d<?> dVar = this.f17642b;
        if (dVar != null) {
            Iterator<Long> it2 = dVar.U().iterator();
            while (it2.hasNext()) {
                p(materialCalendarGridView, it2.next().longValue());
            }
            this.f17643c = this.f17642b.U();
        }
    }

    boolean r(int i11) {
        return i11 >= b() && i11 <= m();
    }
}
