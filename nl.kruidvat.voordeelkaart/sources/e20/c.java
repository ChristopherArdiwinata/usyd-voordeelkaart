package e20;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: OperatorProcessor.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected d20.b f24709a;

    protected c() {
    }

    public boolean a(List<g20.b> list, Class<?> cls) {
        Iterator<g20.b> it = list.iterator();
        while (it.hasNext()) {
            if (!cls.isInstance(it.next())) {
                return false;
            }
        }
        return true;
    }

    public abstract String b();

    public abstract void c(b bVar, List<g20.b> list) throws IOException;

    public void d(d20.b bVar) {
        this.f24709a = bVar;
    }
}
