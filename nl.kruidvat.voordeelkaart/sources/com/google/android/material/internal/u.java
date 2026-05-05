package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: TextDrawableHelper.java */
/* JADX INFO: loaded from: classes4.dex */
public class u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f17935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f17936d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ns.d f17939g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextPaint f17933a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ns.f f17934b = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f17937e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WeakReference<b> f17938f = new WeakReference<>(null);

    /* JADX INFO: compiled from: TextDrawableHelper.java */
    class a extends ns.f {
        a() {
        }

        @Override // ns.f
        public void a(int i11) {
            u.this.f17937e = true;
            b bVar = (b) u.this.f17938f.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // ns.f
        public void b(@NonNull Typeface typeface, boolean z11) {
            if (z11) {
                return;
            }
            u.this.f17937e = true;
            b bVar = (b) u.this.f17938f.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    /* JADX INFO: compiled from: TextDrawableHelper.java */
    public interface b {
        void a();

        @NonNull
        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public u(b bVar) {
        i(bVar);
    }

    private float c(String str) {
        if (str == null) {
            return 0.0f;
        }
        return Math.abs(this.f17933a.getFontMetrics().ascent);
    }

    private float d(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f17933a.measureText(charSequence, 0, charSequence.length());
    }

    private void h(String str) {
        this.f17935c = d(str);
        this.f17936d = c(str);
        this.f17937e = false;
    }

    public ns.d e() {
        return this.f17939g;
    }

    @NonNull
    public TextPaint f() {
        return this.f17933a;
    }

    public float g(String str) {
        if (!this.f17937e) {
            return this.f17935c;
        }
        h(str);
        return this.f17935c;
    }

    public void i(b bVar) {
        this.f17938f = new WeakReference<>(bVar);
    }

    public void j(ns.d dVar, Context context) {
        if (this.f17939g != dVar) {
            this.f17939g = dVar;
            if (dVar != null) {
                dVar.q(context, this.f17933a, this.f17934b);
                b bVar = this.f17938f.get();
                if (bVar != null) {
                    this.f17933a.drawableState = bVar.getState();
                }
                dVar.p(context, this.f17933a, this.f17934b);
                this.f17937e = true;
            }
            b bVar2 = this.f17938f.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void k(boolean z11) {
        this.f17937e = z11;
    }

    public void l(Context context) {
        this.f17939g.p(context, this.f17933a, this.f17934b);
    }
}
