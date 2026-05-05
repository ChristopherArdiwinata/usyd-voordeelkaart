package la;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import la.l;

/* JADX INFO: compiled from: Visibility.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i0 extends l {

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private static final String[] f47103a2 = {"android:visibility:visibility", "android:visibility:parent"};
    private int Z1;

    /* JADX INFO: compiled from: Visibility.java */
    private static class a extends AnimatorListenerAdapter implements l.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f47104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f47105b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ViewGroup f47106c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f47107d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f47108e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f47109f = false;

        a(View view, int i11, boolean z11) {
            this.f47104a = view;
            this.f47105b = i11;
            this.f47106c = (ViewGroup) view.getParent();
            this.f47107d = z11;
            b(true);
        }

        private void a() {
            if (!this.f47109f) {
                c0.f(this.f47104a, this.f47105b);
                ViewGroup viewGroup = this.f47106c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            b(false);
        }

        private void b(boolean z11) {
            ViewGroup viewGroup;
            if (!this.f47107d || this.f47108e == z11 || (viewGroup = this.f47106c) == null) {
                return;
            }
            this.f47108e = z11;
            b0.b(viewGroup, z11);
        }

        @Override // la.l.h
        public void f(l lVar) {
            lVar.j0(this);
        }

        @Override // la.l.h
        public void g(l lVar) {
            b(true);
            if (this.f47109f) {
                return;
            }
            c0.f(this.f47104a, 0);
        }

        @Override // la.l.h
        public void i(l lVar) {
            b(false);
            if (this.f47109f) {
                return;
            }
            c0.f(this.f47104a, this.f47105b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f47109f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z11) {
            if (z11) {
                return;
            }
            a();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z11) {
            if (z11) {
                c0.f(this.f47104a, 0);
                ViewGroup viewGroup = this.f47106c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        }

        @Override // la.l.h
        public void h(l lVar) {
        }

        @Override // la.l.h
        public void l(l lVar) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: Visibility.java */
    private class b extends AnimatorListenerAdapter implements l.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewGroup f47110a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f47111b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final View f47112c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f47113d = true;

        b(ViewGroup viewGroup, View view, View view2) {
            this.f47110a = viewGroup;
            this.f47111b = view;
            this.f47112c = view2;
        }

        private void a() {
            this.f47112c.setTag(h.f47098a, null);
            this.f47110a.getOverlay().remove(this.f47111b);
            this.f47113d = false;
        }

        @Override // la.l.h
        public void f(l lVar) {
            lVar.j0(this);
        }

        @Override // la.l.h
        public void h(l lVar) {
            if (this.f47113d) {
                a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f47110a.getOverlay().remove(this.f47111b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f47111b.getParent() == null) {
                ViewCompat.e(this.f47110a, this.f47111b);
            } else {
                i0.this.cancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z11) {
            if (z11) {
                this.f47112c.setTag(h.f47098a, this.f47111b);
                ViewCompat.e(this.f47110a, this.f47111b);
                this.f47113d = true;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z11) {
            if (z11) {
                return;
            }
            a();
        }

        @Override // la.l.h
        public void g(l lVar) {
        }

        @Override // la.l.h
        public void i(l lVar) {
        }

        @Override // la.l.h
        public void l(l lVar) {
        }
    }

    /* JADX INFO: compiled from: Visibility.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f47115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f47116b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f47117c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f47118d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ViewGroup f47119e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ViewGroup f47120f;

        c() {
        }
    }

    public i0() {
        this.Z1 = 3;
    }

    private void C0(y yVar) {
        yVar.f47201a.put("android:visibility:visibility", Integer.valueOf(yVar.f47202b.getVisibility()));
        yVar.f47201a.put("android:visibility:parent", yVar.f47202b.getParent());
        int[] iArr = new int[2];
        yVar.f47202b.getLocationOnScreen(iArr);
        yVar.f47201a.put("android:visibility:screenLocation", iArr);
    }

    private c F0(y yVar, y yVar2) {
        c cVar = new c();
        cVar.f47115a = false;
        cVar.f47116b = false;
        if (yVar == null || !yVar.f47201a.containsKey("android:visibility:visibility")) {
            cVar.f47117c = -1;
            cVar.f47119e = null;
        } else {
            cVar.f47117c = ((Integer) yVar.f47201a.get("android:visibility:visibility")).intValue();
            cVar.f47119e = (ViewGroup) yVar.f47201a.get("android:visibility:parent");
        }
        if (yVar2 == null || !yVar2.f47201a.containsKey("android:visibility:visibility")) {
            cVar.f47118d = -1;
            cVar.f47120f = null;
        } else {
            cVar.f47118d = ((Integer) yVar2.f47201a.get("android:visibility:visibility")).intValue();
            cVar.f47120f = (ViewGroup) yVar2.f47201a.get("android:visibility:parent");
        }
        if (yVar != null && yVar2 != null) {
            int i11 = cVar.f47117c;
            int i12 = cVar.f47118d;
            if (i11 != i12 || cVar.f47119e != cVar.f47120f) {
                if (i11 != i12) {
                    if (i11 == 0) {
                        cVar.f47116b = false;
                        cVar.f47115a = true;
                        return cVar;
                    }
                    if (i12 == 0) {
                        cVar.f47116b = true;
                        cVar.f47115a = true;
                        return cVar;
                    }
                } else {
                    if (cVar.f47120f == null) {
                        cVar.f47116b = false;
                        cVar.f47115a = true;
                        return cVar;
                    }
                    if (cVar.f47119e == null) {
                        cVar.f47116b = true;
                        cVar.f47115a = true;
                        return cVar;
                    }
                }
            }
        } else {
            if (yVar == null && cVar.f47118d == 0) {
                cVar.f47116b = true;
                cVar.f47115a = true;
                return cVar;
            }
            if (yVar2 == null && cVar.f47117c == 0) {
                cVar.f47116b = false;
                cVar.f47115a = true;
            }
        }
        return cVar;
    }

    public int E0() {
        return this.Z1;
    }

    public Animator G0(ViewGroup viewGroup, View view, y yVar, y yVar2) {
        return null;
    }

    public Animator H0(ViewGroup viewGroup, y yVar, int i11, y yVar2, int i12) {
        if ((this.Z1 & 1) != 1 || yVar2 == null) {
            return null;
        }
        if (yVar == null) {
            View view = (View) yVar2.f47202b.getParent();
            if (F0(z(view, false), O(view, false)).f47115a) {
                return null;
            }
        }
        return G0(viewGroup, yVar2.f47202b, yVar, yVar2);
    }

    public Animator I0(ViewGroup viewGroup, View view, y yVar, y yVar2) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0069 A[PHI: r2
      0x0069: PHI (r2v3 android.view.View) = 
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v6 android.view.View)
     binds: [B:26:0x003e, B:31:0x004d, B:37:0x0076, B:39:0x0079, B:41:0x007f, B:43:0x0083, B:34:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.animation.Animator J0(android.view.ViewGroup r11, la.y r12, int r13, la.y r14, int r15) {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: la.i0.J0(android.view.ViewGroup, la.y, int, la.y, int):android.animation.Animator");
    }

    public void K0(int i11) {
        if ((i11 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.Z1 = i11;
    }

    @Override // la.l
    public String[] N() {
        return f47103a2;
    }

    @Override // la.l
    public boolean R(y yVar, y yVar2) {
        if (yVar == null && yVar2 == null) {
            return false;
        }
        if (yVar != null && yVar2 != null && yVar2.f47201a.containsKey("android:visibility:visibility") != yVar.f47201a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c cVarF0 = F0(yVar, yVar2);
        return cVarF0.f47115a && (cVarF0.f47117c == 0 || cVarF0.f47118d == 0);
    }

    @Override // la.l
    public void l(y yVar) {
        C0(yVar);
    }

    @Override // la.l
    public void o(y yVar) {
        C0(yVar);
    }

    @Override // la.l
    public Animator s(ViewGroup viewGroup, y yVar, y yVar2) {
        c cVarF0 = F0(yVar, yVar2);
        if (!cVarF0.f47115a) {
            return null;
        }
        if (cVarF0.f47119e == null && cVarF0.f47120f == null) {
            return null;
        }
        return cVarF0.f47116b ? H0(viewGroup, yVar, cVarF0.f47117c, yVar2, cVarF0.f47118d) : J0(viewGroup, yVar, cVarF0.f47117c, yVar2, cVarF0.f47118d);
    }

    public i0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Z1 = 3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f47127e);
        int iK = d7.k.k(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionVisibilityMode", 0, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (iK != 0) {
            K0(iK);
        }
    }
}
