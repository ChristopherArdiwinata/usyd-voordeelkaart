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
import androidx.appcompat.widget.SwitchCompat;
import d7.k;
import o9.c;
import o9.d;
import o9.g;

/* JADX INFO: loaded from: classes3.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private final a f7892d1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private CharSequence f7893s1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private CharSequence f7894x1;

    private class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (SwitchPreferenceCompat.this.a(Boolean.valueOf(z11))) {
                SwitchPreferenceCompat.this.L(z11);
            } else {
                compoundButton.setChecked(!z11);
            }
        }
    }

    public SwitchPreferenceCompat(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f7892d1 = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.U0, i11, i12);
        O(k.o(typedArrayObtainStyledAttributes, g.f57029c1, g.V0));
        N(k.o(typedArrayObtainStyledAttributes, g.f57026b1, g.W0));
        R(k.o(typedArrayObtainStyledAttributes, g.f57035e1, g.Y0));
        Q(k.o(typedArrayObtainStyledAttributes, g.f57032d1, g.Z0));
        M(k.b(typedArrayObtainStyledAttributes, g.f57023a1, g.X0, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void S(View view) {
        boolean z11 = view instanceof SwitchCompat;
        if (z11) {
            ((SwitchCompat) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.N);
        }
        if (z11) {
            SwitchCompat switchCompat = (SwitchCompat) view;
            switchCompat.setTextOn(this.f7893s1);
            switchCompat.setTextOff(this.f7894x1);
            switchCompat.setOnCheckedChangeListener(this.f7892d1);
        }
    }

    private void T(View view) {
        if (((AccessibilityManager) c().getSystemService("accessibility")).isEnabled()) {
            S(view.findViewById(d.f57018a));
            P(view.findViewById(R.id.summary));
        }
    }

    @Override // androidx.preference.Preference
    protected void C(@NonNull View view) {
        super.C(view);
        T(view);
    }

    public void Q(CharSequence charSequence) {
        this.f7894x1 = charSequence;
        u();
    }

    public void R(CharSequence charSequence) {
        this.f7893s1 = charSequence;
        u();
    }

    public SwitchPreferenceCompat(@NonNull Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public SwitchPreferenceCompat(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.f57016i);
    }
}
