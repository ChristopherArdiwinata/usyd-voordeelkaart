package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: FragmentAnim.java */
/* JADX INFO: loaded from: classes3.dex */
class v {
    private static int a(Fragment fragment, boolean z11, boolean z12) {
        return z12 ? z11 ? fragment.getPopEnterAnim() : fragment.getPopExitAnim() : z11 ? fragment.getEnterAnim() : fragment.getExitAnim();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006f A[Catch: RuntimeException -> 0x0075, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0075, blocks: (B:32:0x0069, B:34:0x006f), top: B:45:0x0069 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static androidx.fragment.app.v.a b(@androidx.annotation.NonNull android.content.Context r4, @androidx.annotation.NonNull androidx.fragment.app.Fragment r5, boolean r6, boolean r7) {
        /*
            int r0 = r5.getNextTransition()
            int r7 = a(r5, r6, r7)
            r1 = 0
            r5.setAnimations(r1, r1, r1, r1)
            android.view.ViewGroup r1 = r5.mContainer
            r2 = 0
            if (r1 == 0) goto L1e
            int r3 = b8.b.f9860c
            java.lang.Object r1 = r1.getTag(r3)
            if (r1 == 0) goto L1e
            android.view.ViewGroup r1 = r5.mContainer
            r1.setTag(r3, r2)
        L1e:
            android.view.ViewGroup r1 = r5.mContainer
            if (r1 == 0) goto L29
            android.animation.LayoutTransition r1 = r1.getLayoutTransition()
            if (r1 == 0) goto L29
            return r2
        L29:
            android.view.animation.Animation r1 = r5.onCreateAnimation(r0, r6, r7)
            if (r1 == 0) goto L35
            androidx.fragment.app.v$a r4 = new androidx.fragment.app.v$a
            r4.<init>(r1)
            return r4
        L35:
            android.animation.Animator r5 = r5.onCreateAnimator(r0, r6, r7)
            if (r5 == 0) goto L41
            androidx.fragment.app.v$a r4 = new androidx.fragment.app.v$a
            r4.<init>(r5)
            return r4
        L41:
            if (r7 != 0) goto L49
            if (r0 == 0) goto L49
            int r7 = d(r4, r0, r6)
        L49:
            if (r7 == 0) goto L85
            android.content.res.Resources r5 = r4.getResources()
            java.lang.String r5 = r5.getResourceTypeName(r7)
            java.lang.String r6 = "anim"
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L69
            android.view.animation.Animation r6 = android.view.animation.AnimationUtils.loadAnimation(r4, r7)     // Catch: android.content.res.Resources.NotFoundException -> L67 java.lang.RuntimeException -> L69
            if (r6 == 0) goto L85
            androidx.fragment.app.v$a r0 = new androidx.fragment.app.v$a     // Catch: android.content.res.Resources.NotFoundException -> L67 java.lang.RuntimeException -> L69
            r0.<init>(r6)     // Catch: android.content.res.Resources.NotFoundException -> L67 java.lang.RuntimeException -> L69
            return r0
        L67:
            r4 = move-exception
            throw r4
        L69:
            android.animation.Animator r6 = android.animation.AnimatorInflater.loadAnimator(r4, r7)     // Catch: java.lang.RuntimeException -> L75
            if (r6 == 0) goto L85
            androidx.fragment.app.v$a r0 = new androidx.fragment.app.v$a     // Catch: java.lang.RuntimeException -> L75
            r0.<init>(r6)     // Catch: java.lang.RuntimeException -> L75
            return r0
        L75:
            r6 = move-exception
            if (r5 != 0) goto L84
            android.view.animation.Animation r4 = android.view.animation.AnimationUtils.loadAnimation(r4, r7)
            if (r4 == 0) goto L85
            androidx.fragment.app.v$a r5 = new androidx.fragment.app.v$a
            r5.<init>(r4)
            return r5
        L84:
            throw r6
        L85:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.v.b(android.content.Context, androidx.fragment.app.Fragment, boolean, boolean):androidx.fragment.app.v$a");
    }

    private static int c(@NonNull Context context, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i11});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    private static int d(@NonNull Context context, int i11, boolean z11) {
        if (i11 == 4097) {
            return z11 ? b8.a.f9856e : b8.a.f9857f;
        }
        if (i11 == 8194) {
            return z11 ? b8.a.f9852a : b8.a.f9853b;
        }
        if (i11 == 8197) {
            return z11 ? c(context, R.attr.activityCloseEnterAnimation) : c(context, R.attr.activityCloseExitAnimation);
        }
        if (i11 == 4099) {
            return z11 ? b8.a.f9854c : b8.a.f9855d;
        }
        if (i11 != 4100) {
            return -1;
        }
        return z11 ? c(context, R.attr.activityOpenEnterAnimation) : c(context, R.attr.activityOpenExitAnimation);
    }

    /* JADX INFO: compiled from: FragmentAnim.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Animation f7233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AnimatorSet f7234b;

        a(Animation animation) {
            this.f7233a = animation;
            this.f7234b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        a(Animator animator) {
            this.f7233a = null;
            AnimatorSet animatorSet = new AnimatorSet();
            this.f7234b = animatorSet;
            animatorSet.play(animator);
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    /* JADX INFO: compiled from: FragmentAnim.java */
    static class b extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewGroup f7235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f7236b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f7237c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f7238d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f7239e;

        b(@NonNull Animation animation, @NonNull ViewGroup viewGroup, @NonNull View view) {
            super(false);
            this.f7239e = true;
            this.f7235a = viewGroup;
            this.f7236b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j11, @NonNull Transformation transformation) {
            this.f7239e = true;
            if (this.f7237c) {
                return !this.f7238d;
            }
            if (!super.getTransformation(j11, transformation)) {
                this.f7237c = true;
                androidx.core.view.e0.a(this.f7235a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f7237c || !this.f7239e) {
                this.f7235a.endViewTransition(this.f7236b);
                this.f7238d = true;
            } else {
                this.f7239e = false;
                this.f7235a.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j11, @NonNull Transformation transformation, float f11) {
            this.f7239e = true;
            if (this.f7237c) {
                return !this.f7238d;
            }
            if (!super.getTransformation(j11, transformation, f11)) {
                this.f7237c = true;
                androidx.core.view.e0.a(this.f7235a, this);
            }
            return true;
        }
    }
}
