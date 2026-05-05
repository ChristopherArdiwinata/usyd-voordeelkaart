package ns;

import android.graphics.Typeface;

/* JADX INFO: compiled from: CancelableFontCallback.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Typeface f55195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0863a f55196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f55197c;

    /* JADX INFO: renamed from: ns.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CancelableFontCallback.java */
    public interface InterfaceC0863a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0863a interfaceC0863a, Typeface typeface) {
        this.f55195a = typeface;
        this.f55196b = interfaceC0863a;
    }

    private void d(Typeface typeface) {
        if (this.f55197c) {
            return;
        }
        this.f55196b.a(typeface);
    }

    @Override // ns.f
    public void a(int i11) {
        d(this.f55195a);
    }

    @Override // ns.f
    public void b(Typeface typeface, boolean z11) {
        d(typeface);
    }

    public void c() {
        this.f55197c = true;
    }
}
