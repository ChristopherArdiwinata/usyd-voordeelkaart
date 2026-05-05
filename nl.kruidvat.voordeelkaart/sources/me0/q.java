package me0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.modiface.mfemakeupkit.widgets.MFEBeforeAfterMakeupView;
import com.modiface.mfemakeupkit.widgets.MFEMakeupView;
import nl.kruidvat.voordeelkaart.R;

/* JADX INFO: compiled from: ViewModifaceBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class q implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f49797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final MFEMakeupView f49798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final MFEBeforeAfterMakeupView f49799c;

    private q(@NonNull ConstraintLayout constraintLayout, @NonNull MFEMakeupView mFEMakeupView, @NonNull MFEBeforeAfterMakeupView mFEBeforeAfterMakeupView) {
        this.f49797a = constraintLayout;
        this.f49798b = mFEMakeupView;
        this.f49799c = mFEBeforeAfterMakeupView;
    }

    @NonNull
    public static q a(@NonNull View view) {
        int i11 = R.id.mainMakeupView;
        MFEMakeupView mFEMakeupView = (MFEMakeupView) na.b.a(view, R.id.mainMakeupView);
        if (mFEMakeupView != null) {
            i11 = R.id.splitMakeupView;
            MFEBeforeAfterMakeupView mFEBeforeAfterMakeupView = (MFEBeforeAfterMakeupView) na.b.a(view, R.id.splitMakeupView);
            if (mFEBeforeAfterMakeupView != null) {
                return new q((ConstraintLayout) view, mFEMakeupView, mFEBeforeAfterMakeupView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    @NonNull
    public static q d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(R.layout.view_modiface, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f49797a;
    }
}
