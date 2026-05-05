package com.modiface.mfecommon.utils;

import android.graphics.Bitmap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected AtomicReference<a> f20745a = new AtomicReference<>(null);

    protected static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ConcurrentLinkedQueue<Bitmap> f20746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final o f20747b;

        public a(ConcurrentLinkedQueue<Bitmap> concurrentLinkedQueue, o oVar) {
            this.f20746a = concurrentLinkedQueue;
            this.f20747b = oVar;
        }
    }

    public void a(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled() || bitmap.getConfig() != Bitmap.Config.ARGB_8888) {
            throw new IllegalArgumentException("bitmap to add to MFEFixedSizeBitmapCache must not be <code>null</code> nor recycled and must have config ARGB_8888");
        }
        a aVar = this.f20745a.get();
        if (aVar == null || !aVar.f20747b.a(bitmap.getWidth(), bitmap.getHeight())) {
            aVar = new a(new ConcurrentLinkedQueue(), new o(bitmap.getWidth(), bitmap.getHeight()));
            this.f20745a.set(aVar);
        }
        aVar.f20746a.add(bitmap);
    }

    public Bitmap a() {
        a aVar = this.f20745a.get();
        if (aVar != null) {
            return aVar.f20746a.poll();
        }
        return null;
    }
}
