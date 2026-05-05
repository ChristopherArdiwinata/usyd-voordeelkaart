package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ReversableAnimatedValueInterpolator.java */
/* JADX INFO: loaded from: classes4.dex */
public class s implements TimeInterpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimeInterpolator f17932a;

    public s(@NonNull TimeInterpolator timeInterpolator) {
        this.f17932a = timeInterpolator;
    }

    @NonNull
    public static TimeInterpolator a(boolean z11, @NonNull TimeInterpolator timeInterpolator) {
        return z11 ? timeInterpolator : new s(timeInterpolator);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f11) {
        return 1.0f - this.f17932a.getInterpolation(f11);
    }
}
