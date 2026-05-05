package com.google.android.material.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

/* JADX INFO: compiled from: VisibilityAwareImageButton.java */
/* JADX INFO: loaded from: classes4.dex */
public class a0 extends ImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17860a;

    public a0(Context context) {
        this(context, null);
    }

    public final void b(int i11, boolean z11) {
        super.setVisibility(i11);
        if (z11) {
            this.f17860a = i11;
        }
    }

    public final int getUserSetVisibility() {
        return this.f17860a;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i11) {
        b(i11, true);
    }

    public a0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public a0(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f17860a = getVisibility();
    }
}
