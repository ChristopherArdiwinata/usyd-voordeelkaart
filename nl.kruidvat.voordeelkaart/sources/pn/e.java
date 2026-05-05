package pn;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.d;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import pn.o;

/* JADX INFO: compiled from: DataUrlLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e<Model, Data> implements o<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<Data> f61673a;

    /* JADX INFO: compiled from: DataUrlLoader.java */
    public interface a<Data> {
        Class<Data> a();

        void b(Data data) throws IOException;

        Data c(String str) throws IllegalArgumentException;
    }

    public e(a<Data> aVar) {
        this.f61673a = aVar;
    }

    @Override // pn.o
    public boolean a(@NonNull Model model) {
        return model.toString().startsWith("data:image");
    }

    @Override // pn.o
    public o.a<Data> b(@NonNull Model model, int i11, int i12, @NonNull jn.g gVar) {
        return new o.a<>(new eo.b(model), new b(model.toString(), this.f61673a));
    }

    /* JADX INFO: compiled from: DataUrlLoader.java */
    private static final class b<Data> implements com.bumptech.glide.load.data.d<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f61674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a<Data> f61675b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Data f61676c;

        b(String str, a<Data> aVar) {
            this.f61674a = str;
            this.f61675b = aVar;
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public Class<Data> a() {
            return this.f61675b.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            try {
                this.f61675b.b(this.f61676c);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public jn.a e() {
            return jn.a.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.d
        public void f(@NonNull com.bumptech.glide.g gVar, @NonNull d.a<? super Data> aVar) {
            try {
                Data dataC = this.f61675b.c(this.f61674a);
                this.f61676c = dataC;
                aVar.d(dataC);
            } catch (IllegalArgumentException e11) {
                aVar.c(e11);
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }

    /* JADX INFO: compiled from: DataUrlLoader.java */
    public static final class c<Model> implements p<Model, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a<InputStream> f61677a = new a();

        /* JADX INFO: compiled from: DataUrlLoader.java */
        class a implements a<InputStream> {
            a() {
            }

            @Override // pn.e.a
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // pn.e.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void b(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // pn.e.a
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public InputStream c(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // pn.p
        @NonNull
        public o<Model, InputStream> c(@NonNull s sVar) {
            return new e(this.f61677a);
        }

        @Override // pn.p
        public void teardown() {
        }
    }
}
