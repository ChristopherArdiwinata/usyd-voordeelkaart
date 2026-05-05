package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import d7.k;
import o9.c;
import o9.g;

/* JADX INFO: loaded from: classes3.dex */
public abstract class DialogPreference extends Preference {
    private CharSequence N;
    private CharSequence Q;
    private Drawable X;
    private CharSequence Y;
    private CharSequence Z;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private int f7843d1;

    public DialogPreference(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f57042i, i11, i12);
        String strO = k.o(typedArrayObtainStyledAttributes, g.f57062s, g.f57044j);
        this.N = strO;
        if (strO == null) {
            this.N = q();
        }
        this.Q = k.o(typedArrayObtainStyledAttributes, g.f57060r, g.f57046k);
        this.X = k.c(typedArrayObtainStyledAttributes, g.f57056p, g.f57048l);
        this.Y = k.o(typedArrayObtainStyledAttributes, g.f57066u, g.f57050m);
        this.Z = k.o(typedArrayObtainStyledAttributes, g.f57064t, g.f57052n);
        this.f7843d1 = k.n(typedArrayObtainStyledAttributes, g.f57058q, g.f57054o, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    protected void w() {
        n();
        throw null;
    }

    public DialogPreference(@NonNull Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public DialogPreference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k.a(context, c.f57009b, R.attr.dialogPreferenceStyle));
    }
}
