package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: SearchBarAnimationHelper.java */
/* JADX INFO: loaded from: classes4.dex */
class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Animator f18175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Animator f18176e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<Object> f18172a = new LinkedHashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<AnimatorListenerAdapter> f18173b = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<AnimatorListenerAdapter> f18174c = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f18177f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Animator f18178g = null;

    a() {
    }

    void a(boolean z11) {
        this.f18177f = z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    void b(SearchBar searchBar) {
        Animator animator = this.f18175d;
        if (animator != null) {
            animator.end();
        }
        Animator animator2 = this.f18176e;
        if (animator2 != null) {
            animator2.end();
        }
        View centerView = searchBar.getCenterView();
        if (centerView instanceof yr.a) {
            ((yr.a) centerView).t();
        }
        if (centerView != 0) {
            centerView.setAlpha(0.0f);
        }
    }
}
