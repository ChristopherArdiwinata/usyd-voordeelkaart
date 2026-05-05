package nn;

import android.content.Context;
import java.io.File;
import nn.d;

/* JADX INFO: compiled from: InternalCacheDiskCacheFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends d {

    /* JADX INFO: compiled from: InternalCacheDiskCacheFactory.java */
    class a implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f54928a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f54929b;

        a(Context context, String str) {
            this.f54928a = context;
            this.f54929b = str;
        }

        @Override // nn.d.a
        public File a() {
            File cacheDir = this.f54928a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f54929b != null ? new File(cacheDir, this.f54929b) : cacheDir;
        }
    }

    public f(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public f(Context context, String str, long j11) {
        super(new a(context, str), j11);
    }
}
