package pn;

import androidx.annotation.NonNull;
import java.util.Queue;

/* JADX INFO: compiled from: ModelCache.java */
/* JADX INFO: loaded from: classes3.dex */
public class n<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final fo.h<b<A>, B> f61716a;

    /* JADX INFO: compiled from: ModelCache.java */
    class a extends fo.h<b<A>, B> {
        a(long j11) {
            super(j11);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // fo.h
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void j(@NonNull b<A> bVar, B b11) {
            bVar.c();
        }
    }

    /* JADX INFO: compiled from: ModelCache.java */
    static final class b<A> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Queue<b<?>> f61718d = fo.l.g(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f61719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f61720b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private A f61721c;

        private b() {
        }

        static <A> b<A> a(A a11, int i11, int i12) {
            b<A> bVar;
            Queue<b<?>> queue = f61718d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.b(a11, i11, i12);
            return bVar;
        }

        private void b(A a11, int i11, int i12) {
            this.f61721c = a11;
            this.f61720b = i11;
            this.f61719a = i12;
        }

        public void c() {
            Queue<b<?>> queue = f61718d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f61720b == bVar.f61720b && this.f61719a == bVar.f61719a && this.f61721c.equals(bVar.f61721c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.f61719a * 31) + this.f61720b) * 31) + this.f61721c.hashCode();
        }
    }

    public n(long j11) {
        this.f61716a = new a(j11);
    }

    public B a(A a11, int i11, int i12) {
        b<A> bVarA = b.a(a11, i11, i12);
        B bG = this.f61716a.g(bVarA);
        bVarA.c();
        return bG;
    }

    public void b(A a11, int i11, int i12, B b11) {
        this.f61716a.k(b.a(a11, i11, i12), b11);
    }
}
