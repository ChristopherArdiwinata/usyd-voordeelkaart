package com.google.android.flexbox;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: FlexLine.java */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f14948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f14949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f14950g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f14951h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f14952i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f14953j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    float f14954k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f14955l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f14956m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f14958o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f14959p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f14960q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f14961r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f14944a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f14945b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f14946c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f14947d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    List<Integer> f14957n = new ArrayList();

    c() {
    }

    public int a() {
        return this.f14950g;
    }

    public int b() {
        return this.f14951h;
    }

    public int c() {
        return this.f14951h - this.f14952i;
    }

    void d(View view, int i11, int i12, int i13, int i14) {
        b bVar = (b) view.getLayoutParams();
        this.f14944a = Math.min(this.f14944a, (view.getLeft() - bVar.O()) - i11);
        this.f14945b = Math.min(this.f14945b, (view.getTop() - bVar.n()) - i12);
        this.f14946c = Math.max(this.f14946c, view.getRight() + bVar.V() + i13);
        this.f14947d = Math.max(this.f14947d, view.getBottom() + bVar.N() + i14);
    }
}
