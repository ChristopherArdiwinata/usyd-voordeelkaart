package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.view.ActionMode;

/* JADX INFO: loaded from: classes.dex */
public abstract class ActionBar {

    public interface b {
        void onMenuVisibilityChanged(boolean z11);
    }

    @Deprecated
    public static abstract class c {
        public abstract CharSequence a();

        public abstract View b();

        public abstract Drawable c();

        public abstract CharSequence d();

        public abstract void e();
    }

    public boolean f() {
        return false;
    }

    public boolean g() {
        return false;
    }

    public abstract int i();

    public Context j() {
        return null;
    }

    public boolean k() {
        return false;
    }

    public boolean n(int i11, KeyEvent keyEvent) {
        return false;
    }

    public boolean o(KeyEvent keyEvent) {
        return false;
    }

    public boolean p() {
        return false;
    }

    public ActionMode t(ActionMode.Callback callback) {
        return null;
    }

    public static class a extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2649a;

        public a(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2649a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h0.j.f33348t);
            this.f2649a = typedArrayObtainStyledAttributes.getInt(h0.j.f33353u, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public a(int i11, int i12) {
            super(i11, i12);
            this.f2649a = 8388627;
        }

        public a(a aVar) {
            super((ViewGroup.MarginLayoutParams) aVar);
            this.f2649a = 0;
            this.f2649a = aVar.f2649a;
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2649a = 0;
        }
    }

    void m() {
    }

    public void h(boolean z11) {
    }

    public void l(Configuration configuration) {
    }

    public void q(boolean z11) {
    }

    public void r(boolean z11) {
    }

    public void s(CharSequence charSequence) {
    }
}
