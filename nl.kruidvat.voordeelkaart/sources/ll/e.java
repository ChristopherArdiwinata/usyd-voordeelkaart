package ll;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: DefaultPayButtonViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f48507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final MaterialButton f48508b;

    private e(@NonNull View view, @NonNull MaterialButton materialButton) {
        this.f48507a = view;
        this.f48508b = materialButton;
    }

    @NonNull
    public static e a(@NonNull View view) {
        int i11 = kl.f.f44821s;
        MaterialButton materialButton = (MaterialButton) na.b.a(view, i11);
        if (materialButton != null) {
            return new e(view, materialButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static e b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(kl.g.f44839k, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f48507a;
    }
}
