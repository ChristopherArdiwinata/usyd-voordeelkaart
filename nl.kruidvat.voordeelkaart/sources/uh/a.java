package uh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import th.c;

/* JADX INFO: compiled from: IssuerListRecyclerViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f76171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f76172b;

    private a(@NonNull View view, @NonNull RecyclerView recyclerView) {
        this.f76171a = view;
        this.f76172b = recyclerView;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i11 = th.b.f73779a;
        RecyclerView recyclerView = (RecyclerView) na.b.a(view, i11);
        if (recyclerView != null) {
            return new a(view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static a b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(c.f73781a, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f76171a;
    }
}
