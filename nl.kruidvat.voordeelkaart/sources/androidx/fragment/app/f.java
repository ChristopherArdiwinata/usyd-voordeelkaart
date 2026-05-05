package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.app.SharedElementCallback;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.f;
import androidx.fragment.app.v;
import androidx.fragment.app.y0;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001:\b%&'#()*+B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0006H\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ9\u0010\u0015\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001c\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010!\u001a\u00020\t2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u001e2\u0006\u0010 \u001a\u00020\u0019H\u0002¢\u0006\u0004\b!\u0010\"J%\u0010#\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b#\u0010$¨\u0006,"}, d2 = {"Landroidx/fragment/app/f;", "Landroidx/fragment/app/y0;", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/view/ViewGroup;)V", "", "Landroidx/fragment/app/y0$d;", "operations", "Ll30/j0;", "K", "(Ljava/util/List;)V", "Landroidx/fragment/app/f$b;", "animationInfos", "F", "Landroidx/fragment/app/f$h;", "transitionInfos", "", "isPop", "firstOut", "lastIn", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Ljava/util/List;ZLandroidx/fragment/app/y0$d;Landroidx/fragment/app/y0$d;)V", "Lf2/a;", "", "Landroid/view/View;", "", "names", "J", "(Lf2/a;Ljava/util/Collection;)V", "", "namedViews", "view", "I", "(Ljava/util/Map;Landroid/view/View;)V", "d", "(Ljava/util/List;Z)V", "a", "b", "c", "e", "f", "g", "h", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f extends y0 {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/fragment/app/f$a;", "Landroidx/fragment/app/y0$b;", "Landroidx/fragment/app/f$b;", "animationInfo", "<init>", "(Landroidx/fragment/app/f$b;)V", "Landroid/view/ViewGroup;", "container", "Ll30/j0;", "d", "(Landroid/view/ViewGroup;)V", "c", "Landroidx/fragment/app/f$b;", "h", "()Landroidx/fragment/app/f$b;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends y0.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final b animationInfo;

        /* JADX INFO: renamed from: androidx.fragment.app.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"androidx/fragment/app/f$a$a", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "animation", "Ll30/j0;", "onAnimationStart", "(Landroid/view/animation/Animation;)V", "onAnimationEnd", "onAnimationRepeat", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class AnimationAnimationListenerC0081a implements Animation.AnimationListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ y0.d f7044a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ViewGroup f7045b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ View f7046c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ a f7047d;

            AnimationAnimationListenerC0081a(y0.d dVar, ViewGroup viewGroup, View view, a aVar) {
                this.f7044a = dVar;
                this.f7045b = viewGroup;
                this.f7046c = view;
                this.f7047d = aVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void b(ViewGroup container, View view, a this$0) {
                kotlin.jvm.internal.s.i(container, "$container");
                kotlin.jvm.internal.s.i(this$0, "this$0");
                container.endViewTransition(view);
                this$0.getAnimationInfo().getOperation().e(this$0);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                kotlin.jvm.internal.s.i(animation, "animation");
                final ViewGroup viewGroup = this.f7045b;
                final View view = this.f7046c;
                final a aVar = this.f7047d;
                viewGroup.post(new Runnable() { // from class: androidx.fragment.app.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.a.AnimationAnimationListenerC0081a.b(viewGroup, view, aVar);
                    }
                });
                if (FragmentManager.M0(2)) {
                    Log.v("FragmentManager", "Animation from operation " + this.f7044a + " has ended.");
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                kotlin.jvm.internal.s.i(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                kotlin.jvm.internal.s.i(animation, "animation");
                if (FragmentManager.M0(2)) {
                    Log.v("FragmentManager", "Animation from operation " + this.f7044a + " has reached onAnimationStart.");
                }
            }
        }

        public a(b animationInfo) {
            kotlin.jvm.internal.s.i(animationInfo, "animationInfo");
            this.animationInfo = animationInfo;
        }

        @Override // androidx.fragment.app.y0.b
        public void c(ViewGroup container) {
            kotlin.jvm.internal.s.i(container, "container");
            y0.d operation = this.animationInfo.getOperation();
            View view = operation.getFragment().mView;
            view.clearAnimation();
            container.endViewTransition(view);
            this.animationInfo.getOperation().e(this);
            if (FragmentManager.M0(2)) {
                Log.v("FragmentManager", "Animation from operation " + operation + " has been cancelled.");
            }
        }

        @Override // androidx.fragment.app.y0.b
        public void d(ViewGroup container) {
            kotlin.jvm.internal.s.i(container, "container");
            if (this.animationInfo.b()) {
                this.animationInfo.getOperation().e(this);
                return;
            }
            Context context = container.getContext();
            y0.d operation = this.animationInfo.getOperation();
            View view = operation.getFragment().mView;
            b bVar = this.animationInfo;
            kotlin.jvm.internal.s.h(context, "context");
            v.a aVarC = bVar.c(context);
            if (aVarC == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Animation animation = aVarC.f7233a;
            if (animation == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (operation.getFinalState() != y0.d.b.REMOVED) {
                view.startAnimation(animation);
                this.animationInfo.getOperation().e(this);
                return;
            }
            container.startViewTransition(view);
            v.b bVar2 = new v.b(animation, container, view);
            bVar2.setAnimationListener(new AnimationAnimationListenerC0081a(operation, container, view, this));
            view.startAnimation(bVar2);
            if (FragmentManager.M0(2)) {
                Log.v("FragmentManager", "Animation from operation " + operation + " has started.");
            }
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final b getAnimationInfo() {
            return this.animationInfo;
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/fragment/app/f$b;", "Landroidx/fragment/app/f$f;", "Landroidx/fragment/app/y0$d;", "operation", "", "isPop", "<init>", "(Landroidx/fragment/app/y0$d;Z)V", "Landroid/content/Context;", "context", "Landroidx/fragment/app/v$a;", "c", "(Landroid/content/Context;)Landroidx/fragment/app/v$a;", "b", "Z", "isAnimLoaded", "d", "Landroidx/fragment/app/v$a;", "animation", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b extends C0082f {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final boolean isPop;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private boolean isAnimLoaded;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private v.a animation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(y0.d operation, boolean z11) {
            super(operation);
            kotlin.jvm.internal.s.i(operation, "operation");
            this.isPop = z11;
        }

        public final v.a c(Context context) {
            kotlin.jvm.internal.s.i(context, "context");
            if (this.isAnimLoaded) {
                return this.animation;
            }
            v.a aVarB = v.b(context, getOperation().getFragment(), getOperation().getFinalState() == y0.d.b.VISIBLE, this.isPop);
            this.animation = aVarB;
            this.isAnimLoaded = true;
            return aVarB;
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R$\u0010\u001a\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/fragment/app/f$c;", "Landroidx/fragment/app/y0$b;", "Landroidx/fragment/app/f$b;", "animatorInfo", "<init>", "(Landroidx/fragment/app/f$b;)V", "Landroid/view/ViewGroup;", "container", "Ll30/j0;", "f", "(Landroid/view/ViewGroup;)V", "Landroidx/activity/b;", "backEvent", "e", "(Landroidx/activity/b;Landroid/view/ViewGroup;)V", "d", "c", "Landroidx/fragment/app/f$b;", "h", "()Landroidx/fragment/app/f$b;", "Landroid/animation/AnimatorSet;", "Landroid/animation/AnimatorSet;", "getAnimator", "()Landroid/animation/AnimatorSet;", "setAnimator", "(Landroid/animation/AnimatorSet;)V", "animator", "", "b", "()Z", "isSeekingSupported", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class c extends y0.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final b animatorInfo;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private AnimatorSet animator;

        /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/fragment/app/f$c$a", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "anim", "Ll30/j0;", "onAnimationEnd", "(Landroid/animation/Animator;)V", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ViewGroup f7053a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f7054b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f7055c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ y0.d f7056d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ c f7057e;

            a(ViewGroup viewGroup, View view, boolean z11, y0.d dVar, c cVar) {
                this.f7053a = viewGroup;
                this.f7054b = view;
                this.f7055c = z11;
                this.f7056d = dVar;
                this.f7057e = cVar;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator anim) {
                kotlin.jvm.internal.s.i(anim, "anim");
                this.f7053a.endViewTransition(this.f7054b);
                if (this.f7055c || this.f7056d.getFinalState() == y0.d.b.GONE) {
                    y0.d.b finalState = this.f7056d.getFinalState();
                    View viewToAnimate = this.f7054b;
                    kotlin.jvm.internal.s.h(viewToAnimate, "viewToAnimate");
                    finalState.b(viewToAnimate, this.f7053a);
                }
                this.f7057e.getAnimatorInfo().getOperation().e(this.f7057e);
                if (FragmentManager.M0(2)) {
                    Log.v("FragmentManager", "Animator from operation " + this.f7056d + " has ended.");
                }
            }
        }

        public c(b animatorInfo) {
            kotlin.jvm.internal.s.i(animatorInfo, "animatorInfo");
            this.animatorInfo = animatorInfo;
        }

        @Override // androidx.fragment.app.y0.b
        /* JADX INFO: renamed from: b */
        public boolean getIsSeekingSupported() {
            return true;
        }

        @Override // androidx.fragment.app.y0.b
        public void c(ViewGroup container) {
            kotlin.jvm.internal.s.i(container, "container");
            AnimatorSet animatorSet = this.animator;
            if (animatorSet == null) {
                this.animatorInfo.getOperation().e(this);
                return;
            }
            y0.d operation = this.animatorInfo.getOperation();
            if (!operation.getIsSeeking()) {
                animatorSet.end();
            } else if (Build.VERSION.SDK_INT >= 26) {
                e.f7059a.a(animatorSet);
            }
            if (FragmentManager.M0(2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Animator from operation ");
                sb2.append(operation);
                sb2.append(" has been canceled");
                sb2.append(operation.getIsSeeking() ? " with seeking." : ".");
                sb2.append(' ');
                Log.v("FragmentManager", sb2.toString());
            }
        }

        @Override // androidx.fragment.app.y0.b
        public void d(ViewGroup container) {
            kotlin.jvm.internal.s.i(container, "container");
            y0.d operation = this.animatorInfo.getOperation();
            AnimatorSet animatorSet = this.animator;
            if (animatorSet == null) {
                this.animatorInfo.getOperation().e(this);
                return;
            }
            animatorSet.start();
            if (FragmentManager.M0(2)) {
                Log.v("FragmentManager", "Animator from operation " + operation + " has started.");
            }
        }

        @Override // androidx.fragment.app.y0.b
        public void e(androidx.view.b backEvent, ViewGroup container) {
            kotlin.jvm.internal.s.i(backEvent, "backEvent");
            kotlin.jvm.internal.s.i(container, "container");
            y0.d operation = this.animatorInfo.getOperation();
            AnimatorSet animatorSet = this.animator;
            if (animatorSet == null) {
                this.animatorInfo.getOperation().e(this);
                return;
            }
            if (Build.VERSION.SDK_INT < 34 || !operation.getFragment().mTransitioning) {
                return;
            }
            if (FragmentManager.M0(2)) {
                Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + operation);
            }
            long jA = d.f7058a.a(animatorSet);
            long progress = (long) (backEvent.getProgress() * jA);
            if (progress == 0) {
                progress = 1;
            }
            if (progress == jA) {
                progress = jA - 1;
            }
            if (FragmentManager.M0(2)) {
                Log.v("FragmentManager", "Setting currentPlayTime to " + progress + " for Animator " + animatorSet + " on operation " + operation);
            }
            e.f7059a.b(animatorSet, progress);
        }

        @Override // androidx.fragment.app.y0.b
        public void f(ViewGroup container) {
            c cVar;
            kotlin.jvm.internal.s.i(container, "container");
            if (this.animatorInfo.b()) {
                return;
            }
            Context context = container.getContext();
            b bVar = this.animatorInfo;
            kotlin.jvm.internal.s.h(context, "context");
            v.a aVarC = bVar.c(context);
            this.animator = aVarC != null ? aVarC.f7234b : null;
            y0.d operation = this.animatorInfo.getOperation();
            Fragment fragment = operation.getFragment();
            boolean z11 = operation.getFinalState() == y0.d.b.GONE;
            View view = fragment.mView;
            container.startViewTransition(view);
            AnimatorSet animatorSet = this.animator;
            if (animatorSet != null) {
                cVar = this;
                animatorSet.addListener(new a(container, view, z11, operation, cVar));
            } else {
                cVar = this;
            }
            AnimatorSet animatorSet2 = cVar.animator;
            if (animatorSet2 != null) {
                animatorSet2.setTarget(view);
            }
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final b getAnimatorInfo() {
            return this.animatorInfo;
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/fragment/app/f$d;", "", "<init>", "()V", "Landroid/animation/AnimatorSet;", "animatorSet", "", "a", "(Landroid/animation/AnimatorSet;)J", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f7058a = new d();

        private d() {
        }

        public final long a(AnimatorSet animatorSet) {
            kotlin.jvm.internal.s.i(animatorSet, "animatorSet");
            return animatorSet.getTotalDuration();
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/fragment/app/f$e;", "", "<init>", "()V", "Landroid/animation/AnimatorSet;", "animatorSet", "Ll30/j0;", "a", "(Landroid/animation/AnimatorSet;)V", "", "time", "b", "(Landroid/animation/AnimatorSet;J)V", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f7059a = new e();

        private e() {
        }

        public final void a(AnimatorSet animatorSet) {
            kotlin.jvm.internal.s.i(animatorSet, "animatorSet");
            animatorSet.reverse();
        }

        public final void b(AnimatorSet animatorSet, long time) {
            kotlin.jvm.internal.s.i(animatorSet, "animatorSet");
            animatorSet.setCurrentPlayTime(time);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/fragment/app/f$f;", "", "Landroidx/fragment/app/y0$d;", "operation", "<init>", "(Landroidx/fragment/app/y0$d;)V", "a", "Landroidx/fragment/app/y0$d;", "()Landroidx/fragment/app/y0$d;", "", "b", "()Z", "isVisibilityUnchanged", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static class C0082f {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final y0.d operation;

        public C0082f(y0.d operation) {
            kotlin.jvm.internal.s.i(operation, "operation");
            this.operation = operation;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final y0.d getOperation() {
            return this.operation;
        }

        public final boolean b() {
            View view = this.operation.getFragment().mView;
            y0.d.b bVarA = view != null ? y0.d.b.INSTANCE.a(view) : null;
            y0.d.b finalState = this.operation.getFinalState();
            if (bVarA == finalState) {
                return true;
            }
            y0.d.b bVar = y0.d.b.VISIBLE;
            return (bVarA == bVar || finalState == bVar) ? false : true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0002\u0018\u00002\u00020\u0001Bß\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e\u0012\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u0011\u0012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u0011\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJG\u0010\u001f\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0004\u0012\u00020\n0\u001e2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001f\u0010 J=\u0010%\u001a\u00020#2\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b%\u0010&J/\u0010)\u001a\u00020#2\u0016\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020#2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b1\u0010,J\u0017\u00102\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b2\u0010,R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b1\u00103\u001a\u0004\b4\u00105R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b/\u00106\u001a\u0004\b7\u00108R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b+\u00106\u001a\u0004\b9\u00108R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR'\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER'\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0006¢\u0006\f\n\u0004\bF\u0010C\u001a\u0004\bG\u0010ER#\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR'\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e8\u0006¢\u0006\f\n\u0004\bL\u0010C\u001a\u0004\bM\u0010ER'\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e8\u0006¢\u0006\f\n\u0004\bN\u0010C\u001a\u0004\bO\u0010ER#\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u00118\u0006¢\u0006\f\n\u0004\b)\u0010I\u001a\u0004\bP\u0010KR#\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u00118\u0006¢\u0006\f\n\u0004\b\u001f\u0010I\u001a\u0004\bQ\u0010KR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\b\u0019\u0010TR\u001d\u0010\\\u001a\u00020U8\u0006¢\u0006\u0012\n\u0004\bV\u0010W\u0012\u0004\bZ\u0010[\u001a\u0004\bX\u0010YR$\u0010a\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010?\u001a\u0004\b^\u0010A\"\u0004\b_\u0010`R\"\u0010e\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010S\u001a\u0004\bb\u0010T\"\u0004\bc\u0010dR\u0014\u0010g\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bf\u0010TR\u0011\u0010i\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\bh\u0010T¨\u0006j"}, d2 = {"Landroidx/fragment/app/f$g;", "Landroidx/fragment/app/y0$b;", "", "Landroidx/fragment/app/f$h;", "transitionInfos", "Landroidx/fragment/app/y0$d;", "firstOut", "lastIn", "Landroidx/fragment/app/s0;", "transitionImpl", "", "sharedElementTransition", "Ljava/util/ArrayList;", "Landroid/view/View;", "Lkotlin/collections/ArrayList;", "sharedElementFirstOutViews", "sharedElementLastInViews", "Lf2/a;", "", "sharedElementNameMapping", "enteringNames", "exitingNames", "firstOutViews", "lastInViews", "", "isPop", "<init>", "(Ljava/util/List;Landroidx/fragment/app/y0$d;Landroidx/fragment/app/y0$d;Landroidx/fragment/app/s0;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;Lf2/a;Ljava/util/ArrayList;Ljava/util/ArrayList;Lf2/a;Lf2/a;Z)V", "Landroid/view/ViewGroup;", "container", "Ll30/s;", "o", "(Landroid/view/ViewGroup;Landroidx/fragment/app/y0$d;Landroidx/fragment/app/y0$d;)Ll30/s;", "enteringViews", "Lkotlin/Function0;", "Ll30/j0;", "executeTransition", "B", "(Ljava/util/ArrayList;Landroid/view/ViewGroup;Lz30/a;)V", "transitioningViews", "view", "n", "(Ljava/util/ArrayList;Landroid/view/View;)V", "f", "(Landroid/view/ViewGroup;)V", "Landroidx/activity/b;", "backEvent", "e", "(Landroidx/activity/b;Landroid/view/ViewGroup;)V", "d", "c", "Ljava/util/List;", "w", "()Ljava/util/List;", "Landroidx/fragment/app/y0$d;", "t", "()Landroidx/fragment/app/y0$d;", "u", "g", "Landroidx/fragment/app/s0;", "v", "()Landroidx/fragment/app/s0;", "h", "Ljava/lang/Object;", "getSharedElementTransition", "()Ljava/lang/Object;", "i", "Ljava/util/ArrayList;", "getSharedElementFirstOutViews", "()Ljava/util/ArrayList;", "j", "getSharedElementLastInViews", "k", "Lf2/a;", "getSharedElementNameMapping", "()Lf2/a;", "l", "getEnteringNames", "m", "getExitingNames", "getFirstOutViews", "getLastInViews", "p", "Z", "()Z", "Lj7/d;", "q", "Lj7/d;", "getTransitionSignal", "()Lj7/d;", "getTransitionSignal$annotations", "()V", "transitionSignal", "r", "s", "C", "(Ljava/lang/Object;)V", "controller", "getNoControllerReturned", m20.a.f49006c, "(Z)V", "noControllerReturned", "b", "isSeekingSupported", "x", "transitioning", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g extends y0.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final List<h> transitionInfos;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final y0.d firstOut;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final y0.d lastIn;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final s0 transitionImpl;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private final Object sharedElementTransition;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private final ArrayList<View> sharedElementFirstOutViews;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private final ArrayList<View> sharedElementLastInViews;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private final f2.a<String, String> sharedElementNameMapping;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private final ArrayList<String> enteringNames;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private final ArrayList<String> exitingNames;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        private final f2.a<String, View> firstOutViews;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private final f2.a<String, View> lastInViews;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        private final boolean isPop;

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final j7.d transitionSignal;

        /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
        private Object controller;

        /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
        private boolean noControllerReturned;

        /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {1, 8, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ ViewGroup f7078c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Object f7079d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(ViewGroup viewGroup, Object obj) {
                super(0);
                this.f7078c = viewGroup;
                this.f7079d = obj;
            }

            public final void a() {
                g.this.getTransitionImpl().e(this.f7078c, this.f7079d);
            }

            @Override // z30.a
            public /* bridge */ /* synthetic */ l30.j0 invoke() {
                a();
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {1, 8, 0})
        static final class b extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ ViewGroup f7081c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Object f7082d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.internal.n0<z30.a<l30.j0>> f7083e;

            /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
            @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "c", "()V"}, k = 3, mv = {1, 8, 0})
            static final class a extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ g f7084b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ Object f7085c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ ViewGroup f7086d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(g gVar, Object obj, ViewGroup viewGroup) {
                    super(0);
                    this.f7084b = gVar;
                    this.f7085c = obj;
                    this.f7086d = viewGroup;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void d(g this$0, ViewGroup container) {
                    kotlin.jvm.internal.s.i(this$0, "this$0");
                    kotlin.jvm.internal.s.i(container, "$container");
                    Iterator<T> it = this$0.w().iterator();
                    while (it.hasNext()) {
                        y0.d operation = ((h) it.next()).getOperation();
                        View view = operation.getFragment().getView();
                        if (view != null) {
                            operation.getFinalState().b(view, container);
                        }
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void e(g this$0) {
                    kotlin.jvm.internal.s.i(this$0, "this$0");
                    if (FragmentManager.M0(2)) {
                        Log.v("FragmentManager", "Transition for all operations has completed");
                    }
                    Iterator<T> it = this$0.w().iterator();
                    while (it.hasNext()) {
                        ((h) it.next()).getOperation().e(this$0);
                    }
                }

                public final void c() {
                    List<h> listW = this.f7084b.w();
                    if (listW == null || !listW.isEmpty()) {
                        Iterator<T> it = listW.iterator();
                        while (it.hasNext()) {
                            if (!((h) it.next()).getOperation().getIsSeeking()) {
                                if (FragmentManager.M0(2)) {
                                    Log.v("FragmentManager", "Completing animating immediately");
                                }
                                j7.d dVar = new j7.d();
                                s0 transitionImpl = this.f7084b.getTransitionImpl();
                                Fragment fragment = this.f7084b.w().get(0).getOperation().getFragment();
                                Object obj = this.f7085c;
                                final g gVar = this.f7084b;
                                transitionImpl.w(fragment, obj, dVar, new Runnable() { // from class: androidx.fragment.app.n
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        f.g.b.a.e(gVar);
                                    }
                                });
                                dVar.a();
                                return;
                            }
                        }
                    }
                    if (FragmentManager.M0(2)) {
                        Log.v("FragmentManager", "Animating to start");
                    }
                    s0 transitionImpl2 = this.f7084b.getTransitionImpl();
                    Object controller = this.f7084b.getController();
                    kotlin.jvm.internal.s.f(controller);
                    final g gVar2 = this.f7084b;
                    final ViewGroup viewGroup = this.f7086d;
                    transitionImpl2.d(controller, new Runnable() { // from class: androidx.fragment.app.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            f.g.b.a.d(gVar2, viewGroup);
                        }
                    });
                }

                @Override // z30.a
                public /* bridge */ /* synthetic */ l30.j0 invoke() {
                    c();
                    return l30.j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(ViewGroup viewGroup, Object obj, kotlin.jvm.internal.n0<z30.a<l30.j0>> n0Var) {
                super(0);
                this.f7081c = viewGroup;
                this.f7082d = obj;
                this.f7083e = n0Var;
            }

            /* JADX WARN: Type inference failed for: r3v2, types: [T, androidx.fragment.app.f$g$b$a] */
            public final void a() {
                if (FragmentManager.M0(2)) {
                    Log.v("FragmentManager", "Attempting to create TransitionSeekController");
                }
                g gVar = g.this;
                gVar.C(gVar.getTransitionImpl().j(this.f7081c, this.f7082d));
                if (g.this.getController() == null) {
                    if (FragmentManager.M0(2)) {
                        Log.v("FragmentManager", "TransitionSeekController was not created.");
                    }
                    g.this.D(true);
                    return;
                }
                this.f7083e.f45123a = new a(g.this, this.f7082d, this.f7081c);
                if (FragmentManager.M0(2)) {
                    Log.v("FragmentManager", "Started executing operations from " + g.this.getFirstOut() + " to " + g.this.getLastIn());
                }
            }

            @Override // z30.a
            public /* bridge */ /* synthetic */ l30.j0 invoke() {
                a();
                return l30.j0.f45804a;
            }
        }

        public g(List<h> transitionInfos, y0.d dVar, y0.d dVar2, s0 transitionImpl, Object obj, ArrayList<View> sharedElementFirstOutViews, ArrayList<View> sharedElementLastInViews, f2.a<String, String> sharedElementNameMapping, ArrayList<String> enteringNames, ArrayList<String> exitingNames, f2.a<String, View> firstOutViews, f2.a<String, View> lastInViews, boolean z11) {
            kotlin.jvm.internal.s.i(transitionInfos, "transitionInfos");
            kotlin.jvm.internal.s.i(transitionImpl, "transitionImpl");
            kotlin.jvm.internal.s.i(sharedElementFirstOutViews, "sharedElementFirstOutViews");
            kotlin.jvm.internal.s.i(sharedElementLastInViews, "sharedElementLastInViews");
            kotlin.jvm.internal.s.i(sharedElementNameMapping, "sharedElementNameMapping");
            kotlin.jvm.internal.s.i(enteringNames, "enteringNames");
            kotlin.jvm.internal.s.i(exitingNames, "exitingNames");
            kotlin.jvm.internal.s.i(firstOutViews, "firstOutViews");
            kotlin.jvm.internal.s.i(lastInViews, "lastInViews");
            this.transitionInfos = transitionInfos;
            this.firstOut = dVar;
            this.lastIn = dVar2;
            this.transitionImpl = transitionImpl;
            this.sharedElementTransition = obj;
            this.sharedElementFirstOutViews = sharedElementFirstOutViews;
            this.sharedElementLastInViews = sharedElementLastInViews;
            this.sharedElementNameMapping = sharedElementNameMapping;
            this.enteringNames = enteringNames;
            this.exitingNames = exitingNames;
            this.firstOutViews = firstOutViews;
            this.lastInViews = lastInViews;
            this.isPop = z11;
            this.transitionSignal = new j7.d();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void A(y0.d operation, g this$0) {
            kotlin.jvm.internal.s.i(operation, "$operation");
            kotlin.jvm.internal.s.i(this$0, "this$0");
            if (FragmentManager.M0(2)) {
                Log.v("FragmentManager", "Transition for operation " + operation + " has completed");
            }
            operation.e(this$0);
        }

        private final void B(ArrayList<View> enteringViews, ViewGroup container, z30.a<l30.j0> executeTransition) {
            q0.e(enteringViews, 4);
            ArrayList<String> arrayListQ = this.transitionImpl.q(this.sharedElementLastInViews);
            if (FragmentManager.M0(2)) {
                Log.v("FragmentManager", ">>>>> Beginning transition <<<<<");
                Log.v("FragmentManager", ">>>>> SharedElementFirstOutViews <<<<<");
                for (View sharedElementFirstOutViews : this.sharedElementFirstOutViews) {
                    kotlin.jvm.internal.s.h(sharedElementFirstOutViews, "sharedElementFirstOutViews");
                    View view = sharedElementFirstOutViews;
                    Log.v("FragmentManager", "View: " + view + " Name: " + ViewCompat.G(view));
                }
                Log.v("FragmentManager", ">>>>> SharedElementLastInViews <<<<<");
                for (View sharedElementLastInViews : this.sharedElementLastInViews) {
                    kotlin.jvm.internal.s.h(sharedElementLastInViews, "sharedElementLastInViews");
                    View view2 = sharedElementLastInViews;
                    Log.v("FragmentManager", "View: " + view2 + " Name: " + ViewCompat.G(view2));
                }
            }
            executeTransition.invoke();
            this.transitionImpl.y(container, this.sharedElementFirstOutViews, this.sharedElementLastInViews, arrayListQ, this.sharedElementNameMapping);
            q0.e(enteringViews, 0);
            this.transitionImpl.A(this.sharedElementTransition, this.sharedElementFirstOutViews, this.sharedElementLastInViews);
        }

        private final void n(ArrayList<View> transitioningViews, View view) {
            if (!(view instanceof ViewGroup)) {
                if (transitioningViews.contains(view)) {
                    return;
                }
                transitioningViews.add(view);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            if (androidx.core.view.r0.c(viewGroup)) {
                if (transitioningViews.contains(view)) {
                    return;
                }
                transitioningViews.add(view);
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View child = viewGroup.getChildAt(i11);
                if (child.getVisibility() == 0) {
                    kotlin.jvm.internal.s.h(child, "child");
                    n(transitioningViews, child);
                }
            }
        }

        private final l30.s<ArrayList<View>, Object> o(ViewGroup container, y0.d lastIn, final y0.d firstOut) {
            final y0.d dVar = lastIn;
            View view = new View(container.getContext());
            final Rect rect = new Rect();
            Iterator<h> it = this.transitionInfos.iterator();
            boolean z11 = false;
            View view2 = null;
            while (it.hasNext()) {
                if (it.next().g() && firstOut != null && dVar != null && !this.sharedElementNameMapping.isEmpty() && this.sharedElementTransition != null) {
                    q0.a(dVar.getFragment(), firstOut.getFragment(), this.isPop, this.firstOutViews, true);
                    androidx.core.view.e0.a(container, new Runnable() { // from class: androidx.fragment.app.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            f.g.p(dVar, firstOut, this);
                        }
                    });
                    this.sharedElementFirstOutViews.addAll(this.firstOutViews.values());
                    if (!this.exitingNames.isEmpty()) {
                        String str = this.exitingNames.get(0);
                        kotlin.jvm.internal.s.h(str, "exitingNames[0]");
                        view2 = this.firstOutViews.get(str);
                        this.transitionImpl.v(this.sharedElementTransition, view2);
                    }
                    this.sharedElementLastInViews.addAll(this.lastInViews.values());
                    if (!this.enteringNames.isEmpty()) {
                        String str2 = this.enteringNames.get(0);
                        kotlin.jvm.internal.s.h(str2, "enteringNames[0]");
                        final View view3 = this.lastInViews.get(str2);
                        if (view3 != null) {
                            final s0 s0Var = this.transitionImpl;
                            androidx.core.view.e0.a(container, new Runnable() { // from class: androidx.fragment.app.k
                                @Override // java.lang.Runnable
                                public final void run() {
                                    f.g.q(s0Var, view3, rect);
                                }
                            });
                            z11 = true;
                        }
                    }
                    this.transitionImpl.z(this.sharedElementTransition, view, this.sharedElementFirstOutViews);
                    s0 s0Var2 = this.transitionImpl;
                    Object obj = this.sharedElementTransition;
                    s0Var2.s(obj, null, null, null, null, obj, this.sharedElementLastInViews);
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator<h> it2 = this.transitionInfos.iterator();
            Object objP = null;
            Object objP2 = null;
            while (it2.hasNext()) {
                h next = it2.next();
                y0.d operation = next.getOperation();
                boolean z12 = z11;
                Object objH = this.transitionImpl.h(next.getTransition());
                if (objH != null) {
                    final ArrayList<View> arrayList2 = new ArrayList<>();
                    Iterator<h> it3 = it2;
                    View view4 = operation.getFragment().mView;
                    kotlin.jvm.internal.s.h(view4, "operation.fragment.mView");
                    n(arrayList2, view4);
                    if (this.sharedElementTransition != null && (operation == firstOut || operation == dVar)) {
                        if (operation == firstOut) {
                            arrayList2.removeAll(kotlin.collections.u.p1(this.sharedElementFirstOutViews));
                        } else {
                            arrayList2.removeAll(kotlin.collections.u.p1(this.sharedElementLastInViews));
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        this.transitionImpl.a(objH, view);
                    } else {
                        this.transitionImpl.b(objH, arrayList2);
                        this.transitionImpl.s(objH, objH, arrayList2, null, null, null, null);
                        if (operation.getFinalState() == y0.d.b.GONE) {
                            operation.q(false);
                            ArrayList<View> arrayList3 = new ArrayList<>(arrayList2);
                            arrayList3.remove(operation.getFragment().mView);
                            this.transitionImpl.r(objH, operation.getFragment().mView, arrayList3);
                            androidx.core.view.e0.a(container, new Runnable() { // from class: androidx.fragment.app.l
                                @Override // java.lang.Runnable
                                public final void run() {
                                    f.g.r(arrayList2);
                                }
                            });
                        }
                    }
                    if (operation.getFinalState() == y0.d.b.VISIBLE) {
                        arrayList.addAll(arrayList2);
                        if (z12) {
                            this.transitionImpl.u(objH, rect);
                        }
                        if (FragmentManager.M0(2)) {
                            Log.v("FragmentManager", "Entering Transition: " + objH);
                            Log.v("FragmentManager", ">>>>> EnteringViews <<<<<");
                            for (View transitioningViews : arrayList2) {
                                kotlin.jvm.internal.s.h(transitioningViews, "transitioningViews");
                                Log.v("FragmentManager", "View: " + transitioningViews);
                            }
                        }
                    } else {
                        this.transitionImpl.v(objH, view2);
                        if (FragmentManager.M0(2)) {
                            Log.v("FragmentManager", "Exiting Transition: " + objH);
                            Log.v("FragmentManager", ">>>>> ExitingViews <<<<<");
                            for (View transitioningViews2 : arrayList2) {
                                kotlin.jvm.internal.s.h(transitioningViews2, "transitioningViews");
                                Log.v("FragmentManager", "View: " + transitioningViews2);
                            }
                        }
                    }
                    if (next.getIsOverlapAllowed()) {
                        objP = this.transitionImpl.p(objP, objH, null);
                    } else {
                        objP2 = this.transitionImpl.p(objP2, objH, null);
                    }
                    dVar = lastIn;
                    z11 = z12;
                    it2 = it3;
                } else {
                    dVar = lastIn;
                    z11 = z12;
                }
            }
            Object objO = this.transitionImpl.o(objP, objP2, this.sharedElementTransition);
            if (FragmentManager.M0(2)) {
                Log.v("FragmentManager", "Final merged transition: " + objO + " for container " + container);
            }
            return new l30.s<>(arrayList, objO);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void p(y0.d dVar, y0.d dVar2, g this$0) {
            kotlin.jvm.internal.s.i(this$0, "this$0");
            q0.a(dVar.getFragment(), dVar2.getFragment(), this$0.isPop, this$0.lastInViews, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void q(s0 impl, View view, Rect lastInEpicenterRect) {
            kotlin.jvm.internal.s.i(impl, "$impl");
            kotlin.jvm.internal.s.i(lastInEpicenterRect, "$lastInEpicenterRect");
            impl.k(view, lastInEpicenterRect);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void r(ArrayList transitioningViews) {
            kotlin.jvm.internal.s.i(transitioningViews, "$transitioningViews");
            q0.e(transitioningViews, 4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void y(y0.d operation, g this$0) {
            kotlin.jvm.internal.s.i(operation, "$operation");
            kotlin.jvm.internal.s.i(this$0, "this$0");
            if (FragmentManager.M0(2)) {
                Log.v("FragmentManager", "Transition for operation " + operation + " has completed");
            }
            operation.e(this$0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void z(kotlin.jvm.internal.n0 seekCancelLambda) {
            kotlin.jvm.internal.s.i(seekCancelLambda, "$seekCancelLambda");
            z30.a aVar = (z30.a) seekCancelLambda.f45123a;
            if (aVar != null) {
                aVar.invoke();
            }
        }

        public final void C(Object obj) {
            this.controller = obj;
        }

        public final void D(boolean z11) {
            this.noControllerReturned = z11;
        }

        @Override // androidx.fragment.app.y0.b
        /* JADX INFO: renamed from: b */
        public boolean getIsSeekingSupported() {
            if (!this.transitionImpl.m()) {
                return false;
            }
            List<h> list = this.transitionInfos;
            if (list == null || !list.isEmpty()) {
                for (h hVar : list) {
                    if (Build.VERSION.SDK_INT < 34 || hVar.getTransition() == null || !this.transitionImpl.n(hVar.getTransition())) {
                        return false;
                    }
                }
            }
            Object obj = this.sharedElementTransition;
            return obj == null || this.transitionImpl.n(obj);
        }

        @Override // androidx.fragment.app.y0.b
        public void c(ViewGroup container) {
            kotlin.jvm.internal.s.i(container, "container");
            this.transitionSignal.a();
        }

        @Override // androidx.fragment.app.y0.b
        public void d(ViewGroup container) {
            kotlin.jvm.internal.s.i(container, "container");
            if (!container.isLaidOut() || this.noControllerReturned) {
                for (h hVar : this.transitionInfos) {
                    y0.d operation = hVar.getOperation();
                    if (FragmentManager.M0(2)) {
                        if (this.noControllerReturned) {
                            Log.v("FragmentManager", "SpecialEffectsController: TransitionSeekController was not created. Completing operation " + operation);
                        } else {
                            Log.v("FragmentManager", "SpecialEffectsController: Container " + container + " has not been laid out. Completing operation " + operation);
                        }
                    }
                    hVar.getOperation().e(this);
                }
                this.noControllerReturned = false;
                return;
            }
            Object obj = this.controller;
            if (obj != null) {
                s0 s0Var = this.transitionImpl;
                kotlin.jvm.internal.s.f(obj);
                s0Var.c(obj);
                if (FragmentManager.M0(2)) {
                    Log.v("FragmentManager", "Ending execution of operations from " + this.firstOut + " to " + this.lastIn);
                    return;
                }
                return;
            }
            l30.s<ArrayList<View>, Object> sVarO = o(container, this.lastIn, this.firstOut);
            ArrayList<View> arrayListA = sVarO.a();
            Object objB = sVarO.b();
            List<h> list = this.transitionInfos;
            ArrayList<y0.d> arrayList = new ArrayList(kotlin.collections.u.y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((h) it.next()).getOperation());
            }
            for (final y0.d dVar : arrayList) {
                this.transitionImpl.w(dVar.getFragment(), objB, this.transitionSignal, new Runnable() { // from class: androidx.fragment.app.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.g.y(dVar, this);
                    }
                });
            }
            B(arrayListA, container, new a(container, objB));
            if (FragmentManager.M0(2)) {
                Log.v("FragmentManager", "Completed executing operations from " + this.firstOut + " to " + this.lastIn);
            }
        }

        @Override // androidx.fragment.app.y0.b
        public void e(androidx.view.b backEvent, ViewGroup container) {
            kotlin.jvm.internal.s.i(backEvent, "backEvent");
            kotlin.jvm.internal.s.i(container, "container");
            Object obj = this.controller;
            if (obj != null) {
                this.transitionImpl.t(obj, backEvent.getProgress());
            }
        }

        @Override // androidx.fragment.app.y0.b
        public void f(ViewGroup container) {
            kotlin.jvm.internal.s.i(container, "container");
            if (!container.isLaidOut()) {
                Iterator<T> it = this.transitionInfos.iterator();
                while (it.hasNext()) {
                    y0.d operation = ((h) it.next()).getOperation();
                    if (FragmentManager.M0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Container " + container + " has not been laid out. Skipping onStart for operation " + operation);
                    }
                }
                return;
            }
            if (x() && this.sharedElementTransition != null && !getIsSeekingSupported()) {
                Log.i("FragmentManager", "Ignoring shared elements transition " + this.sharedElementTransition + " between " + this.firstOut + " and " + this.lastIn + " as neither fragment has set a Transition. In order to run a SharedElementTransition, you must also set either an enter or exit transition on a fragment involved in the transaction. The sharedElementTransition will run after the back gesture has been committed.");
            }
            if (getIsSeekingSupported() && x()) {
                final kotlin.jvm.internal.n0 n0Var = new kotlin.jvm.internal.n0();
                l30.s<ArrayList<View>, Object> sVarO = o(container, this.lastIn, this.firstOut);
                ArrayList<View> arrayListA = sVarO.a();
                Object objB = sVarO.b();
                List<h> list = this.transitionInfos;
                ArrayList<y0.d> arrayList = new ArrayList(kotlin.collections.u.y(list, 10));
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((h) it2.next()).getOperation());
                }
                for (final y0.d dVar : arrayList) {
                    this.transitionImpl.x(dVar.getFragment(), objB, this.transitionSignal, new Runnable() { // from class: androidx.fragment.app.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            f.g.z(n0Var);
                        }
                    }, new Runnable() { // from class: androidx.fragment.app.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            f.g.A(dVar, this);
                        }
                    });
                }
                B(arrayListA, container, new b(container, objB, n0Var));
            }
        }

        /* JADX INFO: renamed from: s, reason: from getter */
        public final Object getController() {
            return this.controller;
        }

        /* JADX INFO: renamed from: t, reason: from getter */
        public final y0.d getFirstOut() {
            return this.firstOut;
        }

        /* JADX INFO: renamed from: u, reason: from getter */
        public final y0.d getLastIn() {
            return this.lastIn;
        }

        /* JADX INFO: renamed from: v, reason: from getter */
        public final s0 getTransitionImpl() {
            return this.transitionImpl;
        }

        public final List<h> w() {
            return this.transitionInfos;
        }

        public final boolean x() {
            List<h> list = this.transitionInfos;
            if (list != null && list.isEmpty()) {
                return true;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((h) it.next()).getOperation().getFragment().mTransitioning) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000fR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/fragment/app/f$h;", "Landroidx/fragment/app/f$f;", "Landroidx/fragment/app/y0$d;", "operation", "", "isPop", "providesSharedElementTransition", "<init>", "(Landroidx/fragment/app/y0$d;ZZ)V", "", "transition", "Landroidx/fragment/app/s0;", "d", "(Ljava/lang/Object;)Landroidx/fragment/app/s0;", "g", "()Z", "b", "Ljava/lang/Object;", "f", "()Ljava/lang/Object;", "c", "Z", "h", "isOverlapAllowed", "e", "sharedElementTransition", "()Landroidx/fragment/app/s0;", "handlingImpl", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class h extends C0082f {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Object transition;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final boolean isOverlapAllowed;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final Object sharedElementTransition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(y0.d operation, boolean z11, boolean z12) {
            Object returnTransition;
            super(operation);
            kotlin.jvm.internal.s.i(operation, "operation");
            y0.d.b finalState = operation.getFinalState();
            y0.d.b bVar = y0.d.b.VISIBLE;
            if (finalState == bVar) {
                Fragment fragment = operation.getFragment();
                returnTransition = z11 ? fragment.getReenterTransition() : fragment.getEnterTransition();
            } else {
                Fragment fragment2 = operation.getFragment();
                returnTransition = z11 ? fragment2.getReturnTransition() : fragment2.getExitTransition();
            }
            this.transition = returnTransition;
            this.isOverlapAllowed = operation.getFinalState() == bVar ? z11 ? operation.getFragment().getAllowReturnTransitionOverlap() : operation.getFragment().getAllowEnterTransitionOverlap() : true;
            this.sharedElementTransition = z12 ? z11 ? operation.getFragment().getSharedElementReturnTransition() : operation.getFragment().getSharedElementEnterTransition() : null;
        }

        private final s0 d(Object transition) {
            if (transition == null) {
                return null;
            }
            s0 s0Var = q0.PLATFORM_IMPL;
            if (s0Var != null && s0Var.g(transition)) {
                return s0Var;
            }
            s0 s0Var2 = q0.SUPPORT_IMPL;
            if (s0Var2 != null && s0Var2.g(transition)) {
                return s0Var2;
            }
            throw new IllegalArgumentException("Transition " + transition + " for fragment " + getOperation().getFragment() + " is not a valid framework Transition or AndroidX Transition");
        }

        public final s0 c() {
            s0 s0VarD = d(this.transition);
            s0 s0VarD2 = d(this.sharedElementTransition);
            if (s0VarD == null || s0VarD2 == null || s0VarD == s0VarD2) {
                return s0VarD == null ? s0VarD2 : s0VarD;
            }
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + getOperation().getFragment() + " returned Transition " + this.transition + " which uses a different Transition  type than its shared element transition " + this.sharedElementTransition).toString());
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Object getSharedElementTransition() {
            return this.sharedElementTransition;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Object getTransition() {
            return this.transition;
        }

        public final boolean g() {
            return this.sharedElementTransition != null;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getIsOverlapAllowed() {
            return this.isOverlapAllowed;
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010'\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\"\u0010\u0004\u001a\u001e\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00030\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "kotlin.jvm.PlatformType", "Landroid/view/View;", "entry", "", "a", "(Ljava/util/Map$Entry;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    static final class i extends kotlin.jvm.internal.u implements z30.l<Map.Entry<String, View>, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Collection<String> f7090b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(Collection<String> collection) {
            super(1);
            this.f7090b = collection;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Map.Entry<String, View> entry) {
            kotlin.jvm.internal.s.i(entry, "entry");
            return Boolean.valueOf(kotlin.collections.u.h0(this.f7090b, ViewCompat.G(entry.getValue())));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ViewGroup container) {
        super(container);
        kotlin.jvm.internal.s.i(container, "container");
    }

    private final void F(List<b> animationInfos) {
        ArrayList<b> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = animationInfos.iterator();
        while (it.hasNext()) {
            kotlin.collections.u.D(arrayList2, ((b) it.next()).getOperation().f());
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        boolean z11 = false;
        for (b bVar : animationInfos) {
            Context context = getContainer().getContext();
            y0.d operation = bVar.getOperation();
            kotlin.jvm.internal.s.h(context, "context");
            v.a aVarC = bVar.c(context);
            if (aVarC != null) {
                if (aVarC.f7234b == null) {
                    arrayList.add(bVar);
                } else {
                    Fragment fragment = operation.getFragment();
                    if (operation.f().isEmpty()) {
                        if (operation.getFinalState() == y0.d.b.GONE) {
                            operation.q(false);
                        }
                        operation.b(new c(bVar));
                        z11 = true;
                    } else if (FragmentManager.M0(2)) {
                        Log.v("FragmentManager", "Ignoring Animator set on " + fragment + " as this Fragment was involved in a Transition.");
                    }
                }
            }
        }
        for (b bVar2 : arrayList) {
            y0.d operation2 = bVar2.getOperation();
            Fragment fragment2 = operation2.getFragment();
            if (zIsEmpty) {
                if (!z11) {
                    operation2.b(new a(bVar2));
                } else if (FragmentManager.M0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragment2 + " as Animations cannot run alongside Animators.");
                }
            } else if (FragmentManager.M0(2)) {
                Log.v("FragmentManager", "Ignoring Animation set on " + fragment2 + " as Animations cannot run alongside Transitions.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(f this$0, y0.d operation) {
        kotlin.jvm.internal.s.i(this$0, "this$0");
        kotlin.jvm.internal.s.i(operation, "$operation");
        this$0.c(operation);
    }

    private final void H(List<h> transitionInfos, boolean isPop, y0.d firstOut, y0.d lastIn) {
        Iterator it;
        ArrayList arrayList;
        s0 s0Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Object obj;
        int i11;
        String strB;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : transitionInfos) {
            if (!((h) obj2).b()) {
                arrayList4.add(obj2);
            }
        }
        ArrayList<h> arrayList5 = new ArrayList();
        for (Object obj3 : arrayList4) {
            if (((h) obj3).c() != null) {
                arrayList5.add(obj3);
            }
        }
        s0 s0Var2 = null;
        Object obj4 = null;
        for (h hVar : arrayList5) {
            s0 s0VarC = hVar.c();
            if (s0Var2 != null && s0VarC != s0Var2) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + hVar.getOperation().getFragment() + " returned Transition " + hVar.getTransition() + " which uses a different Transition type than other Fragments.").toString());
            }
            s0Var2 = s0VarC;
        }
        if (s0Var2 == null) {
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        f2.a aVar = new f2.a();
        ArrayList<String> arrayList8 = new ArrayList<>();
        ArrayList<String> arrayList9 = new ArrayList<>();
        f2.a<String, View> aVar2 = new f2.a<>();
        f2.a<String, View> aVar3 = new f2.a<>();
        ArrayList<String> sharedElementTargetNames = arrayList8;
        Iterator it2 = arrayList5.iterator();
        ArrayList<String> sharedElementSourceNames = arrayList9;
        while (it2.hasNext()) {
            h hVar2 = (h) it2.next();
            if (!hVar2.g() || firstOut == null || lastIn == null) {
                it = it2;
                arrayList = arrayList5;
                s0Var = s0Var2;
                arrayList2 = arrayList6;
                arrayList3 = arrayList7;
            } else {
                Object objB = s0Var2.B(s0Var2.h(hVar2.getSharedElementTransition()));
                sharedElementSourceNames = lastIn.getFragment().getSharedElementSourceNames();
                kotlin.jvm.internal.s.h(sharedElementSourceNames, "lastIn.fragment.sharedElementSourceNames");
                ArrayList<String> sharedElementSourceNames2 = firstOut.getFragment().getSharedElementSourceNames();
                kotlin.jvm.internal.s.h(sharedElementSourceNames2, "firstOut.fragment.sharedElementSourceNames");
                ArrayList<String> sharedElementTargetNames2 = firstOut.getFragment().getSharedElementTargetNames();
                kotlin.jvm.internal.s.h(sharedElementTargetNames2, "firstOut.fragment.sharedElementTargetNames");
                int size = sharedElementTargetNames2.size();
                it = it2;
                arrayList = arrayList5;
                int i12 = 0;
                while (i12 < size) {
                    s0 s0Var3 = s0Var2;
                    int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames2.get(i12));
                    if (iIndexOf != -1) {
                        sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i12));
                    }
                    i12++;
                    s0Var2 = s0Var3;
                }
                s0Var = s0Var2;
                sharedElementTargetNames = lastIn.getFragment().getSharedElementTargetNames();
                kotlin.jvm.internal.s.h(sharedElementTargetNames, "lastIn.fragment.sharedElementTargetNames");
                l30.s sVarA = !isPop ? l30.z.a(firstOut.getFragment().getExitTransitionCallback(), lastIn.getFragment().getEnterTransitionCallback()) : l30.z.a(firstOut.getFragment().getEnterTransitionCallback(), lastIn.getFragment().getExitTransitionCallback());
                SharedElementCallback sharedElementCallback = (SharedElementCallback) sVarA.a();
                SharedElementCallback sharedElementCallback2 = (SharedElementCallback) sVarA.b();
                int size2 = sharedElementSourceNames.size();
                int i13 = 0;
                while (true) {
                    arrayList2 = arrayList6;
                    if (i13 >= size2) {
                        break;
                    }
                    ArrayList arrayList10 = arrayList7;
                    String str = sharedElementSourceNames.get(i13);
                    kotlin.jvm.internal.s.h(str, "exitingNames[i]");
                    String str2 = sharedElementTargetNames.get(i13);
                    kotlin.jvm.internal.s.h(str2, "enteringNames[i]");
                    aVar.put(str, str2);
                    i13++;
                    arrayList6 = arrayList2;
                    arrayList7 = arrayList10;
                }
                arrayList3 = arrayList7;
                int i14 = 2;
                if (FragmentManager.M0(2)) {
                    Log.v("FragmentManager", ">>> entering view names <<<");
                    Iterator<String> it3 = sharedElementTargetNames.iterator();
                    while (true) {
                        i11 = i14;
                        if (!it3.hasNext()) {
                            break;
                        }
                        Iterator<String> it4 = it3;
                        Log.v("FragmentManager", "Name: " + it3.next());
                        objB = objB;
                        i14 = i11;
                        it3 = it4;
                    }
                    obj = objB;
                    Log.v("FragmentManager", ">>> exiting view names <<<");
                    for (Iterator<String> it5 = sharedElementSourceNames.iterator(); it5.hasNext(); it5 = it5) {
                        Log.v("FragmentManager", "Name: " + it5.next());
                    }
                } else {
                    obj = objB;
                    i11 = 2;
                }
                View view = firstOut.getFragment().mView;
                kotlin.jvm.internal.s.h(view, "firstOut.fragment.mView");
                I(aVar2, view);
                aVar2.p(sharedElementSourceNames);
                if (sharedElementCallback != null) {
                    if (FragmentManager.M0(i11)) {
                        Log.v("FragmentManager", "Executing exit callback for operation " + firstOut);
                    }
                    sharedElementCallback.d(sharedElementSourceNames, aVar2);
                    int size3 = sharedElementSourceNames.size() - 1;
                    if (size3 >= 0) {
                        while (true) {
                            int i15 = size3 - 1;
                            String str3 = sharedElementSourceNames.get(size3);
                            kotlin.jvm.internal.s.h(str3, "exitingNames[i]");
                            String str4 = str3;
                            View view2 = aVar2.get(str4);
                            if (view2 == null) {
                                aVar.remove(str4);
                            } else if (!kotlin.jvm.internal.s.e(str4, ViewCompat.G(view2))) {
                                aVar.put(ViewCompat.G(view2), (String) aVar.remove(str4));
                            }
                            if (i15 < 0) {
                                break;
                            } else {
                                size3 = i15;
                            }
                        }
                    }
                } else {
                    aVar.p(aVar2.keySet());
                }
                View view3 = lastIn.getFragment().mView;
                kotlin.jvm.internal.s.h(view3, "lastIn.fragment.mView");
                I(aVar3, view3);
                aVar3.p(sharedElementTargetNames);
                aVar3.p(aVar.values());
                if (sharedElementCallback2 != null) {
                    if (FragmentManager.M0(i11)) {
                        Log.v("FragmentManager", "Executing enter callback for operation " + lastIn);
                    }
                    sharedElementCallback2.d(sharedElementTargetNames, aVar3);
                    int size4 = sharedElementTargetNames.size() - 1;
                    if (size4 >= 0) {
                        while (true) {
                            int i16 = size4 - 1;
                            String str5 = sharedElementTargetNames.get(size4);
                            kotlin.jvm.internal.s.h(str5, "enteringNames[i]");
                            String str6 = str5;
                            View view4 = aVar3.get(str6);
                            if (view4 == null) {
                                String strB2 = q0.b(aVar, str6);
                                if (strB2 != null) {
                                    aVar.remove(strB2);
                                }
                            } else if (!kotlin.jvm.internal.s.e(str6, ViewCompat.G(view4)) && (strB = q0.b(aVar, str6)) != null) {
                                aVar.put(strB, ViewCompat.G(view4));
                            }
                            if (i16 < 0) {
                                break;
                            } else {
                                size4 = i16;
                            }
                        }
                    }
                } else {
                    q0.d(aVar, aVar3);
                }
                Collection<String> collectionKeySet = aVar.keySet();
                kotlin.jvm.internal.s.h(collectionKeySet, "sharedElementNameMapping.keys");
                J(aVar2, collectionKeySet);
                Collection<String> collectionValues = aVar.values();
                kotlin.jvm.internal.s.h(collectionValues, "sharedElementNameMapping.values");
                J(aVar3, collectionValues);
                if (aVar.isEmpty()) {
                    Log.i("FragmentManager", "Ignoring shared elements transition " + obj + " between " + firstOut + " and " + lastIn + " as there are no matching elements in both the entering and exiting fragment. In order to run a SharedElementTransition, both fragments involved must have the element.");
                    arrayList2.clear();
                    arrayList3.clear();
                    it2 = it;
                    arrayList5 = arrayList;
                    s0Var2 = s0Var;
                    arrayList6 = arrayList2;
                    arrayList7 = arrayList3;
                    obj4 = null;
                } else {
                    obj4 = obj;
                }
            }
            it2 = it;
            arrayList5 = arrayList;
            s0Var2 = s0Var;
            arrayList6 = arrayList2;
            arrayList7 = arrayList3;
        }
        ArrayList arrayList11 = arrayList5;
        s0 s0Var4 = s0Var2;
        ArrayList arrayList12 = arrayList6;
        ArrayList arrayList13 = arrayList7;
        if (obj4 == null) {
            if (arrayList11.isEmpty()) {
                return;
            }
            Iterator it6 = arrayList11.iterator();
            while (it6.hasNext()) {
                if (((h) it6.next()).getTransition() == null) {
                }
            }
            return;
        }
        g gVar = new g(arrayList11, firstOut, lastIn, s0Var4, obj4, arrayList12, arrayList13, aVar, sharedElementTargetNames, sharedElementSourceNames, aVar2, aVar3, isPop);
        Iterator it7 = arrayList11.iterator();
        while (it7.hasNext()) {
            ((h) it7.next()).getOperation().b(gVar);
        }
    }

    private final void I(Map<String, View> namedViews, View view) {
        String strG = ViewCompat.G(view);
        if (strG != null) {
            namedViews.put(strG, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View child = viewGroup.getChildAt(i11);
                if (child.getVisibility() == 0) {
                    kotlin.jvm.internal.s.h(child, "child");
                    I(namedViews, child);
                }
            }
        }
    }

    private final void J(f2.a<String, View> aVar, Collection<String> collection) {
        Set<Map.Entry<String, View>> entries = aVar.entrySet();
        kotlin.jvm.internal.s.h(entries, "entries");
        kotlin.collections.u.P(entries, new i(collection));
    }

    private final void K(List<? extends y0.d> operations) {
        Fragment fragment = ((y0.d) kotlin.collections.u.E0(operations)).getFragment();
        for (y0.d dVar : operations) {
            dVar.getFragment().mAnimationInfo.f6935c = fragment.mAnimationInfo.f6935c;
            dVar.getFragment().mAnimationInfo.f6936d = fragment.mAnimationInfo.f6936d;
            dVar.getFragment().mAnimationInfo.f6937e = fragment.mAnimationInfo.f6937e;
            dVar.getFragment().mAnimationInfo.f6938f = fragment.mAnimationInfo.f6938f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c4  */
    @Override // androidx.fragment.app.y0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(java.util.List<? extends androidx.fragment.app.y0.d> r11, boolean r12) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.f.d(java.util.List, boolean):void");
    }
}
