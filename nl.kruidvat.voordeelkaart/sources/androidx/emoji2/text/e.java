package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: EmojiCompat.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Object f6821o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Object f6822p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static volatile e f6823q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final Set<f> f6825b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final b f6828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    final h f6829f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final j f6830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f6831h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final boolean f6832i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int[] f6833j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f6834k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f6835l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f6836m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final InterfaceC0080e f6837n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ReadWriteLock f6824a = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f6826c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final Handler f6827d = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: EmojiCompat.java */
    private static final class a extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile androidx.emoji2.text.h f6838b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile m f6839c;

        /* JADX INFO: renamed from: androidx.emoji2.text.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EmojiCompat.java */
        class C0079a extends i {
            C0079a() {
            }

            @Override // androidx.emoji2.text.e.i
            public void a(Throwable th2) {
                a.this.f6841a.p(th2);
            }

            @Override // androidx.emoji2.text.e.i
            public void b(@NonNull m mVar) {
                a.this.f(mVar);
            }
        }

        a(e eVar) {
            super(eVar);
        }

        @Override // androidx.emoji2.text.e.b
        int a(@NonNull CharSequence charSequence, int i11) {
            return this.f6838b.b(charSequence, i11);
        }

        @Override // androidx.emoji2.text.e.b
        int b(@NonNull CharSequence charSequence, int i11) {
            return this.f6838b.c(charSequence, i11);
        }

        @Override // androidx.emoji2.text.e.b
        void c() {
            try {
                this.f6841a.f6829f.a(new C0079a());
            } catch (Throwable th2) {
                this.f6841a.p(th2);
            }
        }

        @Override // androidx.emoji2.text.e.b
        CharSequence d(@NonNull CharSequence charSequence, int i11, int i12, int i13, boolean z11) {
            return this.f6838b.j(charSequence, i11, i12, i13, z11);
        }

        @Override // androidx.emoji2.text.e.b
        void e(@NonNull EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f6839c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f6841a.f6831h);
        }

        void f(@NonNull m mVar) {
            if (mVar == null) {
                this.f6841a.p(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f6839c = mVar;
            m mVar2 = this.f6839c;
            j jVar = this.f6841a.f6830g;
            InterfaceC0080e interfaceC0080e = this.f6841a.f6837n;
            e eVar = this.f6841a;
            this.f6838b = new androidx.emoji2.text.h(mVar2, jVar, interfaceC0080e, eVar.f6832i, eVar.f6833j, androidx.emoji2.text.g.a());
            this.f6841a.q();
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final e f6841a;

        b(e eVar) {
            this.f6841a = eVar;
        }

        int a(@NonNull CharSequence charSequence, int i11) {
            throw null;
        }

        int b(@NonNull CharSequence charSequence, int i11) {
            throw null;
        }

        void c() {
            throw null;
        }

        CharSequence d(@NonNull CharSequence charSequence, int i11, int i12, int i13, boolean z11) {
            throw null;
        }

        void e(@NonNull EditorInfo editorInfo) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        final h f6842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        j f6843b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f6844c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f6845d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int[] f6846e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Set<f> f6847f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f6848g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f6849h = -16711936;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f6850i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NonNull
        InterfaceC0080e f6851j = new androidx.emoji2.text.d();

        protected c(@NonNull h hVar) {
            n7.g.h(hVar, "metadataLoader cannot be null.");
            this.f6842a = hVar;
        }

        @NonNull
        protected final h a() {
            return this.f6842a;
        }

        @NonNull
        public c b(int i11) {
            this.f6850i = i11;
            return this;
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static class d implements j {
        @Override // androidx.emoji2.text.e.j
        @NonNull
        public androidx.emoji2.text.i a(@NonNull o oVar) {
            return new p(oVar);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EmojiCompat.java */
    public interface InterfaceC0080e {
        boolean a(@NonNull CharSequence charSequence, int i11, int i12, int i13);
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    private static class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<f> f6852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Throwable f6853b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f6854c;

        g(@NonNull f fVar, int i11) {
            this(Arrays.asList((f) n7.g.h(fVar, "initCallback cannot be null")), i11, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f6852a.size();
            int i11 = 0;
            if (this.f6854c != 1) {
                while (i11 < size) {
                    this.f6852a.get(i11).a(this.f6853b);
                    i11++;
                }
            } else {
                while (i11 < size) {
                    this.f6852a.get(i11).b();
                    i11++;
                }
            }
        }

        g(@NonNull Collection<f> collection, int i11) {
            this(collection, i11, null);
        }

        g(@NonNull Collection<f> collection, int i11, Throwable th2) {
            n7.g.h(collection, "initCallbacks cannot be null");
            this.f6852a = new ArrayList(collection);
            this.f6854c = i11;
            this.f6853b = th2;
        }
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public interface h {
        void a(@NonNull i iVar);
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static abstract class i {
        public abstract void a(Throwable th2);

        public abstract void b(@NonNull m mVar);
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public interface j {
        @NonNull
        androidx.emoji2.text.i a(@NonNull o oVar);
    }

    private e(@NonNull c cVar) {
        this.f6831h = cVar.f6844c;
        this.f6832i = cVar.f6845d;
        this.f6833j = cVar.f6846e;
        this.f6834k = cVar.f6848g;
        this.f6835l = cVar.f6849h;
        this.f6829f = cVar.f6842a;
        this.f6836m = cVar.f6850i;
        this.f6837n = cVar.f6851j;
        f2.b bVar = new f2.b();
        this.f6825b = bVar;
        j jVar = cVar.f6843b;
        this.f6830g = jVar == null ? new d() : jVar;
        Set<f> set = cVar.f6847f;
        if (set != null && !set.isEmpty()) {
            bVar.addAll(cVar.f6847f);
        }
        this.f6828e = new a(this);
        o();
    }

    @NonNull
    public static e c() {
        e eVar;
        synchronized (f6821o) {
            eVar = f6823q;
            n7.g.j(eVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return eVar;
    }

    public static boolean h(@NonNull InputConnection inputConnection, @NonNull Editable editable, int i11, int i12, boolean z11) {
        return androidx.emoji2.text.h.d(inputConnection, editable, i11, i12, z11);
    }

    public static boolean i(@NonNull Editable editable, int i11, @NonNull KeyEvent keyEvent) {
        return androidx.emoji2.text.h.e(editable, i11, keyEvent);
    }

    @NonNull
    public static e j(@NonNull c cVar) {
        e eVar;
        e eVar2 = f6823q;
        if (eVar2 != null) {
            return eVar2;
        }
        synchronized (f6821o) {
            try {
                eVar = f6823q;
                if (eVar == null) {
                    eVar = new e(cVar);
                    f6823q = eVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return eVar;
    }

    public static boolean k() {
        return f6823q != null;
    }

    private boolean m() {
        return g() == 1;
    }

    private void o() {
        this.f6824a.writeLock().lock();
        try {
            if (this.f6836m == 0) {
                this.f6826c = 0;
            }
            this.f6824a.writeLock().unlock();
            if (g() == 0) {
                this.f6828e.c();
            }
        } catch (Throwable th2) {
            this.f6824a.writeLock().unlock();
            throw th2;
        }
    }

    public int d(@NonNull CharSequence charSequence, int i11) {
        n7.g.j(m(), "Not initialized yet");
        n7.g.h(charSequence, "charSequence cannot be null");
        return this.f6828e.a(charSequence, i11);
    }

    public int e() {
        return this.f6835l;
    }

    public int f(@NonNull CharSequence charSequence, int i11) {
        n7.g.j(m(), "Not initialized yet");
        n7.g.h(charSequence, "charSequence cannot be null");
        return this.f6828e.b(charSequence, i11);
    }

    public int g() {
        this.f6824a.readLock().lock();
        try {
            return this.f6826c;
        } finally {
            this.f6824a.readLock().unlock();
        }
    }

    public boolean l() {
        return this.f6834k;
    }

    public void n() {
        n7.g.j(this.f6836m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (m()) {
            return;
        }
        this.f6824a.writeLock().lock();
        try {
            if (this.f6826c == 0) {
                return;
            }
            this.f6826c = 0;
            this.f6824a.writeLock().unlock();
            this.f6828e.c();
        } finally {
            this.f6824a.writeLock().unlock();
        }
    }

    void p(Throwable th2) {
        ArrayList arrayList = new ArrayList();
        this.f6824a.writeLock().lock();
        try {
            this.f6826c = 2;
            arrayList.addAll(this.f6825b);
            this.f6825b.clear();
            this.f6824a.writeLock().unlock();
            this.f6827d.post(new g(arrayList, this.f6826c, th2));
        } catch (Throwable th3) {
            this.f6824a.writeLock().unlock();
            throw th3;
        }
    }

    void q() {
        ArrayList arrayList = new ArrayList();
        this.f6824a.writeLock().lock();
        try {
            this.f6826c = 1;
            arrayList.addAll(this.f6825b);
            this.f6825b.clear();
            this.f6824a.writeLock().unlock();
            this.f6827d.post(new g(arrayList, this.f6826c));
        } catch (Throwable th2) {
            this.f6824a.writeLock().unlock();
            throw th2;
        }
    }

    public CharSequence r(CharSequence charSequence) {
        return s(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public CharSequence s(CharSequence charSequence, int i11, int i12) {
        return t(charSequence, i11, i12, Integer.MAX_VALUE);
    }

    public CharSequence t(CharSequence charSequence, int i11, int i12, int i13) {
        return u(charSequence, i11, i12, i13, 0);
    }

    public CharSequence u(CharSequence charSequence, int i11, int i12, int i13, int i14) {
        boolean z11;
        n7.g.j(m(), "Not initialized yet");
        n7.g.e(i11, "start cannot be negative");
        n7.g.e(i12, "end cannot be negative");
        n7.g.e(i13, "maxEmojiCount cannot be negative");
        n7.g.b(i11 <= i12, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        n7.g.b(i11 <= charSequence.length(), "start should be < than charSequence length");
        n7.g.b(i12 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i11 == i12) {
            return charSequence;
        }
        if (i14 != 1) {
            z11 = i14 != 2 ? this.f6831h : false;
        } else {
            z11 = true;
        }
        return this.f6828e.d(charSequence, i11, i12, i13, z11);
    }

    public void v(@NonNull f fVar) {
        n7.g.h(fVar, "initCallback cannot be null");
        this.f6824a.writeLock().lock();
        try {
            if (this.f6826c == 1 || this.f6826c == 2) {
                this.f6827d.post(new g(fVar, this.f6826c));
            } else {
                this.f6825b.add(fVar);
            }
            this.f6824a.writeLock().unlock();
        } catch (Throwable th2) {
            this.f6824a.writeLock().unlock();
            throw th2;
        }
    }

    public void w(@NonNull f fVar) {
        n7.g.h(fVar, "initCallback cannot be null");
        this.f6824a.writeLock().lock();
        try {
            this.f6825b.remove(fVar);
        } finally {
            this.f6824a.writeLock().unlock();
        }
    }

    public void x(@NonNull EditorInfo editorInfo) {
        if (!m() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f6828e.e(editorInfo);
    }

    /* JADX INFO: compiled from: EmojiCompat.java */
    public static abstract class f {
        public void b() {
        }

        public void a(Throwable th2) {
        }
    }
}
