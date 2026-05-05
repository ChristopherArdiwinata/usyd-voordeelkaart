package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.profileinstaller.f;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DeviceProfileWriter.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final AssetManager f7915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final Executor f7916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final f.c f7917c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final File f7919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final String f7920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final String f7921g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    private final String f7922h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c[] f7924j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte[] f7925k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f7923i = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f7918d = d();

    public b(@NonNull AssetManager assetManager, @NonNull Executor executor, @NonNull f.c cVar, @NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull File file) {
        this.f7915a = assetManager;
        this.f7916b = executor;
        this.f7917c = cVar;
        this.f7920f = str;
        this.f7921g = str2;
        this.f7922h = str3;
        this.f7919e = file;
    }

    private b b(c[] cVarArr, byte[] bArr) {
        InputStream inputStreamG;
        try {
            inputStreamG = g(this.f7915a, this.f7922h);
        } catch (FileNotFoundException e11) {
            this.f7917c.a(9, e11);
        } catch (IOException e12) {
            this.f7917c.a(7, e12);
        } catch (IllegalStateException e13) {
            this.f7924j = null;
            this.f7917c.a(8, e13);
        }
        if (inputStreamG == null) {
            if (inputStreamG != null) {
                inputStreamG.close();
            }
            return null;
        }
        try {
            this.f7924j = g.r(inputStreamG, g.p(inputStreamG, g.f7938b), bArr, cVarArr);
            inputStreamG.close();
            return this;
        } catch (Throwable th2) {
            try {
                inputStreamG.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private void c() {
        if (!this.f7923i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    private static byte[] d() {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            return i.f7950a;
        }
        switch (i11) {
            case 24:
            case 25:
                return i.f7954e;
            case 26:
                return i.f7953d;
            case 27:
                return i.f7952c;
            case 28:
            case 29:
            case 30:
                return i.f7951b;
            default:
                return null;
        }
    }

    private InputStream f(AssetManager assetManager) {
        try {
            return g(assetManager, this.f7921g);
        } catch (FileNotFoundException e11) {
            this.f7917c.a(6, e11);
            return null;
        } catch (IOException e12) {
            this.f7917c.a(7, e12);
            return null;
        }
    }

    private InputStream g(AssetManager assetManager, String str) throws IOException {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e11) {
            String message = e11.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f7917c.b(5, null);
            }
            return null;
        }
    }

    private c[] i(InputStream inputStream) {
        try {
            try {
                try {
                    c[] cVarArrX = g.x(inputStream, g.p(inputStream, g.f7937a), this.f7920f);
                    try {
                        inputStream.close();
                        return cVarArrX;
                    } catch (IOException e11) {
                        this.f7917c.a(7, e11);
                        return cVarArrX;
                    }
                } catch (IllegalStateException e12) {
                    this.f7917c.a(8, e12);
                    return null;
                }
            } catch (IOException e13) {
                this.f7917c.a(7, e13);
                return null;
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException e14) {
                this.f7917c.a(7, e14);
            }
        }
    }

    private static boolean j() {
        int i11 = Build.VERSION.SDK_INT;
        return i11 >= 31 || i11 == 24 || i11 == 25;
    }

    private void k(final int i11, final Object obj) {
        this.f7916b.execute(new Runnable() { // from class: s9.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f67382a.f7917c.a(i11, obj);
            }
        });
    }

    public boolean e() {
        if (this.f7918d == null) {
            k(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f7919e.exists()) {
            try {
                if (!this.f7919e.createNewFile()) {
                    k(4, null);
                    return false;
                }
            } catch (IOException unused) {
                k(4, null);
                return false;
            }
        } else if (!this.f7919e.canWrite()) {
            k(4, null);
            return false;
        }
        this.f7923i = true;
        return true;
    }

    @NonNull
    public b h() {
        b bVarB;
        c();
        if (this.f7918d != null) {
            InputStream inputStreamF = f(this.f7915a);
            if (inputStreamF != null) {
                this.f7924j = i(inputStreamF);
            }
            c[] cVarArr = this.f7924j;
            if (cVarArr != null && j() && (bVarB = b(cVarArr, this.f7918d)) != null) {
                return bVarB;
            }
        }
        return this;
    }

    @NonNull
    public b l() {
        ByteArrayOutputStream byteArrayOutputStream;
        c[] cVarArr = this.f7924j;
        byte[] bArr = this.f7918d;
        if (cVarArr != null && bArr != null) {
            c();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    g.F(byteArrayOutputStream, bArr);
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (IOException e11) {
                this.f7917c.a(7, e11);
            } catch (IllegalStateException e12) {
                this.f7917c.a(8, e12);
            }
            if (!g.C(byteArrayOutputStream, bArr, cVarArr)) {
                this.f7917c.a(5, null);
                this.f7924j = null;
                byteArrayOutputStream.close();
                return this;
            }
            this.f7925k = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            this.f7924j = null;
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean m() {
        byte[] bArr = this.f7925k;
        if (bArr == null) {
            return false;
        }
        c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f7919e);
                    try {
                        FileChannel channel = fileOutputStream.getChannel();
                        try {
                            FileLock fileLockTryLock = channel.tryLock();
                            try {
                                d.l(byteArrayInputStream, fileOutputStream, fileLockTryLock);
                                k(1, null);
                                if (fileLockTryLock != null) {
                                    fileLockTryLock.close();
                                }
                                channel.close();
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                return true;
                            } finally {
                            }
                        } finally {
                        }
                    } finally {
                    }
                } catch (Throwable th2) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (FileNotFoundException e11) {
                k(6, e11);
                return false;
            } catch (IOException e12) {
                k(7, e12);
                return false;
            }
        } finally {
            this.f7925k = null;
            this.f7924j = null;
        }
    }
}
