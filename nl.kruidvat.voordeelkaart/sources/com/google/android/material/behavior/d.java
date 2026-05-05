package com.google.android.material.behavior;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: HideViewOnScrollDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class d {
    d() {
    }

    abstract <V extends View> int a(@NonNull V v11, @NonNull ViewGroup.MarginLayoutParams marginLayoutParams);

    abstract int b();

    abstract int c();

    abstract <V extends View> ViewPropertyAnimator d(@NonNull V v11, int i11);

    abstract <V extends View> void e(@NonNull V v11, int i11);
}
