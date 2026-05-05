package androidx.appcompat.app;

import android.app.Dialog;
import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AppCompatDialogFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class o extends androidx.fragment.app.o {
    @Override // androidx.fragment.app.o
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        return new n(getContext(), getTheme());
    }

    @Override // androidx.fragment.app.o
    public void setupDialog(@NonNull Dialog dialog, int i11) {
        if (!(dialog instanceof n)) {
            super.setupDialog(dialog, i11);
            return;
        }
        n nVar = (n) dialog;
        if (i11 != 1 && i11 != 2) {
            if (i11 != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        nVar.h(1);
    }
}
