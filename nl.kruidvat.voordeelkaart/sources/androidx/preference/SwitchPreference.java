package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.Switch;
import androidx.annotation.NonNull;
import d7.k;
import o9.c;
import o9.g;

/* JADX INFO: loaded from: classes3.dex */
public class SwitchPreference extends TwoStatePreference {

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private final a f7888d1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private CharSequence f7889s1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private CharSequence f7890x1;

    private class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (SwitchPreference.this.a(Boolean.valueOf(z11))) {
                SwitchPreference.this.L(z11);
            } else {
                compoundButton.setChecked(!z11);
            }
        }
    }

    public SwitchPreference(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f7888d1 = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.J0, i11, i12);
        O(k.o(typedArrayObtainStyledAttributes, g.R0, g.K0));
        N(k.o(typedArrayObtainStyledAttributes, g.Q0, g.L0));
        R(k.o(typedArrayObtainStyledAttributes, g.T0, g.N0));
        Q(k.o(typedArrayObtainStyledAttributes, g.S0, g.O0));
        M(k.b(typedArrayObtainStyledAttributes, g.P0, g.M0, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void S(View view) {
        boolean z11 = view instanceof Switch;
        if (z11) {
            ((Switch) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.N);
        }
        if (z11) {
            Switch r42 = (Switch) view;
            r42.setTextOn(this.f7889s1);
            r42.setTextOff(this.f7890x1);
            r42.setOnCheckedChangeListener(this.f7888d1);
        }
    }

    private void T(View view) {
        if (((AccessibilityManager) c().getSystemService("accessibility")).isEnabled()) {
            S(view.findViewById(R.id.switch_widget));
            P(view.findViewById(R.id.summary));
        }
    }

    @Override // androidx.preference.Preference
    protected void C(@NonNull View view) {
        super.C(view);
        T(view);
    }

    public void Q(CharSequence charSequence) {
        this.f7890x1 = charSequence;
        u();
    }

    public void R(CharSequence charSequence) {
        this.f7889s1 = charSequence;
        u();
    }

    public SwitchPreference(@NonNull Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public SwitchPreference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k.a(context, c.f57017j, R.attr.switchPreferenceStyle));
    }
}
