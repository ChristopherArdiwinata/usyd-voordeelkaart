package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: ProfileVerifier.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final androidx.concurrent.futures.f<c> f7939a = androidx.concurrent.futures.f.w();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f7940b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f7941c = null;

    /* JADX INFO: compiled from: ProfileVerifier.java */
    private static class a {
        static PackageInfo a(PackageManager packageManager, Context context) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    /* JADX INFO: compiled from: ProfileVerifier.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f7942a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f7943b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f7944c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f7945d;

        b(int i11, int i12, long j11, long j12) {
            this.f7942a = i11;
            this.f7943b = i12;
            this.f7944c = j11;
            this.f7945d = j12;
        }

        static b a(@NonNull File file) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                b bVar = new b(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } finally {
            }
        }

        void b(@NonNull File file) throws IOException {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.f7942a);
                dataOutputStream.writeInt(this.f7943b);
                dataOutputStream.writeLong(this.f7944c);
                dataOutputStream.writeLong(this.f7945d);
                dataOutputStream.close();
            } catch (Throwable th2) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof b)) {
                b bVar = (b) obj;
                if (this.f7943b == bVar.f7943b && this.f7944c == bVar.f7944c && this.f7942a == bVar.f7942a && this.f7945d == bVar.f7945d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f7943b), Long.valueOf(this.f7944c), Integer.valueOf(this.f7942a), Long.valueOf(this.f7945d));
        }
    }

    /* JADX INFO: compiled from: ProfileVerifier.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f7946a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f7947b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f7948c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f7949d;

        c(int i11, boolean z11, boolean z12, boolean z13) {
            this.f7946a = i11;
            this.f7948c = z12;
            this.f7947b = z11;
            this.f7949d = z13;
        }
    }

    private static long a(Context context) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? a.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    private static c b(int i11, boolean z11, boolean z12, boolean z13) {
        c cVar = new c(i11, z11, z12, z13);
        f7941c = cVar;
        f7939a.s(cVar);
        return f7941c;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ca  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static androidx.profileinstaller.h.c c(@androidx.annotation.NonNull android.content.Context r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.h.c(android.content.Context, boolean):androidx.profileinstaller.h$c");
    }
}
