package androidx.appcompat.app;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.view.ActionMode;
import androidx.core.view.n;

/* JADX INFO: compiled from: AppCompatDialog.java */
/* JADX INFO: loaded from: classes.dex */
public class n extends androidx.view.p implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AppCompatDelegate f2823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n.a f2824e;

    public n(@NonNull Context context, int i11) {
        super(context, f(context, i11));
        this.f2824e = new n.a() { // from class: androidx.appcompat.app.m
            @Override // androidx.core.view.n.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f2822a.g(keyEvent);
            }
        };
        AppCompatDelegate appCompatDelegateE = e();
        appCompatDelegateE.P(f(context, i11));
        appCompatDelegateE.z(null);
    }

    private static int f(Context context, int i11) {
        if (i11 != 0) {
            return i11;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(h0.a.C, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // androidx.view.p, android.app.Dialog
    public void addContentView(@NonNull View view, ViewGroup.LayoutParams layoutParams) {
        c();
        e().e(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        e().A();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return androidx.core.view.n.e(this.f2824e, getWindow().getDecorView(), this, keyEvent);
    }

    @NonNull
    public AppCompatDelegate e() {
        if (this.f2823d == null) {
            this.f2823d = AppCompatDelegate.k(this, this);
        }
        return this.f2823d;
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i11) {
        return (T) e().l(i11);
    }

    boolean g(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean h(int i11) {
        return e().I(i11);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        e().w();
    }

    @Override // androidx.view.p, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        e().v();
        super.onCreate(bundle);
        e().z(bundle);
    }

    @Override // androidx.view.p, android.app.Dialog
    protected void onStop() {
        super.onStop();
        e().F();
    }

    @Override // androidx.appcompat.app.d
    public ActionMode onWindowStartingSupportActionMode(ActionMode.Callback callback) {
        return null;
    }

    @Override // androidx.view.p, android.app.Dialog
    public void setContentView(int i11) {
        c();
        e().J(i11);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        e().Q(charSequence);
    }

    @Override // androidx.view.p, android.app.Dialog
    public void setContentView(@NonNull View view) {
        c();
        e().K(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i11) {
        super.setTitle(i11);
        e().Q(getContext().getString(i11));
    }

    @Override // androidx.view.p, android.app.Dialog
    public void setContentView(@NonNull View view, ViewGroup.LayoutParams layoutParams) {
        c();
        e().L(view, layoutParams);
    }

    @Override // androidx.appcompat.app.d
    public void onSupportActionModeFinished(ActionMode actionMode) {
    }

    @Override // androidx.appcompat.app.d
    public void onSupportActionModeStarted(ActionMode actionMode) {
    }
}
