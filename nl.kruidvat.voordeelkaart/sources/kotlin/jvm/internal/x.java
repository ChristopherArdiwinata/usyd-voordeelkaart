package kotlin.jvm.internal;

/* JADX INFO: compiled from: MutablePropertyReference0Impl.java */
/* JADX INFO: loaded from: classes5.dex */
public class x extends w {
    public x(g40.f fVar, String str, String str2) {
        super(f.NO_RECEIVER, ((h) fVar).f(), str, str2, !(fVar instanceof g40.d) ? 1 : 0);
    }

    public Object get() {
        return n0().call(new Object[0]);
    }

    public void set(Object obj) {
        getSetter().call(obj);
    }

    public x(Class cls, String str, String str2, int i11) {
        super(f.NO_RECEIVER, cls, str, str2, i11);
    }

    public x(Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, i11);
    }
}
