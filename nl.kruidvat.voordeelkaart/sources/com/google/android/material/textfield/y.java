package com.google.android.material.textfield;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: PasswordToggleEndIconDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
class y extends s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f18508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private EditText f18509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final View.OnClickListener f18510g;

    y(@NonNull r rVar, int i11) {
        super(rVar);
        this.f18508e = xr.f.f87922a;
        this.f18510g = new View.OnClickListener() { // from class: com.google.android.material.textfield.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                y.v(this.f18507a, view);
            }
        };
        if (i11 != 0) {
            this.f18508e = i11;
        }
    }

    public static /* synthetic */ void v(y yVar, View view) {
        EditText editText = yVar.f18509f;
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (yVar.w()) {
            yVar.f18509f.setTransformationMethod(null);
        } else {
            yVar.f18509f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        if (selectionEnd >= 0) {
            yVar.f18509f.setSelection(selectionEnd);
        }
        yVar.r();
    }

    private boolean w() {
        EditText editText = this.f18509f;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    private static boolean x(EditText editText) {
        if (editText != null) {
            return editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224;
        }
        return false;
    }

    @Override // com.google.android.material.textfield.s
    void b(CharSequence charSequence, int i11, int i12, int i13) {
        r();
    }

    @Override // com.google.android.material.textfield.s
    int c() {
        return xr.j.f88025x;
    }

    @Override // com.google.android.material.textfield.s
    int d() {
        return this.f18508e;
    }

    @Override // com.google.android.material.textfield.s
    View.OnClickListener f() {
        return this.f18510g;
    }

    @Override // com.google.android.material.textfield.s
    boolean l() {
        return true;
    }

    @Override // com.google.android.material.textfield.s
    boolean m() {
        return !w();
    }

    @Override // com.google.android.material.textfield.s
    void n(EditText editText) {
        this.f18509f = editText;
        r();
    }

    @Override // com.google.android.material.textfield.s
    void s() {
        if (x(this.f18509f)) {
            this.f18509f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    @Override // com.google.android.material.textfield.s
    void u() {
        EditText editText = this.f18509f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
