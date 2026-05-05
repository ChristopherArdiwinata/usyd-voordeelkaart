package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import d7.k;
import java.util.HashSet;
import java.util.Set;
import o9.c;
import o9.g;

/* JADX INFO: loaded from: classes3.dex */
public class MultiSelectListPreference extends DialogPreference {

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private CharSequence[] f7853s1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private CharSequence[] f7854x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private Set<String> f7855y1;

    public MultiSelectListPreference(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f7855y1 = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.D, i11, i12);
        this.f7853s1 = k.q(typedArrayObtainStyledAttributes, g.G, g.E);
        this.f7854x1 = k.q(typedArrayObtainStyledAttributes, g.H, g.F);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    protected Object y(@NonNull TypedArray typedArray, int i11) {
        CharSequence[] textArray = typedArray.getTextArray(i11);
        HashSet hashSet = new HashSet();
        for (CharSequence charSequence : textArray) {
            hashSet.add(charSequence.toString());
        }
        return hashSet;
    }

    public MultiSelectListPreference(@NonNull Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public MultiSelectListPreference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k.a(context, c.f57009b, R.attr.dialogPreferenceStyle));
    }
}
