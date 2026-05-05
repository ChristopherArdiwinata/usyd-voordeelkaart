package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Objects;

/* JADX INFO: compiled from: ContentInfoCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f6609a;

    /* JADX INFO: compiled from: ContentInfoCompat.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f6610a;

        public a(ClipData clipData, int i11) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f6610a = new b(clipData, i11);
            } else {
                this.f6610a = new C0074d(clipData, i11);
            }
        }

        public d a() {
            return this.f6610a.build();
        }

        public a b(Bundle bundle) {
            this.f6610a.setExtras(bundle);
            return this;
        }

        public a c(int i11) {
            this.f6610a.b(i11);
            return this;
        }

        public a d(Uri uri) {
            this.f6610a.a(uri);
            return this;
        }
    }

    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo.Builder f6611a;

        b(ClipData clipData, int i11) {
            this.f6611a = androidx.core.view.e.a(clipData, i11);
        }

        @Override // androidx.core.view.d.c
        public void a(Uri uri) {
            this.f6611a.setLinkUri(uri);
        }

        @Override // androidx.core.view.d.c
        public void b(int i11) {
            this.f6611a.setFlags(i11);
        }

        @Override // androidx.core.view.d.c
        public d build() {
            return new d(new e(this.f6611a.build()));
        }

        @Override // androidx.core.view.d.c
        public void setExtras(Bundle bundle) {
            this.f6611a.setExtras(bundle);
        }
    }

    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private interface c {
        void a(Uri uri);

        void b(int i11);

        d build();

        void setExtras(Bundle bundle);
    }

    /* JADX INFO: renamed from: androidx.core.view.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private static final class C0074d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ClipData f6612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6613b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f6614c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Uri f6615d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Bundle f6616e;

        C0074d(ClipData clipData, int i11) {
            this.f6612a = clipData;
            this.f6613b = i11;
        }

        @Override // androidx.core.view.d.c
        public void a(Uri uri) {
            this.f6615d = uri;
        }

        @Override // androidx.core.view.d.c
        public void b(int i11) {
            this.f6614c = i11;
        }

        @Override // androidx.core.view.d.c
        public d build() {
            return new d(new g(this));
        }

        @Override // androidx.core.view.d.c
        public void setExtras(Bundle bundle) {
            this.f6616e = bundle;
        }
    }

    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private static final class e implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo f6617a;

        e(ContentInfo contentInfo) {
            this.f6617a = androidx.core.view.c.a(n7.g.g(contentInfo));
        }

        @Override // androidx.core.view.d.f
        public int g() {
            return this.f6617a.getSource();
        }

        @Override // androidx.core.view.d.f
        public ClipData h() {
            return this.f6617a.getClip();
        }

        @Override // androidx.core.view.d.f
        public ContentInfo i() {
            return this.f6617a;
        }

        @Override // androidx.core.view.d.f
        public int j() {
            return this.f6617a.getFlags();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f6617a + "}";
        }
    }

    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private interface f {
        int g();

        ClipData h();

        ContentInfo i();

        int j();
    }

    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private static final class g implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ClipData f6618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f6619b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f6620c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Uri f6621d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Bundle f6622e;

        g(C0074d c0074d) {
            this.f6618a = (ClipData) n7.g.g(c0074d.f6612a);
            this.f6619b = n7.g.c(c0074d.f6613b, 0, 5, "source");
            this.f6620c = n7.g.f(c0074d.f6614c, 1);
            this.f6621d = c0074d.f6615d;
            this.f6622e = c0074d.f6616e;
        }

        @Override // androidx.core.view.d.f
        public int g() {
            return this.f6619b;
        }

        @Override // androidx.core.view.d.f
        public ClipData h() {
            return this.f6618a;
        }

        @Override // androidx.core.view.d.f
        public ContentInfo i() {
            return null;
        }

        @Override // androidx.core.view.d.f
        public int j() {
            return this.f6620c;
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ContentInfoCompat{clip=");
            sb2.append(this.f6618a.getDescription());
            sb2.append(", source=");
            sb2.append(d.e(this.f6619b));
            sb2.append(", flags=");
            sb2.append(d.a(this.f6620c));
            if (this.f6621d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f6621d.toString().length() + ")";
            }
            sb2.append(str);
            sb2.append(this.f6622e != null ? ", hasExtras" : "");
            sb2.append("}");
            return sb2.toString();
        }
    }

    d(f fVar) {
        this.f6609a = fVar;
    }

    static String a(int i11) {
        return (i11 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i11);
    }

    static String e(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? String.valueOf(i11) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP";
    }

    public static d g(ContentInfo contentInfo) {
        return new d(new e(contentInfo));
    }

    public ClipData b() {
        return this.f6609a.h();
    }

    public int c() {
        return this.f6609a.j();
    }

    public int d() {
        return this.f6609a.g();
    }

    public ContentInfo f() {
        ContentInfo contentInfoI = this.f6609a.i();
        Objects.requireNonNull(contentInfoI);
        androidx.core.view.c.a(contentInfoI);
        return contentInfoI;
    }

    public String toString() {
        return this.f6609a.toString();
    }
}
