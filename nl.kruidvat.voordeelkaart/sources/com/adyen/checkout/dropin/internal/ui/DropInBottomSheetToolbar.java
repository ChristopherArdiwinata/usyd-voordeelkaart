package com.adyen.checkout.dropin.internal.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DropInBottomSheetToolbar.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/DropInBottomSheetToolbar;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isVisible", "Ll30/j0;", "setBackButtonVisibility", "(Z)V", "setCloseButtonVisibility", "", OTUXParamsKeys.OT_UX_TITLE, "setTitle", "(Ljava/lang/String;)V", "Landroid/view/View$OnClickListener;", "listener", "setOnButtonClickListener", "(Landroid/view/View$OnClickListener;)V", "Ljg/o;", "toolbarMode", "setMode", "(Ljg/o;)V", "Lfg/b;", "a", "Lfg/b;", "binding", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class DropInBottomSheetToolbar extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final fg.b binding;

    /* JADX INFO: compiled from: DropInBottomSheetToolbar.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13557a;

        static {
            int[] iArr = new int[jg.o.values().length];
            try {
                iArr[jg.o.BACK_BUTTON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[jg.o.CLOSE_BUTTON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[jg.o.NO_BUTTON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13557a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DropInBottomSheetToolbar(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.s.i(context, "context");
    }

    private final void setBackButtonVisibility(boolean isVisible) {
        AppCompatImageView imageViewBack = this.binding.f30358b;
        kotlin.jvm.internal.s.h(imageViewBack, "imageViewBack");
        imageViewBack.setVisibility(isVisible ? 0 : 8);
    }

    private final void setCloseButtonVisibility(boolean isVisible) {
        AppCompatImageView imageViewClose = this.binding.f30359c;
        kotlin.jvm.internal.s.h(imageViewClose, "imageViewClose");
        imageViewClose.setVisibility(isVisible ? 0 : 8);
    }

    public final void setMode(jg.o toolbarMode) {
        kotlin.jvm.internal.s.i(toolbarMode, "toolbarMode");
        int i11 = a.f13557a[toolbarMode.ordinal()];
        if (i11 == 1) {
            setBackButtonVisibility(true);
            setCloseButtonVisibility(false);
        } else if (i11 == 2) {
            setBackButtonVisibility(false);
            setCloseButtonVisibility(true);
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            setBackButtonVisibility(false);
            setCloseButtonVisibility(false);
        }
    }

    public final void setOnButtonClickListener(View.OnClickListener listener) {
        fg.b bVar = this.binding;
        bVar.f30358b.setOnClickListener(listener);
        bVar.f30359c.setOnClickListener(listener);
    }

    public final void setTitle(String title) {
        this.binding.f30360d.setText(title);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DropInBottomSheetToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.s.i(context, "context");
    }

    public /* synthetic */ DropInBottomSheetToolbar(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DropInBottomSheetToolbar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.s.i(context, "context");
        fg.b bVarC = fg.b.c(LayoutInflater.from(context), this, true);
        kotlin.jvm.internal.s.h(bVarC, "inflate(...)");
        this.binding = bVarC;
        setMode(jg.o.NO_BUTTON);
        ViewCompat.k0(bVarC.f30360d, true);
    }
}
