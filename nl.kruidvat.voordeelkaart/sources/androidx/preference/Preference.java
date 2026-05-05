package androidx.preference;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import d7.k;
import java.util.List;
import o9.c;
import o9.e;
import o9.g;

/* JADX INFO: loaded from: classes3.dex */
public class Preference implements Comparable<Preference> {
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private int E;
    private int F;
    private List<Preference> H;
    private b L;
    private final View.OnClickListener M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final Context f7856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f7859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f7860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f7861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f7862g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Intent f7863h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f7864i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f7865j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f7866k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f7867l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f7868m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Object f7869n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f7870o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f7871p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f7872q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f7873r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f7874x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f7875y;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Preference.this.C(view);
        }
    }

    public interface b<T extends Preference> {
        CharSequence a(@NonNull T t11);
    }

    public Preference(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        this.f7857b = Integer.MAX_VALUE;
        this.f7858c = 0;
        this.f7865j = true;
        this.f7866k = true;
        this.f7867l = true;
        this.f7870o = true;
        this.f7871p = true;
        this.f7872q = true;
        this.f7873r = true;
        this.f7874x = true;
        this.A = true;
        this.D = true;
        int i13 = e.f57019a;
        this.E = i13;
        this.M = new a();
        this.f7856a = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.I, i11, i12);
        this.f7861f = k.n(typedArrayObtainStyledAttributes, g.f57039g0, g.J, 0);
        this.f7862g = k.o(typedArrayObtainStyledAttributes, g.f57045j0, g.P);
        this.f7859d = k.p(typedArrayObtainStyledAttributes, g.f57061r0, g.N);
        this.f7860e = k.p(typedArrayObtainStyledAttributes, g.f57059q0, g.Q);
        this.f7857b = k.d(typedArrayObtainStyledAttributes, g.f57049l0, g.R, Integer.MAX_VALUE);
        this.f7864i = k.o(typedArrayObtainStyledAttributes, g.f57037f0, g.W);
        this.E = k.n(typedArrayObtainStyledAttributes, g.f57047k0, g.M, i13);
        this.F = k.n(typedArrayObtainStyledAttributes, g.f57063s0, g.S, 0);
        this.f7865j = k.b(typedArrayObtainStyledAttributes, g.f57034e0, g.L, true);
        this.f7866k = k.b(typedArrayObtainStyledAttributes, g.f57053n0, g.O, true);
        this.f7867l = k.b(typedArrayObtainStyledAttributes, g.f57051m0, g.K, true);
        this.f7868m = k.o(typedArrayObtainStyledAttributes, g.f57028c0, g.T);
        int i14 = g.Z;
        this.f7873r = k.b(typedArrayObtainStyledAttributes, i14, i14, this.f7866k);
        int i15 = g.f57022a0;
        this.f7874x = k.b(typedArrayObtainStyledAttributes, i15, i15, this.f7866k);
        int i16 = g.f57025b0;
        if (typedArrayObtainStyledAttributes.hasValue(i16)) {
            this.f7869n = y(typedArrayObtainStyledAttributes, i16);
        } else {
            int i17 = g.U;
            if (typedArrayObtainStyledAttributes.hasValue(i17)) {
                this.f7869n = y(typedArrayObtainStyledAttributes, i17);
            }
        }
        this.D = k.b(typedArrayObtainStyledAttributes, g.f57055o0, g.V, true);
        int i18 = g.f57057p0;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i18);
        this.f7875y = zHasValue;
        if (zHasValue) {
            this.A = k.b(typedArrayObtainStyledAttributes, i18, g.X, true);
        }
        this.B = k.b(typedArrayObtainStyledAttributes, g.f57041h0, g.Y, false);
        int i19 = g.f57043i0;
        this.f7872q = k.b(typedArrayObtainStyledAttributes, i19, i19, true);
        int i21 = g.f57031d0;
        this.C = k.b(typedArrayObtainStyledAttributes, i21, i21, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void B() {
        if (s() && t()) {
            w();
            n();
            if (this.f7863h != null) {
                c().startActivity(this.f7863h);
            }
        }
    }

    protected void C(@NonNull View view) {
        B();
    }

    protected boolean D(boolean z11) {
        if (!J()) {
            return false;
        }
        if (z11 == j(!z11)) {
            return true;
        }
        m();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    protected boolean E(int i11) {
        if (!J()) {
            return false;
        }
        if (i11 == k(~i11)) {
            return true;
        }
        m();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    protected boolean F(String str) {
        if (!J()) {
            return false;
        }
        Object obj = null;
        if (TextUtils.equals(str, l(null))) {
            return true;
        }
        m();
        obj.getClass();
        throw null;
    }

    public final void G(b bVar) {
        this.L = bVar;
        u();
    }

    public boolean H() {
        return !s();
    }

    protected boolean J() {
        return false;
    }

    public boolean a(Object obj) {
        return true;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull Preference preference) {
        int i11 = this.f7857b;
        int i12 = preference.f7857b;
        if (i11 != i12) {
            return i11 - i12;
        }
        CharSequence charSequence = this.f7859d;
        CharSequence charSequence2 = preference.f7859d;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference.f7859d.toString());
    }

    @NonNull
    public Context c() {
        return this.f7856a;
    }

    @NonNull
    StringBuilder d() {
        StringBuilder sb2 = new StringBuilder();
        CharSequence charSequenceQ = q();
        if (!TextUtils.isEmpty(charSequenceQ)) {
            sb2.append(charSequenceQ);
            sb2.append(' ');
        }
        CharSequence charSequenceO = o();
        if (!TextUtils.isEmpty(charSequenceO)) {
            sb2.append(charSequenceO);
            sb2.append(' ');
        }
        if (sb2.length() > 0) {
            sb2.setLength(sb2.length() - 1);
        }
        return sb2;
    }

    public String h() {
        return this.f7864i;
    }

    public Intent i() {
        return this.f7863h;
    }

    protected boolean j(boolean z11) {
        if (!J()) {
            return z11;
        }
        m();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    protected int k(int i11) {
        if (!J()) {
            return i11;
        }
        m();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    protected String l(String str) {
        if (!J()) {
            return str;
        }
        m();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    public o9.a m() {
        return null;
    }

    public o9.b n() {
        return null;
    }

    public CharSequence o() {
        return p() != null ? p().a(this) : this.f7860e;
    }

    public final b p() {
        return this.L;
    }

    public CharSequence q() {
        return this.f7859d;
    }

    public boolean r() {
        return !TextUtils.isEmpty(this.f7862g);
    }

    public boolean s() {
        return this.f7865j && this.f7870o && this.f7871p;
    }

    public boolean t() {
        return this.f7866k;
    }

    @NonNull
    public String toString() {
        return d().toString();
    }

    public void v(boolean z11) {
        List<Preference> list = this.H;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            list.get(i11).x(this, z11);
        }
    }

    public void x(@NonNull Preference preference, boolean z11) {
        if (this.f7870o == z11) {
            this.f7870o = !z11;
            v(H());
            u();
        }
    }

    protected Object y(@NonNull TypedArray typedArray, int i11) {
        return null;
    }

    public void z(@NonNull Preference preference, boolean z11) {
        if (this.f7871p == z11) {
            this.f7871p = !z11;
            v(H());
            u();
        }
    }

    protected void u() {
    }

    protected void w() {
    }

    public Preference(@NonNull Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public Preference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k.a(context, c.f57014g, R.attr.preferenceStyle));
    }
}
