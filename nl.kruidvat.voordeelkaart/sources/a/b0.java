package a;

import com.adyen.threeds2.R;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class b0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f28i = 6583;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f29j = 3786;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final b0 f30k = new b0();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static ExecutorService f31l = Executors.newFixedThreadPool(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f32a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f33b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f34c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f35d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f36e = n();

    /* JADX INFO: Incorrect field signature: Lshort; */
    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f37f = b();

    /* JADX INFO: Incorrect field signature: LRaS/MQw/GuO; */
    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f38g = t();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f39h = CircleProgressBar.h("(7(!\u001d\u0007\u001c\u0005\u0013");

    class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static String f40b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static String f41c;

        static {
            a(false);
        }

        a() {
        }

        public static /* synthetic */ void a(boolean z11) {
            if (z11) {
                a(false);
            }
            f40b = CircleProgressBar.h("~`k\u007f_F\\\u000bQXS1sW@\rIVVQGZ");
            f41c = CircleProgressBar.h("~`k\u007f_F\\\u000bQXS1sW@\rYMYCK");
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (b0.this.s(f41c)) {
                    b0.this.f32a = true;
                } else {
                    b0 b0Var = b0.this;
                    b0Var.f32a = b0Var.s(f40b);
                }
                b0 b0Var2 = b0.this;
                b0Var2.m(b0Var2.f36e);
                b0 b0Var3 = b0.this;
                b0Var3.m(b0Var3.f37f);
                b0 b0Var4 = b0.this;
                b0Var4.m(b0Var4.f38g);
                b0.this.a();
            } catch (Exception unused) {
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static String f43c;

        /* JADX INFO: Incorrect field signature: LOhw/LIl; */
        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f44a;

        static {
            a(false);
        }

        b(int i11) {
            this.f44a = i11;
        }

        public static /* synthetic */ void a(boolean z11) {
            if (z11) {
                a(false);
            }
            f43c = CircleProgressBar.h("(7(!\u001d\u0007\u001c\u0005\u0013");
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (b0.this.q(f43c, this.f44a)) {
                    if (this.f44a == b0.this.f36e) {
                        b0.this.f33b = true;
                    } else if (this.f44a == b0.this.f37f) {
                        b0.this.f34c = true;
                    } else {
                        b0.this.f35d = true;
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    class c implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Process f46a;

        c(Process process) {
            this.f46a = process;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer call() {
            try {
                return Integer.valueOf(this.f46a.waitFor());
            } catch (InterruptedException unused) {
                return -1;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        try {
            f31l.shutdown();
            try {
                if (!f31l.awaitTermination(5L, TimeUnit.SECONDS)) {
                    f31l.shutdownNow();
                }
            } catch (InterruptedException unused) {
                f31l.shutdownNow();
            }
        } catch (Exception unused2) {
        }
    }

    private int b() {
        Random random = new Random();
        int iNextInt = ((random.nextInt(100) + 1) * 40) + ((random.nextInt(50) + 1) * 25) + 5500;
        return iNextInt + (7810 - iNextInt);
    }

    private void c() {
        try {
            if (f31l.isShutdown() || f31l.isTerminated()) {
                f31l = Executors.newFixedThreadPool(2);
            }
        } catch (Exception unused) {
        }
    }

    private int n() {
        Random random = new Random();
        int iNextInt = ((random.nextInt(100) + 1) * 30) + ((random.nextInt(50) + 1) * 20) + 5000;
        return iNextInt + (6790 - iNextInt);
    }

    public static b0 o() {
        return f30k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean s(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 0
            r1 = 0
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            java.lang.Process r1 = r2.exec(r6)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            java.util.concurrent.ExecutorService r6 = java.util.concurrent.Executors.newSingleThreadExecutor()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            a.b0$c r2 = new a.b0$c     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            java.util.concurrent.Future r6 = r6.submit(r2)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            r3 = 2
            java.lang.Object r6 = r6.get(r3, r2)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            int r6 = r6.intValue()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            if (r6 != 0) goto L5e
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            java.io.InputStream r3 = r1.getInputStream()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            java.lang.String r2 = r6.readLine()     // Catch: java.lang.Throwable -> L49
            if (r2 == 0) goto L4b
            java.lang.String r3 = "xa}"
            java.lang.String r3 = com.cyberfend.cyfsecurity.CircleProgressBar.h(r3)     // Catch: java.lang.Throwable -> L49
            boolean r2 = r2.contains(r3)     // Catch: java.lang.Throwable -> L49
            if (r2 == 0) goto L4b
            r2 = 1
            goto L4c
        L49:
            r2 = move-exception
            goto L55
        L4b:
            r2 = r0
        L4c:
            r6.close()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            r1.destroy()
            return r2
        L53:
            r6 = move-exception
            goto L65
        L55:
            r6.close()     // Catch: java.lang.Throwable -> L59
            goto L5d
        L59:
            r6 = move-exception
            r2.addSuppressed(r6)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
        L5d:
            throw r2     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
        L5e:
            r1.destroy()     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L6b
            r1.destroy()
            return r0
        L65:
            if (r1 == 0) goto L6a
            r1.destroy()
        L6a:
            throw r6
        L6b:
            if (r1 == 0) goto L9c
            r1.destroy()
            int r6 = a.b0.f28i
            r6 = r6 ^ 6583(0x19b7, float:9.225E-42)
            if (r6 == 0) goto L9c
        L76:
            int r6 = a.b0.f28i
            int r1 = r6 + 117
            r2 = 38
            if (r1 == r2) goto L96
            r2 = 236(0xec, float:3.31E-43)
            if (r1 == r2) goto L8f
            r2 = 259(0x103, float:3.63E-43)
            if (r1 == r2) goto L87
            goto L76
        L87:
            int r6 = r6 + r6
            int r6 = r6 % 84
            r6 = r6 ^ 4962(0x1362, float:6.953E-42)
            a.b0.f28i = r6
            goto L96
        L8f:
            int r6 = a.b0.f28i
            int r6 = r6 * 2356
            a.b0.f28i = r6
            goto L8f
        L96:
            int r6 = a.b0.f28i
            int r6 = r6 * 5472
            a.b0.f28i = r6
        L9c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b0.s(java.lang.String):boolean");
    }

    private int t() {
        Random random = new Random();
        int iNextInt = ((random.nextInt(100) + 1) * 35) + ((random.nextInt(50) + 1) * 20) + 5700;
        return iNextInt + (8200 - iNextInt);
    }

    public void m(int i11) {
        try {
            f31l.submit(new b(i11));
        } catch (Exception unused) {
        }
    }

    public String p() {
        int i11;
        Random random = new Random();
        int iNextInt = random.nextInt(1000) + 1;
        int iNextInt2 = random.nextInt(6) + 1;
        int iNextInt3 = random.nextInt(7) + 1;
        int iNextInt4 = random.nextInt(8) + 1;
        int iNextInt5 = random.nextInt(4) + 1;
        int i12 = iNextInt * 7;
        if (!this.f32a) {
            iNextInt2 = 0;
        }
        int i13 = i12 + iNextInt2;
        int i14 = iNextInt * 8;
        if (!this.f33b) {
            iNextInt3 = 0;
        }
        int i15 = i14 + iNextInt3;
        int i16 = iNextInt * 9;
        if (!this.f34c) {
            iNextInt4 = 0;
        } else if (f29j <= 3785) {
            while (true) {
                i11 = f29j;
                int i17 = i11 + 78;
                if (i17 == 24) {
                    break;
                }
                if (i17 == 195) {
                    f29j = (i11 ^ 1733) % R.styleable.AppCompatTheme_windowFixedWidthMajor;
                }
            }
            f29j = ((i11 >> 30) ^ 2751) * 36;
        }
        int i18 = i16 + iNextInt4;
        int i19 = iNextInt * 5;
        if (!this.f35d) {
            iNextInt5 = 0;
        }
        int i21 = i19 + iNextInt5;
        int i22 = i15 ^ i13;
        int i23 = i18 ^ i22;
        return i13 + "," + i22 + "," + i23 + "," + (i21 ^ i23);
    }

    public boolean q(String str, int i11) {
        Socket socket;
        OutputStream outputStream;
        BufferedReader bufferedReader;
        boolean z11;
        try {
            socket = new Socket();
            try {
                socket.connect(new InetSocketAddress(str, i11), 1500);
                socket.setSoTimeout(1500);
                outputStream = socket.getOutputStream();
                outputStream.write(("GET /status HTTP/1.1\r\nHost: " + str + ":" + i11 + "\r\nConnection: close\r\n\r\n").getBytes());
                outputStream.flush();
                bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                z11 = false;
            } finally {
            }
        } catch (Exception unused) {
            return false;
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                outputStream.close();
                socket.close();
                return z11;
            }
            if (!line.isEmpty()) {
                z11 = true;
            }
            return false;
        }
    }

    public void r() {
        c();
        try {
            f31l.submit(new a());
        } catch (Exception unused) {
        }
    }
}
