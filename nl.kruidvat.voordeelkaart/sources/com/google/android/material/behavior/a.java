package com.google.android.material.behavior;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: HideBottomViewOnScrollDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
final class a extends d {
    a() {
    }

    @Override // com.google.android.material.behavior.d
    <V extends View> int a(@NonNull V v11, @NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
        return v11.getMeasuredHeight() + marginLayoutParams.bottomMargin;
    }

    @Override // com.google.android.material.behavior.d
    int b() {
        return 0;
    }

    @Override // com.google.android.material.behavior.d
    int c() {
        return 1;
    }

    @Override // com.google.android.material.behavior.d
    <V extends View> ViewPropertyAnimator d(@NonNull V v11, int i11) {
        return v11.animate().translationY(i11);
    }

    @Override // com.google.android.material.behavior.d
    <V extends View> void e(@NonNull V v11, int i11) {
        v11.setTranslationY(i11);
    }
}
