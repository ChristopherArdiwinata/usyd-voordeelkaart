package com.google.android.material.textfield;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: compiled from: EndIconDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TextInputLayout f18459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final r f18460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Context f18461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final CheckableImageButton f18462d;

    s(@NonNull r rVar) {
        this.f18459a = rVar.f18432a;
        this.f18460b = rVar;
        this.f18461c = rVar.getContext();
        this.f18462d = rVar.r();
    }

    int c() {
        return 0;
    }

    int d() {
        return 0;
    }

    View.OnFocusChangeListener e() {
        return null;
    }

    View.OnClickListener f() {
        return null;
    }

    View.OnFocusChangeListener g() {
        return null;
    }

    AccessibilityManager.TouchExplorationStateChangeListener h() {
        return null;
    }

    boolean i(int i11) {
        return true;
    }

    boolean j() {
        return false;
    }

    boolean k() {
        return false;
    }

    boolean l() {
        return false;
    }

    boolean m() {
        return false;
    }

    final void r() {
        this.f18460b.L(false);
    }

    boolean t() {
        return false;
    }

    void s() {
    }

    void u() {
    }

    void a(Editable editable) {
    }

    void n(EditText editText) {
    }

    void q(boolean z11) {
    }

    void o(View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
    }

    void p(View view, @NonNull AccessibilityEvent accessibilityEvent) {
    }

    void b(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
