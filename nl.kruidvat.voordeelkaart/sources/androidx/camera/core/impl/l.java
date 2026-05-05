package androidx.camera.core.impl;

import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.concurrent.futures.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: DeferrableSurfaces.java */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: DeferrableSurfaces.java */
    public class a implements l1.c<List<Surface>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f3984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c.a f3985b;

        a(boolean z11, c.a aVar) {
            this.f3984a = z11;
            this.f3985b = aVar;
        }

        @Override // l1.c
        public void b(Throwable th2) {
            if (th2 instanceof TimeoutException) {
                this.f3985b.f(th2);
            } else {
                this.f3985b.c(Collections.EMPTY_LIST);
            }
        }

        @Override // l1.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List<Surface> list) {
            n7.g.g(list);
            ArrayList arrayList = new ArrayList(list);
            if (this.f3984a) {
                arrayList.removeAll(Collections.singleton(null));
            }
            this.f3985b.c(arrayList);
        }
    }

    public static /* synthetic */ Object a(final com.google.common.util.concurrent.f fVar, Executor executor, boolean z11, Collection collection, c.a aVar) {
        aVar.a(new Runnable() { // from class: i1.b1
            @Override // java.lang.Runnable
            public final void run() {
                fVar.cancel(true);
            }
        }, executor);
        l1.n.j(fVar, new a(z11, aVar), executor);
        return "surfaceList[" + collection + "]";
    }

    public static void c(List<DeferrableSurface> list) {
        Iterator<DeferrableSurface> it = list.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
    }

    public static void d(List<DeferrableSurface> list) throws DeferrableSurface.SurfaceClosedException {
        if (list.isEmpty()) {
            return;
        }
        int i11 = 0;
        do {
            try {
                list.get(i11).l();
                i11++;
            } catch (DeferrableSurface.SurfaceClosedException e11) {
                for (int i12 = i11 - 1; i12 >= 0; i12--) {
                    list.get(i12).e();
                }
                throw e11;
            }
        } while (i11 < list.size());
    }

    public static com.google.common.util.concurrent.f<List<Surface>> e(final Collection<DeferrableSurface> collection, final boolean z11, long j11, final Executor executor, ScheduledExecutorService scheduledExecutorService) {
        ArrayList arrayList = new ArrayList();
        Iterator<DeferrableSurface> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(l1.n.s(it.next().j()));
        }
        final com.google.common.util.concurrent.f fVarQ = l1.n.q(j11, scheduledExecutorService, l1.n.w(arrayList));
        return androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: i1.a1
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return androidx.camera.core.impl.l.a(fVarQ, executor, z11, collection, aVar);
            }
        });
    }
}
