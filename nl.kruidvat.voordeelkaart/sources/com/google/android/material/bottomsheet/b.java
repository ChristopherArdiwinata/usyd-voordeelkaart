package com.google.android.material.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.app.o;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: BottomSheetDialogFragment.java */
/* JADX INFO: loaded from: classes4.dex */
public class b extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f17293a;

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        if (this.f17293a) {
            super.dismissAllowingStateLoss();
        } else {
            super.dismiss();
        }
    }

    private void v(@NonNull BottomSheetBehavior<?> bottomSheetBehavior, boolean z11) {
        this.f17293a = z11;
        if (bottomSheetBehavior.u0() == 5) {
            u();
            return;
        }
        if (getDialog() instanceof com.google.android.material.bottomsheet.a) {
            ((com.google.android.material.bottomsheet.a) getDialog()).q();
        }
        bottomSheetBehavior.c0(new C0249b());
        bottomSheetBehavior.Z0(5);
    }

    private boolean w(boolean z11) {
        Dialog dialog = getDialog();
        if (!(dialog instanceof com.google.android.material.bottomsheet.a)) {
            return false;
        }
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialog;
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorN = aVar.n();
        if (!bottomSheetBehaviorN.A0() || !aVar.o()) {
            return false;
        }
        v(bottomSheetBehaviorN, z11);
        return true;
    }

    @Override // androidx.fragment.app.o
    public void dismiss() {
        if (w(false)) {
            return;
        }
        super.dismiss();
    }

    @Override // androidx.fragment.app.o
    public void dismissAllowingStateLoss() {
        if (w(true)) {
            return;
        }
        super.dismissAllowingStateLoss();
    }

    @Override // androidx.appcompat.app.o, androidx.fragment.app.o
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        return new com.google.android.material.bottomsheet.a(getContext(), getTheme());
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BottomSheetDialogFragment.java */
    private class C0249b extends BottomSheetBehavior.g {
        private C0249b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void c(@NonNull View view, int i11) {
            if (i11 == 5) {
                b.this.u();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void b(@NonNull View view, float f11) {
        }
    }
}
