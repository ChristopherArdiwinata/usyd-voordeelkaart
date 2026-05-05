package w0;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;

/* JADX INFO: compiled from: OutputConfigurationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f82143a;

    /* JADX INFO: compiled from: OutputConfigurationCompat.java */
    interface a {
        void a(long j11);

        void b(Surface surface);

        void c(long j11);

        void d(String str);

        String e();

        void f();

        void g(int i11);

        Surface getSurface();

        Object h();
    }

    public i(int i11, Surface surface) {
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 33) {
            this.f82143a = new m(i11, surface);
            return;
        }
        if (i12 >= 28) {
            this.f82143a = new l(i11, surface);
        } else if (i12 >= 26) {
            this.f82143a = new k(i11, surface);
        } else {
            this.f82143a = new j(i11, surface);
        }
    }

    public static i j(Object obj) {
        if (obj == null) {
            return null;
        }
        int i11 = Build.VERSION.SDK_INT;
        a aVarM = i11 >= 33 ? m.m((OutputConfiguration) obj) : i11 >= 28 ? l.l((OutputConfiguration) obj) : i11 >= 26 ? k.k((OutputConfiguration) obj) : j.j((OutputConfiguration) obj);
        if (aVarM == null) {
            return null;
        }
        return new i(aVarM);
    }

    public void a(Surface surface) {
        this.f82143a.b(surface);
    }

    public void b() {
        this.f82143a.f();
    }

    public String c() {
        return this.f82143a.e();
    }

    public Surface d() {
        return this.f82143a.getSurface();
    }

    public void e(long j11) {
        this.f82143a.c(j11);
    }

    public boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f82143a.equals(((i) obj).f82143a);
        }
        return false;
    }

    public void f(int i11) {
        this.f82143a.g(i11);
    }

    public void g(String str) {
        this.f82143a.d(str);
    }

    public void h(long j11) {
        this.f82143a.a(j11);
    }

    public int hashCode() {
        return this.f82143a.hashCode();
    }

    public Object i() {
        return this.f82143a.h();
    }

    public i(OutputConfiguration outputConfiguration) {
        this.f82143a = m.m(outputConfiguration);
    }

    private i(a aVar) {
        this.f82143a = aVar;
    }
}
