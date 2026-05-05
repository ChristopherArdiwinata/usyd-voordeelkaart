package com.google.android.material.carousel;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: CarouselOrientationHelper.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f17422a;

    /* JADX INFO: compiled from: CarouselOrientationHelper.java */
    class a extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CarouselLayoutManager f17423b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i11, CarouselLayoutManager carouselLayoutManager) {
            super(i11, null);
            this.f17423b = carouselLayoutManager;
        }

        @Override // com.google.android.material.carousel.b
        public void a(RectF rectF, RectF rectF2, RectF rectF3) {
            float f11 = rectF2.top;
            float f12 = rectF3.top;
            if (f11 < f12 && rectF2.bottom > f12) {
                float f13 = f12 - f11;
                rectF.top += f13;
                rectF3.top += f13;
            }
            float f14 = rectF2.bottom;
            float f15 = rectF3.bottom;
            if (f14 <= f15 || rectF2.top >= f15) {
                return;
            }
            float f16 = f14 - f15;
            rectF.bottom = Math.max(rectF.bottom - f16, rectF.top);
            rectF2.bottom = Math.max(rectF2.bottom - f16, rectF2.top);
        }

        @Override // com.google.android.material.carousel.b
        public RectF e(float f11, float f12, float f13, float f14) {
            return new RectF(0.0f, f13, f12, f11 - f13);
        }

        @Override // com.google.android.material.carousel.b
        int f() {
            return this.f17423b.l0();
        }

        @Override // com.google.android.material.carousel.b
        int g() {
            return this.f17423b.getPaddingLeft();
        }

        @Override // com.google.android.material.carousel.b
        int h() {
            return this.f17423b.y0() - this.f17423b.getPaddingRight();
        }

        @Override // com.google.android.material.carousel.b
        int i() {
            return j();
        }

        @Override // com.google.android.material.carousel.b
        int j() {
            return 0;
        }

        @Override // com.google.android.material.carousel.b
        public void k(View view, int i11, int i12) {
            int iG = g();
            this.f17423b.L0(view, iG, i11, iG + n(view), i12);
        }

        @Override // com.google.android.material.carousel.b
        public void l(RectF rectF, RectF rectF2, RectF rectF3) {
            if (rectF2.bottom <= rectF3.top) {
                float fFloor = ((float) Math.floor(rectF.bottom)) - 1.0f;
                rectF.bottom = fFloor;
                rectF.top = Math.min(rectF.top, fFloor);
            }
            if (rectF2.top >= rectF3.bottom) {
                float fCeil = ((float) Math.ceil(rectF.top)) + 1.0f;
                rectF.top = fCeil;
                rectF.bottom = Math.max(fCeil, rectF.bottom);
            }
        }

        @Override // com.google.android.material.carousel.b
        public void m(View view, Rect rect, float f11, float f12) {
            view.offsetTopAndBottom((int) (f12 - (rect.top + f11)));
        }

        int n(View view) {
            RecyclerView.r rVar = (RecyclerView.r) view.getLayoutParams();
            return this.f17423b.h0(view) + ((ViewGroup.MarginLayoutParams) rVar).leftMargin + ((ViewGroup.MarginLayoutParams) rVar).rightMargin;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CarouselOrientationHelper.java */
    class C0251b extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CarouselLayoutManager f17424b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0251b(int i11, CarouselLayoutManager carouselLayoutManager) {
            super(i11, null);
            this.f17424b = carouselLayoutManager;
        }

        @Override // com.google.android.material.carousel.b
        public void a(RectF rectF, RectF rectF2, RectF rectF3) {
            float f11 = rectF2.left;
            float f12 = rectF3.left;
            if (f11 < f12 && rectF2.right > f12) {
                float f13 = f12 - f11;
                rectF.left += f13;
                rectF2.left += f13;
            }
            float f14 = rectF2.right;
            float f15 = rectF3.right;
            if (f14 <= f15 || rectF2.left >= f15) {
                return;
            }
            float f16 = f14 - f15;
            rectF.right = Math.max(rectF.right - f16, rectF.left);
            rectF2.right = Math.max(rectF2.right - f16, rectF2.left);
        }

        @Override // com.google.android.material.carousel.b
        public RectF e(float f11, float f12, float f13, float f14) {
            return new RectF(f14, 0.0f, f12 - f14, f11);
        }

        @Override // com.google.android.material.carousel.b
        int f() {
            return this.f17424b.l0() - this.f17424b.getPaddingBottom();
        }

        @Override // com.google.android.material.carousel.b
        int g() {
            return 0;
        }

        @Override // com.google.android.material.carousel.b
        int h() {
            return this.f17424b.y0();
        }

        @Override // com.google.android.material.carousel.b
        int i() {
            return this.f17424b.O2() ? h() : g();
        }

        @Override // com.google.android.material.carousel.b
        int j() {
            return this.f17424b.getPaddingTop();
        }

        @Override // com.google.android.material.carousel.b
        public void k(View view, int i11, int i12) {
            int iJ = j();
            this.f17424b.L0(view, i11, iJ, i12, iJ + n(view));
        }

        @Override // com.google.android.material.carousel.b
        public void l(RectF rectF, RectF rectF2, RectF rectF3) {
            if (rectF2.right <= rectF3.left) {
                float fFloor = ((float) Math.floor(rectF.right)) - 1.0f;
                rectF.right = fFloor;
                rectF.left = Math.min(rectF.left, fFloor);
            }
            if (rectF2.left >= rectF3.right) {
                float fCeil = ((float) Math.ceil(rectF.left)) + 1.0f;
                rectF.left = fCeil;
                rectF.right = Math.max(fCeil, rectF.right);
            }
        }

        @Override // com.google.android.material.carousel.b
        public void m(View view, Rect rect, float f11, float f12) {
            view.offsetLeftAndRight((int) (f12 - (rect.left + f11)));
        }

        int n(View view) {
            RecyclerView.r rVar = (RecyclerView.r) view.getLayoutParams();
            return this.f17424b.g0(view) + ((ViewGroup.MarginLayoutParams) rVar).topMargin + ((ViewGroup.MarginLayoutParams) rVar).bottomMargin;
        }
    }

    /* synthetic */ b(int i11, a aVar) {
        this(i11);
    }

    private static b b(CarouselLayoutManager carouselLayoutManager) {
        return new C0251b(0, carouselLayoutManager);
    }

    static b c(CarouselLayoutManager carouselLayoutManager, int i11) {
        if (i11 == 0) {
            return b(carouselLayoutManager);
        }
        if (i11 == 1) {
            return d(carouselLayoutManager);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    private static b d(CarouselLayoutManager carouselLayoutManager) {
        return new a(1, carouselLayoutManager);
    }

    abstract void a(RectF rectF, RectF rectF2, RectF rectF3);

    abstract RectF e(float f11, float f12, float f13, float f14);

    abstract int f();

    abstract int g();

    abstract int h();

    abstract int i();

    abstract int j();

    abstract void k(View view, int i11, int i12);

    abstract void l(RectF rectF, RectF rectF2, RectF rectF3);

    abstract void m(View view, Rect rect, float f11, float f12);

    private b(int i11) {
        this.f17422a = i11;
    }
}
