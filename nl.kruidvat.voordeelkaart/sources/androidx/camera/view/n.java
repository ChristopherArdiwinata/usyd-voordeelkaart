package androidx.camera.view;

import android.graphics.Bitmap;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.view.m;
import b1.z1;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: PreviewViewImplementation.java */
/* JADX INFO: loaded from: classes.dex */
abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Size f4242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    FrameLayout f4243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f4244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f4245d = false;

    /* JADX INFO: compiled from: PreviewViewImplementation.java */
    interface a {
        void a();
    }

    n(FrameLayout frameLayout, f fVar) {
        this.f4243b = frameLayout;
        this.f4244c = fVar;
    }

    Bitmap a() {
        Bitmap bitmapC = c();
        if (bitmapC == null) {
            return null;
        }
        return this.f4244c.a(bitmapC, new Size(this.f4243b.getWidth(), this.f4243b.getHeight()), this.f4243b.getLayoutDirection());
    }

    abstract View b();

    abstract Bitmap c();

    abstract void d();

    abstract void e();

    void f() {
        this.f4245d = true;
        h();
    }

    abstract void g(z1 z1Var, a aVar);

    void h() {
        View viewB = b();
        if (viewB == null || !this.f4245d) {
            return;
        }
        this.f4244c.s(new Size(this.f4243b.getWidth(), this.f4243b.getHeight()), this.f4243b.getLayoutDirection(), viewB);
    }

    abstract void i(Executor executor, m.d dVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract com.google.common.util.concurrent.f<Void> j();
}
