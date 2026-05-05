package ye;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import xe.f;
import xe.g;

/* JADX INFO: compiled from: CashAppPayViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f90746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f90747b;

    private b(@NonNull View view, @NonNull SwitchCompat switchCompat) {
        this.f90746a = view;
        this.f90747b = switchCompat;
    }

    @NonNull
    public static b a(@NonNull View view) {
        int i11 = f.f87340b;
        SwitchCompat switchCompat = (SwitchCompat) na.b.a(view, i11);
        if (switchCompat != null) {
            return new b(view, switchCompat);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static b b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(g.f87342b, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f90746a;
    }
}
