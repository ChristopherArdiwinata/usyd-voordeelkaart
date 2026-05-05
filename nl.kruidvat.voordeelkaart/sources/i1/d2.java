package i1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Quirks.java */
/* JADX INFO: loaded from: classes.dex */
public class d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<z1> f35860a;

    public d2(List<z1> list) {
        this.f35860a = new ArrayList(list);
    }

    public static String d(d2 d2Var) {
        ArrayList arrayList = new ArrayList();
        Iterator<z1> it = d2Var.f35860a.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getClass().getSimpleName());
        }
        return a.p0.a(" | ", arrayList);
    }

    public boolean a(Class<? extends z1> cls) {
        Iterator<z1> it = this.f35860a.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(it.next().getClass())) {
                return true;
            }
        }
        return false;
    }

    public <T extends z1> T b(Class<T> cls) {
        Iterator<z1> it = this.f35860a.iterator();
        while (it.hasNext()) {
            T t11 = (T) it.next();
            if (t11.getClass() == cls) {
                return t11;
            }
        }
        return null;
    }

    public <T extends z1> List<T> c(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        for (z1 z1Var : this.f35860a) {
            if (cls.isAssignableFrom(z1Var.getClass())) {
                arrayList.add(z1Var);
            }
        }
        return arrayList;
    }
}
