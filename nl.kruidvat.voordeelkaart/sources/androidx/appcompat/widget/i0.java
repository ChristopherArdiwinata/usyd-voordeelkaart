package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.NonNull;
import f2.l1;
import f2.m1;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ResourceManagerInternal.java */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static i0 f3603i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakHashMap<Context, m1<ColorStateList>> f3605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l1<String, b> f3606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m1<String> f3607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WeakHashMap<Context, f2.a0<WeakReference<Drawable.ConstantState>>> f3608d = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TypedValue f3609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f3610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f3611g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final PorterDuff.Mode f3602h = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final a f3604j = new a(6);

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    private static class a extends f2.c0<Integer, PorterDuffColorFilter> {
        public a(int i11) {
            super(i11);
        }

        private static int k(int i11, PorterDuff.Mode mode) {
            return ((i11 + 31) * 31) + mode.hashCode();
        }

        PorterDuffColorFilter l(int i11, PorterDuff.Mode mode) {
            return d(Integer.valueOf(k(i11, mode)));
        }

        PorterDuffColorFilter m(int i11, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return e(Integer.valueOf(k(i11, mode)), porterDuffColorFilter);
        }
    }

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    private interface b {
        Drawable a(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, Resources.Theme theme);
    }

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    public interface c {
        Drawable a(@NonNull i0 i0Var, @NonNull Context context, int i11);

        ColorStateList b(@NonNull Context context, int i11);

        boolean c(@NonNull Context context, int i11, @NonNull Drawable drawable);

        PorterDuff.Mode d(int i11);

        boolean e(@NonNull Context context, int i11, @NonNull Drawable drawable);
    }

    private synchronized boolean a(@NonNull Context context, long j11, @NonNull Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            f2.a0<WeakReference<Drawable.ConstantState>> a0Var = this.f3608d.get(context);
            if (a0Var == null) {
                a0Var = new f2.a0<>();
                this.f3608d.put(context, a0Var);
            }
            a0Var.k(j11, new WeakReference<>(constantState));
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void b(@NonNull Context context, int i11, @NonNull ColorStateList colorStateList) {
        if (this.f3605a == null) {
            this.f3605a = new WeakHashMap<>();
        }
        m1<ColorStateList> m1Var = this.f3605a.get(context);
        if (m1Var == null) {
            m1Var = new m1<>();
            this.f3605a.put(context, m1Var);
        }
        m1Var.a(i11, colorStateList);
    }

    private void c(@NonNull Context context) {
        if (this.f3610f) {
            return;
        }
        this.f3610f = true;
        Drawable drawableI = i(context, k0.a.f42928a);
        if (drawableI == null || !p(drawableI)) {
            this.f3610f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    private static long d(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    private Drawable e(@NonNull Context context, int i11) {
        if (this.f3609e == null) {
            this.f3609e = new TypedValue();
        }
        TypedValue typedValue = this.f3609e;
        context.getResources().getValue(i11, typedValue, true);
        long jD = d(typedValue);
        Drawable drawableH = h(context, jD);
        if (drawableH != null) {
            return drawableH;
        }
        c cVar = this.f3611g;
        Drawable drawableA = cVar == null ? null : cVar.a(this, context, i11);
        if (drawableA != null) {
            drawableA.setChangingConfigurations(typedValue.changingConfigurations);
            a(context, jD, drawableA);
        }
        return drawableA;
    }

    private static PorterDuffColorFilter f(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return k(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static synchronized i0 g() {
        try {
            if (f3603i == null) {
                i0 i0Var = new i0();
                f3603i = i0Var;
                o(i0Var);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f3603i;
    }

    private synchronized Drawable h(@NonNull Context context, long j11) {
        f2.a0<WeakReference<Drawable.ConstantState>> a0Var = this.f3608d.get(context);
        if (a0Var == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> weakReferenceD = a0Var.d(j11);
        if (weakReferenceD != null) {
            Drawable.ConstantState constantState = weakReferenceD.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            a0Var.l(j11);
        }
        return null;
    }

    public static synchronized PorterDuffColorFilter k(int i11, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterL;
        a aVar = f3604j;
        porterDuffColorFilterL = aVar.l(i11, mode);
        if (porterDuffColorFilterL == null) {
            porterDuffColorFilterL = new PorterDuffColorFilter(i11, mode);
            aVar.m(i11, mode, porterDuffColorFilterL);
        }
        return porterDuffColorFilterL;
    }

    private ColorStateList m(@NonNull Context context, int i11) {
        m1<ColorStateList> m1Var;
        WeakHashMap<Context, m1<ColorStateList>> weakHashMap = this.f3605a;
        if (weakHashMap == null || (m1Var = weakHashMap.get(context)) == null) {
            return null;
        }
        return m1Var.e(i11);
    }

    private static boolean p(@NonNull Drawable drawable) {
        return (drawable instanceof androidx.vectordrawable.graphics.drawable.g) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    private Drawable q(@NonNull Context context, int i11) {
        int next;
        l1<String, b> l1Var = this.f3606b;
        if (l1Var == null || l1Var.isEmpty()) {
            return null;
        }
        m1<String> m1Var = this.f3607c;
        if (m1Var != null) {
            String strE = m1Var.e(i11);
            if ("appcompat_skip_skip".equals(strE) || (strE != null && this.f3606b.get(strE) == null)) {
                return null;
            }
        } else {
            this.f3607c = new m1<>();
        }
        if (this.f3609e == null) {
            this.f3609e = new TypedValue();
        }
        TypedValue typedValue = this.f3609e;
        Resources resources = context.getResources();
        resources.getValue(i11, typedValue, true);
        long jD = d(typedValue);
        Drawable drawableH = h(context, jD);
        if (drawableH != null) {
            return drawableH;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i11);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f3607c.a(i11, name);
                b bVar = this.f3606b.get(name);
                if (bVar != null) {
                    drawableH = bVar.a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableH != null) {
                    drawableH.setChangingConfigurations(typedValue.changingConfigurations);
                    a(context, jD, drawableH);
                }
            } catch (Exception e11) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e11);
            }
        }
        if (drawableH == null) {
            this.f3607c.a(i11, "appcompat_skip_skip");
        }
        return drawableH;
    }

    private Drawable u(@NonNull Context context, int i11, boolean z11, @NonNull Drawable drawable) {
        ColorStateList colorStateListL = l(context, i11);
        if (colorStateListL != null) {
            Drawable drawableR = f7.a.r(drawable.mutate());
            f7.a.o(drawableR, colorStateListL);
            PorterDuff.Mode modeN = n(i11);
            if (modeN != null) {
                f7.a.p(drawableR, modeN);
            }
            return drawableR;
        }
        c cVar = this.f3611g;
        if ((cVar == null || !cVar.e(context, i11, drawable)) && !w(context, i11, drawable) && z11) {
            return null;
        }
        return drawable;
    }

    static void v(Drawable drawable, q0 q0Var, int[] iArr) {
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z11 = q0Var.f3699d;
        if (z11 || q0Var.f3698c) {
            drawable.setColorFilter(f(z11 ? q0Var.f3696a : null, q0Var.f3698c ? q0Var.f3697b : f3602h, iArr));
        } else {
            drawable.clearColorFilter();
        }
    }

    public synchronized Drawable i(@NonNull Context context, int i11) {
        return j(context, i11, false);
    }

    synchronized Drawable j(@NonNull Context context, int i11, boolean z11) {
        Drawable drawableQ;
        try {
            c(context);
            drawableQ = q(context, i11);
            if (drawableQ == null) {
                drawableQ = e(context, i11);
            }
            if (drawableQ == null) {
                drawableQ = b7.a.f(context, i11);
            }
            if (drawableQ != null) {
                drawableQ = u(context, i11, z11, drawableQ);
            }
            if (drawableQ != null) {
                b0.b(drawableQ);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return drawableQ;
    }

    synchronized ColorStateList l(@NonNull Context context, int i11) {
        ColorStateList colorStateListM;
        colorStateListM = m(context, i11);
        if (colorStateListM == null) {
            c cVar = this.f3611g;
            colorStateListM = cVar == null ? null : cVar.b(context, i11);
            if (colorStateListM != null) {
                b(context, i11, colorStateListM);
            }
        }
        return colorStateListM;
    }

    PorterDuff.Mode n(int i11) {
        c cVar = this.f3611g;
        if (cVar == null) {
            return null;
        }
        return cVar.d(i11);
    }

    public synchronized void r(@NonNull Context context) {
        f2.a0<WeakReference<Drawable.ConstantState>> a0Var = this.f3608d.get(context);
        if (a0Var != null) {
            a0Var.a();
        }
    }

    synchronized Drawable s(@NonNull Context context, @NonNull c1 c1Var, int i11) {
        try {
            Drawable drawableQ = q(context, i11);
            if (drawableQ == null) {
                drawableQ = c1Var.a(i11);
            }
            if (drawableQ == null) {
                return null;
            }
            return u(context, i11, false, drawableQ);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void t(c cVar) {
        this.f3611g = cVar;
    }

    boolean w(@NonNull Context context, int i11, @NonNull Drawable drawable) {
        c cVar = this.f3611g;
        return cVar != null && cVar.c(context, i11, drawable);
    }

    private static void o(@NonNull i0 i0Var) {
    }
}
