package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.j;

/* JADX INFO: compiled from: MenuPopupHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f3119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f3120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f3121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f3122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f3123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3124g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3125h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private j.a f3126i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private h f3127j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PopupWindow.OnDismissListener f3128k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PopupWindow.OnDismissListener f3129l;

    /* JADX INFO: compiled from: MenuPopupHelper.java */
    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            i.this.e();
        }
    }

    public i(@NonNull Context context, @NonNull e eVar, @NonNull View view, boolean z11, int i11) {
        this(context, eVar, view, z11, i11, 0);
    }

    @NonNull
    private h a() {
        Display defaultDisplay = ((WindowManager) this.f3118a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        h bVar = Math.min(point.x, point.y) >= this.f3118a.getResources().getDimensionPixelSize(h0.d.f33141c) ? new b(this.f3118a, this.f3123f, this.f3121d, this.f3122e, this.f3120c) : new l(this.f3118a, this.f3119b, this.f3123f, this.f3121d, this.f3122e, this.f3120c);
        bVar.j(this.f3119b);
        bVar.t(this.f3129l);
        bVar.n(this.f3123f);
        bVar.d(this.f3126i);
        bVar.q(this.f3125h);
        bVar.r(this.f3124g);
        return bVar;
    }

    private void l(int i11, int i12, boolean z11, boolean z12) {
        h hVarC = c();
        hVarC.u(z12);
        if (z11) {
            if ((androidx.core.view.l.b(this.f3124g, this.f3123f.getLayoutDirection()) & 7) == 5) {
                i11 -= this.f3123f.getWidth();
            }
            hVarC.s(i11);
            hVarC.v(i12);
            int i13 = (int) ((this.f3118a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            hVarC.p(new Rect(i11 - i13, i12 - i13, i11 + i13, i12 + i13));
        }
        hVarC.show();
    }

    public void b() {
        if (d()) {
            this.f3127j.dismiss();
        }
    }

    @NonNull
    public h c() {
        if (this.f3127j == null) {
            this.f3127j = a();
        }
        return this.f3127j;
    }

    public boolean d() {
        h hVar = this.f3127j;
        return hVar != null && hVar.a();
    }

    protected void e() {
        this.f3127j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f3128k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(@NonNull View view) {
        this.f3123f = view;
    }

    public void g(boolean z11) {
        this.f3125h = z11;
        h hVar = this.f3127j;
        if (hVar != null) {
            hVar.q(z11);
        }
    }

    public void h(int i11) {
        this.f3124g = i11;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f3128k = onDismissListener;
    }

    public void j(j.a aVar) {
        this.f3126i = aVar;
        h hVar = this.f3127j;
        if (hVar != null) {
            hVar.d(aVar);
        }
    }

    public void k() {
        if (!m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean m() {
        if (d()) {
            return true;
        }
        if (this.f3123f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i11, int i12) {
        if (d()) {
            return true;
        }
        if (this.f3123f == null) {
            return false;
        }
        l(i11, i12, true, true);
        return true;
    }

    public i(@NonNull Context context, @NonNull e eVar, @NonNull View view, boolean z11, int i11, int i12) {
        this.f3124g = 8388611;
        this.f3129l = new a();
        this.f3118a = context;
        this.f3119b = eVar;
        this.f3123f = view;
        this.f3120c = z11;
        this.f3121d = i11;
        this.f3122e = i12;
    }
}
