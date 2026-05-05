package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: InsetsAnimationCallback.java */
/* JADX INFO: loaded from: classes4.dex */
class c extends WindowInsetsAnimationCompat.Callback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f17295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f17298f;

    public c(View view) {
        super(0);
        this.f17298f = new int[2];
        this.f17295c = view;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public void b(@NonNull WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        this.f17295c.setTranslationY(0.0f);
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public void c(@NonNull WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        this.f17295c.getLocationOnScreen(this.f17298f);
        this.f17296d = this.f17298f[1];
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    @NonNull
    public WindowInsetsCompat d(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull List<WindowInsetsAnimationCompat> list) {
        Iterator<WindowInsetsAnimationCompat> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if ((it.next().d() & WindowInsetsCompat.p.d()) != 0) {
                this.f17295c.setTranslationY(yr.b.c(this.f17297e, 0, r0.c()));
                break;
            }
        }
        return windowInsetsCompat;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    @NonNull
    public WindowInsetsAnimationCompat.a e(@NonNull WindowInsetsAnimationCompat windowInsetsAnimationCompat, @NonNull WindowInsetsAnimationCompat.a aVar) {
        this.f17295c.getLocationOnScreen(this.f17298f);
        int i11 = this.f17296d - this.f17298f[1];
        this.f17297e = i11;
        this.f17295c.setTranslationY(i11);
        return aVar;
    }
}
