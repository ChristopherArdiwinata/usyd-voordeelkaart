package qn;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.d;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import jn.g;
import pn.o;
import pn.p;
import pn.s;

/* JADX INFO: compiled from: QMediaStoreUriLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d<DataT> implements o<Uri, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f63489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o<File, DataT> f63490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o<Uri, DataT> f63491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class<DataT> f63492d;

    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: renamed from: qn.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    private static final class C0986d<DataT> implements com.bumptech.glide.load.data.d<DataT> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String[] f63495k = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f63496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o<File, DataT> f63497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final o<Uri, DataT> f63498c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Uri f63499d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f63500e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f63501f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final g f63502g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Class<DataT> f63503h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private volatile boolean f63504i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private volatile com.bumptech.glide.load.data.d<DataT> f63505j;

        C0986d(Context context, o<File, DataT> oVar, o<Uri, DataT> oVar2, Uri uri, int i11, int i12, g gVar, Class<DataT> cls) {
            this.f63496a = context.getApplicationContext();
            this.f63497b = oVar;
            this.f63498c = oVar2;
            this.f63499d = uri;
            this.f63500e = i11;
            this.f63501f = i12;
            this.f63502g = gVar;
            this.f63503h = cls;
        }

        private o.a<DataT> c() throws FileNotFoundException {
            if (Environment.isExternalStorageLegacy()) {
                return this.f63497b.b(h(this.f63499d), this.f63500e, this.f63501f, this.f63502g);
            }
            if (kn.b.a(this.f63499d)) {
                return this.f63498c.b(this.f63499d, this.f63500e, this.f63501f, this.f63502g);
            }
            return this.f63498c.b(g() ? MediaStore.setRequireOriginal(this.f63499d) : this.f63499d, this.f63500e, this.f63501f, this.f63502g);
        }

        private com.bumptech.glide.load.data.d<DataT> d() throws FileNotFoundException {
            o.a<DataT> aVarC = c();
            if (aVarC != null) {
                return aVarC.f61724c;
            }
            return null;
        }

        private boolean g() {
            return this.f63496a.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        @NonNull
        private File h(Uri uri) throws FileNotFoundException {
            try {
                Cursor cursorQuery = this.f63496a.getContentResolver().query(uri, f63495k, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    cursorQuery.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } finally {
            }
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public Class<DataT> a() {
            return this.f63503h;
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            com.bumptech.glide.load.data.d<DataT> dVar = this.f63505j;
            if (dVar != null) {
                dVar.b();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f63504i = true;
            com.bumptech.glide.load.data.d<DataT> dVar = this.f63505j;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public jn.a e() {
            return jn.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void f(@NonNull com.bumptech.glide.g gVar, @NonNull d.a<? super DataT> aVar) {
            try {
                com.bumptech.glide.load.data.d<DataT> dVarD = d();
                if (dVarD == null) {
                    aVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.f63499d));
                    return;
                }
                this.f63505j = dVarD;
                if (this.f63504i) {
                    cancel();
                } else {
                    dVarD.f(gVar, aVar);
                }
            } catch (FileNotFoundException e11) {
                aVar.c(e11);
            }
        }
    }

    d(Context context, o<File, DataT> oVar, o<Uri, DataT> oVar2, Class<DataT> cls) {
        this.f63489a = context.getApplicationContext();
        this.f63490b = oVar;
        this.f63491c = oVar2;
        this.f63492d = cls;
    }

    @Override // pn.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<DataT> b(@NonNull Uri uri, int i11, int i12, @NonNull g gVar) {
        return new o.a<>(new eo.b(uri), new C0986d(this.f63489a, this.f63490b, this.f63491c, uri, i11, i12, gVar, this.f63492d));
    }

    @Override // pn.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && kn.b.d(uri);
    }

    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    private static abstract class a<DataT> implements p<Uri, DataT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f63493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<DataT> f63494b;

        a(Context context, Class<DataT> cls) {
            this.f63493a = context;
            this.f63494b = cls;
        }

        @Override // pn.p
        @NonNull
        public final o<Uri, DataT> c(@NonNull s sVar) {
            return new d(this.f63493a, sVar.d(File.class, this.f63494b), sVar.d(Uri.class, this.f63494b), this.f63494b);
        }

        @Override // pn.p
        public final void teardown() {
        }
    }
}
