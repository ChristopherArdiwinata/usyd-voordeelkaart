package q7;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: InputContentInfoCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f62542a;

    /* JADX INFO: compiled from: InputContentInfoCompat.java */
    private interface c {
        ClipDescription a();

        Object b();

        Uri c();

        void d();

        Uri e();
    }

    public f(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.f62542a = new a(uri, clipDescription, uri2);
        } else {
            this.f62542a = new b(uri, clipDescription, uri2);
        }
    }

    public static f f(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new f(new a(obj));
        }
        return null;
    }

    public Uri a() {
        return this.f62542a.c();
    }

    public ClipDescription b() {
        return this.f62542a.a();
    }

    public Uri c() {
        return this.f62542a.e();
    }

    public void d() {
        this.f62542a.d();
    }

    public Object e() {
        return this.f62542a.b();
    }

    /* JADX INFO: compiled from: InputContentInfoCompat.java */
    private static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final InputContentInfo f62543a;

        a(Object obj) {
            this.f62543a = (InputContentInfo) obj;
        }

        @Override // q7.f.c
        public ClipDescription a() {
            return this.f62543a.getDescription();
        }

        @Override // q7.f.c
        public Object b() {
            return this.f62543a;
        }

        @Override // q7.f.c
        public Uri c() {
            return this.f62543a.getContentUri();
        }

        @Override // q7.f.c
        public void d() {
            this.f62543a.requestPermission();
        }

        @Override // q7.f.c
        public Uri e() {
            return this.f62543a.getLinkUri();
        }

        a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f62543a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    private f(c cVar) {
        this.f62542a = cVar;
    }

    /* JADX INFO: compiled from: InputContentInfoCompat.java */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f62544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ClipDescription f62545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Uri f62546c;

        b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f62544a = uri;
            this.f62545b = clipDescription;
            this.f62546c = uri2;
        }

        @Override // q7.f.c
        public ClipDescription a() {
            return this.f62545b;
        }

        @Override // q7.f.c
        public Object b() {
            return null;
        }

        @Override // q7.f.c
        public Uri c() {
            return this.f62544a;
        }

        @Override // q7.f.c
        public Uri e() {
            return this.f62546c;
        }

        @Override // q7.f.c
        public void d() {
        }
    }
}
