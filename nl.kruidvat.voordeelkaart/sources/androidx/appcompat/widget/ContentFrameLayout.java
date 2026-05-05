package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TypedValue f3274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TypedValue f3275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TypedValue f3276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TypedValue f3277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TypedValue f3278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TypedValue f3279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Rect f3280g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f3281h;

    public interface a {
        void a();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(@NonNull Context context) {
        this(context, null);
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f3278e == null) {
            this.f3278e = new TypedValue();
        }
        return this.f3278e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f3279f == null) {
            this.f3279f = new TypedValue();
        }
        return this.f3279f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f3276c == null) {
            this.f3276c = new TypedValue();
        }
        return this.f3276c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f3277d == null) {
            this.f3277d = new TypedValue();
        }
        return this.f3277d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f3274a == null) {
            this.f3274a = new TypedValue();
        }
        return this.f3274a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f3275b == null) {
            this.f3275b = new TypedValue();
        }
        return this.f3275b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        a aVar = this.f3281h;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.f3281h;
        if (aVar != null) {
            aVar.onDetachedFromWindow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00db  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(a aVar) {
        this.f3281h = aVar;
    }

    public void setDecorPadding(int i11, int i12, int i13, int i14) {
        this.f3280g.set(i11, i12, i13, i14);
        if (isLaidOut()) {
            requestLayout();
        }
    }

    public ContentFrameLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f3280g = new Rect();
    }
}
