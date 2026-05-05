package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.ViewCompat;

/* JADX INFO: compiled from: ViewOffsetHelper.java */
/* JADX INFO: loaded from: classes4.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f17092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f17097f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f17098g = true;

    public f(View view) {
        this.f17092a = view;
    }

    void a() {
        View view = this.f17092a;
        ViewCompat.T(view, this.f17095d - (view.getTop() - this.f17093b));
        View view2 = this.f17092a;
        ViewCompat.S(view2, this.f17096e - (view2.getLeft() - this.f17094c));
    }

    public int b() {
        return this.f17095d;
    }

    void c() {
        this.f17093b = this.f17092a.getTop();
        this.f17094c = this.f17092a.getLeft();
    }

    public boolean d(int i11) {
        if (!this.f17098g || this.f17096e == i11) {
            return false;
        }
        this.f17096e = i11;
        a();
        return true;
    }

    public boolean e(int i11) {
        if (!this.f17097f || this.f17095d == i11) {
            return false;
        }
        this.f17095d = i11;
        a();
        return true;
    }
}
