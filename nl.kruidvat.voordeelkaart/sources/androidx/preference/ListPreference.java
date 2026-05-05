package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.preference.Preference;
import d7.k;
import o9.c;
import o9.f;
import o9.g;

/* JADX INFO: loaded from: classes3.dex */
public class ListPreference extends DialogPreference {
    private String W1;
    private boolean X1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private CharSequence[] f7849s1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private CharSequence[] f7850x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private String f7851y1;

    public static final class a implements Preference.b<ListPreference> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static a f7852a;

        private a() {
        }

        @NonNull
        public static a b() {
            if (f7852a == null) {
                f7852a = new a();
            }
            return f7852a;
        }

        @Override // androidx.preference.Preference.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public CharSequence a(@NonNull ListPreference listPreference) {
            return TextUtils.isEmpty(listPreference.M()) ? listPreference.c().getString(f.f57020a) : listPreference.M();
        }
    }

    public ListPreference(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f57072x, i11, i12);
        this.f7849s1 = k.q(typedArrayObtainStyledAttributes, g.A, g.f57074y);
        this.f7850x1 = k.q(typedArrayObtainStyledAttributes, g.B, g.f57076z);
        int i13 = g.C;
        if (k.b(typedArrayObtainStyledAttributes, i13, i13, false)) {
            G(a.b());
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, g.I, i11, i12);
        this.W1 = k.o(typedArrayObtainStyledAttributes2, g.f57059q0, g.Q);
        typedArrayObtainStyledAttributes2.recycle();
    }

    private int P() {
        return K(this.f7851y1);
    }

    public int K(String str) {
        CharSequence[] charSequenceArr;
        if (str == null || (charSequenceArr = this.f7850x1) == null) {
            return -1;
        }
        for (int length = charSequenceArr.length - 1; length >= 0; length--) {
            if (TextUtils.equals(this.f7850x1[length].toString(), str)) {
                return length;
            }
        }
        return -1;
    }

    public CharSequence[] L() {
        return this.f7849s1;
    }

    public CharSequence M() {
        CharSequence[] charSequenceArr;
        int iP = P();
        if (iP < 0 || (charSequenceArr = this.f7849s1) == null) {
            return null;
        }
        return charSequenceArr[iP];
    }

    public CharSequence[] N() {
        return this.f7850x1;
    }

    public String O() {
        return this.f7851y1;
    }

    public void Q(String str) {
        boolean zEquals = TextUtils.equals(this.f7851y1, str);
        if (zEquals && this.X1) {
            return;
        }
        this.f7851y1 = str;
        this.X1 = true;
        F(str);
        if (zEquals) {
            return;
        }
        u();
    }

    @Override // androidx.preference.Preference
    public CharSequence o() {
        if (p() != null) {
            return p().a(this);
        }
        CharSequence charSequenceM = M();
        CharSequence charSequenceO = super.o();
        String str = this.W1;
        if (str != null) {
            if (charSequenceM == null) {
                charSequenceM = "";
            }
            String str2 = String.format(str, charSequenceM);
            if (!TextUtils.equals(str2, charSequenceO)) {
                Log.w("ListPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
                return str2;
            }
        }
        return charSequenceO;
    }

    @Override // androidx.preference.Preference
    protected Object y(@NonNull TypedArray typedArray, int i11) {
        return typedArray.getString(i11);
    }

    public ListPreference(@NonNull Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public ListPreference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k.a(context, c.f57009b, R.attr.dialogPreferenceStyle));
    }
}
