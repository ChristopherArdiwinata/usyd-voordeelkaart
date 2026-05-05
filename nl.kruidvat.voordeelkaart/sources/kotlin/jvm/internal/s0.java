package kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: SpreadBuilder.java */
/* JADX INFO: loaded from: classes5.dex */
public class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<Object> f45129a;

    public s0(int i11) {
        this.f45129a = new ArrayList<>(i11);
    }

    public void a(Object obj) {
        this.f45129a.add(obj);
    }

    public void b(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                ArrayList<Object> arrayList = this.f45129a;
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(this.f45129a, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            this.f45129a.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                this.f45129a.add(it.next());
            }
            return;
        }
        if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                this.f45129a.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    public int c() {
        return this.f45129a.size();
    }

    public Object[] d(Object[] objArr) {
        return this.f45129a.toArray(objArr);
    }
}
