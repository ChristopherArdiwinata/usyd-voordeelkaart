package hq;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.o;
import kq.q;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class f extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Dialog f35642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DialogInterface.OnCancelListener f35643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Dialog f35644c;

    @NonNull
    public static f t(@NonNull Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        f fVar = new f();
        Dialog dialog2 = (Dialog) q.m(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        fVar.f35642a = dialog2;
        if (onCancelListener != null) {
            fVar.f35643b = onCancelListener;
        }
        return fVar;
    }

    @Override // androidx.fragment.app.o, android.content.DialogInterface.OnCancelListener
    public void onCancel(@NonNull DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f35643b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.o
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f35642a;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f35644c == null) {
            this.f35644c = new AlertDialog.Builder((Context) q.l(getContext())).create();
        }
        return this.f35644c;
    }

    @Override // androidx.fragment.app.o
    public void show(@NonNull FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
