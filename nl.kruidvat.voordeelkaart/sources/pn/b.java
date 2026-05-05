package pn;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.d;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import pn.o;

/* JADX INFO: compiled from: ByteArrayLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public class b<Data> implements o<byte[], Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0957b<Data> f61667a;

    /* JADX INFO: renamed from: pn.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteArrayLoader.java */
    public interface InterfaceC0957b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    public b(InterfaceC0957b<Data> interfaceC0957b) {
        this.f61667a = interfaceC0957b;
    }

    @Override // pn.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<Data> b(@NonNull byte[] bArr, int i11, int i12, @NonNull jn.g gVar) {
        return new o.a<>(new eo.b(bArr), new c(bArr, this.f61667a));
    }

    @Override // pn.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull byte[] bArr) {
        return true;
    }

    /* JADX INFO: compiled from: ByteArrayLoader.java */
    public static class a implements p<byte[], ByteBuffer> {

        /* JADX INFO: renamed from: pn.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ByteArrayLoader.java */
        class C0956a implements InterfaceC0957b<ByteBuffer> {
            C0956a() {
            }

            @Override // pn.b.InterfaceC0957b
            public Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            @Override // pn.b.InterfaceC0957b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // pn.p
        @NonNull
        public o<byte[], ByteBuffer> c(@NonNull s sVar) {
            return new b(new C0956a());
        }

        @Override // pn.p
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: ByteArrayLoader.java */
    private static class c<Data> implements com.bumptech.glide.load.data.d<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f61669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC0957b<Data> f61670b;

        c(byte[] bArr, InterfaceC0957b<Data> interfaceC0957b) {
            this.f61669a = bArr;
            this.f61670b = interfaceC0957b;
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public Class<Data> a() {
            return this.f61670b.a();
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public jn.a e() {
            return jn.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void f(@NonNull com.bumptech.glide.g gVar, @NonNull d.a<? super Data> aVar) {
            aVar.d(this.f61670b.b(this.f61669a));
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }

    /* JADX INFO: compiled from: ByteArrayLoader.java */
    public static class d implements p<byte[], InputStream> {

        /* JADX INFO: compiled from: ByteArrayLoader.java */
        class a implements InterfaceC0957b<InputStream> {
            a() {
            }

            @Override // pn.b.InterfaceC0957b
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // pn.b.InterfaceC0957b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // pn.p
        @NonNull
        public o<byte[], InputStream> c(@NonNull s sVar) {
            return new b(new a());
        }

        @Override // pn.p
        public void teardown() {
        }
    }
}
