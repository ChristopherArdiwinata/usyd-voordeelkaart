package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import d7.k;
import o9.c;
import o9.g;

/* JADX INFO: loaded from: classes3.dex */
public class CheckBoxPreference extends TwoStatePreference {

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private final a f7841d1;

    private class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (CheckBoxPreference.this.a(Boolean.valueOf(z11))) {
                CheckBoxPreference.this.L(z11);
            } else {
                compoundButton.setChecked(!z11);
            }
        }
    }

    public CheckBoxPreference(@NonNull Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Q(View view) {
        boolean z11 = view instanceof CompoundButton;
        if (z11) {
            ((CompoundButton) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.N);
        }
        if (z11) {
            ((CompoundButton) view).setOnCheckedChangeListener(this.f7841d1);
        }
    }

    private void R(@NonNull View view) {
        if (((AccessibilityManager) c().getSystemService("accessibility")).isEnabled()) {
            Q(view.findViewById(R.id.checkbox));
            P(view.findViewById(R.id.summary));
        }
    }

    @Override // androidx.preference.Preference
    protected void C(@NonNull View view) {
        super.C(view);
        R(view);
    }

    public CheckBoxPreference(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f7841d1 = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f57024b, i11, i12);
        O(k.o(typedArrayObtainStyledAttributes, g.f57040h, g.f57027c));
        N(k.o(typedArrayObtainStyledAttributes, g.f57038g, g.f57030d));
        M(k.b(typedArrayObtainStyledAttributes, g.f57036f, g.f57033e, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public CheckBoxPreference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k.a(context, c.f57008a, R.attr.checkBoxPreferenceStyle));
    }
}
