package com.modiface.mfemakeupkit.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.modiface.mfemakeupkit.MFEMakeupEngine;
import com.modiface.mfemakeupkit.widgets.MFEBeforeAfterMakeupView;

/* JADX INFO: loaded from: classes4.dex */
public class MFESideBySideMakeupView extends MFEBeforeAfterMakeupView {
    private MFEMakeupView mMakeupView1;
    private MFEMakeupView mMakeupView2;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21205a;

        static {
            int[] iArr = new int[MFEBeforeAfterMakeupView.BeforeViewSide.values().length];
            f21205a = iArr;
            try {
                iArr[MFEBeforeAfterMakeupView.BeforeViewSide.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21205a[MFEBeforeAfterMakeupView.BeforeViewSide.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21205a[MFEBeforeAfterMakeupView.BeforeViewSide.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21205a[MFEBeforeAfterMakeupView.BeforeViewSide.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public MFESideBySideMakeupView(Context context) {
        super(context);
        init();
    }

    private void init() {
        MFEMakeupView mFEMakeupView = this.mBackgroundMakeupView;
        this.mMakeupView1 = mFEMakeupView;
        this.mMakeupView2 = this.mCroppedMakeupView;
        mFEMakeupView.setShowBefore(false);
        this.mMakeupView2.setShowBefore(false);
    }

    public boolean isSecondaryViewVisible() {
        return getBeforeMakeupView().getVisibility() == 0;
    }

    public void setSecondaryViewSide(MFEBeforeAfterMakeupView.BeforeViewSide beforeViewSide) {
        if (beforeViewSide == null) {
            throw new IllegalArgumentException("Cannot set a null before view side");
        }
        this.mBeforeViewSide = beforeViewSide;
        int i11 = a.f21205a[beforeViewSide.ordinal()];
        if (i11 == 1 || i11 == 2) {
            this.mCroppedMakeupView = this.mMakeupView2;
            this.mBackgroundMakeupView = this.mMakeupView1;
        } else if (i11 == 3 || i11 == 4) {
            this.mCroppedMakeupView = this.mMakeupView1;
            this.mBackgroundMakeupView = this.mMakeupView2;
        }
        if (this.mBackgroundViewContainer.getChildAt(0) != this.mBackgroundMakeupView) {
            ViewGroup.LayoutParams layoutParams = this.mBackgroundViewContainer.getChildAt(0).getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = this.mScrollViewContainer.getChildAt(0).getLayoutParams();
            this.mBackgroundViewContainer.removeAllViews();
            this.mScrollViewContainer.removeAllViews();
            this.mBackgroundViewContainer.addView(this.mBackgroundMakeupView, layoutParams);
            this.mScrollViewContainer.addView(this.mCroppedMakeupView, layoutParams2);
        }
        updateSplit();
    }

    public void setSecondaryViewVisible(boolean z11) {
        this.mShowBefore = z11;
        updateSplit();
    }

    public void setup(MFEMakeupEngine mFEMakeupEngine, MFEMakeupEngine mFEMakeupEngine2) {
        if (mFEMakeupEngine == null || mFEMakeupEngine2 == null) {
            throw new IllegalArgumentException("Cannot setup with a null makeup engine");
        }
        mFEMakeupEngine.attachMakeupView(this.mMakeupView1);
        mFEMakeupEngine2.attachMakeupView(this.mMakeupView2);
    }

    public MFESideBySideMakeupView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public MFESideBySideMakeupView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        init();
    }
}
