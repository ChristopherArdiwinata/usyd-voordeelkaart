package kotlin.jvm.internal;

/* JADX INFO: compiled from: MutablePropertyReference1Impl.java */
/* JADX INFO: loaded from: classes5.dex */
public class z extends y {
    public z(Class cls, String str, String str2, int i11) {
        super(f.NO_RECEIVER, cls, str, str2, i11);
    }

    @Override // g40.n
    public Object get(Object obj) {
        return n0().call(obj);
    }

    @Override // g40.j
    public void i(Object obj, Object obj2) {
        getSetter().call(obj, obj2);
    }
}
