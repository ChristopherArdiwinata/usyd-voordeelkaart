package cr;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class tc extends pc {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient oc f22469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient Object[] f22470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f22471e;

    tc(oc ocVar, Object[] objArr, int i11, int i12) {
        this.f22469c = ocVar;
        this.f22470d = objArr;
        this.f22471e = i12;
    }

    @Override // cr.la
    final int a(Object[] objArr, int i11) {
        return f().a(objArr, 0);
    }

    @Override // cr.la, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f22469c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // cr.pc
    final mc g() {
        return new sc(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return f().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f22471e;
    }
}
