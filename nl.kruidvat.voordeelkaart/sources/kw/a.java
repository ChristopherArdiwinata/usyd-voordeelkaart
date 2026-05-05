package kw;

import java.util.Locale;

/* JADX INFO: compiled from: AndroidLogger.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile a f45628c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f45629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f45630b;

    public a(c cVar) {
        this.f45630b = false;
        this.f45629a = cVar == null ? c.c() : cVar;
    }

    public static a e() {
        if (f45628c == null) {
            synchronized (a.class) {
                try {
                    if (f45628c == null) {
                        f45628c = new a();
                    }
                } finally {
                }
            }
        }
        return f45628c;
    }

    public void a(String str) {
        if (this.f45630b) {
            this.f45629a.a(str);
        }
    }

    public void b(String str, Object... objArr) {
        if (this.f45630b) {
            this.f45629a.a(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public void c(String str) {
        if (this.f45630b) {
            this.f45629a.b(str);
        }
    }

    public void d(String str, Object... objArr) {
        if (this.f45630b) {
            this.f45629a.b(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public void f(String str) {
        if (this.f45630b) {
            this.f45629a.d(str);
        }
    }

    public void g(String str, Object... objArr) {
        if (this.f45630b) {
            this.f45629a.d(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public boolean h() {
        return this.f45630b;
    }

    public void i(boolean z11) {
        this.f45630b = z11;
    }

    public void j(String str) {
        if (this.f45630b) {
            this.f45629a.e(str);
        }
    }

    public void k(String str, Object... objArr) {
        if (this.f45630b) {
            this.f45629a.e(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    private a() {
        this(null);
    }
}
