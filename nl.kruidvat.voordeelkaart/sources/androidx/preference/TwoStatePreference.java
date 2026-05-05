package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TwoStatePreference extends Preference {
    protected boolean N;
    private CharSequence Q;
    private CharSequence X;
    private boolean Y;
    private boolean Z;

    public TwoStatePreference(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
    }

    @Override // androidx.preference.Preference
    public boolean H() {
        return (this.Z ? this.N : !this.N) || super.H();
    }

    public boolean K() {
        return this.N;
    }

    public void L(boolean z11) {
        boolean z12 = this.N != z11;
        if (z12 || !this.Y) {
            this.N = z11;
            this.Y = true;
            D(z11);
            if (z12) {
                v(H());
                u();
            }
        }
    }

    public void M(boolean z11) {
        this.Z = z11;
    }

    public void N(CharSequence charSequence) {
        this.X = charSequence;
        if (K()) {
            return;
        }
        u();
    }

    public void O(CharSequence charSequence) {
        this.Q = charSequence;
        if (K()) {
            u();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void P(android.view.View r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof android.widget.TextView
            if (r0 != 0) goto L5
            goto L4c
        L5:
            android.widget.TextView r5 = (android.widget.TextView) r5
            boolean r0 = r4.N
            r1 = 0
            if (r0 == 0) goto L1b
            java.lang.CharSequence r0 = r4.Q
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L1b
            java.lang.CharSequence r0 = r4.Q
            r5.setText(r0)
        L19:
            r0 = r1
            goto L2e
        L1b:
            boolean r0 = r4.N
            if (r0 != 0) goto L2d
            java.lang.CharSequence r0 = r4.X
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L2d
            java.lang.CharSequence r0 = r4.X
            r5.setText(r0)
            goto L19
        L2d:
            r0 = 1
        L2e:
            if (r0 == 0) goto L3e
            java.lang.CharSequence r2 = r4.o()
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L3e
            r5.setText(r2)
            r0 = r1
        L3e:
            if (r0 != 0) goto L41
            goto L43
        L41:
            r1 = 8
        L43:
            int r0 = r5.getVisibility()
            if (r1 == r0) goto L4c
            r5.setVisibility(r1)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.preference.TwoStatePreference.P(android.view.View):void");
    }

    @Override // androidx.preference.Preference
    protected void w() {
        super.w();
        boolean z11 = !K();
        if (a(Boolean.valueOf(z11))) {
            L(z11);
        }
    }

    @Override // androidx.preference.Preference
    protected Object y(@NonNull TypedArray typedArray, int i11) {
        return Boolean.valueOf(typedArray.getBoolean(i11, false));
    }

    public TwoStatePreference(@NonNull Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public TwoStatePreference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
