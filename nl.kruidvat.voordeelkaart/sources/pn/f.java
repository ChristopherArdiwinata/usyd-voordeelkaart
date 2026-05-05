package pn;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.d;
import java.io.IOException;
import java.io.InputStream;
import pn.o;

/* JADX INFO: compiled from: DirectResourceLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f<DataT> implements o<Integer, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f61679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e<DataT> f61680b;

    /* JADX INFO: compiled from: DirectResourceLoader.java */
    private interface e<DataT> {
        Class<DataT> a();

        void b(DataT datat) throws IOException;

        DataT d(Resources.Theme theme, Resources resources, int i11);
    }

    f(Context context, e<DataT> eVar) {
        this.f61679a = context.getApplicationContext();
        this.f61680b = eVar;
    }

    public static p<Integer, AssetFileDescriptor> c(Context context) {
        return new a(context);
    }

    public static p<Integer, Drawable> e(Context context) {
        return new b(context);
    }

    public static p<Integer, InputStream> g(Context context) {
        return new c(context);
    }

    @Override // pn.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public o.a<DataT> b(@NonNull Integer num, int i11, int i12, @NonNull jn.g gVar) {
        Resources.Theme theme = (Resources.Theme) gVar.c(tn.g.f73969b);
        return new o.a<>(new eo.b(num), new d(theme, theme != null ? theme.getResources() : this.f61679a.getResources(), this.f61680b, num.intValue()));
    }

    @Override // pn.o
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Integer num) {
        return true;
    }

    /* JADX INFO: compiled from: DirectResourceLoader.java */
    private static final class a implements p<Integer, AssetFileDescriptor>, e<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f61681a;

        a(Context context) {
            this.f61681a = context;
        }

        @Override // pn.f.e
        public Class<AssetFileDescriptor> a() {
            return AssetFileDescriptor.class;
        }

        @Override // pn.p
        @NonNull
        public o<Integer, AssetFileDescriptor> c(@NonNull s sVar) {
            return new f(this.f61681a, this);
        }

        @Override // pn.f.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(AssetFileDescriptor assetFileDescriptor) throws IOException {
            assetFileDescriptor.close();
        }

        @Override // pn.f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AssetFileDescriptor d(Resources.Theme theme, Resources resources, int i11) {
            return resources.openRawResourceFd(i11);
        }

        @Override // pn.p
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: DirectResourceLoader.java */
    private static final class b implements p<Integer, Drawable>, e<Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f61682a;

        b(Context context) {
            this.f61682a = context;
        }

        @Override // pn.f.e
        public Class<Drawable> a() {
            return Drawable.class;
        }

        @Override // pn.p
        @NonNull
        public o<Integer, Drawable> c(@NonNull s sVar) {
            return new f(this.f61682a, this);
        }

        @Override // pn.f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Drawable d(Resources.Theme theme, Resources resources, int i11) {
            return tn.d.a(this.f61682a, i11, theme);
        }

        @Override // pn.p
        public void teardown() {
        }

        @Override // pn.f.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(Drawable drawable) throws IOException {
        }
    }

    /* JADX INFO: compiled from: DirectResourceLoader.java */
    private static final class c implements p<Integer, InputStream>, e<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f61683a;

        c(Context context) {
            this.f61683a = context;
        }

        @Override // pn.f.e
        public Class<InputStream> a() {
            return InputStream.class;
        }

        @Override // pn.p
        @NonNull
        public o<Integer, InputStream> c(@NonNull s sVar) {
            return new f(this.f61683a, this);
        }

        @Override // pn.f.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(InputStream inputStream) throws IOException {
            inputStream.close();
        }

        @Override // pn.f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public InputStream d(Resources.Theme theme, Resources resources, int i11) {
            return resources.openRawResource(i11);
        }

        @Override // pn.p
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: DirectResourceLoader.java */
    private static final class d<DataT> implements com.bumptech.glide.load.data.d<DataT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources.Theme f61684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Resources f61685b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e<DataT> f61686c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f61687d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private DataT f61688e;

        d(Resources.Theme theme, Resources resources, e<DataT> eVar, int i11) {
            this.f61684a = theme;
            this.f61685b = resources;
            this.f61686c = eVar;
            this.f61687d = i11;
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public Class<DataT> a() {
            return this.f61686c.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            DataT datat = this.f61688e;
            if (datat != null) {
                try {
                    this.f61686c.b(datat);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public jn.a e() {
            return jn.a.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r4v3, types: [DataT, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.d
        public void f(@NonNull com.bumptech.glide.g gVar, @NonNull d.a<? super DataT> aVar) {
            try {
                DataT datatD = this.f61686c.d(this.f61684a, this.f61685b, this.f61687d);
                this.f61688e = datatD;
                aVar.d(datatD);
            } catch (Resources.NotFoundException e11) {
                aVar.c(e11);
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }
}
