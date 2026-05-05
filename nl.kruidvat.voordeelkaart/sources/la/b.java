package la;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;
import la.l;

/* JADX INFO: compiled from: ChangeBounds.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends l {

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private static final String[] f47034a2 = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private static final Property<i, PointF> f47035b2 = new a(PointF.class, "topLeft");

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private static final Property<i, PointF> f47036c2 = new C0693b(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private static final Property<View, PointF> f47037d2 = new c(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    private static final Property<View, PointF> f47038e2 = new d(PointF.class, "topLeft");

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    private static final Property<View, PointF> f47039f2 = new e(PointF.class, "position");

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    private static final la.i f47040g2 = new la.i();
    private boolean Z1;

    /* JADX INFO: compiled from: ChangeBounds.java */
    class a extends Property<i, PointF> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.c(pointF);
        }
    }

    /* JADX INFO: renamed from: la.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChangeBounds.java */
    class C0693b extends Property<i, PointF> {
        C0693b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.a(pointF);
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    class c extends Property<View, PointF> {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            c0.d(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    class d extends Property<View, PointF> {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            c0.d(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    class e extends Property<View, PointF> {
        e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            c0.d(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f47041a;
        private final i mViewBounds;

        f(i iVar) {
            this.f47041a = iVar;
            this.mViewBounds = iVar;
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    private static class g extends AnimatorListenerAdapter implements l.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f47043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f47044b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f47045c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Rect f47046d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f47047e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f47048f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f47049g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f47050h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f47051i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f47052j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f47053k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f47054l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f47055m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f47056n;

        g(View view, Rect rect, boolean z11, Rect rect2, boolean z12, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            this.f47043a = view;
            this.f47044b = rect;
            this.f47045c = z11;
            this.f47046d = rect2;
            this.f47047e = z12;
            this.f47048f = i11;
            this.f47049g = i12;
            this.f47050h = i13;
            this.f47051i = i14;
            this.f47052j = i15;
            this.f47053k = i16;
            this.f47054l = i17;
            this.f47055m = i18;
        }

        @Override // la.l.h
        public void g(l lVar) {
            View view = this.f47043a;
            int i11 = la.h.f47099b;
            Rect rect = (Rect) view.getTag(i11);
            this.f47043a.setTag(i11, null);
            this.f47043a.setClipBounds(rect);
        }

        @Override // la.l.h
        public void h(l lVar) {
            this.f47056n = true;
        }

        @Override // la.l.h
        public void i(l lVar) {
            this.f47043a.setTag(la.h.f47099b, this.f47043a.getClipBounds());
            this.f47043a.setClipBounds(this.f47047e ? null : this.f47046d);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            onAnimationStart(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z11) {
            if (this.f47056n) {
                return;
            }
            Rect rect = null;
            if (z11) {
                if (!this.f47045c) {
                    rect = this.f47044b;
                }
            } else if (!this.f47047e) {
                rect = this.f47046d;
            }
            this.f47043a.setClipBounds(rect);
            if (z11) {
                c0.d(this.f47043a, this.f47048f, this.f47049g, this.f47050h, this.f47051i);
            } else {
                c0.d(this.f47043a, this.f47052j, this.f47053k, this.f47054l, this.f47055m);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z11) {
            int iMax = Math.max(this.f47050h - this.f47048f, this.f47054l - this.f47052j);
            int iMax2 = Math.max(this.f47051i - this.f47049g, this.f47055m - this.f47053k);
            int i11 = z11 ? this.f47052j : this.f47048f;
            int i12 = z11 ? this.f47053k : this.f47049g;
            c0.d(this.f47043a, i11, i12, iMax + i11, iMax2 + i12);
            this.f47043a.setClipBounds(z11 ? this.f47046d : this.f47044b);
        }

        @Override // la.l.h
        public void f(l lVar) {
        }

        @Override // la.l.h
        public void l(l lVar) {
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    private static class h extends s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f47057a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ViewGroup f47058b;

        h(ViewGroup viewGroup) {
            this.f47058b = viewGroup;
        }

        @Override // la.s, la.l.h
        public void f(l lVar) {
            if (!this.f47057a) {
                b0.b(this.f47058b, false);
            }
            lVar.j0(this);
        }

        @Override // la.s, la.l.h
        public void g(l lVar) {
            b0.b(this.f47058b, true);
        }

        @Override // la.s, la.l.h
        public void h(l lVar) {
            b0.b(this.f47058b, false);
            this.f47057a = true;
        }

        @Override // la.s, la.l.h
        public void i(l lVar) {
            b0.b(this.f47058b, false);
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f47059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f47060b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f47061c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f47062d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final View f47063e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f47064f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f47065g;

        i(View view) {
            this.f47063e = view;
        }

        private void b() {
            c0.d(this.f47063e, this.f47059a, this.f47060b, this.f47061c, this.f47062d);
            this.f47064f = 0;
            this.f47065g = 0;
        }

        void a(PointF pointF) {
            this.f47061c = Math.round(pointF.x);
            this.f47062d = Math.round(pointF.y);
            int i11 = this.f47065g + 1;
            this.f47065g = i11;
            if (this.f47064f == i11) {
                b();
            }
        }

        void c(PointF pointF) {
            this.f47059a = Math.round(pointF.x);
            this.f47060b = Math.round(pointF.y);
            int i11 = this.f47064f + 1;
            this.f47064f = i11;
            if (i11 == this.f47065g) {
                b();
            }
        }
    }

    public b() {
        this.Z1 = false;
    }

    private void C0(y yVar) {
        View view = yVar.f47202b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        yVar.f47201a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        yVar.f47201a.put("android:changeBounds:parent", yVar.f47202b.getParent());
        if (this.Z1) {
            yVar.f47201a.put("android:changeBounds:clip", view.getClipBounds());
        }
    }

    public void E0(boolean z11) {
        this.Z1 = z11;
    }

    @Override // la.l
    public String[] N() {
        return f47034a2;
    }

    @Override // la.l
    public boolean Q() {
        return true;
    }

    @Override // la.l
    public void l(y yVar) {
        C0(yVar);
    }

    @Override // la.l
    public void o(y yVar) {
        Rect rect;
        C0(yVar);
        if (!this.Z1 || (rect = (Rect) yVar.f47202b.getTag(la.h.f47099b)) == null) {
            return;
        }
        yVar.f47201a.put("android:changeBounds:clip", rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // la.l
    public Animator s(ViewGroup viewGroup, y yVar, y yVar2) {
        int i11;
        int i12;
        int i13;
        int i14;
        ObjectAnimator objectAnimatorA;
        int i15;
        Rect rect;
        ObjectAnimator objectAnimatorOfObject;
        Animator animatorC;
        if (yVar == null || yVar2 == null) {
            return null;
        }
        Map<String, Object> map = yVar.f47201a;
        Map<String, Object> map2 = yVar2.f47201a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = yVar2.f47202b;
        Rect rect2 = (Rect) yVar.f47201a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) yVar2.f47201a.get("android:changeBounds:bounds");
        int i16 = rect2.left;
        int i17 = rect3.left;
        int i18 = rect2.top;
        int i19 = rect3.top;
        int i21 = rect2.right;
        int i22 = rect3.right;
        int i23 = rect2.bottom;
        int i24 = rect3.bottom;
        int i25 = i21 - i16;
        int i26 = i23 - i18;
        int i27 = i22 - i17;
        int i28 = i24 - i19;
        Rect rect4 = (Rect) yVar.f47201a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) yVar2.f47201a.get("android:changeBounds:clip");
        if ((i25 == 0 || i26 == 0) && (i27 == 0 || i28 == 0)) {
            i11 = 0;
        } else {
            i11 = (i16 == i17 && i18 == i19) ? 0 : 1;
            if (i21 != i22 || i23 != i24) {
                i11++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i11++;
        }
        int i29 = i11;
        if (i29 <= 0) {
            return null;
        }
        if (this.Z1) {
            c0.d(view, i16, i18, Math.max(i25, i27) + i16, i18 + Math.max(i26, i28));
            if (i16 == i17 && i18 == i19) {
                objectAnimatorA = null;
                i12 = i24;
                i14 = i17;
                i13 = i22;
            } else {
                i12 = i24;
                i13 = i22;
                i14 = i17;
                objectAnimatorA = la.f.a(view, f47039f2, C().a(i16, i18, i17, i19));
            }
            boolean z11 = rect4 == null;
            if (z11) {
                i15 = 0;
                rect = new Rect(0, 0, i25, i26);
            } else {
                i15 = 0;
                rect = rect4;
            }
            int i31 = rect5 == null ? 1 : i15;
            Rect rect6 = i31 != 0 ? new Rect(i15, i15, i27, i28) : rect5;
            if (rect.equals(rect6)) {
                objectAnimatorOfObject = null;
            } else {
                view.setClipBounds(rect);
                objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", f47040g2, rect, rect6);
                g gVar = new g(view, rect, z11, rect6, i31, i16, i18, i21, i23, i14, i19, i13, i12);
                objectAnimatorOfObject.addListener(gVar);
                c(gVar);
            }
            animatorC = x.c(objectAnimatorA, objectAnimatorOfObject);
        } else {
            c0.d(view, i16, i18, i21, i23);
            if (i29 != 2) {
                animatorC = (i16 == i17 && i18 == i19) ? la.f.a(view, f47037d2, C().a(i21, i23, i22, i24)) : la.f.a(view, f47038e2, C().a(i16, i18, i17, i19));
            } else if (i25 == i27 && i26 == i28) {
                animatorC = la.f.a(view, f47039f2, C().a(i16, i18, i17, i19));
            } else {
                i iVar = new i(view);
                ObjectAnimator objectAnimatorA2 = la.f.a(iVar, f47035b2, C().a(i16, i18, i17, i19));
                ObjectAnimator objectAnimatorA3 = la.f.a(iVar, f47036c2, C().a(i21, i23, i22, i24));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorA2, objectAnimatorA3);
                animatorSet.addListener(new f(iVar));
                animatorC = animatorSet;
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            b0.b(viewGroup4, true);
            E().c(new h(viewGroup4));
        }
        return animatorC;
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Z1 = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f47126d);
        boolean zE = d7.k.e(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "resizeClip", 0, false);
        typedArrayObtainStyledAttributes.recycle();
        E0(zE);
    }
}
