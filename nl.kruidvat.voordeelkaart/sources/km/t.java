package km;

import java.util.Collections;

/* JADX INFO: compiled from: ValueCallbackKeyframeAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public class t<K, A> extends a<K, A> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final A f44967i;

    public t(wm.c<A> cVar) {
        this(cVar, null);
    }

    @Override // km.a
    float c() {
        return 1.0f;
    }

    @Override // km.a
    public A h() {
        wm.c<A> cVar = this.f44892e;
        A a11 = this.f44967i;
        return cVar.b(0.0f, 0.0f, a11, a11, f(), f(), f());
    }

    @Override // km.a
    A i(wm.a<K> aVar, float f11) {
        return h();
    }

    @Override // km.a
    public void l() {
        if (this.f44892e != null) {
            super.l();
        }
    }

    @Override // km.a
    public void n(float f11) {
        this.f44891d = f11;
    }

    public t(wm.c<A> cVar, A a11) {
        super(Collections.EMPTY_LIST);
        o(cVar);
        this.f44967i = a11;
    }
}
