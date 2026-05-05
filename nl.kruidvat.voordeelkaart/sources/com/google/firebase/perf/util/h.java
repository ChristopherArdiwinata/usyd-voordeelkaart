package com.google.firebase.perf.util;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: PreDrawListener.java */
/* JADX INFO: loaded from: classes4.dex */
public class h implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f20005a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<View> f20006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f20007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f20008d;

    private h(View view, Runnable runnable, Runnable runnable2) {
        this.f20006b = new AtomicReference<>(view);
        this.f20007c = runnable;
        this.f20008d = runnable2;
    }

    public static void a(View view, Runnable runnable, Runnable runnable2) {
        view.getViewTreeObserver().addOnPreDrawListener(new h(view, runnable, runnable2));
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        View andSet = this.f20006b.getAndSet(null);
        if (andSet == null) {
            return true;
        }
        andSet.getViewTreeObserver().removeOnPreDrawListener(this);
        this.f20005a.post(this.f20007c);
        this.f20005a.postAtFrontOfQueue(this.f20008d);
        return true;
    }
}
