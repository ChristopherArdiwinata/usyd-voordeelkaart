package i1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CameraCaptureCallbacks.java */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: compiled from: CameraCaptureCallbacks.java */
    public static final class a extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<l> f35918a = new ArrayList();

        a(List<l> list) {
            for (l lVar : list) {
                if (!(lVar instanceof b)) {
                    this.f35918a.add(lVar);
                }
            }
        }

        @Override // i1.l
        public void a(int i11) {
            Iterator<l> it = this.f35918a.iterator();
            while (it.hasNext()) {
                it.next().a(i11);
            }
        }

        @Override // i1.l
        public void b(int i11, v vVar) {
            Iterator<l> it = this.f35918a.iterator();
            while (it.hasNext()) {
                it.next().b(i11, vVar);
            }
        }

        @Override // i1.l
        public void c(int i11, n nVar) {
            Iterator<l> it = this.f35918a.iterator();
            while (it.hasNext()) {
                it.next().c(i11, nVar);
            }
        }

        @Override // i1.l
        public void d(int i11, int i12) {
            Iterator<l> it = this.f35918a.iterator();
            while (it.hasNext()) {
                it.next().d(i11, i12);
            }
        }

        @Override // i1.l
        public void e(int i11) {
            Iterator<l> it = this.f35918a.iterator();
            while (it.hasNext()) {
                it.next().e(i11);
            }
        }

        public List<l> f() {
            return this.f35918a;
        }
    }

    static l a(List<l> list) {
        return list.isEmpty() ? c() : list.size() == 1 ? list.get(0) : new a(list);
    }

    public static l b(l... lVarArr) {
        return a(Arrays.asList(lVarArr));
    }

    public static l c() {
        return new b();
    }

    /* JADX INFO: compiled from: CameraCaptureCallbacks.java */
    static final class b extends l {
        b() {
        }

        @Override // i1.l
        public void e(int i11) {
        }

        @Override // i1.l
        public void b(int i11, v vVar) {
        }

        @Override // i1.l
        public void c(int i11, n nVar) {
        }
    }
}
