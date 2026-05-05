package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertController;

/* JADX INFO: compiled from: AlertDialog.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends n implements DialogInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final AlertController f2731f;

    /* JADX INFO: compiled from: AlertDialog.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AlertController.b f2732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f2733b;

        public a(@NonNull Context context) {
            this(context, b.j(context, 0));
        }

        @NonNull
        public b a() {
            b bVar = new b(this.f2732a.f2679a, this.f2733b);
            this.f2732a.a(bVar.f2731f);
            bVar.setCancelable(this.f2732a.f2696r);
            if (this.f2732a.f2696r) {
                bVar.setCanceledOnTouchOutside(true);
            }
            bVar.setOnCancelListener(this.f2732a.f2697s);
            bVar.setOnDismissListener(this.f2732a.f2698t);
            DialogInterface.OnKeyListener onKeyListener = this.f2732a.f2699u;
            if (onKeyListener != null) {
                bVar.setOnKeyListener(onKeyListener);
            }
            return bVar;
        }

        @NonNull
        public Context b() {
            return this.f2732a.f2679a;
        }

        public a c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f2732a;
            bVar.f2701w = listAdapter;
            bVar.f2702x = onClickListener;
            return this;
        }

        public a d(boolean z11) {
            this.f2732a.f2696r = z11;
            return this;
        }

        public a e(View view) {
            this.f2732a.f2685g = view;
            return this;
        }

        public a f(int i11) {
            this.f2732a.f2681c = i11;
            return this;
        }

        public a g(Drawable drawable) {
            this.f2732a.f2682d = drawable;
            return this;
        }

        public a h(int i11) {
            AlertController.b bVar = this.f2732a;
            bVar.f2686h = bVar.f2679a.getText(i11);
            return this;
        }

        public a i(CharSequence charSequence) {
            this.f2732a.f2686h = charSequence;
            return this;
        }

        public a j(int i11, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f2732a;
            bVar.f2690l = bVar.f2679a.getText(i11);
            this.f2732a.f2692n = onClickListener;
            return this;
        }

        public a k(DialogInterface.OnDismissListener onDismissListener) {
            this.f2732a.f2698t = onDismissListener;
            return this;
        }

        public a l(DialogInterface.OnKeyListener onKeyListener) {
            this.f2732a.f2699u = onKeyListener;
            return this;
        }

        public a m(int i11, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f2732a;
            bVar.f2687i = bVar.f2679a.getText(i11);
            this.f2732a.f2689k = onClickListener;
            return this;
        }

        public a n(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f2732a;
            bVar.f2687i = charSequence;
            bVar.f2689k = onClickListener;
            return this;
        }

        public a o(ListAdapter listAdapter, int i11, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f2732a;
            bVar.f2701w = listAdapter;
            bVar.f2702x = onClickListener;
            bVar.I = i11;
            bVar.H = true;
            return this;
        }

        public a p(int i11) {
            AlertController.b bVar = this.f2732a;
            bVar.f2684f = bVar.f2679a.getText(i11);
            return this;
        }

        public a q(CharSequence charSequence) {
            this.f2732a.f2684f = charSequence;
            return this;
        }

        public a r(View view) {
            AlertController.b bVar = this.f2732a;
            bVar.f2704z = view;
            bVar.f2703y = 0;
            bVar.E = false;
            return this;
        }

        public b s() {
            b bVarA = a();
            bVarA.show();
            return bVarA;
        }

        public a(@NonNull Context context, int i11) {
            this.f2732a = new AlertController.b(new ContextThemeWrapper(context, b.j(context, i11)));
            this.f2733b = i11;
        }
    }

    protected b(@NonNull Context context, int i11) {
        super(context, j(context, i11));
        this.f2731f = new AlertController(getContext(), this, getWindow());
    }

    static int j(@NonNull Context context, int i11) {
        if (((i11 >>> 24) & 255) >= 1) {
            return i11;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(h0.a.f33119p, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView i() {
        return this.f2731f.d();
    }

    @Override // androidx.appcompat.app.n, androidx.view.p, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f2731f.e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        if (this.f2731f.f(i11, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i11, KeyEvent keyEvent) {
        if (this.f2731f.g(i11, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i11, keyEvent);
    }

    @Override // androidx.appcompat.app.n, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f2731f.p(charSequence);
    }
}
