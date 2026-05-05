package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.NonNull;
import d7.k;
import f2.l1;
import java.util.ArrayList;
import java.util.List;
import o9.g;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PreferenceGroup extends Preference {
    final l1<String, Long> N;
    private final Handler Q;
    private final List<Preference> X;
    private boolean Y;
    private int Z;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private boolean f7877d1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private int f7878s1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private final Runnable f7879x1;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                PreferenceGroup.this.N.clear();
            }
        }
    }

    public PreferenceGroup(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.N = new l1<>();
        this.Q = new Handler(Looper.getMainLooper());
        this.Y = true;
        this.Z = 0;
        this.f7877d1 = false;
        this.f7878s1 = Integer.MAX_VALUE;
        this.f7879x1 = new a();
        this.X = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f57069v0, i11, i12);
        int i13 = g.f57073x0;
        this.Y = k.b(typedArrayObtainStyledAttributes, i13, i13, true);
        int i14 = g.f57071w0;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            M(k.d(typedArrayObtainStyledAttributes, i14, i14, Integer.MAX_VALUE));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @NonNull
    public Preference K(int i11) {
        return this.X.get(i11);
    }

    public int L() {
        return this.X.size();
    }

    public void M(int i11) {
        if (i11 != Integer.MAX_VALUE && !r()) {
            Log.e("PreferenceGroup", getClass().getSimpleName() + " should have a key defined if it contains an expandable preference");
        }
        this.f7878s1 = i11;
    }

    @Override // androidx.preference.Preference
    public void v(boolean z11) {
        super.v(z11);
        int iL = L();
        for (int i11 = 0; i11 < iL; i11++) {
            K(i11).z(this, z11);
        }
    }

    public PreferenceGroup(@NonNull Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public PreferenceGroup(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
