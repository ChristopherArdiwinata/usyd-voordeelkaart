package com.google.android.material.floatingactionbutton;

import android.animation.Animator;

/* JADX INFO: compiled from: AnimatorTracker.java */
/* JADX INFO: loaded from: classes4.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Animator f17736a;

    a() {
    }

    public void a() {
        Animator animator = this.f17736a;
        if (animator != null) {
            animator.cancel();
        }
    }

    public void b() {
        this.f17736a = null;
    }

    public void c(Animator animator) {
        a();
        this.f17736a = animator;
    }
}
