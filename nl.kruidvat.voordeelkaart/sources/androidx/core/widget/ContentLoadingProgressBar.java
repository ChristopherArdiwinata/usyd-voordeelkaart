package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* JADX INFO: loaded from: classes.dex */
public class ContentLoadingProgressBar extends ProgressBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f6692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f6693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f6694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f6695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Runnable f6696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Runnable f6697f;

    public ContentLoadingProgressBar(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void c(ContentLoadingProgressBar contentLoadingProgressBar) {
        contentLoadingProgressBar.f6694c = false;
        if (contentLoadingProgressBar.f6695d) {
            return;
        }
        contentLoadingProgressBar.f6692a = System.currentTimeMillis();
        contentLoadingProgressBar.setVisibility(0);
    }

    public static /* synthetic */ void d(ContentLoadingProgressBar contentLoadingProgressBar) {
        contentLoadingProgressBar.f6693b = false;
        contentLoadingProgressBar.f6692a = -1L;
        contentLoadingProgressBar.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.f6695d = true;
        removeCallbacks(this.f6697f);
        this.f6694c = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = this.f6692a;
        long j12 = jCurrentTimeMillis - j11;
        if (j12 >= 500 || j11 == -1) {
            setVisibility(8);
        } else {
            if (this.f6693b) {
                return;
            }
            postDelayed(this.f6696e, 500 - j12);
            this.f6693b = true;
        }
    }

    private void g() {
        removeCallbacks(this.f6696e);
        removeCallbacks(this.f6697f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        this.f6692a = -1L;
        this.f6695d = false;
        removeCallbacks(this.f6696e);
        this.f6693b = false;
        if (this.f6694c) {
            return;
        }
        postDelayed(this.f6697f, 500L);
        this.f6694c = true;
    }

    public void e() {
        post(new Runnable() { // from class: androidx.core.widget.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f6768a.f();
            }
        });
    }

    public void h() {
        post(new Runnable() { // from class: androidx.core.widget.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f6767a.i();
            }
        });
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        g();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g();
    }

    public ContentLoadingProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f6692a = -1L;
        this.f6693b = false;
        this.f6694c = false;
        this.f6695d = false;
        this.f6696e = new Runnable() { // from class: androidx.core.widget.d
            @Override // java.lang.Runnable
            public final void run() {
                ContentLoadingProgressBar.d(this.f6765a);
            }
        };
        this.f6697f = new Runnable() { // from class: androidx.core.widget.e
            @Override // java.lang.Runnable
            public final void run() {
                ContentLoadingProgressBar.c(this.f6766a);
            }
        };
    }
}
