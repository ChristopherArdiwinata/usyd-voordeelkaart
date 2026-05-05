package bo;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import fo.l;

/* JADX INFO: compiled from: CustomTarget.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c<T> implements h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ao.e f10612c;

    public c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // bo.h
    public final ao.e b() {
        return this.f10612c;
    }

    @Override // bo.h
    public final void c(@NonNull g gVar) {
        gVar.f(this.f10610a, this.f10611b);
    }

    @Override // bo.h
    public final void m(ao.e eVar) {
        this.f10612c = eVar;
    }

    public c(int i11, int i12) {
        if (l.v(i11, i12)) {
            this.f10610a = i11;
            this.f10611b = i12;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i11 + " and height: " + i12);
    }

    @Override // xn.l
    public void k() {
    }

    @Override // xn.l
    public void l() {
    }

    @Override // xn.l
    public void onDestroy() {
    }

    @Override // bo.h
    public void e(Drawable drawable) {
    }

    @Override // bo.h
    public final void g(@NonNull g gVar) {
    }

    @Override // bo.h
    public void i(Drawable drawable) {
    }
}
