package com.google.android.material.progressindicator;

import android.animation.Animator;
import androidx.annotation.NonNull;
import com.google.android.material.progressindicator.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: IndeterminateAnimatorDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class k<T extends Animator> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected l f18078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final List<j.a> f18079b = new ArrayList();

    protected k(int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            this.f18079b.add(new j.a());
        }
    }

    abstract void a();

    protected float b(int i11, int i12, int i13) {
        return h7.a.a((i11 - i12) / i13, 0.0f, 1.0f);
    }

    public abstract void c();

    public abstract void d(@NonNull androidx.vectordrawable.graphics.drawable.b bVar);

    protected void e(@NonNull l lVar) {
        this.f18078a = lVar;
    }

    abstract void f();

    abstract void g();

    public abstract void h();
}
