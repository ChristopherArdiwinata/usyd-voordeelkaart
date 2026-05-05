package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.preference.Preference;
import d7.k;
import o9.c;
import o9.f;
import o9.g;

/* JADX INFO: loaded from: classes3.dex */
public class EditTextPreference extends DialogPreference {

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private String f7847s1;

    public static final class a implements Preference.b<EditTextPreference> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static a f7848a;

        private a() {
        }

        @NonNull
        public static a b() {
            if (f7848a == null) {
                f7848a = new a();
            }
            return f7848a;
        }

        @Override // androidx.preference.Preference.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public CharSequence a(@NonNull EditTextPreference editTextPreference) {
            return TextUtils.isEmpty(editTextPreference.K()) ? editTextPreference.c().getString(f.f57020a) : editTextPreference.K();
        }
    }

    public EditTextPreference(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f57068v, i11, i12);
        int i13 = g.f57070w;
        if (k.b(typedArrayObtainStyledAttributes, i13, i13, false)) {
            G(a.b());
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public boolean H() {
        return TextUtils.isEmpty(this.f7847s1) || super.H();
    }

    public String K() {
        return this.f7847s1;
    }

    @Override // androidx.preference.Preference
    protected Object y(@NonNull TypedArray typedArray, int i11) {
        return typedArray.getString(i11);
    }

    public EditTextPreference(@NonNull Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public EditTextPreference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k.a(context, c.f57011d, R.attr.editTextPreferenceStyle));
    }
}
