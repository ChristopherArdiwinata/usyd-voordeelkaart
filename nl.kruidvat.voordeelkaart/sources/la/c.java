package la;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import la.l;

/* JADX INFO: compiled from: Fade.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends i0 {

    /* JADX INFO: compiled from: Fade.java */
    private static class a extends AnimatorListenerAdapter implements l.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f47067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f47068b = false;

        a(View view) {
            this.f47067a = view;
        }

        @Override // la.l.h
        public void g(l lVar) {
            this.f47067a.setTag(h.f47101d, null);
        }

        @Override // la.l.h
        public void i(l lVar) {
            this.f47067a.setTag(h.f47101d, Float.valueOf(this.f47067a.getVisibility() == 0 ? c0.b(this.f47067a) : 0.0f));
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            c0.e(this.f47067a, 1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f47067a.hasOverlappingRendering() && this.f47067a.getLayerType() == 0) {
                this.f47068b = true;
                this.f47067a.setLayerType(2, null);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z11) {
            if (this.f47068b) {
                this.f47067a.setLayerType(0, null);
            }
            if (z11) {
                return;
            }
            c0.e(this.f47067a, 1.0f);
            c0.a(this.f47067a);
        }

        @Override // la.l.h
        public void f(l lVar) {
        }

        @Override // la.l.h
        public void h(l lVar) {
        }

        @Override // la.l.h
        public void l(l lVar) {
        }

        @Override // la.l.h
        public void c(l lVar, boolean z11) {
        }
    }

    public c(int i11) {
        K0(i11);
    }

    private Animator L0(View view, float f11, float f12) {
        if (f11 == f12) {
            return null;
        }
        c0.e(view, f11);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, c0.f47070b, f12);
        a aVar = new a(view);
        objectAnimatorOfFloat.addListener(aVar);
        E().c(aVar);
        return objectAnimatorOfFloat;
    }

    private static float M0(y yVar, float f11) {
        Float f12;
        return (yVar == null || (f12 = (Float) yVar.f47201a.get("android:fade:transitionAlpha")) == null) ? f11 : f12.floatValue();
    }

    @Override // la.i0
    public Animator G0(ViewGroup viewGroup, View view, y yVar, y yVar2) {
        c0.c(view);
        return L0(view, M0(yVar, 0.0f), 1.0f);
    }

    @Override // la.i0
    public Animator I0(ViewGroup viewGroup, View view, y yVar, y yVar2) {
        c0.c(view);
        Animator animatorL0 = L0(view, M0(yVar, 1.0f), 0.0f);
        if (animatorL0 == null) {
            c0.e(view, M0(yVar2, 1.0f));
        }
        return animatorL0;
    }

    @Override // la.l
    public boolean Q() {
        return true;
    }

    @Override // la.i0, la.l
    public void o(y yVar) {
        super.o(yVar);
        Float fValueOf = (Float) yVar.f47202b.getTag(h.f47101d);
        if (fValueOf == null) {
            fValueOf = yVar.f47202b.getVisibility() == 0 ? Float.valueOf(c0.b(yVar.f47202b)) : Float.valueOf(0.0f);
        }
        yVar.f47201a.put("android:fade:transitionAlpha", fValueOf);
    }

    public c() {
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f47128f);
        K0(d7.k.k(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "fadingMode", 0, E0()));
        typedArrayObtainStyledAttributes.recycle();
    }
}
