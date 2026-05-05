package androidx.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import d7.k;
import o9.c;

/* JADX INFO: loaded from: classes3.dex */
public final class PreferenceScreen extends PreferenceGroup {

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private boolean f7881y1;

    public PreferenceScreen(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, k.a(context, c.f57013f, R.attr.preferenceScreenStyle));
        this.f7881y1 = true;
    }

    @Override // androidx.preference.Preference
    protected void w() {
        if (i() == null && h() == null && L() != 0) {
            n();
            throw null;
        }
    }
}
