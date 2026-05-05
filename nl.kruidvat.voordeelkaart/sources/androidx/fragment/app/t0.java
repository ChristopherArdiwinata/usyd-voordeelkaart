package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.savedstate.SavedStateRegistry;
import androidx.view.C1419z;
import androidx.view.InterfaceC1410q;
import androidx.view.Lifecycle;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.g1;
import androidx.view.viewmodel.CreationExtras;

/* JADX INFO: compiled from: FragmentViewLifecycleOwner.java */
/* JADX INFO: loaded from: classes3.dex */
class t0 implements InterfaceC1410q, ba.h, g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Fragment f7225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ViewModelStore f7226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f7227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ViewModelProvider.Factory f7228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C1419z f7229e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ba.g f7230f = null;

    t0(@NonNull Fragment fragment, @NonNull ViewModelStore viewModelStore, @NonNull Runnable runnable) {
        this.f7225a = fragment;
        this.f7226b = viewModelStore;
        this.f7227c = runnable;
    }

    void a(@NonNull Lifecycle.a aVar) {
        this.f7229e.i(aVar);
    }

    void b() {
        if (this.f7229e == null) {
            this.f7229e = new C1419z(this);
            ba.g gVarA = ba.g.a(this);
            this.f7230f = gVarA;
            gVarA.c();
            this.f7227c.run();
        }
    }

    boolean c() {
        return this.f7229e != null;
    }

    void d(Bundle bundle) {
        this.f7230f.d(bundle);
    }

    void e(@NonNull Bundle bundle) {
        this.f7230f.e(bundle);
    }

    void f(@NonNull Lifecycle.State state) {
        this.f7229e.n(state);
    }

    @Override // androidx.view.InterfaceC1410q
    @NonNull
    public CreationExtras getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.f7225a.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        androidx.view.viewmodel.a aVar = new androidx.view.viewmodel.a();
        if (application != null) {
            aVar.c(ViewModelProvider.a.f7592h, application);
        }
        aVar.c(androidx.view.v0.f7768a, this.f7225a);
        aVar.c(androidx.view.v0.f7769b, this);
        if (this.f7225a.getArguments() != null) {
            aVar.c(androidx.view.v0.f7770c, this.f7225a.getArguments());
        }
        return aVar;
    }

    @Override // androidx.view.InterfaceC1410q
    @NonNull
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        Application application;
        ViewModelProvider.Factory defaultViewModelProviderFactory = this.f7225a.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.f7225a.mDefaultFactory)) {
            this.f7228d = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f7228d == null) {
            Context applicationContext = this.f7225a.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            Fragment fragment = this.f7225a;
            this.f7228d = new androidx.view.z0(application, fragment, fragment.getArguments());
        }
        return this.f7228d;
    }

    @Override // androidx.view.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        b();
        return this.f7229e;
    }

    @Override // ba.h
    @NonNull
    public SavedStateRegistry getSavedStateRegistry() {
        b();
        return this.f7230f.getSavedStateRegistry();
    }

    @Override // androidx.view.g1
    @NonNull
    public ViewModelStore getViewModelStore() {
        b();
        return this.f7226b;
    }
}
