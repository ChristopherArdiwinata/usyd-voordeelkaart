package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.NonNull;
import qs.h;

/* JADX INFO: compiled from: CutoutDrawable.java */
/* JADX INFO: loaded from: classes4.dex */
class h extends qs.h {

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    @NonNull
    b f18408s1;

    /* JADX INFO: compiled from: CutoutDrawable.java */
    private static class c extends h {
        c(@NonNull b bVar) {
            super(bVar);
        }

        @Override // qs.h
        protected void w(@NonNull Canvas canvas) {
            if (this.f18408s1.f18409x.isEmpty()) {
                super.w(canvas);
                return;
            }
            canvas.save();
            if (Build.VERSION.SDK_INT >= 26) {
                canvas.clipOutRect(this.f18408s1.f18409x);
            } else {
                canvas.clipRect(this.f18408s1.f18409x, Region.Op.DIFFERENCE);
            }
            super.w(canvas);
            canvas.restore();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static h D0(@NonNull b bVar) {
        return new c(bVar);
    }

    static h E0(qs.l lVar) {
        if (lVar == null) {
            lVar = new qs.l();
        }
        return D0(new b(lVar, new RectF()));
    }

    boolean F0() {
        return !this.f18408s1.f18409x.isEmpty();
    }

    void G0() {
        H0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    void H0(float f11, float f12, float f13, float f14) {
        if (f11 == this.f18408s1.f18409x.left && f12 == this.f18408s1.f18409x.top && f13 == this.f18408s1.f18409x.right && f14 == this.f18408s1.f18409x.bottom) {
            return;
        }
        this.f18408s1.f18409x.set(f11, f12, f13, f14);
        invalidateSelf();
    }

    void I0(@NonNull RectF rectF) {
        H0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // qs.h, android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        this.f18408s1 = new b(this.f18408s1);
        return this;
    }

    /* JADX INFO: compiled from: CutoutDrawable.java */
    private static final class b extends h.c {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        @NonNull
        private final RectF f18409x;

        @Override // qs.h.c, android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            h hVarD0 = h.D0(this);
            hVarD0.invalidateSelf();
            return hVarD0;
        }

        private b(@NonNull qs.l lVar, @NonNull RectF rectF) {
            super(lVar, null);
            this.f18409x = rectF;
        }

        private b(@NonNull b bVar) {
            super(bVar);
            this.f18409x = bVar.f18409x;
        }
    }

    private h(@NonNull b bVar) {
        super(bVar);
        this.f18408s1 = bVar;
    }
}
