package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.y0;
import androidx.view.Lifecycle;
import androidx.view.g1;

/* JADX INFO: compiled from: FragmentStateManager.java */
/* JADX INFO: loaded from: classes3.dex */
class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0 f7140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o0 f7141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final Fragment f7142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7143d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7144e = -1;

    /* JADX INFO: compiled from: FragmentStateManager.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7147a;

        static {
            int[] iArr = new int[Lifecycle.State.values().length];
            f7147a = iArr;
            try {
                iArr[Lifecycle.State.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7147a[Lifecycle.State.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7147a[Lifecycle.State.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7147a[Lifecycle.State.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    n0(@NonNull b0 b0Var, @NonNull o0 o0Var, @NonNull Fragment fragment) {
        this.f7140a = b0Var;
        this.f7141b = o0Var;
        this.f7142c = fragment;
    }

    private boolean l(@NonNull View view) {
        if (view == this.f7142c.mView) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f7142c.mView) {
                return true;
            }
        }
        return false;
    }

    void a() {
        if (FragmentManager.M0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f7142c);
        }
        Bundle bundle = this.f7142c.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        this.f7142c.performActivityCreated(bundle2);
        this.f7140a.a(this.f7142c, bundle2, false);
    }

    void b() {
        Fragment fragmentN0 = FragmentManager.n0(this.f7142c.mContainer);
        Fragment parentFragment = this.f7142c.getParentFragment();
        if (fragmentN0 != null && !fragmentN0.equals(parentFragment)) {
            Fragment fragment = this.f7142c;
            c8.b.o(fragment, fragmentN0, fragment.mContainerId);
        }
        int iJ = this.f7141b.j(this.f7142c);
        Fragment fragment2 = this.f7142c;
        fragment2.mContainer.addView(fragment2.mView, iJ);
    }

    void c() {
        if (FragmentManager.M0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f7142c);
        }
        Fragment fragment = this.f7142c;
        Fragment fragment2 = fragment.mTarget;
        n0 n0VarN = null;
        if (fragment2 != null) {
            n0 n0VarN2 = this.f7141b.n(fragment2.mWho);
            if (n0VarN2 == null) {
                throw new IllegalStateException("Fragment " + this.f7142c + " declared target fragment " + this.f7142c.mTarget + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.f7142c;
            fragment3.mTargetWho = fragment3.mTarget.mWho;
            fragment3.mTarget = null;
            n0VarN = n0VarN2;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (n0VarN = this.f7141b.n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f7142c + " declared target fragment " + this.f7142c.mTargetWho + " that does not belong to this FragmentManager!");
            }
        }
        if (n0VarN != null) {
            n0VarN.m();
        }
        Fragment fragment4 = this.f7142c;
        fragment4.mHost = fragment4.mFragmentManager.z0();
        Fragment fragment5 = this.f7142c;
        fragment5.mParentFragment = fragment5.mFragmentManager.C0();
        this.f7140a.g(this.f7142c, false);
        this.f7142c.performAttach();
        this.f7140a.b(this.f7142c, false);
    }

    int d() {
        Fragment fragment = this.f7142c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.f7144e;
        int i11 = b.f7147a[fragment.mMaxState.ordinal()];
        if (i11 != 1) {
            iMin = i11 != 2 ? i11 != 3 ? i11 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0) : Math.min(iMin, 1) : Math.min(iMin, 5);
        }
        Fragment fragment2 = this.f7142c;
        if (fragment2.mFromLayout) {
            if (fragment2.mInLayout) {
                iMin = Math.max(this.f7144e, 2);
                View view = this.f7142c.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f7144e < 4 ? Math.min(iMin, fragment2.mState) : Math.min(iMin, 1);
            }
        }
        Fragment fragment3 = this.f7142c;
        if (fragment3.mInDynamicContainer && fragment3.mContainer == null) {
            iMin = Math.min(iMin, 4);
        }
        if (!this.f7142c.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        Fragment fragment4 = this.f7142c;
        ViewGroup viewGroup = fragment4.mContainer;
        y0.d.a aVarS = viewGroup != null ? y0.u(viewGroup, fragment4.getParentFragmentManager()).s(this) : null;
        if (aVarS == y0.d.a.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (aVarS == y0.d.a.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment5 = this.f7142c;
            if (fragment5.mRemoving) {
                iMin = fragment5.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        Fragment fragment6 = this.f7142c;
        if (fragment6.mDeferStart && fragment6.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (this.f7142c.mTransitioning) {
            iMin = Math.max(iMin, 3);
        }
        if (FragmentManager.M0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.f7142c);
        }
        return iMin;
    }

    void e() {
        if (FragmentManager.M0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f7142c);
        }
        Bundle bundle = this.f7142c.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        Fragment fragment = this.f7142c;
        if (fragment.mIsCreated) {
            fragment.mState = 1;
            fragment.restoreChildFragmentState();
        } else {
            this.f7140a.h(fragment, bundle2, false);
            this.f7142c.performCreate(bundle2);
            this.f7140a.c(this.f7142c, bundle2, false);
        }
    }

    void f() {
        String resourceName;
        if (this.f7142c.mFromLayout) {
            return;
        }
        if (FragmentManager.M0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f7142c);
        }
        Bundle bundle = this.f7142c.mSavedFragmentState;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = this.f7142c.performGetLayoutInflater(bundle2);
        Fragment fragment = this.f7142c;
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i11 = fragment.mContainerId;
            if (i11 != 0) {
                if (i11 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f7142c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment.mFragmentManager.u0().c(this.f7142c.mContainerId);
                if (viewGroup == null) {
                    Fragment fragment2 = this.f7142c;
                    if (!fragment2.mRestored && !fragment2.mInDynamicContainer) {
                        try {
                            resourceName = fragment2.getResources().getResourceName(this.f7142c.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f7142c.mContainerId) + " (" + resourceName + ") for fragment " + this.f7142c);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    c8.b.n(this.f7142c, viewGroup);
                }
            }
        }
        Fragment fragment3 = this.f7142c;
        fragment3.mContainer = viewGroup;
        fragment3.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, bundle2);
        if (this.f7142c.mView != null) {
            if (FragmentManager.M0(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + this.f7142c);
            }
            this.f7142c.mView.setSaveFromParentEnabled(false);
            Fragment fragment4 = this.f7142c;
            fragment4.mView.setTag(b8.b.f9858a, fragment4);
            if (viewGroup != null) {
                b();
            }
            Fragment fragment5 = this.f7142c;
            if (fragment5.mHidden) {
                fragment5.mView.setVisibility(8);
            }
            if (this.f7142c.mView.isAttachedToWindow()) {
                ViewCompat.g0(this.f7142c.mView);
            } else {
                View view = this.f7142c.mView;
                view.addOnAttachStateChangeListener(new a(view));
            }
            this.f7142c.performViewCreated();
            b0 b0Var = this.f7140a;
            Fragment fragment6 = this.f7142c;
            b0Var.m(fragment6, fragment6.mView, bundle2, false);
            int visibility = this.f7142c.mView.getVisibility();
            this.f7142c.setPostOnViewCreatedAlpha(this.f7142c.mView.getAlpha());
            Fragment fragment7 = this.f7142c;
            if (fragment7.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment7.mView.findFocus();
                if (viewFindFocus != null) {
                    this.f7142c.setFocusedView(viewFindFocus);
                    if (FragmentManager.M0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.f7142c);
                    }
                }
                this.f7142c.mView.setAlpha(0.0f);
            }
        }
        this.f7142c.mState = 2;
    }

    void g() {
        Fragment fragmentF;
        if (FragmentManager.M0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f7142c);
        }
        Fragment fragment = this.f7142c;
        boolean zIsChangingConfigurations = true;
        boolean z11 = fragment.mRemoving && !fragment.isInBackStack();
        if (z11) {
            Fragment fragment2 = this.f7142c;
            if (!fragment2.mBeingSaved) {
                this.f7141b.B(fragment2.mWho, null);
            }
        }
        if (!z11 && !this.f7141b.p().G(this.f7142c)) {
            String str = this.f7142c.mTargetWho;
            if (str != null && (fragmentF = this.f7141b.f(str)) != null && fragmentF.mRetainInstance) {
                this.f7142c.mTarget = fragmentF;
            }
            this.f7142c.mState = 0;
            return;
        }
        z<?> zVar = this.f7142c.mHost;
        if (zVar instanceof g1) {
            zIsChangingConfigurations = this.f7141b.p().D();
        } else if (zVar.getContext() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) zVar.getContext()).isChangingConfigurations();
        }
        if ((z11 && !this.f7142c.mBeingSaved) || zIsChangingConfigurations) {
            this.f7141b.p().u(this.f7142c, false);
        }
        this.f7142c.performDestroy();
        this.f7140a.d(this.f7142c, false);
        for (n0 n0Var : this.f7141b.k()) {
            if (n0Var != null) {
                Fragment fragmentK = n0Var.k();
                if (this.f7142c.mWho.equals(fragmentK.mTargetWho)) {
                    fragmentK.mTarget = this.f7142c;
                    fragmentK.mTargetWho = null;
                }
            }
        }
        Fragment fragment3 = this.f7142c;
        String str2 = fragment3.mTargetWho;
        if (str2 != null) {
            fragment3.mTarget = this.f7141b.f(str2);
        }
        this.f7141b.s(this);
    }

    void h() {
        View view;
        if (FragmentManager.M0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f7142c);
        }
        Fragment fragment = this.f7142c;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        this.f7142c.performDestroyView();
        this.f7140a.n(this.f7142c, false);
        Fragment fragment2 = this.f7142c;
        fragment2.mContainer = null;
        fragment2.mView = null;
        fragment2.mViewLifecycleOwner = null;
        fragment2.mViewLifecycleOwnerLiveData.n(null);
        this.f7142c.mInLayout = false;
    }

    void i() {
        if (FragmentManager.M0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f7142c);
        }
        this.f7142c.performDetach();
        this.f7140a.e(this.f7142c, false);
        Fragment fragment = this.f7142c;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if ((!fragment.mRemoving || fragment.isInBackStack()) && !this.f7141b.p().G(this.f7142c)) {
            return;
        }
        if (FragmentManager.M0(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.f7142c);
        }
        this.f7142c.initState();
    }

    void j() {
        Fragment fragment = this.f7142c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (FragmentManager.M0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f7142c);
            }
            Bundle bundle = this.f7142c.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            Fragment fragment2 = this.f7142c;
            fragment2.performCreateView(fragment2.performGetLayoutInflater(bundle2), null, bundle2);
            View view = this.f7142c.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f7142c;
                fragment3.mView.setTag(b8.b.f9858a, fragment3);
                Fragment fragment4 = this.f7142c;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                this.f7142c.performViewCreated();
                b0 b0Var = this.f7140a;
                Fragment fragment5 = this.f7142c;
                b0Var.m(fragment5, fragment5.mView, bundle2, false);
                this.f7142c.mState = 2;
            }
        }
    }

    @NonNull
    Fragment k() {
        return this.f7142c;
    }

    void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f7143d) {
            if (FragmentManager.M0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + k());
                return;
            }
            return;
        }
        try {
            this.f7143d = true;
            boolean z11 = false;
            while (true) {
                int iD = d();
                Fragment fragment = this.f7142c;
                int i11 = fragment.mState;
                if (iD == i11) {
                    if (!z11 && i11 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !this.f7142c.mBeingSaved) {
                        if (FragmentManager.M0(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f7142c);
                        }
                        this.f7141b.p().u(this.f7142c, true);
                        this.f7141b.s(this);
                        if (FragmentManager.M0(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.f7142c);
                        }
                        this.f7142c.initState();
                    }
                    Fragment fragment2 = this.f7142c;
                    if (fragment2.mHiddenChanged) {
                        if (fragment2.mView != null && (viewGroup = fragment2.mContainer) != null) {
                            y0 y0VarU = y0.u(viewGroup, fragment2.getParentFragmentManager());
                            if (this.f7142c.mHidden) {
                                y0VarU.k(this);
                            } else {
                                y0VarU.m(this);
                            }
                        }
                        Fragment fragment3 = this.f7142c;
                        FragmentManager fragmentManager = fragment3.mFragmentManager;
                        if (fragmentManager != null) {
                            fragmentManager.K0(fragment3);
                        }
                        Fragment fragment4 = this.f7142c;
                        fragment4.mHiddenChanged = false;
                        fragment4.onHiddenChanged(fragment4.mHidden);
                        this.f7142c.mChildFragmentManager.L();
                    }
                    this.f7143d = false;
                    return;
                }
                if (iD <= i11) {
                    switch (i11 - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            if (fragment.mBeingSaved && this.f7141b.q(fragment.mWho) == null) {
                                this.f7141b.B(this.f7142c.mWho, q());
                            }
                            g();
                            break;
                        case 1:
                            h();
                            this.f7142c.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (FragmentManager.M0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f7142c);
                            }
                            Fragment fragment5 = this.f7142c;
                            if (fragment5.mBeingSaved) {
                                this.f7141b.B(fragment5.mWho, q());
                            } else if (fragment5.mView != null && fragment5.mSavedViewState == null) {
                                r();
                            }
                            Fragment fragment6 = this.f7142c;
                            if (fragment6.mView != null && (viewGroup2 = fragment6.mContainer) != null) {
                                y0.u(viewGroup2, fragment6.getParentFragmentManager()).l(this);
                            }
                            this.f7142c.mState = 3;
                            break;
                        case 4:
                            u();
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            n();
                            break;
                    }
                } else {
                    switch (i11 + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                y0.u(viewGroup3, fragment.getParentFragmentManager()).j(y0.d.b.c(this.f7142c.mView.getVisibility()), this);
                            }
                            this.f7142c.mState = 4;
                            break;
                        case 5:
                            t();
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            p();
                            break;
                    }
                }
                z11 = true;
            }
        } catch (Throwable th2) {
            this.f7143d = false;
            throw th2;
        }
    }

    void n() {
        if (FragmentManager.M0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f7142c);
        }
        this.f7142c.performPause();
        this.f7140a.f(this.f7142c, false);
    }

    void o(@NonNull ClassLoader classLoader) {
        Bundle bundle = this.f7142c.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (this.f7142c.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            this.f7142c.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        try {
            Fragment fragment = this.f7142c;
            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
            Fragment fragment2 = this.f7142c;
            fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle("viewRegistryState");
            m0 m0Var = (m0) this.f7142c.mSavedFragmentState.getParcelable("state");
            if (m0Var != null) {
                Fragment fragment3 = this.f7142c;
                fragment3.mTargetWho = m0Var.f7136m;
                fragment3.mTargetRequestCode = m0Var.f7137n;
                Boolean bool = fragment3.mSavedUserVisibleHint;
                if (bool != null) {
                    fragment3.mUserVisibleHint = bool.booleanValue();
                    this.f7142c.mSavedUserVisibleHint = null;
                } else {
                    fragment3.mUserVisibleHint = m0Var.f7138o;
                }
            }
            Fragment fragment4 = this.f7142c;
            if (fragment4.mUserVisibleHint) {
                return;
            }
            fragment4.mDeferStart = true;
        } catch (BadParcelableException e11) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + k(), e11);
        }
    }

    void p() {
        if (FragmentManager.M0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f7142c);
        }
        View focusedView = this.f7142c.getFocusedView();
        if (focusedView != null && l(focusedView)) {
            boolean zRequestFocus = focusedView.requestFocus();
            if (FragmentManager.M0(2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("requestFocus: Restoring focused view ");
                sb2.append(focusedView);
                sb2.append(" ");
                sb2.append(zRequestFocus ? "succeeded" : "failed");
                sb2.append(" on Fragment ");
                sb2.append(this.f7142c);
                sb2.append(" resulting in focused view ");
                sb2.append(this.f7142c.mView.findFocus());
                Log.v("FragmentManager", sb2.toString());
            }
        }
        this.f7142c.setFocusedView(null);
        this.f7142c.performResume();
        this.f7140a.i(this.f7142c, false);
        this.f7141b.B(this.f7142c.mWho, null);
        Fragment fragment = this.f7142c;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    @NonNull
    Bundle q() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.f7142c;
        if (fragment.mState == -1 && (bundle = fragment.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new m0(this.f7142c));
        if (this.f7142c.mState > 0) {
            Bundle bundle3 = new Bundle();
            this.f7142c.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f7140a.j(this.f7142c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.f7142c.mSavedStateRegistryController.e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleT1 = this.f7142c.mChildFragmentManager.t1();
            if (!bundleT1.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleT1);
            }
            if (this.f7142c.mView != null) {
                r();
            }
            SparseArray<Parcelable> sparseArray = this.f7142c.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.f7142c.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.f7142c.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    void r() {
        if (this.f7142c.mView == null) {
            return;
        }
        if (FragmentManager.M0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.f7142c + " with view " + this.f7142c.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f7142c.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f7142c.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f7142c.mViewLifecycleOwner.e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f7142c.mSavedViewRegistryState = bundle;
    }

    void s(int i11) {
        this.f7144e = i11;
    }

    void t() {
        if (FragmentManager.M0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f7142c);
        }
        this.f7142c.performStart();
        this.f7140a.k(this.f7142c, false);
    }

    void u() {
        if (FragmentManager.M0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f7142c);
        }
        this.f7142c.performStop();
        this.f7140a.l(this.f7142c, false);
    }

    n0(@NonNull b0 b0Var, @NonNull o0 o0Var, @NonNull ClassLoader classLoader, @NonNull y yVar, @NonNull Bundle bundle) {
        this.f7140a = b0Var;
        this.f7141b = o0Var;
        Fragment fragmentA = ((m0) bundle.getParcelable("state")).a(yVar, classLoader);
        this.f7142c = fragmentA;
        fragmentA.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        fragmentA.setArguments(bundle2);
        if (FragmentManager.M0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentA);
        }
    }

    n0(@NonNull b0 b0Var, @NonNull o0 o0Var, @NonNull Fragment fragment, @NonNull Bundle bundle) {
        this.f7140a = b0Var;
        this.f7141b = o0Var;
        this.f7142c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        fragment.mSavedFragmentState = bundle;
        fragment.mArguments = bundle.getBundle("arguments");
    }

    /* JADX INFO: compiled from: FragmentStateManager.java */
    class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f7145a;

        a(View view) {
            this.f7145a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f7145a.removeOnAttachStateChangeListener(this);
            ViewCompat.g0(this.f7145a);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
