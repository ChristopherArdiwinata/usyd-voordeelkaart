package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: FadeThroughUpdateListener.java */
/* JADX INFO: loaded from: classes4.dex */
public class g implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f17917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f17918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f17919c = new float[2];

    public g(View view, View view2) {
        this.f17917a = view;
        this.f17918b = view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
        h.a(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f17919c);
        View view = this.f17917a;
        if (view != null) {
            view.setAlpha(this.f17919c[0]);
        }
        View view2 = this.f17918b;
        if (view2 != null) {
            view2.setAlpha(this.f17919c[1]);
        }
    }
}
