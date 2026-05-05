package gn;

import android.os.Build;
import android.os.StrictMode;
import com.modiface.mfecommon.utils.h;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DiskLruCache.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f32762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f32763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f32764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final File f32765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f32766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f32767f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f32768g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Writer f32770i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f32772k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f32769h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final LinkedHashMap<String, d> f32771j = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f32773l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final ThreadPoolExecutor f32774m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Callable<Void> f32775n = new CallableC0458a();

    /* JADX INFO: renamed from: gn.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskLruCache.java */
    class CallableC0458a implements Callable<Void> {
        CallableC0458a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (a.this) {
                try {
                    if (a.this.f32770i == null) {
                        return null;
                    }
                    a.this.T0();
                    if (a.this.o0()) {
                        a.this.C0();
                        a.this.f32772k = 0;
                    }
                    return null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    private static final class b implements ThreadFactory {
        private b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        /* synthetic */ b(CallableC0458a callableC0458a) {
            this();
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f32777a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f32778b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f32779c;

        /* synthetic */ c(a aVar, d dVar, CallableC0458a callableC0458a) {
            this(dVar);
        }

        public void a() throws IOException {
            a.this.S(this, false);
        }

        public void b() {
            if (this.f32779c) {
                return;
            }
            try {
                a();
            } catch (IOException unused) {
            }
        }

        public void e() throws IOException {
            a.this.S(this, true);
            this.f32779c = true;
        }

        public File f(int i11) throws IOException {
            File fileK;
            synchronized (a.this) {
                try {
                    if (this.f32777a.f32786f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f32777a.f32785e) {
                        this.f32778b[i11] = true;
                    }
                    fileK = this.f32777a.k(i11);
                    a.this.f32762a.mkdirs();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return fileK;
        }

        private c(d dVar) {
            this.f32777a = dVar;
            this.f32778b = dVar.f32785e ? null : new boolean[a.this.f32768g];
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    private final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f32781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f32782b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        File[] f32783c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        File[] f32784d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f32785e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c f32786f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f32787g;

        /* synthetic */ d(a aVar, String str, CallableC0458a callableC0458a) {
            this(str);
        }

        private IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) throws IOException {
            if (strArr.length != a.this.f32768g) {
                throw m(strArr);
            }
            for (int i11 = 0; i11 < strArr.length; i11++) {
                try {
                    this.f32782b[i11] = Long.parseLong(strArr[i11]);
                } catch (NumberFormatException unused) {
                    throw m(strArr);
                }
            }
        }

        public File j(int i11) {
            return this.f32783c[i11];
        }

        public File k(int i11) {
            return this.f32784d[i11];
        }

        public String l() throws IOException {
            StringBuilder sb2 = new StringBuilder();
            for (long j11 : this.f32782b) {
                sb2.append(' ');
                sb2.append(j11);
            }
            return sb2.toString();
        }

        private d(String str) {
            this.f32781a = str;
            this.f32782b = new long[a.this.f32768g];
            this.f32783c = new File[a.this.f32768g];
            this.f32784d = new File[a.this.f32768g];
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append(h.f20778d);
            int length = sb2.length();
            for (int i11 = 0; i11 < a.this.f32768g; i11++) {
                sb2.append(i11);
                this.f32783c[i11] = new File(a.this.f32762a, sb2.toString());
                sb2.append(".tmp");
                this.f32784d[i11] = new File(a.this.f32762a, sb2.toString());
                sb2.setLength(length);
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f32789a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f32790b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long[] f32791c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final File[] f32792d;

        /* synthetic */ e(a aVar, String str, long j11, File[] fileArr, long[] jArr, CallableC0458a callableC0458a) {
            this(str, j11, fileArr, jArr);
        }

        public File a(int i11) {
            return this.f32792d[i11];
        }

        private e(String str, long j11, File[] fileArr, long[] jArr) {
            this.f32789a = str;
            this.f32790b = j11;
            this.f32792d = fileArr;
            this.f32791c = jArr;
        }
    }

    private a(File file, int i11, int i12, long j11) {
        this.f32762a = file;
        this.f32766e = i11;
        this.f32763b = new File(file, "journal");
        this.f32764c = new File(file, "journal.tmp");
        this.f32765d = new File(file, "journal.bkp");
        this.f32768g = i12;
        this.f32767f = j11;
    }

    private void A0(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i11 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i11);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i11);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f32771j.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i11, iIndexOf2);
        }
        d dVar = this.f32771j.get(strSubstring);
        CallableC0458a callableC0458a = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, callableC0458a);
            this.f32771j.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.f32785e = true;
            dVar.f32786f = null;
            dVar.n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f32786f = new c(this, dVar, callableC0458a);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void C0() throws IOException {
        try {
            Writer writer = this.f32770i;
            if (writer != null) {
                I(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f32764c), gn.c.f32800a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f32766e));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f32768g));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.f32771j.values()) {
                    if (dVar.f32786f != null) {
                        bufferedWriter.write("DIRTY " + dVar.f32781a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.f32781a + dVar.l() + '\n');
                    }
                }
                I(bufferedWriter);
                if (this.f32763b.exists()) {
                    P0(this.f32763b, this.f32765d, true);
                }
                P0(this.f32764c, this.f32763b, false);
                this.f32765d.delete();
                this.f32770i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f32763b, true), gn.c.f32800a));
            } catch (Throwable th2) {
                I(bufferedWriter);
                throw th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    private void E() {
        if (this.f32770i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    private static void I(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    private static void P0(File file, File file2, boolean z11) throws IOException {
        if (z11) {
            b0(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void S(c cVar, boolean z11) throws IOException {
        d dVar = cVar.f32777a;
        if (dVar.f32786f != cVar) {
            throw new IllegalStateException();
        }
        if (z11 && !dVar.f32785e) {
            for (int i11 = 0; i11 < this.f32768g; i11++) {
                if (!cVar.f32778b[i11]) {
                    cVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i11);
                }
                if (!dVar.k(i11).exists()) {
                    cVar.a();
                    return;
                }
            }
        }
        for (int i12 = 0; i12 < this.f32768g; i12++) {
            File fileK = dVar.k(i12);
            if (!z11) {
                b0(fileK);
            } else if (fileK.exists()) {
                File fileJ = dVar.j(i12);
                fileK.renameTo(fileJ);
                long j11 = dVar.f32782b[i12];
                long length = fileJ.length();
                dVar.f32782b[i12] = length;
                this.f32769h = (this.f32769h - j11) + length;
            }
        }
        this.f32772k++;
        dVar.f32786f = null;
        if (dVar.f32785e || z11) {
            dVar.f32785e = true;
            this.f32770i.append((CharSequence) "CLEAN");
            this.f32770i.append(' ');
            this.f32770i.append((CharSequence) dVar.f32781a);
            this.f32770i.append((CharSequence) dVar.l());
            this.f32770i.append('\n');
            if (z11) {
                long j12 = this.f32773l;
                this.f32773l = 1 + j12;
                dVar.f32787g = j12;
            }
        } else {
            this.f32771j.remove(dVar.f32781a);
            this.f32770i.append((CharSequence) "REMOVE");
            this.f32770i.append(' ');
            this.f32770i.append((CharSequence) dVar.f32781a);
            this.f32770i.append('\n');
        }
        i0(this.f32770i);
        if (this.f32769h > this.f32767f || o0()) {
            this.f32774m.submit(this.f32775n);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T0() throws IOException {
        while (this.f32769h > this.f32767f) {
            D0(this.f32771j.entrySet().iterator().next().getKey());
        }
    }

    private static void b0(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private synchronized c h0(String str, long j11) throws IOException {
        E();
        d dVar = this.f32771j.get(str);
        CallableC0458a callableC0458a = null;
        if (j11 != -1 && (dVar == null || dVar.f32787g != j11)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, callableC0458a);
            this.f32771j.put(str, dVar);
        } else if (dVar.f32786f != null) {
            return null;
        }
        c cVar = new c(this, dVar, callableC0458a);
        dVar.f32786f = cVar;
        this.f32770i.append((CharSequence) "DIRTY");
        this.f32770i.append(' ');
        this.f32770i.append((CharSequence) str);
        this.f32770i.append('\n');
        i0(this.f32770i);
        return cVar;
    }

    private static void i0(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean o0() {
        int i11 = this.f32772k;
        return i11 >= 2000 && i11 >= this.f32771j.size();
    }

    public static a p0(File file, int i11, int i12, long j11) throws IOException {
        if (j11 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i12 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                P0(file2, file3, false);
            }
        }
        a aVar = new a(file, i11, i12, j11);
        if (aVar.f32763b.exists()) {
            try {
                aVar.v0();
                aVar.r0();
                return aVar;
            } catch (IOException e11) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e11.getMessage() + ", removing");
                aVar.a0();
            }
        }
        file.mkdirs();
        a aVar2 = new a(file, i11, i12, j11);
        aVar2.C0();
        return aVar2;
    }

    private void r0() throws IOException {
        b0(this.f32764c);
        Iterator<d> it = this.f32771j.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i11 = 0;
            if (next.f32786f == null) {
                while (i11 < this.f32768g) {
                    this.f32769h += next.f32782b[i11];
                    i11++;
                }
            } else {
                next.f32786f = null;
                while (i11 < this.f32768g) {
                    b0(next.j(i11));
                    b0(next.k(i11));
                    i11++;
                }
                it.remove();
            }
        }
    }

    private void v0() throws IOException {
        gn.b bVar = new gn.b(new FileInputStream(this.f32763b), gn.c.f32800a);
        try {
            String strK = bVar.k();
            String strK2 = bVar.k();
            String strK3 = bVar.k();
            String strK4 = bVar.k();
            String strK5 = bVar.k();
            if (!"libcore.io.DiskLruCache".equals(strK) || !"1".equals(strK2) || !Integer.toString(this.f32766e).equals(strK3) || !Integer.toString(this.f32768g).equals(strK4) || !"".equals(strK5)) {
                throw new IOException("unexpected journal header: [" + strK + ", " + strK2 + ", " + strK4 + ", " + strK5 + "]");
            }
            int i11 = 0;
            while (true) {
                try {
                    A0(bVar.k());
                    i11++;
                } catch (EOFException unused) {
                    this.f32772k = i11 - this.f32771j.size();
                    if (bVar.g()) {
                        C0();
                    } else {
                        this.f32770i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f32763b, true), gn.c.f32800a));
                    }
                    gn.c.a(bVar);
                    return;
                }
            }
        } catch (Throwable th2) {
            gn.c.a(bVar);
            throw th2;
        }
    }

    public synchronized boolean D0(String str) throws IOException {
        try {
            E();
            d dVar = this.f32771j.get(str);
            if (dVar != null && dVar.f32786f == null) {
                for (int i11 = 0; i11 < this.f32768g; i11++) {
                    File fileJ = dVar.j(i11);
                    if (fileJ.exists() && !fileJ.delete()) {
                        throw new IOException("failed to delete " + fileJ);
                    }
                    this.f32769h -= dVar.f32782b[i11];
                    dVar.f32782b[i11] = 0;
                }
                this.f32772k++;
                this.f32770i.append((CharSequence) "REMOVE");
                this.f32770i.append(' ');
                this.f32770i.append((CharSequence) str);
                this.f32770i.append('\n');
                this.f32771j.remove(str);
                if (o0()) {
                    this.f32774m.submit(this.f32775n);
                }
                return true;
            }
            return false;
        } finally {
        }
    }

    public void a0() throws IOException {
        close();
        gn.c.b(this.f32762a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.f32770i == null) {
                return;
            }
            for (d dVar : new ArrayList(this.f32771j.values())) {
                if (dVar.f32786f != null) {
                    dVar.f32786f.a();
                }
            }
            T0();
            I(this.f32770i);
            this.f32770i = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public c d0(String str) throws IOException {
        return h0(str, -1L);
    }

    public synchronized e n0(String str) throws Throwable {
        Throwable th2;
        try {
            try {
                E();
                d dVar = this.f32771j.get(str);
                if (dVar == null) {
                    return null;
                }
                if (!dVar.f32785e) {
                    return null;
                }
                for (File file : dVar.f32783c) {
                    try {
                        if (!file.exists()) {
                            return null;
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                }
                this.f32772k++;
                this.f32770i.append((CharSequence) "READ");
                this.f32770i.append(' ');
                this.f32770i.append((CharSequence) str);
                this.f32770i.append('\n');
                if (o0()) {
                    this.f32774m.submit(this.f32775n);
                }
                return new e(this, str, dVar.f32787g, dVar.f32783c, dVar.f32782b, null);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        th2 = th;
        throw th2;
    }
}
