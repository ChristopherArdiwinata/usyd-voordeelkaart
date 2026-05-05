package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.emoji2.text.e;
import e7.t;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import k7.g;

/* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
/* JADX INFO: loaded from: classes3.dex */
public class j extends e.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a f6882k = new a();

    /* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
    public static class a {
        public Typeface a(@NonNull Context context, @NonNull g.b bVar) throws PackageManager.NameNotFoundException {
            return k7.g.a(context, null, new g.b[]{bVar});
        }

        @NonNull
        public g.a b(@NonNull Context context, @NonNull k7.e eVar) throws PackageManager.NameNotFoundException {
            return k7.g.b(context, null, eVar);
        }

        public void c(@NonNull Context context, @NonNull ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: FontRequestEmojiCompatConfig.java */
    static class b implements e.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        private final Context f6883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        private final k7.e f6884b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        private final a f6885c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NonNull
        private final Object f6886d = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Handler f6887e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Executor f6888f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ThreadPoolExecutor f6889g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        e.i f6890h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ContentObserver f6891i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Runnable f6892j;

        b(@NonNull Context context, @NonNull k7.e eVar, @NonNull a aVar) {
            n7.g.h(context, "Context cannot be null");
            n7.g.h(eVar, "FontRequest cannot be null");
            this.f6883a = context.getApplicationContext();
            this.f6884b = eVar;
            this.f6885c = aVar;
        }

        private void b() {
            synchronized (this.f6886d) {
                try {
                    this.f6890h = null;
                    ContentObserver contentObserver = this.f6891i;
                    if (contentObserver != null) {
                        this.f6885c.c(this.f6883a, contentObserver);
                        this.f6891i = null;
                    }
                    Handler handler = this.f6887e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f6892j);
                    }
                    this.f6887e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f6889g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f6888f = null;
                    this.f6889g = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        private g.b e() {
            try {
                g.a aVarB = this.f6885c.b(this.f6883a, this.f6884b);
                if (aVarB.e() == 0) {
                    g.b[] bVarArrC = aVarB.c();
                    if (bVarArrC == null || bVarArrC.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return bVarArrC[0];
                }
                throw new RuntimeException("fetchFonts failed (" + aVarB.e() + ")");
            } catch (PackageManager.NameNotFoundException e11) {
                throw new RuntimeException("provider not found", e11);
            }
        }

        @Override // androidx.emoji2.text.e.h
        public void a(@NonNull e.i iVar) {
            n7.g.h(iVar, "LoaderCallback cannot be null");
            synchronized (this.f6886d) {
                this.f6890h = iVar;
            }
            d();
        }

        void c() {
            synchronized (this.f6886d) {
                try {
                    if (this.f6890h == null) {
                        return;
                    }
                    try {
                        g.b bVarE = e();
                        int iB = bVarE.b();
                        if (iB == 2) {
                            synchronized (this.f6886d) {
                            }
                        }
                        if (iB != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iB + ")");
                        }
                        try {
                            j7.j.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceA = this.f6885c.a(this.f6883a, bVarE);
                            ByteBuffer byteBufferF = t.f(this.f6883a, null, bVarE.e());
                            if (byteBufferF == null || typefaceA == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            m mVarB = m.b(typefaceA, byteBufferF);
                            j7.j.b();
                            synchronized (this.f6886d) {
                                try {
                                    e.i iVar = this.f6890h;
                                    if (iVar != null) {
                                        iVar.b(mVarB);
                                    }
                                } finally {
                                }
                            }
                            b();
                        } catch (Throwable th2) {
                            j7.j.b();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        synchronized (this.f6886d) {
                            try {
                                e.i iVar2 = this.f6890h;
                                if (iVar2 != null) {
                                    iVar2.a(th3);
                                }
                                b();
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        void d() {
            synchronized (this.f6886d) {
                try {
                    if (this.f6890h == null) {
                        return;
                    }
                    if (this.f6888f == null) {
                        ThreadPoolExecutor threadPoolExecutorB = androidx.emoji2.text.b.b("emojiCompat");
                        this.f6889g = threadPoolExecutorB;
                        this.f6888f = threadPoolExecutorB;
                    }
                    this.f6888f.execute(new Runnable() { // from class: androidx.emoji2.text.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f6893a.c();
                        }
                    });
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void f(@NonNull Executor executor) {
            synchronized (this.f6886d) {
                this.f6888f = executor;
            }
        }
    }

    public j(@NonNull Context context, @NonNull k7.e eVar) {
        super(new b(context, eVar, f6882k));
    }

    @NonNull
    public j c(@NonNull Executor executor) {
        ((b) a()).f(executor);
        return this;
    }
}
