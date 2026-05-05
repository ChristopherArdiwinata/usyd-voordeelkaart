package com.google.firebase.perf.application;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.util.g;
import com.google.firebase.perf.util.j;
import java.util.WeakHashMap;
import lw.f;
import pw.k;

/* JADX INFO: compiled from: FragmentStateMonitor.java */
/* JADX INFO: loaded from: classes4.dex */
public class c extends FragmentManager.k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final kw.a f19864f = kw.a.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakHashMap<Fragment, Trace> f19865a = new WeakHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.perf.util.a f19866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f19867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f19868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f19869e;

    public c(com.google.firebase.perf.util.a aVar, k kVar, a aVar2, d dVar) {
        this.f19866b = aVar;
        this.f19867c = kVar;
        this.f19868d = aVar2;
        this.f19869e = dVar;
    }

    @Override // androidx.fragment.app.FragmentManager.k
    public void f(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        super.f(fragmentManager, fragment);
        kw.a aVar = f19864f;
        aVar.b("FragmentMonitor %s.onFragmentPaused ", fragment.getClass().getSimpleName());
        if (!this.f19865a.containsKey(fragment)) {
            aVar.k("FragmentMonitor: missed a fragment trace from %s", fragment.getClass().getSimpleName());
            return;
        }
        Trace trace = this.f19865a.get(fragment);
        this.f19865a.remove(fragment);
        g<f.a> gVarF = this.f19869e.f(fragment);
        if (!gVarF.d()) {
            aVar.k("onFragmentPaused: recorder failed to trace %s", fragment.getClass().getSimpleName());
        } else {
            j.a(trace, gVarF.c());
            trace.stop();
        }
    }

    @Override // androidx.fragment.app.FragmentManager.k
    public void i(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        super.i(fragmentManager, fragment);
        f19864f.b("FragmentMonitor %s.onFragmentResumed", fragment.getClass().getSimpleName());
        Trace trace = new Trace(o(fragment), this.f19867c, this.f19866b, this.f19868d);
        trace.start();
        trace.putAttribute("Parent_fragment", fragment.getParentFragment() == null ? "No parent" : fragment.getParentFragment().getClass().getSimpleName());
        if (fragment.getActivity() != null) {
            trace.putAttribute("Hosting_activity", fragment.getActivity().getClass().getSimpleName());
        }
        this.f19865a.put(fragment, trace);
        this.f19869e.d(fragment);
    }

    public String o(Fragment fragment) {
        return "_st_" + fragment.getClass().getSimpleName();
    }
}
