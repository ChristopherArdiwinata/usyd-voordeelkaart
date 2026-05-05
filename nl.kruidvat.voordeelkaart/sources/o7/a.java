package o7;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* JADX INFO: compiled from: AccessibilityClickableSpanCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f56804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AccessibilityNodeInfoCompat f56805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f56806c;

    public a(int i11, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, int i12) {
        this.f56804a = i11;
        this.f56805b = accessibilityNodeInfoCompat;
        this.f56806c = i12;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f56804a);
        this.f56805b.i0(this.f56806c, bundle);
    }
}
