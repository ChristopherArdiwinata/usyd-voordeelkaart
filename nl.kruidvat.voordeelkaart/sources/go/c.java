package go;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: StateVerifier.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: compiled from: StateVerifier.java */
    private static class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile boolean f32806a;

        b() {
            super();
        }

        @Override // go.c
        public void b(boolean z11) {
            this.f32806a = z11;
        }

        @Override // go.c
        public void c() {
            if (this.f32806a) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    @NonNull
    public static c a() {
        return new b();
    }

    abstract void b(boolean z11);

    public abstract void c();

    private c() {
    }
}
