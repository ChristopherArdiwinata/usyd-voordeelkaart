package com.google.android.material.datepicker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: DaysOfWeekAdapter.java */
/* JADX INFO: loaded from: classes4.dex */
class h extends BaseAdapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f17557d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final Calendar f17558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f17560c;

    static {
        f17557d = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public h() {
        Calendar calendarI = w.i();
        this.f17558a = calendarI;
        this.f17559b = calendarI.getMaximum(7);
        this.f17560c = calendarI.getFirstDayOfWeek();
    }

    private int b(int i11) {
        int i12 = i11 + this.f17560c;
        int i13 = this.f17559b;
        return i12 > i13 ? i12 - i13 : i12;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i11) {
        if (i11 >= this.f17559b) {
            return null;
        }
        return Integer.valueOf(b(i11));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f17559b;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, @NonNull ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(xr.i.f87991o, viewGroup, false);
        }
        this.f17558a.set(7, b(i11));
        textView.setText(this.f17558a.getDisplayName(7, f17557d, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(xr.j.f88013l), this.f17558a.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public h(int i11) {
        Calendar calendarI = w.i();
        this.f17558a = calendarI;
        this.f17559b = calendarI.getMaximum(7);
        this.f17560c = i11;
    }
}
