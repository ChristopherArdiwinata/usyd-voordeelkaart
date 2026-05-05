package mn;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: LruBitmapPool.java */
/* JADX INFO: loaded from: classes3.dex */
public class j implements d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Bitmap.Config f49959k = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f49960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Bitmap.Config> f49961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f49962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f49963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f49964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f49965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f49966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f49967h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f49968i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f49969j;

    /* JADX INFO: compiled from: LruBitmapPool.java */
    private interface a {
        void a(Bitmap bitmap);

        void b(Bitmap bitmap);
    }

    j(long j11, k kVar, Set<Bitmap.Config> set) {
        this.f49962c = j11;
        this.f49964e = j11;
        this.f49960a = kVar;
        this.f49961b = set;
        this.f49963d = new b();
    }

    private static void f(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    @NonNull
    private static Bitmap g(int i11, int i12, Bitmap.Config config) {
        if (config == null) {
            config = f49959k;
        }
        return Bitmap.createBitmap(i11, i12, config);
    }

    private void h() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            i();
        }
    }

    private void i() {
        Log.v("LruBitmapPool", "Hits=" + this.f49966g + ", misses=" + this.f49967h + ", puts=" + this.f49968i + ", evictions=" + this.f49969j + ", currentSize=" + this.f49965f + ", maxSize=" + this.f49964e + "\nStrategy=" + this.f49960a);
    }

    private void j() {
        q(this.f49964e);
    }

    private static Set<Bitmap.Config> k() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i11 = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i11 >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    private static k l() {
        return new m();
    }

    private synchronized Bitmap m(int i11, int i12, Bitmap.Config config) {
        Bitmap bitmapD;
        try {
            f(config);
            bitmapD = this.f49960a.d(i11, i12, config != null ? config : f49959k);
            if (bitmapD == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Missing bitmap=" + this.f49960a.b(i11, i12, config));
                }
                this.f49967h++;
            } else {
                this.f49966g++;
                this.f49965f -= (long) this.f49960a.e(bitmapD);
                this.f49963d.a(bitmapD);
                p(bitmapD);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Get bitmap=" + this.f49960a.b(i11, i12, config));
            }
            h();
        } catch (Throwable th2) {
            throw th2;
        }
        return bitmapD;
    }

    private static void o(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    private static void p(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        o(bitmap);
    }

    private synchronized void q(long j11) {
        while (this.f49965f > j11) {
            try {
                Bitmap bitmapRemoveLast = this.f49960a.removeLast();
                if (bitmapRemoveLast == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        Log.w("LruBitmapPool", "Size mismatch, resetting");
                        i();
                    }
                    this.f49965f = 0L;
                    return;
                }
                this.f49963d.a(bitmapRemoveLast);
                this.f49965f -= (long) this.f49960a.e(bitmapRemoveLast);
                this.f49969j++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Evicting bitmap=" + this.f49960a.a(bitmapRemoveLast));
                }
                h();
                bitmapRemoveLast.recycle();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // mn.d
    public void a(int i11) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i11);
        }
        if (i11 >= 40 || i11 >= 20) {
            b();
        } else if (i11 >= 20 || i11 == 15) {
            q(n() / 2);
        }
    }

    @Override // mn.d
    public void b() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        q(0L);
    }

    @Override // mn.d
    public synchronized void c(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.f49960a.e(bitmap) <= this.f49964e && this.f49961b.contains(bitmap.getConfig())) {
                int iE = this.f49960a.e(bitmap);
                this.f49960a.c(bitmap);
                this.f49963d.b(bitmap);
                this.f49968i++;
                this.f49965f += (long) iE;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Log.v("LruBitmapPool", "Put bitmap in pool=" + this.f49960a.a(bitmap));
                }
                h();
                j();
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.f49960a.a(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f49961b.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // mn.d
    @NonNull
    public Bitmap d(int i11, int i12, Bitmap.Config config) {
        Bitmap bitmapM = m(i11, i12, config);
        if (bitmapM == null) {
            return g(i11, i12, config);
        }
        bitmapM.eraseColor(0);
        return bitmapM;
    }

    @Override // mn.d
    @NonNull
    public Bitmap e(int i11, int i12, Bitmap.Config config) {
        Bitmap bitmapM = m(i11, i12, config);
        return bitmapM == null ? g(i11, i12, config) : bitmapM;
    }

    public long n() {
        return this.f49964e;
    }

    public j(long j11) {
        this(j11, l(), k());
    }

    /* JADX INFO: compiled from: LruBitmapPool.java */
    private static final class b implements a {
        b() {
        }

        @Override // mn.j.a
        public void a(Bitmap bitmap) {
        }

        @Override // mn.j.a
        public void b(Bitmap bitmap) {
        }
    }
}
