package fl;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import na.b;

/* JADX INFO: compiled from: TwintViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f30505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f30506b;

    private a(@NonNull View view, @NonNull SwitchCompat switchCompat) {
        this.f30505a = view;
        this.f30506b = switchCompat;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i11 = al.a.f2425a;
        SwitchCompat switchCompat = (SwitchCompat) b.a(view, i11);
        if (switchCompat != null) {
            return new a(view, switchCompat);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static a b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(al.b.f2426a, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f30505a;
    }
}
