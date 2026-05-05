package com.google.firebase.perf.application;

import android.app.Activity;
import android.os.Build;
import android.util.SparseIntArray;
import androidx.core.app.i;
import androidx.fragment.app.Fragment;
import com.google.firebase.perf.util.g;
import java.util.HashMap;
import java.util.Map;
import lw.f;

/* JADX INFO: compiled from: FrameMetricsRecorder.java */
/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final kw.a f19870e = kw.a.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f19871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f19872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Fragment, f.a> f19873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f19874d;

    public d(Activity activity) {
        this(activity, new i(), new HashMap());
    }

    static boolean a() {
        return true;
    }

    private g<f.a> b() {
        if (!this.f19874d) {
            f19870e.a("No recording has been started.");
            return g.a();
        }
        SparseIntArray[] sparseIntArrayArrB = this.f19872b.b();
        if (sparseIntArrayArrB == null) {
            f19870e.a("FrameMetricsAggregator.mMetrics is uninitialized.");
            return g.a();
        }
        if (sparseIntArrayArrB[0] != null) {
            return g.e(f.a(sparseIntArrayArrB));
        }
        f19870e.a("FrameMetricsAggregator.mMetrics[TOTAL_INDEX] is uninitialized.");
        return g.a();
    }

    public void c() {
        if (this.f19874d) {
            f19870e.b("FrameMetricsAggregator is already recording %s", this.f19871a.getClass().getSimpleName());
        } else {
            this.f19872b.a(this.f19871a);
            this.f19874d = true;
        }
    }

    public void d(Fragment fragment) {
        if (!this.f19874d) {
            f19870e.a("Cannot start sub-recording because FrameMetricsAggregator is not recording");
            return;
        }
        if (this.f19873c.containsKey(fragment)) {
            f19870e.b("Cannot start sub-recording because one is already ongoing with the key %s", fragment.getClass().getSimpleName());
            return;
        }
        g<f.a> gVarB = b();
        if (gVarB.d()) {
            this.f19873c.put(fragment, gVarB.c());
        } else {
            f19870e.b("startFragment(%s): snapshot() failed", fragment.getClass().getSimpleName());
        }
    }

    public g<f.a> e() {
        if (!this.f19874d) {
            f19870e.a("Cannot stop because no recording was started");
            return g.a();
        }
        if (!this.f19873c.isEmpty()) {
            f19870e.a("Sub-recordings are still ongoing! Sub-recordings should be stopped first before stopping Activity screen trace.");
            this.f19873c.clear();
        }
        g<f.a> gVarB = b();
        try {
            this.f19872b.c(this.f19871a);
        } catch (IllegalArgumentException | NullPointerException e11) {
            if ((e11 instanceof NullPointerException) && Build.VERSION.SDK_INT > 28) {
                throw e11;
            }
            f19870e.k("View not hardware accelerated. Unable to collect FrameMetrics. %s", e11.toString());
            gVarB = g.a();
        }
        this.f19872b.d();
        this.f19874d = false;
        return gVarB;
    }

    public g<f.a> f(Fragment fragment) {
        if (!this.f19874d) {
            f19870e.a("Cannot stop sub-recording because FrameMetricsAggregator is not recording");
            return g.a();
        }
        if (!this.f19873c.containsKey(fragment)) {
            f19870e.b("Sub-recording associated with key %s was not started or does not exist", fragment.getClass().getSimpleName());
            return g.a();
        }
        f.a aVarRemove = this.f19873c.remove(fragment);
        g<f.a> gVarB = b();
        if (gVarB.d()) {
            return g.e(gVarB.c().a(aVarRemove));
        }
        f19870e.b("stopFragment(%s): snapshot() failed", fragment.getClass().getSimpleName());
        return g.a();
    }

    d(Activity activity, i iVar, Map<Fragment, f.a> map) {
        this.f19874d = false;
        this.f19871a = activity;
        this.f19872b = iVar;
        this.f19873c = map;
    }
}
