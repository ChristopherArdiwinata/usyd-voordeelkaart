package a;

import a.t0;
import xm.a;

/* JADX INFO: loaded from: classes.dex */
public class u0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final FCN f409e = new u0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f411b;

    /* JADX INFO: Incorrect field signature: LGGP; */
    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f413d = "";

    class a implements t0.b {
        a() {
        }

        @Override // a.t0.b
        public void a() {
            if (u0.this.f411b == 0) {
                return;
            }
            u0.this.f410a.b();
            synchronized (this) {
                u0.this.f411b = 0;
                u0.this.f412c = 0.0f;
            }
        }

        @Override // a.t0.b
        public void b() {
            u0.f(u0.this);
            throw null;
        }

        @Override // a.t0.b
        public void c(float f11) {
            u0.this.f412c = f11;
            u0.this.f410a.a(u0.this.f412c);
        }

        @Override // a.t0.b
        public void d() {
            u0.f(u0.this);
            throw null;
        }

        @Override // a.t0.b
        public void e(String str) {
            u0.f(u0.this);
            throw null;
        }
    }

    public interface b {
        void a(float f11);

        void b();
    }

    static /* synthetic */ a.InterfaceC1297a f(u0 u0Var) {
        u0Var.getClass();
        return null;
    }

    public static u0 h() {
        return f409e;
    }

    private void j() {
        t0.B().A(new a(), this.f413d);
        this.f410a.a(this.f412c);
    }

    public void g() {
        t0.B().D();
    }

    public void i(b bVar) {
        this.f410a = bVar;
        j();
    }
}
