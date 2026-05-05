package com.modiface.mfecommon.utils;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f20781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f20782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f20783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final LinkedList<com.modiface.mfecommon.utils.b> f20784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f20785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f20786f;

    class a implements b {
        a() {
        }

        @Override // com.modiface.mfecommon.utils.i.b
        public com.modiface.mfecommon.utils.b a() {
            i iVar = i.this;
            Bitmap bitmapA = h.a(iVar.f20781a, iVar.f20782b, Bitmap.Config.ARGB_8888);
            i iVar2 = i.this;
            return new com.modiface.mfecommon.utils.b(iVar2.f20781a, iVar2.f20782b, bitmapA, new MFESharedGLTexture(bitmapA), i.this);
        }
    }

    interface b {
        com.modiface.mfecommon.utils.b a();
    }

    public i() {
        this(0);
    }

    @NonNull
    MFEImage a(@NonNull b bVar) {
        com.modiface.mfecommon.utils.b bVarA;
        synchronized (this.f20785e) {
            try {
                if (this.f20784d.isEmpty()) {
                    bVarA = null;
                } else {
                    bVarA = this.f20784d.removeFirst();
                    if (bVarA != null) {
                        bVarA.c();
                        if (bVarA.isClosed()) {
                            throw new IllegalStateException("image from cache is closed: " + bVarA.getFrameID());
                        }
                    }
                }
                if (bVarA == null) {
                    bVarA = bVar.a();
                }
            } finally {
            }
        }
        return bVarA;
    }

    public i(int i11) {
        this.f20781a = 0;
        this.f20782b = 0;
        this.f20784d = new LinkedList<>();
        this.f20785e = new Object();
        this.f20786f = new a();
        this.f20783c = i11;
    }

    @NonNull
    public MFEImage a() {
        return a(this.f20786f);
    }

    public void a(int i11, int i12) {
        synchronized (this.f20785e) {
            try {
                if (i11 == this.f20781a && i12 == this.f20782b) {
                    return;
                }
                Iterator<com.modiface.mfecommon.utils.b> it = this.f20784d.iterator();
                while (it.hasNext()) {
                    it.next().b();
                }
                this.f20784d.clear();
                this.f20781a = i11;
                this.f20782b = i12;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    boolean a(@NonNull com.modiface.mfecommon.utils.b bVar) {
        synchronized (this.f20785e) {
            try {
                if (bVar.getWidth() != this.f20781a || bVar.getHeight() != this.f20782b || (this.f20783c > 0 && this.f20784d.size() >= this.f20783c)) {
                    return false;
                }
                if (!bVar.isClosed()) {
                    this.f20784d.add(bVar);
                    return true;
                }
                throw new IllegalStateException("image to put in cache is released: " + bVar.getFrameID());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
