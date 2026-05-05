package com.modiface.mfemakeupkit.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.core.view.k;
import com.modiface.mfecommon.utils.h;
import com.modiface.mfemakeupkit.MFEMakeupEngine;

/* JADX INFO: loaded from: classes4.dex */
public class MFEBeforeAfterMakeupView extends RelativeLayout {
    protected static final int DefaultDividerColor = -65536;
    protected static final int DefaultDividerWidthInDp = 2;
    protected MFEMakeupView mBackgroundMakeupView;
    protected FrameLayout mBackgroundViewContainer;
    protected BeforeViewSide mBeforeViewSide;
    protected float mBeforeVisibleAmount;
    protected MFEMakeupView mCroppedMakeupView;
    protected Paint mDividerPaint;
    protected View mOverlayView;
    protected k mOverlayViewGestureDetector;
    protected ScrollView mScrollView;
    protected FrameLayout mScrollViewContainer;
    protected boolean mShowBefore;

    public enum BeforeViewSide {
        LEFT,
        RIGHT,
        TOP,
        BOTTOM
    }

    class a extends View {
        a(Context context) {
            super(context);
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            MFEBeforeAfterMakeupView.this.drawOnOverlayView(canvas);
        }
    }

    class b implements View.OnLayoutChangeListener {
        b() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            int i19 = i13 - i11;
            int i21 = i14 - i12;
            if (i19 <= 0 || i21 <= 0) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = MFEBeforeAfterMakeupView.this.mCroppedMakeupView.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(i19, i21);
            }
            layoutParams.width = i19;
            layoutParams.height = i21;
            MFEBeforeAfterMakeupView.this.mCroppedMakeupView.setLayoutParams(layoutParams);
            MFEBeforeAfterMakeupView.this.mScrollViewContainer.requestLayout();
            MFEBeforeAfterMakeupView.this.mScrollView.requestLayout();
            MFEBeforeAfterMakeupView.this.updateSplit();
        }
    }

    class c implements View.OnTouchListener {
        c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            MFEBeforeAfterMakeupView mFEBeforeAfterMakeupView = MFEBeforeAfterMakeupView.this;
            if (mFEBeforeAfterMakeupView.mShowBefore) {
                mFEBeforeAfterMakeupView.overlayViewOnTouch(view, motionEvent);
            }
            return MFEBeforeAfterMakeupView.this.mShowBefore;
        }
    }

    protected class d extends GestureDetector.SimpleOnGestureListener {
        protected d() {
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0037 A[PHI: r4
          0x0037: PHI (r4v3 float) = (r4v2 float), (r4v7 float) binds: [B:13:0x0035, B:10:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        protected void a(android.view.MotionEvent r4) {
            /*
                r3 = this;
                if (r4 != 0) goto L3
                goto L47
            L3:
                com.modiface.mfemakeupkit.widgets.MFEBeforeAfterMakeupView r0 = com.modiface.mfemakeupkit.widgets.MFEBeforeAfterMakeupView.this
                com.modiface.mfemakeupkit.widgets.MFEBeforeAfterMakeupView$BeforeViewSide r0 = r0.mBeforeViewSide
                com.modiface.mfemakeupkit.widgets.MFEBeforeAfterMakeupView$BeforeViewSide r1 = com.modiface.mfemakeupkit.widgets.MFEBeforeAfterMakeupView.BeforeViewSide.LEFT
                r2 = 1065353216(0x3f800000, float:1.0)
                if (r0 == r1) goto L25
                com.modiface.mfemakeupkit.widgets.MFEBeforeAfterMakeupView$BeforeViewSide r1 = com.modiface.mfemakeupkit.widgets.MFEBeforeAfterMakeupView.BeforeViewSide.RIGHT
                if (r0 != r1) goto L12
                goto L25
            L12:
                float r4 = r4.getY()
                com.modiface.mfemakeupkit.widgets.MFEBeforeAfterMakeupView r1 = com.modiface.mfemakeupkit.widgets.MFEBeforeAfterMakeupView.this
                android.view.View r1 = r1.mOverlayView
                int r1 = r1.getHeight()
                float r1 = (float) r1
                float r4 = r4 / r1
                com.modiface.mfemakeupkit.widgets.MFEBeforeAfterMakeupView$BeforeViewSide r1 = com.modiface.mfemakeupkit.widgets.MFEBeforeAfterMakeupView.BeforeViewSide.BOTTOM
                if (r0 != r1) goto L39
                goto L37
            L25:
                float r4 = r4.getX()
                com.modiface.mfemakeupkit.widgets.MFEBeforeAfterMakeupView r1 = com.modiface.mfemakeupkit.widgets.MFEBeforeAfterMakeupView.this
                android.view.View r1 = r1.mOverlayView
                int r1 = r1.getWidth()
                float r1 = (float) r1
                float r4 = r4 / r1
                com.modiface.mfemakeupkit.widgets.MFEBeforeAfterMakeupView$BeforeViewSide r1 = com.modiface.mfemakeupkit.widgets.MFEBeforeAfterMakeupView.BeforeViewSide.RIGHT
                if (r0 != r1) goto L39
            L37:
                float r4 = r2 - r4
            L39:
                r0 = 0
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r0 < 0) goto L47
                int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                if (r0 > 0) goto L47
                com.modiface.mfemakeupkit.widgets.MFEBeforeAfterMakeupView r0 = com.modiface.mfemakeupkit.widgets.MFEBeforeAfterMakeupView.this
                r0.setBeforeVisibleAmount(r4)
            L47:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.modiface.mfemakeupkit.widgets.MFEBeforeAfterMakeupView.d.a(android.view.MotionEvent):void");
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            a(motionEvent);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            a(motionEvent2);
            return true;
        }
    }

    public MFEBeforeAfterMakeupView(@NonNull Context context) {
        super(context);
        this.mBeforeViewSide = BeforeViewSide.LEFT;
        this.mBeforeVisibleAmount = 0.5f;
        this.mDividerPaint = new Paint();
        this.mShowBefore = true;
        init(context);
    }

    private void init(Context context) {
        this.mDividerPaint.setStyle(Paint.Style.STROKE);
        this.mDividerPaint.setAntiAlias(true);
        this.mDividerPaint.setColor(DefaultDividerColor);
        this.mDividerPaint.setStrokeWidth(h.a(context, 2));
        this.mOverlayViewGestureDetector = new k(context, new d());
        this.mCroppedMakeupView = new MFEMakeupView(context);
        this.mBackgroundMakeupView = new MFEMakeupView(context);
        this.mBackgroundViewContainer = new FrameLayout(context);
        this.mScrollView = new ScrollView(context);
        this.mScrollViewContainer = new FrameLayout(context);
        this.mOverlayView = new a(context);
        this.mScrollView.setFillViewport(true);
        this.mScrollView.setSmoothScrollingEnabled(false);
        this.mScrollView.setOverScrollMode(2);
        this.mScrollView.setHorizontalScrollBarEnabled(false);
        this.mScrollView.setVerticalScrollBarEnabled(false);
        this.mOverlayView.addOnLayoutChangeListener(new b());
        this.mOverlayView.setOnTouchListener(new c());
        this.mScrollViewContainer.addView(this.mCroppedMakeupView, new ViewGroup.LayoutParams(1, 1));
        this.mScrollView.addView(this.mScrollViewContainer, new ViewGroup.LayoutParams(-2, -2));
        this.mBackgroundViewContainer.addView(this.mBackgroundMakeupView, new ViewGroup.LayoutParams(-1, -1));
        addView(this.mBackgroundViewContainer, new RelativeLayout.LayoutParams(-1, -1));
        addView(this.mScrollView, new RelativeLayout.LayoutParams(-1, -1));
        addView(this.mOverlayView, new RelativeLayout.LayoutParams(-1, -1));
        setBeforeViewSide(this.mBeforeViewSide);
        setBeforeVisibleAmount(this.mBeforeVisibleAmount);
    }

    public void clear() {
        getBeforeMakeupView().clear();
        getAfterMakeupView().clear();
    }

    protected void drawOnOverlayView(Canvas canvas) {
        if (this.mShowBefore) {
            float f11 = this.mBeforeVisibleAmount;
            BeforeViewSide beforeViewSide = this.mBeforeViewSide;
            float width = this.mOverlayView.getWidth();
            float height = this.mOverlayView.getHeight();
            float paddingLeft = this.mOverlayView.getPaddingLeft();
            float paddingTop = this.mOverlayView.getPaddingTop();
            float paddingRight = width - this.mOverlayView.getPaddingRight();
            float paddingBottom = height - this.mOverlayView.getPaddingBottom();
            Paint paint = this.mDividerPaint;
            int iOrdinal = beforeViewSide.ordinal();
            if (iOrdinal == 0) {
                float f12 = f11 * width;
                canvas.drawLine(f12, paddingTop, f12, paddingBottom, paint);
                return;
            }
            if (iOrdinal == 1) {
                float f13 = (1.0f - f11) * width;
                canvas.drawLine(f13, paddingTop, f13, paddingBottom, paint);
            } else if (iOrdinal == 2) {
                float f14 = f11 * height;
                canvas.drawLine(paddingLeft, f14, paddingRight, f14, paint);
            } else {
                if (iOrdinal != 3) {
                    return;
                }
                float f15 = (1.0f - f11) * height;
                canvas.drawLine(paddingLeft, f15, paddingRight, f15, paint);
            }
        }
    }

    protected MFEMakeupView getAfterMakeupView() {
        BeforeViewSide beforeViewSide = this.mBeforeViewSide;
        return (beforeViewSide == BeforeViewSide.LEFT || beforeViewSide == BeforeViewSide.TOP) ? this.mBackgroundMakeupView : this.mCroppedMakeupView;
    }

    protected MFEMakeupView getBeforeMakeupView() {
        BeforeViewSide beforeViewSide = this.mBeforeViewSide;
        return (beforeViewSide == BeforeViewSide.LEFT || beforeViewSide == BeforeViewSide.TOP) ? this.mCroppedMakeupView : this.mBackgroundMakeupView;
    }

    public boolean isBeforeViewVisible() {
        return getBeforeMakeupView().getVisibility() == 0;
    }

    protected void overlayViewOnTouch(View view, MotionEvent motionEvent) {
        this.mOverlayViewGestureDetector.a(motionEvent);
    }

    public void setAfterViewZoomArea(MFEMakeupZoomArea mFEMakeupZoomArea) {
        getAfterMakeupView().setZoomArea(mFEMakeupZoomArea);
    }

    public void setBeforeViewSide(BeforeViewSide beforeViewSide) {
        if (beforeViewSide == null) {
            throw new IllegalArgumentException("Cannot set a null before view side");
        }
        this.mBeforeViewSide = beforeViewSide;
        getBeforeMakeupView().setShowBefore(true);
        getAfterMakeupView().setShowBefore(false);
        updateSplit();
    }

    public void setBeforeViewVisible(boolean z11) {
        this.mShowBefore = z11;
        updateSplit();
    }

    public void setBeforeViewZoomArea(MFEMakeupZoomArea mFEMakeupZoomArea) {
        getBeforeMakeupView().setZoomArea(mFEMakeupZoomArea);
    }

    public void setBeforeVisibleAmount(float f11) {
        if (f11 < 0.0f || f11 > 1.0f) {
            throw new IllegalArgumentException("Cannot set the before visible amount outside of range [0.0, 1.0]");
        }
        this.mBeforeVisibleAmount = f11;
        updateSplit();
    }

    public void setDividerColor(int i11) {
        this.mDividerPaint.setColor(i11);
        this.mOverlayView.invalidate();
    }

    public void setDividerWidth(float f11) {
        this.mDividerPaint.setStrokeWidth(f11);
        this.mOverlayView.invalidate();
    }

    public void setZoomArea(MFEMakeupZoomArea mFEMakeupZoomArea) {
        setBeforeViewZoomArea(mFEMakeupZoomArea);
        setAfterViewZoomArea(mFEMakeupZoomArea);
    }

    public void setup(MFEMakeupEngine mFEMakeupEngine) {
        if (mFEMakeupEngine == null) {
            throw new IllegalArgumentException("Cannot setup with a null makeup engine");
        }
        mFEMakeupEngine.attachMakeupView(this.mCroppedMakeupView);
        mFEMakeupEngine.attachMakeupView(this.mBackgroundMakeupView);
    }

    protected void updateSplit() {
        float f11 = this.mBeforeVisibleAmount;
        BeforeViewSide beforeViewSide = this.mBeforeViewSide;
        boolean z11 = this.mShowBefore;
        getBeforeMakeupView().setVisibility(z11 ? 0 : 8);
        getAfterMakeupView().setVisibility(0);
        if (!z11 && getAfterMakeupView() == this.mCroppedMakeupView) {
            f11 = 0.0f;
        }
        float width = this.mOverlayView.getWidth();
        float height = this.mOverlayView.getHeight();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mScrollView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        }
        layoutParams.width = -1;
        layoutParams.height = -1;
        int iOrdinal = beforeViewSide.ordinal();
        if (iOrdinal == 0) {
            layoutParams.width = Math.round(f11 * width);
        } else if (iOrdinal == 1) {
            layoutParams.width = Math.round((1.0f - f11) * width);
        } else if (iOrdinal == 2) {
            layoutParams.height = Math.round(f11 * height);
        } else if (iOrdinal == 3) {
            layoutParams.height = Math.round((1.0f - f11) * height);
        }
        this.mScrollView.setLayoutParams(layoutParams);
        requestLayout();
        this.mScrollView.invalidate();
        this.mOverlayView.invalidate();
    }

    public MFEBeforeAfterMakeupView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mBeforeViewSide = BeforeViewSide.LEFT;
        this.mBeforeVisibleAmount = 0.5f;
        this.mDividerPaint = new Paint();
        this.mShowBefore = true;
        init(context);
    }

    public MFEBeforeAfterMakeupView(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.mBeforeViewSide = BeforeViewSide.LEFT;
        this.mBeforeVisibleAmount = 0.5f;
        this.mDividerPaint = new Paint();
        this.mShowBefore = true;
        init(context);
    }
}
